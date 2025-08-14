package androidx.appcompat.app;

import androidx.appcompat.app.r;

public final /* synthetic */ class q implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ r.a f673a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Runnable f674b;

    public /* synthetic */ q(r.a aVar, Runnable runnable) {
        this.f673a = aVar;
        this.f674b = runnable;
    }

    public final void run() {
        this.f673a.b(this.f674b);
    }
}
