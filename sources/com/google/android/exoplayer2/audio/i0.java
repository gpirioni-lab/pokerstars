package com.google.android.exoplayer2.audio;

import android.os.Handler;
import java.util.concurrent.Executor;

public final /* synthetic */ class i0 implements Executor {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Handler f16599a;

    public /* synthetic */ i0(Handler handler) {
        this.f16599a = handler;
    }

    public final void execute(Runnable runnable) {
        this.f16599a.post(runnable);
    }
}
