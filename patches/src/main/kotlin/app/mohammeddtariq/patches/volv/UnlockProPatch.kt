package app.mohammeddtariq.patches.volv

import app.mohammeddtariq.patches.shared.Constants
import app.morphe.patcher.patch.patch
import app.morphe.patcher.patch.resourceFile
import java.io.RandomAccessFile

private const val FLUTTER_LIBRARY = "lib/arm64-v8a/libapp.so"

// `add x0, x22, #0x20` (Dart true) followed by `ret`.
private val RETURN_TRUE = byteArrayOf(
    0xC0.toByte(), 0x82.toByte(), 0x00, 0x91.toByte(),
    0xC0.toByte(), 0x03, 0x5F, 0xD6.toByte(),
)

private fun bytes(vararg values: Int) = ByteArray(values.size) { values[it].toByte() }

private class DartGate(
    val name: String,
    val offset: Long,
    val signature: ByteArray,
)

private val DART_GATES = listOf(
    DartGate(
        name = "VolvUser.isPremiumUser",
        offset = 0x5CC3F4,
        signature = bytes(
            0xFD, 0x79, 0xBF, 0xA9, 0xFD, 0x03, 0x0F, 0xAA,
            0xEF, 0x21, 0x00, 0xD1, 0xA1, 0x83, 0x1F, 0xF8,
            0x50, 0x27, 0x40, 0xF9, 0xFF, 0x01, 0x10, 0xEB,
            0x89, 0x03, 0x00, 0x54, 0x40, 0x3F, 0x40, 0xF9,
        ),
    ),
    DartGate(
        name = "SubscriptionProvider.hasNormalSubscription",
        offset = 0xAE33E4,
        signature = bytes(
            0xFD, 0x79, 0xBF, 0xA9, 0xFD, 0x03, 0x0F, 0xAA,
            0xEF, 0x41, 0x00, 0xD1, 0xE0, 0x03, 0x01, 0xAA,
            0xA1, 0x03, 0x1F, 0xF8, 0x50, 0x27, 0x40, 0xF9,
            0xFF, 0x01, 0x10, 0xEB, 0xC9, 0x04, 0x00, 0x54,
        ),
    ),
    DartGate(
        name = "SubscriptionProvider.hasPromoSubscription",
        offset = 0xAE34A0,
        signature = bytes(
            0xFD, 0x79, 0xBF, 0xA9, 0xFD, 0x03, 0x0F, 0xAA,
            0xEF, 0x41, 0x00, 0xD1, 0xE0, 0x03, 0x01, 0xAA,
            0xA1, 0x83, 0x1F, 0xF8, 0x50, 0x27, 0x40, 0xF9,
            0xFF, 0x01, 0x10, 0xEB, 0x09, 0x0B, 0x00, 0x54,
        ),
    ),
)

@Suppress("unused")
val unlockProPatch = patch(
    name = "Unlock Pro",
    description = "Unlocks the Pro features.",
    default = true,
) {
    compatibleWith(Constants.VOLV)

    execute {
        val library = resourceFile(FLUTTER_LIBRARY)

        RandomAccessFile(library, "rw").use { file ->
            // Verify every gate first so a mismatched library is not half patched.
            DART_GATES.forEach { gate ->
                val original = ByteArray(gate.signature.size)
                file.seek(gate.offset)
                file.readFully(original)
                check(original.contentEquals(gate.signature)) {
                    "Unexpected code at ${gate.name} (0x${gate.offset.toString(16)})."
                }
            }

            DART_GATES.forEach { gate ->
                file.seek(gate.offset)
                file.write(RETURN_TRUE)
            }
        }
    }
}

