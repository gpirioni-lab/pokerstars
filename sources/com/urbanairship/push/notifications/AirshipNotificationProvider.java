package com.urbanairship.push.notifications;

import android.app.Notification;
import android.content.Context;
import android.graphics.BitmapFactory;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.a0;
import com.urbanairship.AirshipConfigOptions;
import com.urbanairship.push.PushMessage;
import com.urbanairship.util.NotificationIdGenerator;
import com.urbanairship.util.UAStringUtil;

public class AirshipNotificationProvider implements NotificationProvider {
    public static final int TAG_NOTIFICATION_ID = 100;

    /* renamed from: a  reason: collision with root package name */
    private int f37613a;

    /* renamed from: b  reason: collision with root package name */
    private int f37614b;

    /* renamed from: c  reason: collision with root package name */
    private int f37615c;

    /* renamed from: d  reason: collision with root package name */
    private int f37616d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    private String f37617e;

    public AirshipNotificationProvider(@NonNull Context context, @NonNull AirshipConfigOptions airshipConfigOptions) {
        this.f37613a = context.getApplicationInfo().labelRes;
        int i10 = airshipConfigOptions.notificationIcon;
        this.f37614b = i10;
        this.f37615c = airshipConfigOptions.notificationLargeIcon;
        this.f37616d = airshipConfigOptions.notificationAccentColor;
        String str = airshipConfigOptions.notificationChannel;
        if (str != null) {
            this.f37617e = str;
        } else {
            this.f37617e = NotificationProvider.DEFAULT_NOTIFICATION_CHANNEL;
        }
        if (i10 == 0) {
            this.f37614b = context.getApplicationInfo().icon;
        }
        this.f37613a = context.getApplicationInfo().labelRes;
    }

    private void a(@NonNull Context context, @NonNull PushMessage pushMessage, @NonNull a0.e eVar) {
        int i10;
        if (pushMessage.getSound(context) != null) {
            eVar.H(pushMessage.getSound(context));
            i10 = 2;
        } else {
            i10 = 3;
        }
        eVar.r(i10);
    }

    /* access modifiers changed from: protected */
    public int b(@NonNull Context context, @NonNull PushMessage pushMessage) {
        if (pushMessage.getNotificationTag() != null) {
            return 100;
        }
        return NotificationIdGenerator.nextID();
    }

    /* access modifiers changed from: protected */
    @Nullable
    public String c(@NonNull Context context, @NonNull PushMessage pushMessage) {
        if (pushMessage.getTitle() != null) {
            return pushMessage.getTitle();
        }
        int i10 = this.f37613a;
        if (i10 != 0) {
            return context.getString(i10);
        }
        return null;
    }

    /* access modifiers changed from: protected */
    @NonNull
    public a0.e d(@NonNull Context context, @NonNull a0.e eVar, @NonNull NotificationArguments notificationArguments) {
        PushMessage message = notificationArguments.getMessage();
        eVar.d(new PublicNotificationExtender(context, notificationArguments).setAccentColor(getDefaultAccentColor()).setLargeIcon(getLargeIcon()).setSmallIcon(message.getIcon(context, getSmallIcon())));
        eVar.d(new WearableNotificationExtender(context, notificationArguments));
        eVar.d(new ActionsNotificationExtender(context, notificationArguments));
        eVar.d(new StyleNotificationExtender(context, message).setDefaultStyle(new a0.c().h(notificationArguments.getMessage().getAlert())));
        return eVar;
    }

    public int getDefaultAccentColor() {
        return this.f37616d;
    }

    @NonNull
    public String getDefaultNotificationChannelId() {
        return this.f37617e;
    }

    public int getDefaultTitle() {
        return this.f37613a;
    }

    public int getLargeIcon() {
        return this.f37615c;
    }

    public int getSmallIcon() {
        return this.f37614b;
    }

    @NonNull
    public NotificationResult onCreateNotification(@NonNull Context context, @NonNull NotificationArguments notificationArguments) {
        if (UAStringUtil.isEmpty(notificationArguments.getMessage().getAlert())) {
            return NotificationResult.cancel();
        }
        PushMessage message = notificationArguments.getMessage();
        a0.e r10 = new a0.e(context, notificationArguments.getNotificationChannelId()).p(c(context, message)).o(message.getAlert()).h(true).y(message.isLocalOnly()).l(message.getIconColor(getDefaultAccentColor())).G(message.getIcon(context, getSmallIcon())).C(message.getPriority()).j(message.getCategory()).N(message.getVisibility()).r(-1);
        int largeIcon = getLargeIcon();
        if (largeIcon != 0) {
            r10.w(BitmapFactory.decodeResource(context.getResources(), largeIcon));
        }
        if (message.getSummary() != null) {
            r10.J(message.getSummary());
        }
        if (Build.VERSION.SDK_INT < 26) {
            a(context, message, r10);
        }
        return NotificationResult.notification(d(context, r10, notificationArguments).c());
    }

    @NonNull
    public NotificationArguments onCreateNotificationArguments(@NonNull Context context, @NonNull PushMessage pushMessage) {
        return NotificationArguments.newBuilder(pushMessage).setNotificationChannelId(NotificationChannelUtils.getActiveChannel(pushMessage.getNotificationChannel(getDefaultNotificationChannelId()), NotificationProvider.DEFAULT_NOTIFICATION_CHANNEL)).setNotificationId(pushMessage.getNotificationTag(), b(context, pushMessage)).build();
    }

    public void onNotificationCreated(@NonNull Context context, @NonNull Notification notification, @NonNull NotificationArguments notificationArguments) {
    }

    public void setDefaultAccentColor(int i10) {
        this.f37616d = i10;
    }

    public void setDefaultNotificationChannelId(@NonNull String str) {
        this.f37617e = str;
    }

    public void setDefaultTitle(int i10) {
        this.f37613a = i10;
    }

    public void setLargeIcon(int i10) {
        this.f37615c = i10;
    }

    public void setSmallIcon(int i10) {
        this.f37614b = i10;
    }
}
