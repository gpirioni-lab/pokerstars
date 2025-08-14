package androidx.camera.core;

import androidx.camera.core.n1;

public final /* synthetic */ class o1 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ n1.j f2638a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f2639b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f2640c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Throwable f2641d;

    public /* synthetic */ o1(n1.j jVar, int i10, String str, Throwable th2) {
        this.f2638a = jVar;
        this.f2639b = i10;
        this.f2640c = str;
        this.f2641d = th2;
    }

    public final void run() {
        this.f2638a.e(this.f2639b, this.f2640c, this.f2641d);
    }
}
