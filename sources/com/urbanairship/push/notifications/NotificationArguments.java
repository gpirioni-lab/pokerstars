package com.urbanairship.push.notifications;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.urbanairship.push.PushMessage;

public class NotificationArguments {

    /* renamed from: a  reason: collision with root package name */
    private final int f37649a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f37650b;

    /* renamed from: c  reason: collision with root package name */
    private final String f37651c;

    /* renamed from: d  reason: collision with root package name */
    private final String f37652d;

    /* renamed from: e  reason: collision with root package name */
    private final PushMessage f37653e;

    public static class Builder {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public int f37654a;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public boolean f37655b;
        /* access modifiers changed from: private */

        /* renamed from: c  reason: collision with root package name */
        public String f37656c;
        /* access modifiers changed from: private */

        /* renamed from: d  reason: collision with root package name */
        public String f37657d;
        /* access modifiers changed from: private */

        /* renamed from: e  reason: collision with root package name */
        public final PushMessage f37658e;

        @NonNull
        public NotificationArguments build() {
            return new NotificationArguments(this);
        }

        @NonNull
        public Builder setNotificationChannelId(@NonNull String str) {
            this.f37656c = str;
            return this;
        }

        @NonNull
        public Builder setNotificationId(@Nullable String str, int i10) {
            this.f37657d = str;
            this.f37654a = i10;
            return this;
        }

        @NonNull
        public Builder setRequiresLongRunningTask(boolean z10) {
            this.f37655b = z10;
            return this;
        }

        private Builder(@NonNull PushMessage pushMessage) {
            this.f37654a = -1;
            this.f37656c = NotificationProvider.DEFAULT_NOTIFICATION_CHANNEL;
            this.f37658e = pushMessage;
        }
    }

    @NonNull
    public static Builder newBuilder(@NonNull PushMessage pushMessage) {
        return new Builder(pushMessage);
    }

    @NonNull
    public PushMessage getMessage() {
        return this.f37653e;
    }

    @NonNull
    public String getNotificationChannelId() {
        return this.f37651c;
    }

    public int getNotificationId() {
        return this.f37649a;
    }

    @Nullable
    public String getNotificationTag() {
        return this.f37652d;
    }

    public boolean getRequiresLongRunningTask() {
        return this.f37650b;
    }

    private NotificationArguments(@NonNull Builder builder) {
        this.f37649a = builder.f37654a;
        this.f37651c = builder.f37656c;
        this.f37650b = builder.f37655b;
        this.f37653e = builder.f37658e;
        this.f37652d = builder.f37657d;
    }
}
