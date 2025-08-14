package androidx.work.impl;

import r3.l;

public final /* synthetic */ class q implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ r f7644a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ l f7645b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ boolean f7646c;

    public /* synthetic */ q(r rVar, l lVar, boolean z10) {
        this.f7644a = rVar;
        this.f7645b = lVar;
        this.f7646c = z10;
    }

    public final void run() {
        this.f7644a.l(this.f7645b, this.f7646c);
    }
}
