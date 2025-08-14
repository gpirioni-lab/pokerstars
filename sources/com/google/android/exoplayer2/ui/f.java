package com.google.android.exoplayer2.ui;

import android.os.Handler;
import android.os.Message;

public final /* synthetic */ class f implements Handler.Callback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PlayerNotificationManager f16995a;

    public /* synthetic */ f(PlayerNotificationManager playerNotificationManager) {
        this.f16995a = playerNotificationManager;
    }

    public final boolean handleMessage(Message message) {
        return this.f16995a.handleMessage(message);
    }
}
