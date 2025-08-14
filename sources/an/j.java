package an;

import im.n;
import km.c;
import km.g;
import km.h;
import nm.f;
import org.jetbrains.annotations.NotNull;
import pl.a1;
import pl.b;
import pl.e0;
import pl.m;
import pl.u;
import pl.u0;
import rl.c0;

public final class j extends c0 implements b {
    @NotNull
    private final n C;
    @NotNull
    private final c D;
    @NotNull
    private final g E;
    @NotNull
    private final h F;
    private final f G;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public j(@NotNull m mVar, u0 u0Var, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.annotations.g gVar, @NotNull e0 e0Var, @NotNull u uVar, boolean z10, @NotNull f fVar, @NotNull b.a aVar, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, @NotNull n nVar, @NotNull c cVar, @NotNull g gVar2, @NotNull h hVar, f fVar2) {
        super(mVar, u0Var, gVar, e0Var, uVar, z10, fVar, aVar, a1.f45488a, z11, z12, z15, false, z13, z14);
        this.C = nVar;
        this.D = cVar;
        this.E = gVar2;
        this.F = hVar;
        this.G = fVar2;
    }

    @NotNull
    public g D() {
        return this.E;
    }

    @NotNull
    public c G() {
        return this.D;
    }

    public f H() {
        return this.G;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public c0 N0(@NotNull m mVar, @NotNull e0 e0Var, @NotNull u uVar, u0 u0Var, @NotNull b.a aVar, @NotNull f fVar, @NotNull a1 a1Var) {
        f fVar2 = fVar;
        return new j(mVar, u0Var, getAnnotations(), e0Var, uVar, K(), fVar2, aVar, w0(), Z(), isExternal(), z(), k0(), d0(), G(), D(), e1(), H());
    }

    @NotNull
    /* renamed from: d1 */
    public n d0() {
        return this.C;
    }

    @NotNull
    public h e1() {
        return this.F;
    }

    public boolean isExternal() {
        return km.b.D.d(d0().V()).booleanValue();
    }
}
