package ag;

import ag.q;
import com.pokerstars.mf.a1;

public final /* synthetic */ class p implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ a1 f29189a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Throwable f29190b;

    public /* synthetic */ p(a1 a1Var, Throwable th2) {
        this.f29189a = a1Var;
        this.f29190b = th2;
    }

    public final void run() {
        q.a.i(this.f29189a, this.f29190b);
    }
}
