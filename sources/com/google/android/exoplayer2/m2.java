package com.google.android.exoplayer2;

import android.util.Pair;
import com.google.android.exoplayer2.MediaSourceList;

public final /* synthetic */ class m2 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MediaSourceList.ForwardingEventListener f16758a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Pair f16759b;

    public /* synthetic */ m2(MediaSourceList.ForwardingEventListener forwardingEventListener, Pair pair) {
        this.f16758a = forwardingEventListener;
        this.f16759b = pair;
    }

    public final void run() {
        this.f16758a.lambda$onDrmKeysLoaded$7(this.f16759b);
    }
}
