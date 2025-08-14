package gb;

import gb.z3;
import java.util.ArrayList;

public final /* synthetic */ class l2 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ r2 f25732a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ArrayList f25733b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ z3.b f25734c;

    public /* synthetic */ l2(r2 r2Var, ArrayList arrayList, z3.b bVar) {
        this.f25732a = r2Var;
        this.f25733b = arrayList;
        this.f25734c = bVar;
    }

    public final void run() {
        this.f25732a.w2(this.f25733b, this.f25734c);
    }
}
