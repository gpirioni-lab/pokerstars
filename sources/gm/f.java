package gm;

import cl.n;
import kotlin.Unit;
import kotlin.reflect.jvm.internal.impl.types.g0;
import kotlin.reflect.jvm.internal.impl.types.r1;
import nm.c;
import nm.h;
import org.jetbrains.annotations.NotNull;
import pl.a;
import pl.e;
import pl.l;
import pl.l0;
import pl.m;
import pl.v0;

public final class f {
    @NotNull
    public static final String a(@NotNull e eVar, @NotNull a0<?> a0Var) {
        e eVar2;
        String d10 = a0Var.d(eVar);
        if (d10 != null) {
            return d10;
        }
        m b10 = eVar.b();
        String g10 = h.b(eVar.getName()).g();
        if (b10 instanceof l0) {
            c f10 = ((l0) b10).f();
            if (f10.d()) {
                return g10;
            }
            return r.K(f10.b(), '.', '/', false, 4, (Object) null) + '/' + g10;
        }
        if (b10 instanceof e) {
            eVar2 = (e) b10;
        } else {
            eVar2 = null;
        }
        if (eVar2 != null) {
            String b11 = a0Var.b(eVar2);
            if (b11 == null) {
                b11 = a(eVar2, a0Var);
            }
            return b11 + '$' + g10;
        }
        throw new IllegalArgumentException("Unexpected container: " + b10 + " for " + eVar);
    }

