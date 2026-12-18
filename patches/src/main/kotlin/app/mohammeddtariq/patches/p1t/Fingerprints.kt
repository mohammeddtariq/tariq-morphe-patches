package app.mohammeddtariq.patches.p1t

import app.morphe.patcher.Fingerprint

/**
 * Reads the premium flag from SharedPreferences ("flutter.is_premium").
 * All Pro gating in P1T flows through this single method.
 */
internal object ReadIsPremiumFingerprint : Fingerprint(
    isStatic = true,
    definingClass = "Lcom/p1t/app/p1t/widget/DriverWidgetDataKt;",
    name = "readIsPremium",
    returnType = "Z",
    parameters = listOf("Landroid/content/Context;"),
)
