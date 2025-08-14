package bb;

import bb.u;
import gb.e3;
import gb.f3;
import java.util.concurrent.BlockingQueue;
import o7.e;

public final /* synthetic */ class p implements e.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ u f20501a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ f3 f20502b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ boolean f20503c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ u.g f20504d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ BlockingQueue f20505e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ int f20506f;

    public /* synthetic */ p(u uVar, f3 f3Var, boolean z10, u.g gVar, BlockingQueue blockingQueue, int i10) {
        this.f20501a = uVar;
        this.f20502b = f3Var;
        this.f20503c = z10;
        this.f20504d = gVar;
        this.f20505e = blockingQueue;
        this.f20506f = i10;
    }

    public final void onResult(Object obj) {
        this.f20501a.B(this.f20502b, this.f20503c, this.f20504d, this.f20505e, this.f20506f, (e3) obj);
    }
}
