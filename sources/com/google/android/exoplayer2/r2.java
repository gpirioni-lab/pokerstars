package com.google.android.exoplayer2;

import android.util.Pair;
import com.google.android.exoplayer2.MediaSourceList;

public final /* synthetic */ class r2 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MediaSourceList.ForwardingEventListener f16843a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Pair f16844b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f16845c;

    public /* synthetic */ r2(MediaSourceList.ForwardingEventListener forwardingEventListener, Pair pair, int i10) {
        this.f16843a = forwardingEventListener;
        this.f16844b = pair;
        this.f16845c = i10;
    }

    public final void run() {
        this.f16843a.lambda$onDrmSessionAcquired$6(this.f16844b, this.f16845c);
    }
}
