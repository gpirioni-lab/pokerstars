package nl;

import bn.n;
import java.util.Collection;
import nm.c;
import nm.f;
import org.jetbrains.annotations.NotNull;
import pl.e;
import pl.h0;
import ql.b;

public final class a implements b {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final n f44033a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final h0 f44034b;

    public a(@NotNull n nVar, @NotNull h0 h0Var) {
        this.f44033a = nVar;
        this.f44034b = h0Var;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0022, code lost:
        r7 = r7.h();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public pl.e a(@org.jetbrains.annotations.NotNull nm.b r7) {
        /*
            r6 = this;
            boolean r0 = r7.k()
            r1 = 0
            if (r0 != 0) goto L_0x008e
            boolean r0 = r7.l()
            if (r0 == 0) goto L_0x000f
            goto L_0x008e
        L_0x000f:
            nm.c r0 = r7.i()
            java.lang.String r0 = r0.b()
            r2 = 0
            r3 = 2
            java.lang.String r4 = "Function"
            boolean r2 = kotlin.text.s.W(r0, r4, r2, r3, r1)
            if (r2 != 0) goto L_0x0022
            return r1
        L_0x0022:
            nm.c r7 = r7.h()
            nl.b$a r2 = nl.b.Companion
            nl.b$a$a r0 = r2.c(r0, r7)
            if (r0 != 0) goto L_0x002f
            return r1
        L_0x002f:
            nl.b r1 = r0.a()
            int r0 = r0.b()
            pl.h0 r2 = r6.f44034b
            pl.q0 r7 = r2.A(r7)
            java.util.List r7 = r7.g0()
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r7 = r7.iterator()
        L_0x004a:
            boolean r3 = r7.hasNext()
            if (r3 == 0) goto L_0x005c
            java.lang.Object r3 = r7.next()
            boolean r4 = r3 instanceof ml.b
            if (r4 == 0) goto L_0x004a
            r2.add(r3)
            goto L_0x004a
        L_0x005c:
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            java.util.Iterator r3 = r2.iterator()
        L_0x0065:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x0077
            java.lang.Object r4 = r3.next()
            boolean r5 = r4 instanceof ml.f
            if (r5 == 0) goto L_0x0065
            r7.add(r4)
            goto L_0x0065
        L_0x0077:
            java.lang.Object r7 = kotlin.collections.z.j0(r7)
            ml.f r7 = (ml.f) r7
            if (r7 == 0) goto L_0x0080
            goto L_0x0086
        L_0x0080:
            java.lang.Object r7 = kotlin.collections.z.h0(r2)
            ml.b r7 = (ml.b) r7
        L_0x0086:
            kotlin.reflect.jvm.internal.impl.builtins.functions.FunctionClassDescriptor r2 = new kotlin.reflect.jvm.internal.impl.builtins.functions.FunctionClassDescriptor
            bn.n r3 = r6.f44033a
            r2.<init>(r3, r7, r1, r0)
            return r2
        L_0x008e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: nl.a.a(nm.b):pl.e");
    }

    public boolean b(@NotNull c cVar, @NotNull f fVar) {
        String c10 = fVar.c();
        if ((r.R(c10, "Function", false, 2, (Object) null) || r.R(c10, "KFunction", false, 2, (Object) null) || r.R(c10, "SuspendFunction", false, 2, (Object) null) || r.R(c10, "KSuspendFunction", false, 2, (Object) null)) && b.Companion.c(c10, cVar) != null) {
            return true;
        }
        return false;
    }

    @NotNull
    public Collection<e> c(@NotNull c cVar) {
        return t0.e();
    }
}
