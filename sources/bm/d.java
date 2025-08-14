package bm;

import am.g;
import bn.i;
import bn.m;
import em.u;
import gm.s;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.e0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.t;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.h;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.j;
import kotlin.reflect.l;
import nm.f;
import org.jetbrains.annotations.NotNull;
import pl.e;
import pl.u0;
import pl.z0;
import wl.b;

public final class d implements h {

    /* renamed from: f  reason: collision with root package name */
    static final /* synthetic */ l<Object>[] f41273f = {n0.j(new e0(n0.b(d.class), "kotlinScopes", "getKotlinScopes()[Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;"))};
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final g f41274b;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public final h f41275c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final i f41276d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final i f41277e;

    static final class a extends t implements Function0<h[]> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ d f41278l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(d dVar) {
            super(0);
            this.f41278l = dVar;
        }

        @NotNull
        /* renamed from: b */
        public final h[] invoke() {
            Collection<s> values = this.f41278l.f41275c.L0().values();
            d dVar = this.f41278l;
            ArrayList arrayList = new ArrayList();
            for (s b10 : values) {
                h b11 = dVar.f41274b.a().b().b(dVar.f41275c, b10);
                if (b11 != null) {
                    arrayList.add(b11);
                }
            }
            return (h[]) in.a.b(arrayList).toArray(new h[0]);
        }
    }

    public d(@NotNull g gVar, @NotNull u uVar, @NotNull h hVar) {
        this.f41274b = gVar;
        this.f41275c = hVar;
        this.f41276d = new i(gVar, uVar, hVar);
        this.f41277e = gVar.e().c(new a(this));
    }

    private final h[] k() {
        return (h[]) m.a(this.f41277e, this, f41273f[0]);
    }

    @NotNull
    public Set<f> a() {
        h[] k10 = k();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (h a10 : k10) {
            boolean unused = w.z(linkedHashSet, a10.a());
        }
        linkedHashSet.addAll(this.f41276d.a());
        return linkedHashSet;
    }

    @NotNull
    public Collection<z0> b(@NotNull f fVar, @NotNull b bVar) {
        l(fVar, bVar);
        i iVar = this.f41276d;
        h[] k10 = k();
        Collection b10 = iVar.b(fVar, bVar);
        for (h b11 : k10) {
            b10 = in.a.a(b10, b11.b(fVar, bVar));
        }
        if (b10 == null) {
            return t0.e();
        }
        return b10;
    }

    @NotNull
    public Collection<u0> c(@NotNull f fVar, @NotNull b bVar) {
        l(fVar, bVar);
        i iVar = this.f41276d;
        h[] k10 = k();
        Collection c10 = iVar.c(fVar, bVar);
        for (h c11 : k10) {
            c10 = in.a.a(c10, c11.c(fVar, bVar));
        }
        if (c10 == null) {
            return t0.e();
        }
        return c10;
    }

    @NotNull
    public Set<f> d() {
        h[] k10 = k();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (h d10 : k10) {
            boolean unused = w.z(linkedHashSet, d10.d());
        }
        linkedHashSet.addAll(this.f41276d.d());
        return linkedHashSet;
    }

    public pl.h e(@NotNull f fVar, @NotNull b bVar) {
        l(fVar, bVar);
        e Q = this.f41276d.e(fVar, bVar);
        if (Q != null) {
            return Q;
        }
        pl.h hVar = null;
        for (h e10 : k()) {
            pl.h e11 = e10.e(fVar, bVar);
            if (e11 != null) {
                if (!(e11 instanceof pl.i) || !((pl.i) e11).k0()) {
                    return e11;
                }
                if (hVar == null) {
                    hVar = e11;
                }
            }
        }
        return hVar;
    }

    public Set<f> f() {
        Set<f> a10 = j.a(m.t(k()));
        if (a10 == null) {
            return null;
        }
        a10.addAll(this.f41276d.f());
        return a10;
    }

    /* JADX WARNING: type inference failed for: r7v0, types: [kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1<? super nm.f, java.lang.Boolean>] */
    /* JADX WARNING: Unknown variable types count: 1 */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.util.Collection<pl.m> g(@org.jetbrains.annotations.NotNull kotlin.reflect.jvm.internal.impl.resolve.scopes.d r6, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super nm.f, java.lang.Boolean> r7) {
        /*
            r5 = this;
            bm.i r0 = r5.f41276d
            kotlin.reflect.jvm.internal.impl.resolve.scopes.h[] r1 = r5.k()
            java.util.Collection r0 = r0.g(r6, r7)
            int r2 = r1.length
            r3 = 0
        L_0x000c:
            if (r3 >= r2) goto L_0x001b
            r4 = r1[r3]
            java.util.Collection r4 = r4.g(r6, r7)
            java.util.Collection r0 = in.a.a(r0, r4)
            int r3 = r3 + 1
            goto L_0x000c
        L_0x001b:
            if (r0 != 0) goto L_0x0021
            java.util.Set r0 = kotlin.collections.t0.e()
        L_0x0021:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: bm.d.g(kotlin.reflect.jvm.internal.impl.resolve.scopes.d, kotlin.jvm.functions.Function1):java.util.Collection");
    }

    @NotNull
    public final i j() {
        return this.f41276d;
    }

    public void l(@NotNull f fVar, @NotNull b bVar) {
        vl.a.b(this.f41274b.a().l(), bVar, this.f41275c, fVar);
    }

    @NotNull
    public String toString() {
        return "scope for " + this.f41275c;
    }
}
