package com.google.android.exoplayer2;

import android.util.Pair;
import com.google.android.exoplayer2.MediaSourceList;

public final /* synthetic */ class n2 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MediaSourceList.ForwardingEventListener f16782a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Pair f16783b;

    public /* synthetic */ n2(MediaSourceList.ForwardingEventListener forwardingEventListener, Pair pair) {
        this.f16782a = forwardingEventListener;
        this.f16783b = pair;
    }

    public final void run() {
        this.f16782a.lambda$onDrmKeysRestored$9(this.f16783b);
    }
}
