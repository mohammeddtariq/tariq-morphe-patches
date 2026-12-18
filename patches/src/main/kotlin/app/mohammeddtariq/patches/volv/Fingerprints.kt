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
