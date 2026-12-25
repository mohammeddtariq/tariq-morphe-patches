package app.mohammeddtariq.patches.volv

import app.mohammeddtariq.patches.shared.Constants
import app.morphe.patcher.patch.patch
import app.morphe.patcher.util.returnEarly

@Suppress("unused")
val fixNotificationsPatch = patch(
    name = "Fix Notifications",
    description = "Makes push notifications arrive when enabled.",
    default = true,
) {
    compatibleWith(Constants.VOLV)

    execute {
        // Without an icon CleverTap throws and drops every push before posting it.
        // Use the app's own notification icon from the xxxhdpi split.
        NotificationIconFingerprint.method.returnEarly("volv_v_notif_icon")

        // Use the same channel the app creates for article notifications.
        DefaultPushChannelFingerprint.method.returnEarly("volv_app_notification")

        // Do not skip a push just because its channel check looks disabled.
        ChannelEnabledFingerprint.method.returnEarly(true)

        // Do not skip a push that reuses a recently seen push id.
        DuplicatePushFingerprint.method.returnEarly(false)

        // Give each push its own notification id instead of replacing a shared one.
        CollapseKeyFingerprint.method.returnEarly(null as Void?)
    }
}

