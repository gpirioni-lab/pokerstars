package fm;

import dn.i;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.p1;
import org.jetbrains.annotations.NotNull;
import xl.b0;

public final class s {
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x00c8, code lost:
        if (r6 != false) goto L_0x00ca;
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final fm.e a(@org.jetbrains.annotations.NotNull fm.e r6, @org.jetbrains.annotations.NotNull java.util.Collection<fm.e> r7, boolean r8, boolean r9, boolean r10) {
        /*
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r1 = r7.iterator()
        L_0x0009:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x001f
            java.lang.Object r2 = r1.next()
            fm.e r2 = (fm.e) r2
            fm.h r2 = b(r2)
            if (r2 == 0) goto L_0x0009
            r0.add(r2)
            goto L_0x0009
        L_0x001f:
            java.util.Set r0 = kotlin.collections.z.X0(r0)
            fm.h r1 = b(r6)
            fm.h r0 = d(r0, r1, r8)
            if (r0 != 0) goto L_0x0059
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r2 = r7.iterator()
        L_0x0036:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x004c
            java.lang.Object r3 = r2.next()
            fm.e r3 = (fm.e) r3
            fm.h r3 = r3.d()
            if (r3 == 0) goto L_0x0036
            r1.add(r3)
            goto L_0x0036
        L_0x004c:
            java.util.Set r1 = kotlin.collections.z.X0(r1)
            fm.h r2 = r6.d()
            fm.h r1 = d(r1, r2, r8)
            goto L_0x005a
        L_0x0059:
            r1 = r0
        L_0x005a:
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r3 = r7.iterator()
        L_0x0063:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x0079
            java.lang.Object r4 = r3.next()
            fm.e r4 = (fm.e) r4
            fm.f r4 = r4.c()
            if (r4 == 0) goto L_0x0063
            r2.add(r4)
            goto L_0x0063
        L_0x0079:
            java.util.Set r2 = kotlin.collections.z.X0(r2)
            fm.f r3 = fm.f.MUTABLE
            fm.f r4 = fm.f.READ_ONLY
            fm.f r5 = r6.c()
            java.lang.Object r8 = e(r2, r3, r4, r5, r8)
            fm.f r8 = (fm.f) r8
            r2 = 0
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L_0x009f
            if (r10 != 0) goto L_0x009b
            if (r9 == 0) goto L_0x0099
            fm.h r9 = fm.h.NULLABLE
            if (r1 != r9) goto L_0x0099
            goto L_0x009b
        L_0x0099:
            r9 = 0
            goto L_0x009c
        L_0x009b:
            r9 = 1
        L_0x009c:
            if (r9 != 0) goto L_0x009f
            r2 = r1
        L_0x009f:
            fm.h r9 = fm.h.NOT_NULL
            if (r2 != r9) goto L_0x00cc
            boolean r6 = r6.b()
            if (r6 != 0) goto L_0x00ca
            boolean r6 = r7.isEmpty()
            if (r6 == 0) goto L_0x00b1
        L_0x00af:
            r6 = 0
            goto L_0x00c8
        L_0x00b1:
            java.util.Iterator r6 = r7.iterator()
        L_0x00b5:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L_0x00af
            java.lang.Object r7 = r6.next()
            fm.e r7 = (fm.e) r7
            boolean r7 = r7.b()
            if (r7 == 0) goto L_0x00b5
            r6 = 1
        L_0x00c8:
            if (r6 == 0) goto L_0x00cc
        L_0x00ca:
            r6 = 1
            goto L_0x00cd
        L_0x00cc:
            r6 = 0
        L_0x00cd:
            if (r2 == 0) goto L_0x00d2
            if (r0 == r1) goto L_0x00d2
            goto L_0x00d3
        L_0x00d2:
            r3 = 0
        L_0x00d3:
            fm.e r7 = new fm.e
            r7.<init>(r2, r8, r6, r3)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: fm.s.a(fm.e, java.util.Collection, boolean, boolean, boolean):fm.e");
    }

    private static final h b(e eVar) {
        if (eVar.e()) {
            return null;
        }
        return eVar.d();
    }

    public static final boolean c(@NotNull p1 p1Var, @NotNull i iVar) {
        return p1Var.V(iVar, b0.f46777u);
    }

    private static final h d(Set<? extends h> set, h hVar, boolean z10) {
        h hVar2 = h.FORCE_FLEXIBILITY;
        if (hVar == hVar2) {
            return hVar2;
        }
        return (h) e(set, h.NOT_NULL, h.NULLABLE, hVar, z10);
    }

    private static final <T> T e(Set<? extends T> set, T t10, T t11, T t12, boolean z10) {
        Set<? extends T> X0;
        T t13;
        if (z10) {
            if (set.contains(t10)) {
                t13 = t10;
            } else if (set.contains(t11)) {
                t13 = t11;
            } else {
                t13 = null;
            }
            if (Intrinsics.a(t13, t10) && Intrinsics.a(t12, t11)) {
                return null;
            }
            if (t12 == null) {
                return t13;
            }
            return t12;
        }
        if (!(t12 == null || (X0 = z.X0(u0.m(set, t12))) == null)) {
            set = X0;
        }
        return z.I0(set);
    }
}
