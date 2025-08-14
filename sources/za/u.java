package za;

import gb.f3;
import java.util.ArrayList;

public final /* synthetic */ class u implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ f3 f29006a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ArrayList f29007b;

    public /* synthetic */ u(f3 f3Var, ArrayList arrayList) {
        this.f29006a = f3Var;
        this.f29007b = arrayList;
    }

    public final void run() {
        w.c(this.f29006a, this.f29007b);
    }
}
