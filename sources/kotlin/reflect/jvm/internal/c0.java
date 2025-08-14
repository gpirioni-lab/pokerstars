package kotlin.reflect.jvm.internal;

import gm.x;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.j;
import ml.i;
import ml.k;
import mm.d;
import nm.b;
import nm.c;
import ol.a;
import org.jetbrains.annotations.NotNull;
import pl.v0;
import pl.w0;
import pl.y;
import pm.d;
import um.e;
import xl.a0;
import xl.h0;

public final class c0 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final c0 f42612a = new c0();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final b f42613b = b.m(new c("java.lang.Void"));

    private c0() {
    }

    private final i a(Class<?> cls) {
        if (cls.isPrimitive()) {
            return e.get(cls.getSimpleName()).getPrimitiveType();
        }
        return null;
    }

    private final boolean b(y yVar) {
        if (d.p(yVar) || d.q(yVar)) {
            return true;
        }
        if (!Intrinsics.a(yVar.getName(), a.f44286e.a()) || !yVar.h().isEmpty()) {
            return false;
        }
        return true;
    }

    private final j.e d(y yVar) {
        return new j.e(new d.b(e(yVar), x.c(yVar, false, false, 1, (Object) null)));
    }

    private final String e(pl.b bVar) {
        String b10 = h0.b(bVar);
        if (b10 != null) {
            return b10;
        }
        if (bVar instanceof v0) {
            return a0.b(tm.c.s(bVar).getName().c());
        }
        if (bVar instanceof w0) {
            return a0.e(tm.c.s(bVar).getName().c());
        }
        return bVar.getName().c();
    }

    @NotNull
    public final b c(@NotNull Class<?> cls) {
        b m10;
        if (cls.isArray()) {
            i a10 = a(cls.getComponentType());
            if (a10 != null) {
                return new b(k.f43920v, a10.getArrayTypeName());
            }
            return b.m(k.a.f43941i.l());
        } else if (Intrinsics.a(cls, Void.TYPE)) {
            return f42613b;
        } else {
            i a11 = a(cls);
            if (a11 != null) {
                return new b(k.f43920v, a11.getTypeName());
            }
            b a12 = ul.d.a(cls);
            if (a12.k() || (m10 = ol.c.f44290a.m(a12.b())) == null) {
                return a12;
            }
            return m10;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v1, resolved type: kotlin.reflect.jvm.internal.j$e} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v4, resolved type: java.lang.reflect.Method} */
    /* JADX WARNING: type inference failed for: r0v0 */
    /* JADX WARNING: type inference failed for: r0v9 */
    /* JADX WARNING: type inference failed for: r0v10 */
    /* JADX WARNING: Multi-variable type inference failed */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final kotlin.reflect.jvm.internal.k f(@org.jetbrains.annotations.NotNull pl.u0 r8) {
        /*
            r7 = this;
            pl.b r8 = pm.e.L(r8)
            pl.u0 r8 = (pl.u0) r8
            pl.u0 r1 = r8.a()
            boolean r8 = r1 instanceof an.j
            r0 = 0
            if (r8 == 0) goto L_0x002f
            r8 = r1
            an.j r8 = (an.j) r8
            im.n r2 = r8.d0()
            kotlin.reflect.jvm.internal.impl.protobuf.i$f<im.n, lm.a$d> r3 = lm.a.f43633d
            java.lang.Object r3 = km.e.a(r2, r3)
            lm.a$d r3 = (lm.a.d) r3
            if (r3 == 0) goto L_0x00b9
            kotlin.reflect.jvm.internal.k$c r6 = new kotlin.reflect.jvm.internal.k$c
            km.c r4 = r8.G()
            km.g r5 = r8.D()
            r0 = r6
            r0.<init>(r1, r2, r3, r4, r5)
            return r6
        L_0x002f:
            boolean r8 = r1 instanceof zl.f
            if (r8 == 0) goto L_0x00b9
            r8 = r1
            zl.f r8 = (zl.f) r8
            pl.a1 r8 = r8.getSource()
            boolean r2 = r8 instanceof dm.a
            if (r2 == 0) goto L_0x0041
            dm.a r8 = (dm.a) r8
            goto L_0x0042
        L_0x0041:
            r8 = r0
        L_0x0042:
            if (r8 == 0) goto L_0x0049
            em.l r8 = r8.c()
            goto L_0x004a
        L_0x0049:
            r8 = r0
        L_0x004a:
            boolean r2 = r8 instanceof ul.r
            if (r2 == 0) goto L_0x005a
            kotlin.reflect.jvm.internal.k$a r0 = new kotlin.reflect.jvm.internal.k$a
            ul.r r8 = (ul.r) r8
            java.lang.reflect.Field r8 = r8.P()
            r0.<init>(r8)
            goto L_0x0094
        L_0x005a:
            boolean r2 = r8 instanceof ul.u
            if (r2 == 0) goto L_0x0095
            kotlin.reflect.jvm.internal.k$b r2 = new kotlin.reflect.jvm.internal.k$b
            ul.u r8 = (ul.u) r8
            java.lang.reflect.Method r8 = r8.P()
            pl.w0 r1 = r1.g()
            if (r1 == 0) goto L_0x0071
            pl.a1 r1 = r1.getSource()
            goto L_0x0072
        L_0x0071:
            r1 = r0
        L_0x0072:
            boolean r3 = r1 instanceof dm.a
            if (r3 == 0) goto L_0x0079
            dm.a r1 = (dm.a) r1
            goto L_0x007a
        L_0x0079:
            r1 = r0
        L_0x007a:
            if (r1 == 0) goto L_0x0081
            em.l r1 = r1.c()
            goto L_0x0082
        L_0x0081:
            r1 = r0
        L_0x0082:
            boolean r3 = r1 instanceof ul.u
            if (r3 == 0) goto L_0x0089
            ul.u r1 = (ul.u) r1
            goto L_0x008a
        L_0x0089:
            r1 = r0
        L_0x008a:
            if (r1 == 0) goto L_0x0090
            java.lang.reflect.Method r0 = r1.P()
        L_0x0090:
            r2.<init>(r8, r0)
            r0 = r2
        L_0x0094:
            return r0
        L_0x0095:
            kotlin.reflect.jvm.internal.x r0 = new kotlin.reflect.jvm.internal.x
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "Incorrect resolution sequence for Java field "
            r2.append(r3)
            r2.append(r1)
            java.lang.String r1 = " (source = "
            r2.append(r1)
            r2.append(r8)
            r8 = 41
            r2.append(r8)
            java.lang.String r8 = r2.toString()
            r0.<init>(r8)
            throw r0
        L_0x00b9:
            pl.v0 r8 = r1.d()
            kotlin.reflect.jvm.internal.j$e r8 = r7.d(r8)
            pl.w0 r1 = r1.g()
            if (r1 == 0) goto L_0x00cb
            kotlin.reflect.jvm.internal.j$e r0 = r7.d(r1)
        L_0x00cb:
            kotlin.reflect.jvm.internal.k$d r1 = new kotlin.reflect.jvm.internal.k$d
            r1.<init>(r8, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.c0.f(pl.u0):kotlin.reflect.jvm.internal.k");
    }

    /* JADX WARNING: type inference failed for: r1v5, types: [em.l] */
    /* JADX WARNING: Multi-variable type inference failed */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final kotlin.reflect.jvm.internal.j g(@org.jetbrains.annotations.NotNull pl.y r8) {
        /*
            r7 = this;
            pl.b r0 = pm.e.L(r8)
            pl.y r0 = (pl.y) r0
            pl.y r0 = r0.a()
            boolean r1 = r0 instanceof an.b
            if (r1 == 0) goto L_0x0063
            r1 = r0
            an.b r1 = (an.b) r1
            kotlin.reflect.jvm.internal.impl.protobuf.q r2 = r1.d0()
            boolean r3 = r2 instanceof im.i
            if (r3 == 0) goto L_0x0032
            mm.i r3 = mm.i.f44011a
            r4 = r2
            im.i r4 = (im.i) r4
            km.c r5 = r1.G()
            km.g r6 = r1.D()
            mm.d$b r3 = r3.e(r4, r5, r6)
            if (r3 == 0) goto L_0x0032
            kotlin.reflect.jvm.internal.j$e r8 = new kotlin.reflect.jvm.internal.j$e
            r8.<init>(r3)
            return r8
        L_0x0032:
            boolean r3 = r2 instanceof im.d
            if (r3 == 0) goto L_0x005e
            mm.i r3 = mm.i.f44011a
            im.d r2 = (im.d) r2
            km.c r4 = r1.G()
            km.g r1 = r1.D()
            mm.d$b r1 = r3.b(r2, r4, r1)
            if (r1 == 0) goto L_0x005e
            pl.m r8 = r8.b()
            boolean r8 = pm.g.b(r8)
            if (r8 == 0) goto L_0x0058
            kotlin.reflect.jvm.internal.j$e r8 = new kotlin.reflect.jvm.internal.j$e
            r8.<init>(r1)
            goto L_0x005d
        L_0x0058:
            kotlin.reflect.jvm.internal.j$d r8 = new kotlin.reflect.jvm.internal.j$d
            r8.<init>(r1)
        L_0x005d:
            return r8
        L_0x005e:
            kotlin.reflect.jvm.internal.j$e r8 = r7.d(r0)
            return r8
        L_0x0063:
            boolean r8 = r0 instanceof zl.e
            r1 = 0
            if (r8 == 0) goto L_0x00ab
            r8 = r0
            zl.e r8 = (zl.e) r8
            pl.a1 r8 = r8.getSource()
            boolean r2 = r8 instanceof dm.a
            if (r2 == 0) goto L_0x0076
            dm.a r8 = (dm.a) r8
            goto L_0x0077
        L_0x0076:
            r8 = r1
        L_0x0077:
            if (r8 == 0) goto L_0x007e
            em.l r8 = r8.c()
            goto L_0x007f
        L_0x007e:
            r8 = r1
        L_0x007f:
            boolean r2 = r8 instanceof ul.u
            if (r2 == 0) goto L_0x0086
            r1 = r8
            ul.u r1 = (ul.u) r1
        L_0x0086:
            if (r1 == 0) goto L_0x0094
            java.lang.reflect.Method r8 = r1.P()
            if (r8 == 0) goto L_0x0094
            kotlin.reflect.jvm.internal.j$c r0 = new kotlin.reflect.jvm.internal.j$c
            r0.<init>(r8)
            return r0
        L_0x0094:
            kotlin.reflect.jvm.internal.x r8 = new kotlin.reflect.jvm.internal.x
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Incorrect resolution sequence for Java method "
            r1.append(r2)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            r8.<init>(r0)
            throw r8
        L_0x00ab:
            boolean r8 = r0 instanceof zl.b
            r2 = 41
            java.lang.String r3 = " ("
            if (r8 == 0) goto L_0x0110
            r8 = r0
            zl.b r8 = (zl.b) r8
            pl.a1 r8 = r8.getSource()
            boolean r4 = r8 instanceof dm.a
            if (r4 == 0) goto L_0x00c1
            dm.a r8 = (dm.a) r8
            goto L_0x00c2
        L_0x00c1:
            r8 = r1
        L_0x00c2:
            if (r8 == 0) goto L_0x00c8
            em.l r1 = r8.c()
        L_0x00c8:
            boolean r8 = r1 instanceof ul.o
            if (r8 == 0) goto L_0x00d8
            kotlin.reflect.jvm.internal.j$b r8 = new kotlin.reflect.jvm.internal.j$b
            ul.o r1 = (ul.o) r1
            java.lang.reflect.Constructor r0 = r1.P()
            r8.<init>(r0)
            goto L_0x00ef
        L_0x00d8:
            boolean r8 = r1 instanceof ul.l
            if (r8 == 0) goto L_0x00f0
            r8 = r1
            ul.l r8 = (ul.l) r8
            boolean r4 = r8.o()
            if (r4 == 0) goto L_0x00f0
            kotlin.reflect.jvm.internal.j$a r0 = new kotlin.reflect.jvm.internal.j$a
            java.lang.Class r8 = r8.getElement()
            r0.<init>(r8)
            r8 = r0
        L_0x00ef:
            return r8
        L_0x00f0:
            kotlin.reflect.jvm.internal.x r8 = new kotlin.reflect.jvm.internal.x
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "Incorrect resolution sequence for Java constructor "
            r4.append(r5)
            r4.append(r0)
            r4.append(r3)
            r4.append(r1)
            r4.append(r2)
            java.lang.String r0 = r4.toString()
            r8.<init>(r0)
            throw r8
        L_0x0110:
            boolean r8 = r7.b(r0)
            if (r8 == 0) goto L_0x011b
            kotlin.reflect.jvm.internal.j$e r8 = r7.d(r0)
            return r8
        L_0x011b:
            kotlin.reflect.jvm.internal.x r8 = new kotlin.reflect.jvm.internal.x
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r4 = "Unknown origin of "
            r1.append(r4)
            r1.append(r0)
            r1.append(r3)
            java.lang.Class r0 = r0.getClass()
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = r1.toString()
            r8.<init>(r0)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.c0.g(pl.y):kotlin.reflect.jvm.internal.j");
    }
}
