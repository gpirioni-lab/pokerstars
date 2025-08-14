package com.urbanairship.push.notifications;

import android.app.Notification;
import android.content.Context;
import androidx.annotation.NonNull;
import com.urbanairship.push.PushMessage;

public interface NotificationProvider {
    @NonNull
    public static final String DEFAULT_NOTIFICATION_CHANNEL = "com.urbanairship.default";

    @NonNull
    NotificationResult onCreateNotification(@NonNull Context context, @NonNull NotificationArguments notificationArguments);

    @NonNull
    NotificationArguments onCreateNotificationArguments(@NonNull Context context, @NonNull PushMessage pushMessage);

    void onNotificationCreated(@NonNull Context context, @NonNull Notification notification, @NonNull NotificationArguments notificationArguments);
}
