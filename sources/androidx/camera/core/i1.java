package androidx.camera.core;

import androidx.camera.core.n1;
import java.util.concurrent.Executor;

public final /* synthetic */ class i1 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ n1 f2230a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ n1.o f2231b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Executor f2232c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ n1.n f2233d;

    public /* synthetic */ i1(n1 n1Var, n1.o oVar, Executor executor, n1.n nVar) {
        this.f2230a = n1Var;
        this.f2231b = oVar;
        this.f2232c = executor;
        this.f2233d = nVar;
    }

    public final void run() {
        this.f2230a.z0(this.f2231b, this.f2232c, this.f2233d);
    }
}
