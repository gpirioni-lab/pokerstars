package com.urbanairship.push.notifications;

import android.content.Context;
import android.widget.RemoteViews;
import androidx.annotation.NonNull;
import androidx.core.app.a0;
import com.urbanairship.AirshipConfigOptions;
import com.urbanairship.UAirship;
import com.urbanairship.push.PushMessage;

public class CustomLayoutNotificationProvider extends AirshipNotificationProvider {

    /* renamed from: f  reason: collision with root package name */
    private final int f37618f;

    public CustomLayoutNotificationProvider(@NonNull Context context, @NonNull AirshipConfigOptions airshipConfigOptions, int i10) {
        super(context, airshipConfigOptions);
        this.f37618f = i10;
    }

    /* access modifiers changed from: protected */
    @NonNull
    public a0.e d(@NonNull Context context, @NonNull a0.e eVar, @NonNull NotificationArguments notificationArguments) {
        RemoteViews remoteViews = new RemoteViews(context.getPackageName(), this.f37618f);
        e(remoteViews, notificationArguments);
        return eVar.q(remoteViews);
    }

    /* access modifiers changed from: protected */
    public void e(@NonNull RemoteViews remoteViews, @NonNull NotificationArguments notificationArguments) {
        String str;
        PushMessage message = notificationArguments.getMessage();
        if (message.getTitle() != null) {
            str = message.getTitle();
        } else {
            str = UAirship.getAppName();
        }
        remoteViews.setTextViewText(16908310, str);
        remoteViews.setTextViewText(16908299, message.getAlert());
        remoteViews.setTextViewText(16908304, message.getSummary());
        remoteViews.setImageViewResource(16908294, getSmallIcon());
    }
}
