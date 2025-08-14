package kotlin.reflect.jvm.internal.impl.types.checker;

import fn.b;
import kotlin.reflect.jvm.internal.impl.renderer.c;
import kotlin.reflect.jvm.internal.impl.types.f1;
import kotlin.reflect.jvm.internal.impl.types.g0;
import pl.m;

public final class x {
    private static final g0 a(g0 g0Var) {
        return b.a(g0Var).d();
    }

    private static final String b(f1 f1Var) {
        StringBuilder sb2 = new StringBuilder();
        c("type: " + f1Var, sb2);
        c("hashCode: " + f1Var.hashCode(), sb2);
        c("javaClass: " + f1Var.getClass().getCanonicalName(), sb2);
        for (m n10 = f1Var.n(); n10 != null; n10 = n10.b()) {
            c("fqName: " + c.f42799g.q(n10), sb2);
            c("javaClass: " + n10.getClass().getCanonicalName(), sb2);
        }
        return sb2.toString();
    }

    private static final StringBuilder c(String str, StringBuilder sb2) {
        sb2.append(str);
        sb2.append(10);
        return sb2;
    }

    /* JADX WARNING: Removed duplicated region for block: B:22:0x006c  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0085  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x009e  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x00a0  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final kotlin.reflect.jvm.internal.impl.types.g0 d(@org.jetbrains.annotations.NotNull kotlin.reflect.jvm.internal.impl.types.g0 r9, @org.jetbrains.annotations.NotNull kotlin.reflect.jvm.internal.impl.types.g0 r10, @org.jetbrains.annotations.NotNull kotlin.reflect.jvm.internal.impl.types.checker.u r11) {
        /*
            java.util.ArrayDeque r0 = new java.util.ArrayDeque
            r0.<init>()
            kotlin.reflect.jvm.internal.impl.types.checker.r r1 = new kotlin.reflect.jvm.internal.impl.types.checker.r
            r2 = 0
            r1.<init>(r9, r2)
            r0.add(r1)
            kotlin.reflect.jvm.internal.impl.types.f1 r9 = r10.K0()
        L_0x0012:
            boolean r10 = r0.isEmpty()
            if (r10 != 0) goto L_0x0105
            java.lang.Object r10 = r0.poll()
            kotlin.reflect.jvm.internal.impl.types.checker.r r10 = (kotlin.reflect.jvm.internal.impl.types.checker.r) r10
            kotlin.reflect.jvm.internal.impl.types.g0 r1 = r10.b()
            kotlin.reflect.jvm.internal.impl.types.f1 r3 = r1.K0()
            boolean r4 = r11.a(r3, r9)
            if (r4 == 0) goto L_0x00e8
            boolean r0 = r1.L0()
            kotlin.reflect.jvm.internal.impl.types.checker.r r10 = r10.a()
        L_0x0034:
            if (r10 == 0) goto L_0x00a6
            kotlin.reflect.jvm.internal.impl.types.g0 r3 = r10.b()
            java.util.List r4 = r3.I0()
            boolean r5 = r4 instanceof java.util.Collection
            r6 = 1
            r7 = 0
            if (r5 == 0) goto L_0x004c
            boolean r5 = r4.isEmpty()
            if (r5 == 0) goto L_0x004c
        L_0x004a:
            r4 = 0
            goto L_0x006a
        L_0x004c:
            java.util.Iterator r4 = r4.iterator()
        L_0x0050:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L_0x004a
            java.lang.Object r5 = r4.next()
            kotlin.reflect.jvm.internal.impl.types.j1 r5 = (kotlin.reflect.jvm.internal.impl.types.j1) r5
            kotlin.reflect.jvm.internal.impl.types.v1 r5 = r5.b()
            kotlin.reflect.jvm.internal.impl.types.v1 r8 = kotlin.reflect.jvm.internal.impl.types.v1.INVARIANT
            if (r5 == r8) goto L_0x0066
            r5 = 1
            goto L_0x0067
        L_0x0066:
            r5 = 0
        L_0x0067:
            if (r5 == 0) goto L_0x0050
            r4 = 1
        L_0x006a:
            if (r4 == 0) goto L_0x0085
            kotlin.reflect.jvm.internal.impl.types.g1$a r4 = kotlin.reflect.jvm.internal.impl.types.g1.f43063c
            kotlin.reflect.jvm.internal.impl.types.m1 r4 = r4.a(r3)
            kotlin.reflect.jvm.internal.impl.types.m1 r4 = qm.d.f(r4, r7, r6, r2)
            kotlin.reflect.jvm.internal.impl.types.o1 r4 = r4.c()
            kotlin.reflect.jvm.internal.impl.types.v1 r5 = kotlin.reflect.jvm.internal.impl.types.v1.INVARIANT
            kotlin.reflect.jvm.internal.impl.types.g0 r1 = r4.n(r1, r5)
            kotlin.reflect.jvm.internal.impl.types.g0 r1 = a(r1)
            goto L_0x0095
        L_0x0085:
            kotlin.reflect.jvm.internal.impl.types.g1$a r4 = kotlin.reflect.jvm.internal.impl.types.g1.f43063c
            kotlin.reflect.jvm.internal.impl.types.m1 r4 = r4.a(r3)
            kotlin.reflect.jvm.internal.impl.types.o1 r4 = r4.c()
            kotlin.reflect.jvm.internal.impl.types.v1 r5 = kotlin.reflect.jvm.internal.impl.types.v1.INVARIANT
            kotlin.reflect.jvm.internal.impl.types.g0 r1 = r4.n(r1, r5)
        L_0x0095:
            if (r0 != 0) goto L_0x00a0
            boolean r0 = r3.L0()
            if (r0 == 0) goto L_0x009e
            goto L_0x00a0
        L_0x009e:
            r0 = 0
            goto L_0x00a1
        L_0x00a0:
            r0 = 1
        L_0x00a1:
            kotlin.reflect.jvm.internal.impl.types.checker.r r10 = r10.a()
            goto L_0x0034
        L_0x00a6:
            kotlin.reflect.jvm.internal.impl.types.f1 r10 = r1.K0()
            boolean r2 = r11.a(r10, r9)
            if (r2 == 0) goto L_0x00b5
            kotlin.reflect.jvm.internal.impl.types.g0 r9 = kotlin.reflect.jvm.internal.impl.types.r1.p(r1, r0)
            return r9
        L_0x00b5:
            java.lang.AssertionError r0 = new java.lang.AssertionError
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Type constructors should be equals!\nsubstitutedSuperType: "
            r1.append(r2)
            java.lang.String r2 = b(r10)
            r1.append(r2)
            java.lang.String r2 = ", \n\nsupertype: "
            r1.append(r2)
            java.lang.String r2 = b(r9)
            r1.append(r2)
            java.lang.String r2 = " \n"
            r1.append(r2)
            boolean r9 = r11.a(r10, r9)
            r1.append(r9)
            java.lang.String r9 = r1.toString()
            r0.<init>(r9)
            throw r0
        L_0x00e8:
            java.util.Collection r1 = r3.i()
            java.util.Iterator r1 = r1.iterator()
        L_0x00f0:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L_0x0012
            java.lang.Object r3 = r1.next()
            kotlin.reflect.jvm.internal.impl.types.g0 r3 = (kotlin.reflect.jvm.internal.impl.types.g0) r3
            kotlin.reflect.jvm.internal.impl.types.checker.r r4 = new kotlin.reflect.jvm.internal.impl.types.checker.r
            r4.<init>(r3, r10)
            r0.add(r4)
            goto L_0x00f0
        L_0x0105:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.types.checker.x.d(kotlin.reflect.jvm.internal.impl.types.g0, kotlin.reflect.jvm.internal.impl.types.g0, kotlin.reflect.jvm.internal.impl.types.checker.u):kotlin.reflect.jvm.internal.impl.types.g0");
    }
}
