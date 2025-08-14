package com.pokerstars.mpbba.impl.utils;

import com.pokerstars.mpbba.impl.utils.Notifications;

public final /* synthetic */ class s implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Notifications.NotificationType f32069a;

    public /* synthetic */ s(Notifications.NotificationType notificationType) {
        this.f32069a = notificationType;
    }

    public final void run() {
        Notifications.lambda$addAuthenticationListener$0(this.f32069a);
    }
}
