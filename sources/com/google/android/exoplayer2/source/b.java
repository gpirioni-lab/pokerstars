package com.google.android.exoplayer2.source;

import android.os.Handler;
import android.os.Message;

public final /* synthetic */ class b implements Handler.Callback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ConcatenatingMediaSource f16886a;

    public /* synthetic */ b(ConcatenatingMediaSource concatenatingMediaSource) {
        this.f16886a = concatenatingMediaSource;
    }

    public final boolean handleMessage(Message message) {
        return this.f16886a.handleMessage(message);
    }
}
