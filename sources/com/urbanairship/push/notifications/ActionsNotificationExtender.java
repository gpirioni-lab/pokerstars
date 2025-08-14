package com.urbanairship.push.notifications;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.core.app.a0;
import com.urbanairship.UAirship;

public class ActionsNotificationExtender implements a0.f {

    /* renamed from: a  reason: collision with root package name */
    private final Context f37611a;

    /* renamed from: b  reason: collision with root package name */
    private final NotificationArguments f37612b;

    public ActionsNotificationExtender(@NonNull Context context, @NonNull NotificationArguments notificationArguments) {
        this.f37611a = context.getApplicationContext();
        this.f37612b = notificationArguments;
    }

    @NonNull
    public a0.e extend(@NonNull a0.e eVar) {
        NotificationActionButtonGroup notificationActionGroup = UAirship.shared().getPushManager().getNotificationActionGroup(this.f37612b.getMessage().getInteractiveNotificationType());
        if (notificationActionGroup == null) {
            return eVar;
        }
        Context context = this.f37611a;
        NotificationArguments notificationArguments = this.f37612b;
        for (a0.a b10 : notificationActionGroup.a(context, notificationArguments, notificationArguments.getMessage().getInteractiveActionsPayload())) {
            eVar.b(b10);
        }
        return eVar;
    }
}
