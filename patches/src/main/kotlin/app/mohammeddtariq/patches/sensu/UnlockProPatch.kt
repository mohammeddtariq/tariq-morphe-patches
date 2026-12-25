package app.mohammeddtariq.patches.sensu

import app.morphe.patcher.patch.patch
import app.mohammeddtariq.patches.shared.Constants
import app.mohammeddtariq.patches.shared.LicenseCheckFingerprint
import app.morphe.patcher.util.returnEarly

@Suppress("unused")
val unlockProPatch = patch(
    name = "Unlock Pro",
    description = "Unlocks the Pro features and all themes.",
    default = true,
) {
    compatibleWith(Constants.SENSU)

    execute {
        // Skip the Play license check so the patched APK does not show the Play Store screen.
        LicenseCheckFingerprint.method.returnEarly()

        // The owned products always include the Pro unlock.
        IsProFingerprint.method.returnEarly(true)

        // Every theme is reported as available.
        HasAllThemesFingerprint.method.returnEarly(true)
    }
}
