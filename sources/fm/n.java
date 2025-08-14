package fm;

import am.g;
import bm.e;
import dn.i;
import dn.o;
import dn.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.a;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.c;
import kotlin.reflect.jvm.internal.impl.types.checker.p;
import kotlin.reflect.jvm.internal.impl.types.g0;
import kotlin.reflect.jvm.internal.impl.types.r1;
import kotlin.reflect.jvm.internal.impl.types.t1;
import ml.h;
import org.jetbrains.annotations.NotNull;
import pl.j1;
import xl.b;
import xl.d;
import xl.y;

final class n extends a<c> {

    /* renamed from: a  reason: collision with root package name */
    private final a f41584a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f41585b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final g f41586c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final b f41587d;

    /* renamed from: e  reason: collision with root package name */
    private final boolean f41588e;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n(a aVar, boolean z10, g gVar, b bVar, boolean z11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar, z10, gVar, bVar, (i10 & 16) != 0 ? false : z11);
    }

    public boolean A(@NotNull i iVar) {
        return ((g0) iVar).N0() instanceof g;
    }

    /* renamed from: D */
    public boolean h(@NotNull c cVar, i iVar) {
        if ((!(cVar instanceof zl.g) || !((zl.g) cVar).k()) && ((!(cVar instanceof e) || p() || (!((e) cVar).j() && m() != b.TYPE_PARAMETER_BOUNDS)) && (iVar == null || !h.q0((g0) iVar) || !i().m(cVar) || this.f41586c.a().q().d()))) {
            return false;
        }
        return true;
    }

    @NotNull
    /* renamed from: E */
    public d i() {
        return this.f41586c.a().a();
    }

    /* renamed from: F */
    public g0 q(@NotNull i iVar) {
        return t1.a((g0) iVar);
    }

    @NotNull
    /* renamed from: G */
    public r v() {
        return p.f42970a;
    }

    @NotNull
    public Iterable<c> j(@NotNull i iVar) {
        return ((g0) iVar).getAnnotations();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r0 = r0.getAnnotations();
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Iterable<kotlin.reflect.jvm.internal.impl.descriptors.annotations.c> l() {
        /*
            r1 = this;
            kotlin.reflect.jvm.internal.impl.descriptors.annotations.a r0 = r1.f41584a
            if (r0 == 0) goto L_0x000b
            kotlin.reflect.jvm.internal.impl.descriptors.annotations.g r0 = r0.getAnnotations()
            if (r0 == 0) goto L_0x000b
            goto L_0x000f
        L_0x000b:
            java.util.List r0 = kotlin.collections.r.j()
        L_0x000f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: fm.n.l():java.lang.Iterable");
    }

    @NotNull
    public b m() {
        return this.f41587d;
    }

    public y n() {
        return this.f41586c.b();
    }

    public boolean o() {
        a aVar = this.f41584a;
        return (aVar instanceof j1) && ((j1) aVar).t0() != null;
    }

    public boolean p() {
        return this.f41586c.a().q().c();
    }

    public nm.d s(@NotNull i iVar) {
        pl.e f10 = r1.f((g0) iVar);
        if (f10 != null) {
            return pm.e.m(f10);
        }
        return null;
    }

    public boolean u() {
        return this.f41588e;
    }

    public boolean w(@NotNull i iVar) {
        return h.d0((g0) iVar);
    }

    public boolean x() {
        return this.f41585b;
    }

    public boolean y(@NotNull i iVar, @NotNull i iVar2) {
        return this.f41586c.a().k().b((g0) iVar, (g0) iVar2);
    }

    public boolean z(@NotNull o oVar) {
        return oVar instanceof bm.n;
    }

    public n(a aVar, boolean z10, @NotNull g gVar, @NotNull b bVar, boolean z11) {
        this.f41584a = aVar;
        this.f41585b = z10;
        this.f41586c = gVar;
        this.f41587d = bVar;
        this.f41588e = z11;
    }
}
