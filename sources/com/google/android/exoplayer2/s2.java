package com.google.android.exoplayer2;

import android.util.Pair;
import com.google.android.exoplayer2.MediaSourceList;

public final /* synthetic */ class s2 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MediaSourceList.ForwardingEventListener f16856a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Pair f16857b;

    public /* synthetic */ s2(MediaSourceList.ForwardingEventListener forwardingEventListener, Pair pair) {
        this.f16856a = forwardingEventListener;
        this.f16857b = pair;
    }

    public final void run() {
        this.f16856a.lambda$onDrmKeysRemoved$10(this.f16857b);
    }
}
