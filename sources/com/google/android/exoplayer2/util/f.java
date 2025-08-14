package com.google.android.exoplayer2.util;

import android.os.Handler;
import android.os.Message;

public final /* synthetic */ class f implements Handler.Callback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ListenerSet f17037a;

    public /* synthetic */ f(ListenerSet listenerSet) {
        this.f17037a = listenerSet;
    }

    public final boolean handleMessage(Message message) {
        return this.f17037a.handleMessage(message);
    }
}
