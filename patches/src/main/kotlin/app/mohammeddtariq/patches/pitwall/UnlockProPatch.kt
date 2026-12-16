package app.mohammeddtariq.patches.pitwall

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
    compatibleWith(Constants.PITWALL)

    execute {
        // Skip the Play license check so the patched APK does not show the Play Store screen.
        LicenseCheckFingerprint.method.returnEarly()

        // Every feature check reports that the pass covers the feature.
        HasFeatureAccessFingerprint.method.returnEarly(true)

        // The pass itself is reported as active.
        HasPassFingerprint.method.returnEarly(true)

        // The persisted state reports itself as subscribed and not expired.
        IsSubscribedFingerprint.method.returnEarly(true)
        IsActiveFingerprint.method.returnEarly(true)
    }
}
