package app.mohammeddtariq.patches.shared

import app.morphe.patcher.Fingerprint

/**
 * Entry point of the PairIP license check that the app calls from its custom
 * [android.app.Application] and content provider.
 *
 * When the installed APK is not the one signed by Google Play, this check shows the
 * "Get this app from Play" screen. Returning from it immediately leaves the app
 * running without the check.
 */
internal object LicenseCheckFingerprint : Fingerprint(
    definingClass = "Lcom/pairip/licensecheck/LicenseClient;",
    name = "checkLicense",
    isStatic = true,
    parameters = listOf("Landroid/content/Context;"),
    returnType = "V",
)
