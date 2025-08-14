package com.urbanairship.push;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

public interface InternalNotificationListener {
    void onNotificationResponse(@NonNull NotificationInfo notificationInfo, @Nullable NotificationActionButtonInfo notificationActionButtonInfo);
}
