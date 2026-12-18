package app.mohammeddtariq.patches.pitwall

import app.morphe.patcher.Fingerprint

private const val SUBSCRIPTION_MANAGER = "Lcom/example/f1app/data/subscription/SubscriptionManager;"
private const val SUBSCRIPTION_STATE = "Lcom/example/f1app/data/subscription/SubscriptionState;"

/**
 * Checks whether the current pass includes a named feature.
 */
internal object HasFeatureAccessFingerprint : Fingerprint(
    definingClass = SUBSCRIPTION_MANAGER,
    name = "hasFeatureAccess",
    returnType = "Z",
    parameters = listOf("Ljava/lang/String;"),
)

/**
 * Checks whether any pass is active.
 */
internal object HasPassFingerprint : Fingerprint(
    definingClass = SUBSCRIPTION_MANAGER,
    name = "hasPass",
    returnType = "Z",
)

/**
 * Reports whether the persisted state was created from a purchase.
 */
internal object IsSubscribedFingerprint : Fingerprint(
    definingClass = SUBSCRIPTION_STATE,
    name = "isSubscribed",
    returnType = "Z",
)

/**
 * Checks whether the persisted state is still inside its validity window.
 */
internal object IsActiveFingerprint : Fingerprint(
    definingClass = SUBSCRIPTION_STATE,
    name = "isActive",
    returnType = "Z",
    parameters = listOf("J"),
)
