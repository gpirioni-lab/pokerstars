package com.google.android.play.integrity.internal;

import android.os.IBinder;

final class r extends l {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ IBinder f17593a;

    /* renamed from: b  reason: collision with root package name */
    final /* synthetic */ u f17594b;

    r(u uVar, IBinder iBinder) {
        this.f17594b = uVar;
        this.f17593a = iBinder;
    }

    public final void b() {
        this.f17594b.f17596a.f17610n = g.b(this.f17593a);
        v.n(this.f17594b.f17596a);
        this.f17594b.f17596a.f17604h = false;
        for (Runnable run : this.f17594b.f17596a.f17601e) {
            run.run();
        }
        this.f17594b.f17596a.f17601e.clear();
    }
}
