package nd;

import androidx.fragment.app.Fragment;
import cf.i0;
import cf.o;
import ge.m;
import le.l0;
import org.jetbrains.annotations.NotNull;
import wf.e0;

public class k0 extends v {

    /* renamed from: i  reason: collision with root package name */
    private final m f27334i;

    /* renamed from: j  reason: collision with root package name */
    private final l0 f27335j;

    /* renamed from: k  reason: collision with root package name */
    private final e0 f27336k;

    /* renamed from: l  reason: collision with root package name */
    private final String f27337l;

    public k0(@NotNull Fragment fragment, m mVar, l0 l0Var, e0 e0Var, String str) {
        super(fragment);
        this.f27334i = mVar;
        this.f27335j = l0Var;
        this.f27336k = e0Var;
        this.f27337l = str;
    }

    /* renamed from: F */
    public void onBindViewHolder(@NotNull o oVar, int i10) {
        if (oVar instanceof i0) {
            i0 i0Var = (i0) oVar;
            i0Var.M(this.f27334i);
            i0Var.K(this.f27335j);
            i0Var.L(this.f27336k);
            i0Var.N(this.f27337l);
        }
        super.onBindViewHolder(oVar, i10);
    }
}
