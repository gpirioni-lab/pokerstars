package com.google.android.exoplayer2.source;

import android.os.Handler;
import android.os.Message;

public final /* synthetic */ class c implements Handler.Callback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ConcatenatingMediaSource2 f16887a;

    public /* synthetic */ c(ConcatenatingMediaSource2 concatenatingMediaSource2) {
        this.f16887a = concatenatingMediaSource2;
    }

    public final boolean handleMessage(Message message) {
        return this.f16887a.handleMessage(message);
    }
}
