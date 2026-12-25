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

/**
 * Pre-creates the `[DEFAULT]` FirebaseApp from the production `google-services`
 * resources before Flutter starts.
 *
 * The patched APK cannot pass Play Integrity, so production Firestore rejects every
 * request. Skipping this lets the Flutter code below initialize the default app with
 * the development project options instead.
 */
internal object FirebaseInitProviderOnCreateFingerprint : Fingerprint(
    definingClass = "Lcom/google/firebase/provider/FirebaseInitProvider;",
    name = "onCreate",
    returnType = "Z",
    parameters = listOf(),
)
