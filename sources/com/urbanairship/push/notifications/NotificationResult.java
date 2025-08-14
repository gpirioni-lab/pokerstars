package com.urbanairship.push.notifications;

import android.app.Notification;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

public class NotificationResult {
    public static final int CANCEL = 2;
    public static final int OK = 0;
    public static final int RETRY = 1;

    /* renamed from: a  reason: collision with root package name */
    private final Notification f37687a;

    /* renamed from: b  reason: collision with root package name */
    private final int f37688b;

    @Retention(RetentionPolicy.SOURCE)
    public @interface Status {
    }

    private NotificationResult(@Nullable Notification notification, int i10) {
        this.f37687a = notification;
        if (notification == null && i10 == 0) {
            this.f37688b = 2;
        } else {
            this.f37688b = i10;
        }
    }

    @NonNull
    public static NotificationResult cancel() {
        return new NotificationResult((Notification) null, 2);
    }

    @NonNull
    public static NotificationResult notification(@NonNull Notification notification) {
        return new NotificationResult(notification, 0);
    }

    @NonNull
    public static NotificationResult retry() {
        return new NotificationResult((Notification) null, 1);
    }

    @Nullable
    public Notification getNotification() {
        return this.f37687a;
    }

    public int getStatus() {
        return this.f37688b;
    }
}
