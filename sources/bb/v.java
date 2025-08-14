package bb;

import bb.u;
import gb.f3;
import gb.o3;
import java.util.concurrent.BlockingQueue;
import za.a;

public final /* synthetic */ class v implements u.h {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ u.d f20570a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ o3 f20571b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ BlockingQueue f20572c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f20573d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ f3 f20574e;

    public /* synthetic */ v(u.d dVar, o3 o3Var, BlockingQueue blockingQueue, int i10, f3 f3Var) {
        this.f20570a = dVar;
        this.f20571b = o3Var;
        this.f20572c = blockingQueue;
        this.f20573d = i10;
        this.f20574e = f3Var;
    }

    public final void a(a aVar, Throwable th2) {
        this.f20570a.d(this.f20571b, this.f20572c, this.f20573d, this.f20574e, aVar, th2);
    }
}
