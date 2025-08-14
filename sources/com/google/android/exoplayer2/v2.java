package com.google.android.exoplayer2;

import android.util.Pair;
import com.google.android.exoplayer2.MediaSourceList;

public final /* synthetic */ class v2 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MediaSourceList.ForwardingEventListener f17053a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Pair f17054b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Exception f17055c;

    public /* synthetic */ v2(MediaSourceList.ForwardingEventListener forwardingEventListener, Pair pair, Exception exc) {
        this.f17053a = forwardingEventListener;
        this.f17054b = pair;
        this.f17055c = exc;
    }

    public final void run() {
        this.f17053a.lambda$onDrmSessionManagerError$8(this.f17054b, this.f17055c);
    }
}
