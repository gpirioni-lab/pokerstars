package retrofit2;

import retrofit2.g;

public final /* synthetic */ class i implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ g.b.a f45957a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ d f45958b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Throwable f45959c;

    public /* synthetic */ i(g.b.a aVar, d dVar, Throwable th2) {
        this.f45957a = aVar;
        this.f45958b = dVar;
        this.f45959c = th2;
    }

    public final void run() {
        this.f45957a.c(this.f45958b, this.f45959c);
    }
}
