package com.urbanairship.push.notifications;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.a0;
import androidx.core.text.d;
import com.urbanairship.push.NotificationProxyActivity;
import com.urbanairship.push.NotificationProxyReceiver;
import com.urbanairship.push.PushManager;
import com.urbanairship.util.PendingIntentCompat;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class NotificationActionButton {

    /* renamed from: a  reason: collision with root package name */
    private final Bundle f37631a;

    /* renamed from: b  reason: collision with root package name */
    private final String f37632b;

    /* renamed from: c  reason: collision with root package name */
    private final int f37633c;

    /* renamed from: d  reason: collision with root package name */
    private final String f37634d;

    /* renamed from: e  reason: collision with root package name */
    private final boolean f37635e;

    /* renamed from: f  reason: collision with root package name */
    private final int f37636f;

    /* renamed from: g  reason: collision with root package name */
    private final String f37637g;

    /* renamed from: h  reason: collision with root package name */
    private final List<LocalizableRemoteInput> f37638h;

    @NonNull
    public static Builder newBuilder(@NonNull String str) {
        return new Builder(str);
    }

    @NonNull
    public a0.a createAndroidNotificationAction(@NonNull Context context, @Nullable String str, @NonNull NotificationArguments notificationArguments) {
        int i10;
        PendingIntent pendingIntent;
        String label = getLabel(context);
        if (label == null) {
            label = "";
        }
        String str2 = this.f37637g;
        if (str2 == null) {
            str2 = label;
        }
        Intent putExtra = new Intent(PushManager.ACTION_NOTIFICATION_RESPONSE).addCategory(UUID.randomUUID().toString()).putExtra(PushManager.EXTRA_PUSH_MESSAGE_BUNDLE, notificationArguments.getMessage().getPushBundle()).putExtra(PushManager.EXTRA_NOTIFICATION_ID, notificationArguments.getNotificationId()).putExtra(PushManager.EXTRA_NOTIFICATION_TAG, notificationArguments.getNotificationTag()).putExtra(PushManager.EXTRA_NOTIFICATION_BUTTON_ID, this.f37632b).putExtra(PushManager.EXTRA_NOTIFICATION_BUTTON_ACTIONS_PAYLOAD, str).putExtra(PushManager.EXTRA_NOTIFICATION_BUTTON_FOREGROUND, this.f37635e).putExtra(PushManager.EXTRA_NOTIFICATION_ACTION_BUTTON_DESCRIPTION, str2);
        if (this.f37638h == null) {
            i10 = 0;
        } else {
            i10 = PendingIntentCompat.FLAG_MUTABLE;
        }
        if (this.f37635e) {
            putExtra.setClass(context, NotificationProxyActivity.class);
            pendingIntent = PendingIntentCompat.getActivity(context, 0, putExtra, i10);
        } else {
            putExtra.setClass(context, NotificationProxyReceiver.class);
            pendingIntent = PendingIntentCompat.getBroadcast(context, 0, putExtra, i10);
        }
        a0.a.C0036a a10 = new a0.a.C0036a(this.f37636f, d.a(label, 0), pendingIntent).a(this.f37631a);
        List<LocalizableRemoteInput> list = this.f37638h;
        if (list != null) {
            for (LocalizableRemoteInput createRemoteInput : list) {
                a10.b(createRemoteInput.createRemoteInput(context));
            }
        }
        return a10.c();
    }

    @Nullable
    public String getDescription() {
        return this.f37637g;
    }

    @NonNull
    public Bundle getExtras() {
        return new Bundle(this.f37631a);
    }

    public int getIcon() {
        return this.f37636f;
    }

    @NonNull
    public String getId() {
        return this.f37632b;
    }

    @Nullable
    public String getLabel(@NonNull Context context) {
        String str = this.f37634d;
        if (str != null) {
            return str;
        }
        int i10 = this.f37633c;
        if (i10 != 0) {
            return context.getString(i10);
        }
        return null;
    }

    @Nullable
    public List<LocalizableRemoteInput> getRemoteInputs() {
        if (this.f37638h == null) {
            return null;
        }
        return new ArrayList(this.f37638h);
    }

    public boolean isForegroundAction() {
        return this.f37635e;
    }

    public static class Builder {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public final String f37639a;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public int f37640b = 0;
        /* access modifiers changed from: private */

        /* renamed from: c  reason: collision with root package name */
        public int f37641c = 0;
        /* access modifiers changed from: private */

        /* renamed from: d  reason: collision with root package name */
        public boolean f37642d = true;
        /* access modifiers changed from: private */

        /* renamed from: e  reason: collision with root package name */
        public List<LocalizableRemoteInput> f37643e;

        /* renamed from: f  reason: collision with root package name */
        private List<a0.a.b> f37644f;
        /* access modifiers changed from: private */

        /* renamed from: g  reason: collision with root package name */
        public String f37645g;
        /* access modifiers changed from: private */

        /* renamed from: h  reason: collision with root package name */
        public String f37646h;

        public Builder(@NonNull String str) {
            this.f37639a = str;
        }

        @NonNull
        public Builder addRemoteInput(@NonNull LocalizableRemoteInput localizableRemoteInput) {
            if (this.f37643e == null) {
                this.f37643e = new ArrayList();
            }
            this.f37643e.add(localizableRemoteInput);
            return this;
        }

        @NonNull
        public NotificationActionButton build() {
            Bundle bundle;
            if (this.f37644f != null) {
                a0.a.C0036a aVar = new a0.a.C0036a(this.f37641c, (CharSequence) null, (PendingIntent) null);
                for (a0.a.b e10 : this.f37644f) {
                    aVar.e(e10);
                }
                bundle = aVar.c().c();
            } else {
                bundle = new Bundle();
            }
            return new NotificationActionButton(this, bundle);
        }

        @NonNull
        public Builder extend(@NonNull a0.a.b bVar) {
            if (this.f37644f == null) {
                this.f37644f = new ArrayList();
            }
            this.f37644f.add(bVar);
            return this;
        }

        @NonNull
        public Builder setDescription(@Nullable String str) {
            this.f37645g = str;
            return this;
        }

        @NonNull
        public Builder setIcon(int i10) {
            this.f37641c = i10;
            return this;
        }

        @NonNull
        public Builder setLabel(int i10) {
            this.f37640b = i10;
            this.f37646h = null;
            return this;
        }

        @NonNull
        public Builder setPerformsInForeground(boolean z10) {
            this.f37642d = z10;
            return this;
        }

        @NonNull
        public Builder setLabel(@Nullable String str) {
            this.f37640b = 0;
            this.f37646h = str;
            return this;
        }
    }

    private NotificationActionButton(@NonNull Builder builder, @NonNull Bundle bundle) {
        this.f37632b = builder.f37639a;
        this.f37633c = builder.f37640b;
        this.f37634d = builder.f37646h;
        this.f37636f = builder.f37641c;
        this.f37637g = builder.f37645g;
        this.f37635e = builder.f37642d;
        this.f37638h = builder.f37643e;
        this.f37631a = bundle;
    }
}
