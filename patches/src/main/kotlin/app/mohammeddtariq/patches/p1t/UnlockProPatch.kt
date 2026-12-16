package app.mohammeddtariq.patches.p1t

import app.morphe.patcher.patch.patch
import app.mohammeddtariq.patches.shared.Constants
import app.morphe.patcher.util.returnEarly

@Suppress("unused")
val unlockProPatch = patch(
    name = "Unlock Pro",
    description = "Forces the premium flag to true so all Pro widgets and features are unlocked.",
    default = true,
) {
    compatibleWith(Constants.P1T)

    execute {
        // Force readIsPremium() to always return true, unlocking all Pro widgets.
        ReadIsPremiumFingerprint.method.returnEarly(true)
    }
}
