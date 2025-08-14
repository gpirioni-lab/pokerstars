package androidx.camera.core;

import androidx.camera.core.b2;

public final /* synthetic */ class a2 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ b2 f2123a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ b2.c f2124b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f2125c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Throwable f2126d;

    public /* synthetic */ a2(b2 b2Var, b2.c cVar, String str, Throwable th2) {
        this.f2123a = b2Var;
        this.f2124b = cVar;
        this.f2125c = str;
        this.f2126d = th2;
    }

    public final void run() {
        this.f2123a.k(this.f2124b, this.f2125c, this.f2126d);
    }
}