    public static /* synthetic */ String b(e eVar, a0 a0Var, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            a0Var = b0.f41623a;
        }
        return a(eVar, a0Var);
    }

    public static final boolean c(@NotNull a aVar) {
        if (aVar instanceof l) {
            return true;
        }
        if (!ml.h.C0(aVar.getReturnType()) || r1.l(aVar.getReturnType()) || (aVar instanceof v0)) {
            return false;
        }
        return true;
    }

    /* JADX WARNING: type inference failed for: r12v9, types: [pl.m] */
    /* JADX WARNING: Multi-variable type inference failed */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final <T> T d(@org.jetbrains.annotations.NotNull kotlin.reflect.jvm.internal.impl.types.g0 r8, @org.jetbrains.annotations.NotNull gm.o<T> r9, @org.jetbrains.annotations.NotNull gm.c0 r10, @org.jetbrains.annotations.NotNull gm.a0<? extends T> r11, gm.l<T> r12, @org.jetbrains.annotations.NotNull cl.n<? super kotlin.reflect.jvm.internal.impl.types.g0, ? super T, ? super gm.c0, kotlin.Unit> r13) {
        /*
            kotlin.reflect.jvm.internal.impl.types.g0 r0 = r11.c(r8)
            if (r0 == 0) goto L_0x0010
            r1 = r9
            r2 = r10
            r3 = r11
            r4 = r12
            r5 = r13
            java.lang.Object r8 = d(r0, r1, r2, r3, r4, r5)
            return r8
        L_0x0010:
            boolean r0 = ml.g.q(r8)
            if (r0 == 0) goto L_0x0024
            kotlin.reflect.jvm.internal.impl.types.o0 r1 = ml.l.a(r8)
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r12
            r6 = r13
            java.lang.Object r8 = d(r1, r2, r3, r4, r5, r6)
            return r8
        L_0x0024:
            kotlin.reflect.jvm.internal.impl.types.checker.p r0 = kotlin.reflect.jvm.internal.impl.types.checker.p.f42970a
            java.lang.Object r1 = gm.d0.b(r0, r8, r9, r10)
            if (r1 == 0) goto L_0x0038
            boolean r11 = r10.d()
            java.lang.Object r9 = gm.d0.a(r9, r1, r11)
            r13.invoke(r8, r9, r10)
            return r9
        L_0x0038:
            kotlin.reflect.jvm.internal.impl.types.f1 r1 = r8.K0()
            boolean r2 = r1 instanceof kotlin.reflect.jvm.internal.impl.types.f0
            if (r2 == 0) goto L_0x005e
            kotlin.reflect.jvm.internal.impl.types.f0 r1 = (kotlin.reflect.jvm.internal.impl.types.f0) r1
            kotlin.reflect.jvm.internal.impl.types.g0 r8 = r1.d()
            if (r8 != 0) goto L_0x0050
            java.util.Collection r8 = r1.i()
            kotlin.reflect.jvm.internal.impl.types.g0 r8 = r11.f(r8)
        L_0x0050:
            kotlin.reflect.jvm.internal.impl.types.g0 r0 = en.a.y(r8)
            r1 = r9
            r2 = r10
            r3 = r11
            r4 = r12
            r5 = r13
            java.lang.Object r8 = d(r0, r1, r2, r3, r4, r5)
            return r8
        L_0x005e:
            pl.h r1 = r1.n()
            if (r1 == 0) goto L_0x0193
            boolean r2 = kotlin.reflect.jvm.internal.impl.types.error.k.m(r1)
            if (r2 == 0) goto L_0x0076
            java.lang.String r10 = "error/NonExistentClass"
            java.lang.Object r9 = r9.e(r10)
            pl.e r1 = (pl.e) r1
            r11.e(r8, r1)
            return r9
        L_0x0076:
            boolean r2 = r1 instanceof pl.e
            if (r2 == 0) goto L_0x00db
            boolean r3 = ml.h.c0(r8)
            if (r3 == 0) goto L_0x00db
            java.util.List r0 = r8.I0()
            int r0 = r0.size()
            r1 = 1
            if (r0 != r1) goto L_0x00d3
            java.util.List r8 = r8.I0()
            r0 = 0
            java.lang.Object r8 = r8.get(r0)
            kotlin.reflect.jvm.internal.impl.types.j1 r8 = (kotlin.reflect.jvm.internal.impl.types.j1) r8
            kotlin.reflect.jvm.internal.impl.types.g0 r2 = r8.getType()
            kotlin.reflect.jvm.internal.impl.types.v1 r0 = r8.b()
            kotlin.reflect.jvm.internal.impl.types.v1 r3 = kotlin.reflect.jvm.internal.impl.types.v1.IN_VARIANCE
            if (r0 != r3) goto L_0x00a9
            java.lang.String r8 = "java/lang/Object"
            java.lang.Object r8 = r9.e(r8)
            goto L_0x00b9
        L_0x00a9:
            kotlin.reflect.jvm.internal.impl.types.v1 r8 = r8.b()
            gm.c0 r4 = r10.f(r8, r1)
            r3 = r9
            r5 = r11
            r6 = r12
            r7 = r13
            java.lang.Object r8 = d(r2, r3, r4, r5, r6, r7)
        L_0x00b9:
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            r11 = 91
            r10.append(r11)
            java.lang.String r8 = r9.c(r8)
            r10.append(r8)
            java.lang.String r8 = r10.toString()
            java.lang.Object r8 = r9.a(r8)
            return r8
        L_0x00d3:
            java.lang.UnsupportedOperationException r8 = new java.lang.UnsupportedOperationException
            java.lang.String r9 = "arrays must have one type argument"
            r8.<init>(r9)
            throw r8
        L_0x00db:
            if (r2 == 0) goto L_0x0140
            boolean r2 = pm.g.b(r1)
            if (r2 == 0) goto L_0x00ff
            boolean r2 = r10.c()
            if (r2 != 0) goto L_0x00ff
            dn.i r0 = kotlin.reflect.jvm.internal.impl.types.z.a(r0, r8)
            r2 = r0
            kotlin.reflect.jvm.internal.impl.types.g0 r2 = (kotlin.reflect.jvm.internal.impl.types.g0) r2
            if (r2 == 0) goto L_0x00ff
            gm.c0 r4 = r10.g()
            r3 = r9
            r5 = r11
            r6 = r12
            r7 = r13
            java.lang.Object r8 = d(r2, r3, r4, r5, r6, r7)
            return r8
        L_0x00ff:
            boolean r12 = r10.e()
            if (r12 == 0) goto L_0x0113
            r12 = r1
            pl.e r12 = (pl.e) r12
            boolean r12 = ml.h.l0(r12)
            if (r12 == 0) goto L_0x0113
            java.lang.Object r9 = r9.f()
            goto L_0x013c
        L_0x0113:
            pl.e r1 = (pl.e) r1
            pl.e r12 = r1.a()
            java.lang.Object r12 = r11.a(r12)
            if (r12 != 0) goto L_0x013b
            pl.f r12 = r1.getKind()
            pl.f r0 = pl.f.ENUM_ENTRY
            if (r12 != r0) goto L_0x012e
            pl.m r12 = r1.b()
            r1 = r12
            pl.e r1 = (pl.e) r1
        L_0x012e:
            pl.e r12 = r1.a()
            java.lang.String r11 = a(r12, r11)
            java.lang.Object r9 = r9.e(r11)
            goto L_0x013c
        L_0x013b:
            r9 = r12
        L_0x013c:
            r13.invoke(r8, r9, r10)
            return r9
        L_0x0140:
            boolean r0 = r1 instanceof pl.f1
            if (r0 == 0) goto L_0x0162
            pl.f1 r1 = (pl.f1) r1
            kotlin.reflect.jvm.internal.impl.types.g0 r12 = en.a.j(r1)
            boolean r8 = r8.L0()
            if (r8 == 0) goto L_0x0154
            kotlin.reflect.jvm.internal.impl.types.g0 r12 = en.a.w(r12)
        L_0x0154:
            r0 = r12
            cl.n r5 = jn.e.b()
            r4 = 0
            r1 = r9
            r2 = r10
            r3 = r11
            java.lang.Object r8 = d(r0, r1, r2, r3, r4, r5)
            return r8
        L_0x0162:
            boolean r0 = r1 instanceof pl.e1
            if (r0 == 0) goto L_0x017c
            boolean r0 = r10.b()
            if (r0 == 0) goto L_0x017c
            pl.e1 r1 = (pl.e1) r1
            kotlin.reflect.jvm.internal.impl.types.o0 r2 = r1.F()
            r3 = r9
            r4 = r10
            r5 = r11
            r6 = r12
            r7 = r13
            java.lang.Object r8 = d(r2, r3, r4, r5, r6, r7)     // Catch:{ all -> 0x01aa }
            return r8
        L_0x017c:
            java.lang.UnsupportedOperationException r9 = new java.lang.UnsupportedOperationException
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            java.lang.String r11 = "Unknown type "
            r10.append(r11)
            r10.append(r8)
            java.lang.String r8 = r10.toString()
            r9.<init>(r8)
            throw r9
        L_0x0193:
            java.lang.UnsupportedOperationException r9 = new java.lang.UnsupportedOperationException
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            java.lang.String r11 = "no descriptor for type constructor of "
            r10.append(r11)
            r10.append(r8)
            java.lang.String r8 = r10.toString()
            r9.<init>(r8)
            throw r9
        L_0x01aa:
            r8 = move-exception
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: gm.f.d(kotlin.reflect.jvm.internal.impl.types.g0, gm.o, gm.c0, gm.a0, gm.l, cl.n):java.lang.Object");
    }

    public static /* synthetic */ Object e(g0 g0Var, o oVar, c0 c0Var, a0 a0Var, l lVar, n<Object, Object, Object, Unit> nVar, int i10, Object obj) {
        if ((i10 & 32) != 0) {
            nVar = jn.e.b();
        }
        return d(g0Var, oVar, c0Var, a0Var, lVar, nVar);
    }
}
