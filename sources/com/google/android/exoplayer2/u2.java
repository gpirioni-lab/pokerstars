package com.google.android.exoplayer2;

import android.util.Pair;
import com.google.android.exoplayer2.MediaSourceList;

public final /* synthetic */ class u2 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MediaSourceList.ForwardingEventListener f16982a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Pair f16983b;

    public /* synthetic */ u2(MediaSourceList.ForwardingEventListener forwardingEventListener, Pair pair) {
        this.f16982a = forwardingEventListener;
        this.f16983b = pair;
    }

    public final void run() {
        this.f16982a.lambda$onDrmSessionReleased$11(this.f16983b);
    }
}
