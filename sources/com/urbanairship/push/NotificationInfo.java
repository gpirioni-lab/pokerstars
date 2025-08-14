package com.urbanairship.push;

import android.content.Intent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

public class NotificationInfo {

    /* renamed from: a  reason: collision with root package name */
    private final PushMessage f37503a;

    /* renamed from: b  reason: collision with root package name */
    private final int f37504b;

    /* renamed from: c  reason: collision with root package name */
    private final String f37505c;

    public NotificationInfo(@NonNull PushMessage pushMessage, int i10, @Nullable String str) {
        this.f37503a = pushMessage;
        this.f37505c = str;
        this.f37504b = i10;
    }

    @Nullable
    static NotificationInfo a(@Nullable Intent intent) {
        PushMessage fromIntent = PushMessage.fromIntent(intent);
        if (fromIntent == null) {
            return null;
        }
        return new NotificationInfo(fromIntent, intent.getIntExtra(PushManager.EXTRA_NOTIFICATION_ID, -1), intent.getStringExtra(PushManager.EXTRA_NOTIFICATION_TAG));
    }

    @NonNull
    public PushMessage getMessage() {
        return this.f37503a;
    }

    public int getNotificationId() {
        return this.f37504b;
    }

    @Nullable
    public String getNotificationTag() {
        return this.f37505c;
    }

    @NonNull
    public String toString() {
        return "NotificationInfo{alert=" + this.f37503a.getAlert() + ", notificationId=" + this.f37504b + ", notificationTag='" + this.f37505c + '\'' + '}';
    }
}
