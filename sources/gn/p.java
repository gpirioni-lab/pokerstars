package gn;

import gn.k;
import gn.r;
import gn.t;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.t;
import kotlin.reflect.jvm.internal.impl.types.g0;
import ml.h;
import nm.f;
import org.jetbrains.annotations.NotNull;
import pl.e;
import pl.e1;
import pl.m;
import pl.s;
import pl.x;
import pl.x0;
import pl.y;
import pm.g;

public final class p extends b {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final p f41751a = new p();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final List<h> f41752b;

    static final class a extends t implements Function1<y, String> {

        /* renamed from: l  reason: collision with root package name */
        public static final a f41753l = new a();

        a() {
            super(1);
        }

        /* JADX WARNING: Code restructure failed: missing block: B:8:0x001d, code lost:
            if (r4 == true) goto L_0x0021;
         */
        /* renamed from: a */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.String invoke(@org.jetbrains.annotations.NotNull pl.y r4) {
            /*
                r3 = this;
                java.util.List r4 = r4.h()
                java.lang.Object r4 = kotlin.collections.z.v0(r4)
                pl.j1 r4 = (pl.j1) r4
                r0 = 1
                r1 = 0
                if (r4 == 0) goto L_0x0020
                boolean r2 = tm.c.c(r4)
                if (r2 != 0) goto L_0x001c
                kotlin.reflect.jvm.internal.impl.types.g0 r4 = r4.t0()
                if (r4 != 0) goto L_0x001c
                r4 = 1
                goto L_0x001d
            L_0x001c:
                r4 = 0
            L_0x001d:
                if (r4 != r0) goto L_0x0020
                goto L_0x0021
            L_0x0020:
                r0 = 0
            L_0x0021:
                gn.p r4 = gn.p.f41751a
                if (r0 != 0) goto L_0x0028
                java.lang.String r4 = "last parameter should not have a default value or be a vararg"
                goto L_0x0029
            L_0x0028:
                r4 = 0
            L_0x0029:
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: gn.p.a.invoke(pl.y):java.lang.String");
        }
    }

    static final class b extends t implements Function1<y, String> {

        /* renamed from: l  reason: collision with root package name */
        public static final b f41754l = new b();

        b() {
            super(1);
        }

        private static final boolean b(m mVar) {
            return (mVar instanceof e) && h.a0((e) mVar);
        }

        /* renamed from: a */
        public final String invoke(@NotNull y yVar) {
            boolean z10;
            p pVar = p.f41751a;
            boolean z11 = true;
            if (!b(yVar.b())) {
                Collection<? extends y> e10 = yVar.e();
                if (!e10.isEmpty()) {
                    Iterator<T> it = e10.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (b(((y) it.next()).b())) {
                                z10 = true;
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                }
                z10 = false;
                if (!z10 && !s.c(yVar)) {
                    z11 = false;
                }
            }
            if (z11) {
                return null;
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append("must override ''equals()'' in Any");
            if (g.f(yVar.b())) {
                String w10 = kotlin.reflect.jvm.internal.impl.renderer.c.f42801i.w(en.a.y(((e) yVar.b()).n()));
                sb2.append(" or define ''equals(other: " + w10 + "): Boolean''");
            }
            return sb2.toString();
        }
    }

    static final class c extends t implements Function1<y, String> {

        /* renamed from: l  reason: collision with root package name */
        public static final c f41755l = new c();

        c() {
            super(1);
        }

        /* renamed from: a */
        public final String invoke(@NotNull y yVar) {
            boolean z10;
            x0 I = yVar.I();
            if (I == null) {
                I = yVar.L();
            }
            p pVar = p.f41751a;
            boolean z11 = false;
            if (I != null) {
                g0 returnType = yVar.getReturnType();
                if (returnType != null) {
                    z10 = en.a.r(returnType, I.getType());
                } else {
                    z10 = false;
                }
                if (z10 || pVar.d(yVar, I)) {
                    z11 = true;
                }
            }
            if (!z11) {
                return "receiver must be a supertype of the return type";
            }
            return null;
        }
    }

    static {
        f fVar = q.f41766k;
        k.b bVar = k.b.f41743b;
        f[] fVarArr = {bVar, new t.a(1)};
        f fVar2 = q.f41767l;
        f[] fVarArr2 = {bVar, new t.a(2)};
        f fVar3 = q.f41757b;
        m mVar = m.f41745a;
        j jVar = j.f41739a;
        f fVar4 = q.f41763h;
        t.d dVar = t.d.f41798b;
        r.a aVar = r.a.f41785d;
        f fVar5 = q.f41765j;
        t.c cVar = t.c.f41797b;
        f41752b = r.m(new h(fVar, fVarArr, (Function1) null, 4, (DefaultConstructorMarker) null), new h(fVar2, fVarArr2, (Function1<? super y, String>) a.f41753l), new h(fVar3, new f[]{bVar, mVar, new t.a(2), jVar}, (Function1) null, 4, (DefaultConstructorMarker) null), new h(q.f41758c, new f[]{bVar, mVar, new t.a(3), jVar}, (Function1) null, 4, (DefaultConstructorMarker) null), new h(q.f41759d, new f[]{bVar, mVar, new t.b(2), jVar}, (Function1) null, 4, (DefaultConstructorMarker) null), new h(q.f41764i, new f[]{bVar}, (Function1) null, 4, (DefaultConstructorMarker) null), new h(fVar4, new f[]{bVar, dVar, mVar, aVar}, (Function1) null, 4, (DefaultConstructorMarker) null), new h(fVar5, new f[]{bVar, cVar}, (Function1) null, 4, (DefaultConstructorMarker) null), new h(q.f41768m, new f[]{bVar, cVar}, (Function1) null, 4, (DefaultConstructorMarker) null), new h(q.f41769n, new f[]{bVar, cVar, aVar}, (Function1) null, 4, (DefaultConstructorMarker) null), new h(q.I, new f[]{bVar, dVar, mVar}, (Function1) null, 4, (DefaultConstructorMarker) null), new h(q.J, new f[]{bVar, dVar, mVar}, (Function1) null, 4, (DefaultConstructorMarker) null), new h(q.f41760e, new f[]{k.a.f41742b}, (Function1<? super y, String>) b.f41754l), new h(q.f41762g, new f[]{bVar, r.b.f41787d, dVar, mVar}, (Function1) null, 4, (DefaultConstructorMarker) null), new h((Collection) q.S, new f[]{bVar, dVar, mVar}, (Function1) null, 4, (DefaultConstructorMarker) null), new h((Collection) q.R, new f[]{bVar, cVar}, (Function1) null, 4, (DefaultConstructorMarker) null), new h((Collection<f>) r.m(q.f41779x, q.f41780y), new f[]{bVar}, (Function1<? super y, String>) c.f41755l), new h((Collection) q.V, new f[]{bVar, r.c.f41789d, dVar, mVar}, (Function1) null, 4, (DefaultConstructorMarker) null), new h(q.f41771p, new f[]{bVar, cVar}, (Function1) null, 4, (DefaultConstructorMarker) null));
    }

    private p() {
    }

    /* access modifiers changed from: private */
    public final boolean d(y yVar, x0 x0Var) {
        nm.b k10;
        e1 e1Var;
        g0 returnType;
        wm.g value = x0Var.getValue();
        if (!(value instanceof wm.e)) {
            return false;
        }
        e r10 = ((wm.e) value).r();
        if (!r10.k0() || (k10 = tm.c.k(r10)) == null) {
            return false;
        }
        pl.h b10 = x.b(tm.c.p(r10), k10);
        if (b10 instanceof e1) {
            e1Var = (e1) b10;
        } else {
            e1Var = null;
        }
        if (e1Var == null || (returnType = yVar.getReturnType()) == null) {
            return false;
        }
        return en.a.r(returnType, e1Var.F());
    }

    @NotNull
    public List<h> b() {
        return f41752b;
    }
}
