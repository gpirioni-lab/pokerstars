package an;

import im.i;
import km.c;
import km.g;
import km.h;
import kotlin.jvm.internal.DefaultConstructorMarker;
import nm.f;
import org.jetbrains.annotations.NotNull;
import pl.a1;
import pl.b;
import pl.m;
import pl.y;
import pl.z0;
import rl.g0;
import rl.p;

public final class k extends g0 implements b {
    @NotNull
    private final i E;
    @NotNull
    private final c F;
    @NotNull
    private final g G;
    @NotNull
    private final h H;
    private final f I;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k(m mVar, z0 z0Var, kotlin.reflect.jvm.internal.impl.descriptors.annotations.g gVar, f fVar, b.a aVar, i iVar, c cVar, g gVar2, h hVar, f fVar2, a1 a1Var, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(mVar, z0Var, gVar, fVar, aVar, iVar, cVar, gVar2, hVar, fVar2, (i10 & 1024) != 0 ? null : a1Var);
    }

    @NotNull
    public g D() {
        return this.G;
    }

    @NotNull
    public c G() {
        return this.F;
    }

    public f H() {
        return this.I;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public p J0(@NotNull m mVar, y yVar, @NotNull b.a aVar, f fVar, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.annotations.g gVar, @NotNull a1 a1Var) {
        f fVar2;
        z0 z0Var = (z0) yVar;
        if (fVar == null) {
            fVar2 = getName();
        } else {
            fVar2 = fVar;
        }
        k kVar = new k(mVar, z0Var, gVar, fVar2, aVar, d0(), G(), D(), o1(), H(), a1Var);
        kVar.W0(O0());
        return kVar;
    }

    @NotNull
    /* renamed from: n1 */
    public i d0() {
        return this.E;
    }

    @NotNull
    public h o1() {
        return this.H;
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public k(@NotNull m mVar, z0 z0Var, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.annotations.g gVar, @NotNull f fVar, @NotNull b.a aVar, @NotNull i iVar, @NotNull c cVar, @NotNull g gVar2, @NotNull h hVar, f fVar2, a1 a1Var) {
        super(mVar, z0Var, gVar, fVar, aVar, a1Var == null ? a1.f45488a : a1Var);
        this.E = iVar;
        this.F = cVar;
        this.G = gVar2;
        this.H = hVar;
        this.I = fVar2;
    }
}
