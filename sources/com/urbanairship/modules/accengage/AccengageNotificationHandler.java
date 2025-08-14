package com.urbanairship.modules.accengage;

import androidx.annotation.NonNull;
import com.urbanairship.push.notifications.NotificationProvider;

public interface AccengageNotificationHandler {
    @NonNull
    NotificationProvider getNotificationProvider();
}
