package com.liveperson.infra.messaging_ui.uicomponents.list;

import com.liveperson.infra.messaging_ui.uicomponents.list.n;

public final /* synthetic */ class g implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ n.a f18270a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ long f18271b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ long f18272c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ boolean f18273d;

    public /* synthetic */ g(n.a aVar, long j10, long j11, boolean z10) {
        this.f18270a = aVar;
        this.f18271b = j10;
        this.f18272c = j11;
        this.f18273d = z10;
    }

    public final void run() {
        this.f18270a.H(this.f18271b, this.f18272c, this.f18273d);
    }
}
