package app.mohammeddtariq.patches.volv

import app.morphe.patcher.Fingerprint

/**
 * Reads the notification icon name from the app manifest metadata.
 *
 * Volv does not declare `CLEVERTAP_NOTIFICATION_ICON`, so this returns null and
 * CleverTap drops every push before posting it.
 */
internal object NotificationIconFingerprint : Fingerprint(
    definingClass = "Lcom/clevertap/android/sdk/ManifestInfo;",
    name = "getNotificationIcon",
    returnType = "Ljava/lang/String;",
    parameters = listOf(),
)

/**
 * Reads the default push channel id from the app manifest metadata.
 *
 * Volv does not declare `CLEVERTAP_DEFAULT_CHANNEL_ID`, so pushes without a
 * channel in the payload fall back to CleverTap's generic channel.
 */
internal object DefaultPushChannelFingerprint : Fingerprint(
    definingClass = "Lcom/clevertap/android/sdk/ManifestInfo;",
    name = "getDevDefaultPushChannelId",
    returnType = "Ljava/lang/String;",
    parameters = listOf(),
)

/**
 * Checks whether the resolved notification channel is still enabled before
 * CleverTap posts a push.
 *
 * When the check says "no" (for example the app recreated its channel with an
 * importance Android does not understand) CleverTap silently skips the push.
 */
internal object ChannelEnabledFingerprint : Fingerprint(
    definingClass = "Lcom/clevertap/android/sdk/CTXtensions;",
    name = "isNotificationChannelEnabled",
    returnType = "Z",
    isStatic = true,
    parameters = listOf(
        "Landroid/content/Context;",
        "Ljava/lang/String;",
    ),
)

/**
 * Looks up whether a push id was already shown recently.
 *
 * CleverTap remembers every shown `wzrk_pid` for four days and skips any push
 * that reuses one. If the backend reuses push ids for a notification series,
 * new notifications stop appearing after the first few.
 */
internal object DuplicatePushFingerprint : Fingerprint(
    definingClass = "Lcom/clevertap/android/sdk/db/DBAdapter;",
    name = "doesPushNotificationIdExist",
    returnType = "Z",
    parameters = listOf("Ljava/lang/String;"),
)

/**
 * Returns an optional collapse key used as the notification id.
 *
 * When several pushes share a collapse key they replace the same notification
 * instead of appearing as new ones, which can look like notifications stopped.
 */
internal object CollapseKeyFingerprint : Fingerprint(
    definingClass = "Lcom/clevertap/android/sdk/pushnotification/CoreNotificationRenderer;",
    name = "getCollapseKey",
    returnType = "Ljava/lang/Object;",
    parameters = listOf("Landroid/os/Bundle;"),
)
