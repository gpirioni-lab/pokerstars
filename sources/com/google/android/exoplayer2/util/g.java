package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.util.NetworkTypeObserver;

public final /* synthetic */ class g implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ NetworkTypeObserver f17038a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ NetworkTypeObserver.Listener f17039b;

    public /* synthetic */ g(NetworkTypeObserver networkTypeObserver, NetworkTypeObserver.Listener listener) {
        this.f17038a = networkTypeObserver;
        this.f17039b = listener;
    }

    public final void run() {
        this.f17038a.lambda$register$0(this.f17039b);
    }
}
