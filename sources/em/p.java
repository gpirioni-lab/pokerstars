package em;

import kotlin.jvm.internal.Intrinsics;
import nm.c;
import org.jetbrains.annotations.NotNull;

public final class p {
    private static final boolean a(r rVar) {
        d dVar;
        c f10;
        b0 b0Var = (b0) z.J0(rVar.h());
        j jVar = null;
        if (b0Var != null) {
            dVar = b0Var.getType();
        } else {
            dVar = null;
        }
        if (dVar instanceof j) {
            jVar = (j) dVar;
        }
        if (jVar == null) {
            return false;
        }
        i c10 = jVar.c();
        if (!(c10 instanceof g) || (f10 = ((g) c10).f()) == null || !Intrinsics.a(f10.b(), "java.lang.Object")) {
            return false;
        }
        return true;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0039, code lost:
        if (r0.equals("toString") != false) goto L_0x003b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0022, code lost:
        if (r0.equals("hashCode") == false) goto L_0x0044;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static final boolean b(em.r r3) {
        /*
            nm.f r0 = r3.getName()
            java.lang.String r0 = r0.c()
            int r1 = r0.hashCode()
            r2 = -1776922004(0xffffffff9616526c, float:-1.2142911E-25)
            if (r1 == r2) goto L_0x0033
            r2 = -1295482945(0xffffffffb2c87fbf, float:-2.3341157E-8)
            if (r1 == r2) goto L_0x0025
            r2 = 147696667(0x8cdac1b, float:1.23784505E-33)
            if (r1 == r2) goto L_0x001c
            goto L_0x0044
        L_0x001c:
            java.lang.String r1 = "hashCode"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x003b
            goto L_0x0044
        L_0x0025:
            java.lang.String r1 = "equals"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x002e
            goto L_0x0044
        L_0x002e:
            boolean r3 = a(r3)
            goto L_0x0045
        L_0x0033:
            java.lang.String r1 = "toString"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0044
        L_0x003b:
            java.util.List r3 = r3.h()
            boolean r3 = r3.isEmpty()
            goto L_0x0045
        L_0x0044:
            r3 = 0
        L_0x0045:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: em.p.b(em.r):boolean");
    }

    public static final boolean c(@NotNull q qVar) {
        return qVar.N().I() && (qVar instanceof r) && b((r) qVar);
    }
}
