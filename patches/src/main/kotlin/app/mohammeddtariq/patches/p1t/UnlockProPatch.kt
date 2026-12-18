package app.mohammeddtariq.patches.p1t

import app.morphe.patcher.patch.patch
import app.mohammeddtariq.patches.shared.Constants
import app.mohammeddtariq.patches.shared.LicenseCheckFingerprint
import app.morphe.patcher.util.returnEarly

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
    }
}
