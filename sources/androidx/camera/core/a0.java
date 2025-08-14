package androidx.camera.core;

import androidx.concurrent.futures.c;
import java.util.concurrent.Executor;

public final /* synthetic */ class a0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ b0 f2119a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Executor f2120b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ long f2121c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ c.a f2122d;

    public /* synthetic */ a0(b0 b0Var, Executor executor, long j10, c.a aVar) {
        this.f2119a = b0Var;
        this.f2120b = executor;
        this.f2121c = j10;
        this.f2122d = aVar;
    }

    public final void run() {
        this.f2119a.l(this.f2120b, this.f2121c, this.f2122d);
    }
}
