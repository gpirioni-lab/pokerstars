package an;

import im.d;
import km.g;
import km.h;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import pl.a1;
import pl.b;
import pl.e;
import pl.l;
import pl.m;
import pl.y;
import rl.f;

public final class c extends f implements b {
    @NotNull
    private final d F;
    @NotNull
    private final km.c G;
    @NotNull
    private final g H;
    @NotNull
    private final h I;
    private final f K;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c(e eVar, l lVar, kotlin.reflect.jvm.internal.impl.descriptors.annotations.g gVar, boolean z10, b.a aVar, d dVar, km.c cVar, g gVar2, h hVar, f fVar, a1 a1Var, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(eVar, lVar, gVar, z10, aVar, dVar, cVar, gVar2, hVar, fVar, (i10 & 1024) != 0 ? null : a1Var);
    }

    public boolean B() {
        return false;
    }

    @NotNull
    public g D() {
        return this.H;
    }

    @NotNull
    public km.c G() {
        return this.G;
    }

    public f H() {
        return this.K;
    }

    public boolean isExternal() {
        return false;
    }

    public boolean isInline() {
        return false;
    }

    public boolean isSuspend() {
        return false;
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: q1 */
    public c m1(@NotNull m mVar, y yVar, @NotNull b.a aVar, nm.f fVar, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.annotations.g gVar, @NotNull a1 a1Var) {
        c cVar = new c((e) mVar, (l) yVar, gVar, this.E, aVar, d0(), G(), D(), s1(), H(), a1Var);
        cVar.W0(O0());
        return cVar;
    }

    @NotNull
    /* renamed from: r1 */
    public d d0() {
        return this.F;
    }

    @NotNull
    public h s1() {
        return this.I;
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public c(@NotNull e eVar, l lVar, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.annotations.g gVar, boolean z10, @NotNull b.a aVar, @NotNull d dVar, @NotNull km.c cVar, @NotNull g gVar2, @NotNull h hVar, f fVar, a1 a1Var) {
        super(eVar, lVar, gVar, z10, aVar, a1Var == null ? a1.f45488a : a1Var);
        this.F = dVar;
        this.G = cVar;
        this.H = gVar2;
        this.I = hVar;
        this.K = fVar;
    }
}
