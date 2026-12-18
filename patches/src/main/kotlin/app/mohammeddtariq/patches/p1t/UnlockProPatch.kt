package app.mohammeddtariq.patches.p1t

import app.mohammeddtariq.patches.shared.Constants
import app.mohammeddtariq.patches.shared.LicenseCheckFingerprint
import app.morphe.patcher.patch.patch
import app.morphe.patcher.patch.resourceFile
import app.morphe.patcher.util.returnEarly
import java.io.RandomAccessFile

private const val FLUTTER_LIBRARY = "lib/arm64-v8a/libapp.so"

private fun bytes(vararg values: Int) = ByteArray(values.size) { values[it].toByte() }

/**
 * A single ARM64 instruction rewrite inside the Flutter AOT library.
 *
 * [signatureOffset]/[signature] identify the unmodified code so that a mismatched
 * library is rejected instead of being half patched.
 */
private class DartPatch(
    val name: String,
    val signatureOffset: Long,
    val signature: ByteArray,
    val patchOffset: Long,
    val original: ByteArray,
    val replacement: ByteArray,
)

private val DART_PATCHES = listOf(
    DartPatch(
        // initialize(): "isLoading = true" becomes "isPremium = true", so the premium
        // flag is already set before the first await and before any screen is built.
        name = "SubscriptionService.initialize premium flag",
        signatureOffset = 0x6EFF90,
        signature = bytes(
            0xC2, 0x82, 0x00, 0x91, 0x02, 0xB0, 0x02, 0xB8,
            0xE1, 0x03, 0x00, 0xAA, 0x42, 0x4E, 0x00, 0x94,
        ),
        patchOffset = 0x6EFF94,
        original = bytes(0x02, 0xB0, 0x02, 0xB8), // stur w2, [x0, #0x2b] (isLoading = true)
        replacement = bytes(0x02, 0x70, 0x02, 0xB8), // stur w2, [x0, #0x27] (isPremium = true)
    ),
    DartPatch(
        // _updatePremiumStatus(): skip the RevenueCat entitlement lookup and feed a
        // Dart `true` object straight into "isPremium = result".
        name = "SubscriptionService._updatePremiumStatus premium flag",
        signatureOffset = 0x703288,
        signature = bytes(
            0xA4, 0x83, 0x1F, 0xF8, 0x62, 0x67, 0x40, 0x91,
            0x42, 0xCC, 0x42, 0xF9, 0xFA, 0x1A, 0x16, 0x94,
        ),
        patchOffset = 0x703294,
        original = bytes(0xFA, 0x1A, 0x16, 0x94), // bl Map.containsKey
        replacement = bytes(0xC0, 0x82, 0x00, 0x91), // add x0, x22, #0x20 (Dart true)
    ),
    DartPatch(
        // The "Premium Active" log reads entitlements.values.first, which throws on an
        // empty map (no real purchase). Take the "Free user" log instead; the premium
        // sync and notifyListeners below still run.
        name = "SubscriptionService._updatePremiumStatus log branch",
        signatureOffset = 0x703298,
        signature = bytes(
            0xA1, 0x83, 0x5E, 0xF8, 0x20, 0x70, 0x02, 0xB8,
            0x60, 0x07, 0x20, 0x37,
        ),
        patchOffset = 0x7032A0,
        original = bytes(0x60, 0x07, 0x20, 0x37), // tbnz w0, #4, free log
        replacement = bytes(0x3B, 0x00, 0x00, 0x14), // b free log
    ),
)

@Suppress("unused")
val unlockProPatch = patch(
    name = "Unlock Pro",
    description = "Unlocks the Pro features.",
    default = true,
) {
    compatibleWith(Constants.P1T)

    execute {
        // Skip the Play license check so the patched APK does not show the Play Store screen.
        LicenseCheckFingerprint.method.returnEarly()

        // Force readIsPremium() to always return true, unlocking all Pro widgets.
        ReadIsPremiumFingerprint.method.returnEarly(true)

        // Force the Flutter/Dart SubscriptionService premium flag to stay true app-wide.
        val library = resourceFile(FLUTTER_LIBRARY)

        RandomAccessFile(library, "rw").use { file ->
            // Verify every patch first so a mismatched library is not half patched.
            DART_PATCHES.forEach { patch ->
                val signature = ByteArray(patch.signature.size)
                file.seek(patch.signatureOffset)
                file.readFully(signature)
                check(signature.contentEquals(patch.signature)) {
                    "Unexpected code at ${patch.name} (0x${patch.signatureOffset.toString(16)})."
                }

                val original = ByteArray(patch.original.size)
                file.seek(patch.patchOffset)
                file.readFully(original)
                check(original.contentEquals(patch.original)) {
                    "Unexpected instruction at ${patch.name} (0x${patch.patchOffset.toString(16)})."
                }
            }

            DART_PATCHES.forEach { patch ->
                file.seek(patch.patchOffset)
                file.write(patch.replacement)
            }
        }
    }
}
