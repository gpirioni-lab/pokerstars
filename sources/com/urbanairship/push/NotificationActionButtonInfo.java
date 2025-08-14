package com.urbanairship.push;

import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.core.app.j1;

public class NotificationActionButtonInfo {

    /* renamed from: a  reason: collision with root package name */
    private final String f37499a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f37500b;

    /* renamed from: c  reason: collision with root package name */
    private final Bundle f37501c;

    /* renamed from: d  reason: collision with root package name */
    private final String f37502d;

    @VisibleForTesting
    public NotificationActionButtonInfo(@NonNull String str, boolean z10, @Nullable Bundle bundle, @Nullable String str2) {
        this.f37499a = str;
        this.f37500b = z10;
        this.f37501c = bundle;
        this.f37502d = str2;
    }

    static NotificationActionButtonInfo a(Intent intent) {
        String stringExtra = intent.getStringExtra(PushManager.EXTRA_NOTIFICATION_BUTTON_ID);
        if (stringExtra == null) {
            return null;
        }
        return new NotificationActionButtonInfo(stringExtra, intent.getBooleanExtra(PushManager.EXTRA_NOTIFICATION_BUTTON_FOREGROUND, true), j1.j(intent), intent.getStringExtra(PushManager.EXTRA_NOTIFICATION_ACTION_BUTTON_DESCRIPTION));
    }

    @NonNull
    public String getButtonId() {
        return this.f37499a;
    }

    @Nullable
    public String getDescription() {
        return this.f37502d;
    }

    @Nullable
    public Bundle getRemoteInput() {
        return this.f37501c;
    }

    public boolean isForeground() {
        return this.f37500b;
    }

    @NonNull
    public String toString() {
        return "NotificationActionButtonInfo{buttonId='" + this.f37499a + '\'' + ", isForeground=" + this.f37500b + ", remoteInput=" + this.f37501c + ", description='" + this.f37502d + '\'' + '}';
    }
}
