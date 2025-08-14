package nd;

import androidx.fragment.app.Fragment;
import cf.h0;
import cf.o;
import ge.a;
import ge.m;
import org.jetbrains.annotations.NotNull;
import wf.e0;

public final class l0 extends k0 {
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    private final a f27340m;

    public l0(@NotNull Fragment fragment, m mVar, le.l0 l0Var, e0 e0Var, String str, @NotNull a aVar) {
        super(fragment, mVar, l0Var, e0Var, str);
        this.f27340m = aVar;
    }

    /* renamed from: F */
    public void onBindViewHolder(@NotNull o oVar, int i10) {
        if (oVar instanceof h0) {
            ((h0) oVar).V(this.f27340m);
        }
        super.onBindViewHolder(oVar, i10);
    }
}
