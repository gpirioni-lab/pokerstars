package com.urbanairship.push.notifications;

import android.app.Notification;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.urbanairship.UALog;
import com.urbanairship.UAirship;

public class NotificationChannelUtils {
    static int a(int i10) {
        if (i10 == 1) {
            return -2;
        }
        if (i10 == 3) {
            return 0;
        }
        if (i10 != 4) {
            return i10 != 5 ? -1 : 2;
        }
        return 1;
    }

    public static void applyLegacySettings(@NonNull Notification notification, @NonNull NotificationChannelCompat notificationChannelCompat) {
        notification.priority = a(notificationChannelCompat.getImportance());
        if (notificationChannelCompat.getImportance() < 3) {
            notification.vibrate = null;
            notification.sound = null;
            notification.ledARGB = 0;
            notification.flags &= -2;
            notification.defaults = 0;
            return;
        }
        if (notificationChannelCompat.getSound() != null) {
            notification.sound = notificationChannelCompat.getSound();
            notification.defaults &= -2;
        }
        if (notificationChannelCompat.shouldShowLights()) {
            notification.flags |= 1;
            if (notificationChannelCompat.getLightColor() != 0) {
                notification.ledARGB = notificationChannelCompat.getLightColor();
                notification.defaults &= -5;
            } else {
                notification.defaults |= 4;
            }
        }
        if (!notificationChannelCompat.shouldVibrate()) {
            return;
        }
        if (notificationChannelCompat.getVibrationPattern() != null) {
            notification.vibrate = notificationChannelCompat.getVibrationPattern();
            notification.defaults &= -3;
            return;
        }
        notification.defaults |= 2;
    }

    @NonNull
    public static String getActiveChannel(@Nullable String str, @NonNull String str2) {
        if (str == null) {
            return str2;
        }
        if (str2.equals(str) || UAirship.shared().getPushManager().getNotificationChannelRegistry().getNotificationChannelSync(str) != null) {
            return str;
        }
        UALog.e("Notification channel %s does not exist. Falling back to %s", str, str2);
        return str2;
    }
}
