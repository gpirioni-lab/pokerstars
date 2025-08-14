package kotlin.reflect.jvm.internal.impl.types.error;

import kotlin.reflect.jvm.internal.impl.types.checker.g;
import kotlin.reflect.jvm.internal.impl.types.m1;
import kotlin.reflect.jvm.internal.impl.types.o1;
import org.jetbrains.annotations.NotNull;
import pl.e;
import rl.h;

public final class a extends h {
    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public a(@org.jetbrains.annotations.NotNull nm.f r21) {
        /*
            r20 = this;
            r9 = r20
            kotlin.reflect.jvm.internal.impl.types.error.k r10 = kotlin.reflect.jvm.internal.impl.types.error.k.f43020a
            pl.h0 r1 = r10.i()
            pl.e0 r3 = pl.e0.OPEN
            pl.f r4 = pl.f.CLASS
            java.util.List r5 = kotlin.collections.r.j()
            pl.a1 r11 = pl.a1.f45488a
            bn.n r8 = bn.f.f41416e
            r7 = 0
            r0 = r20
            r2 = r21
            r6 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            kotlin.reflect.jvm.internal.impl.descriptors.annotations.g$a r0 = kotlin.reflect.jvm.internal.impl.descriptors.annotations.g.W
            kotlin.reflect.jvm.internal.impl.descriptors.annotations.g r0 = r0.b()
            r1 = 1
            rl.f r0 = rl.f.l1(r9, r0, r1, r11)
            java.util.List r2 = kotlin.collections.r.j()
            pl.u r3 = pl.t.f45537d
            r0.o1(r2, r3)
            kotlin.reflect.jvm.internal.impl.types.error.g r2 = kotlin.reflect.jvm.internal.impl.types.error.g.SCOPE_FOR_ERROR_CLASS
            r3 = 2
            java.lang.String[] r3 = new java.lang.String[r3]
            nm.f r4 = r0.getName()
            java.lang.String r4 = r4.toString()
            r5 = 0
            r3[r5] = r4
            java.lang.String r4 = ""
            r3[r1] = r4
            kotlin.reflect.jvm.internal.impl.types.error.f r1 = kotlin.reflect.jvm.internal.impl.types.error.k.b(r2, r3)
            kotlin.reflect.jvm.internal.impl.types.error.h r2 = new kotlin.reflect.jvm.internal.impl.types.error.h
            kotlin.reflect.jvm.internal.impl.types.error.j r14 = kotlin.reflect.jvm.internal.impl.types.error.j.ERROR_CLASS
            java.lang.String[] r3 = new java.lang.String[r5]
            kotlin.reflect.jvm.internal.impl.types.error.i r12 = r10.e(r14, r3)
            java.lang.String[] r3 = new java.lang.String[r5]
            r15 = 0
            r16 = 0
            r18 = 24
            r19 = 0
            r11 = r2
            r13 = r1
            r17 = r3
            r11.<init>(r12, r13, r14, r15, r16, r17, r18, r19)
            r0.e1(r2)
            java.util.Set r2 = kotlin.collections.s0.d(r0)
            r9.I0(r1, r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.types.error.a.<init>(nm.f):void");
    }

    @NotNull
    /* renamed from: H0 */
    public e c(@NotNull o1 o1Var) {
        return this;
    }

    @NotNull
    public kotlin.reflect.jvm.internal.impl.resolve.scopes.h f0(@NotNull m1 m1Var, @NotNull g gVar) {
        return k.b(g.SCOPE_FOR_ERROR_CLASS, getName().toString(), m1Var.toString());
    }

    @NotNull
    public String toString() {
        return getName().c();
    }
}
