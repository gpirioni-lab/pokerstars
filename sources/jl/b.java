package jl;

import kotlin.reflect.d;
import kotlin.reflect.e;
import kotlin.reflect.jvm.internal.x;
import kotlin.reflect.p;
import org.jetbrains.annotations.NotNull;

public final class b {
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v7, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v5, resolved type: kotlin.reflect.p} */
    /* JADX WARNING: Multi-variable type inference failed */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final kotlin.reflect.d<?> a(@org.jetbrains.annotations.NotNull kotlin.reflect.e r5) {
        /*
            boolean r0 = r5 instanceof kotlin.reflect.d
            if (r0 == 0) goto L_0x0007
            kotlin.reflect.d r5 = (kotlin.reflect.d) r5
            goto L_0x0069
        L_0x0007:
            boolean r0 = r5 instanceof kotlin.reflect.q
            if (r0 == 0) goto L_0x006a
            kotlin.reflect.q r5 = (kotlin.reflect.q) r5
            java.util.List r5 = r5.getUpperBounds()
            java.util.Iterator r0 = r5.iterator()
        L_0x0015:
            boolean r1 = r0.hasNext()
            r2 = 0
            if (r1 == 0) goto L_0x0050
            java.lang.Object r1 = r0.next()
            r3 = r1
            kotlin.reflect.p r3 = (kotlin.reflect.p) r3
            kotlin.reflect.jvm.internal.u r3 = (kotlin.reflect.jvm.internal.u) r3
            kotlin.reflect.jvm.internal.impl.types.g0 r3 = r3.m()
            kotlin.reflect.jvm.internal.impl.types.f1 r3 = r3.K0()
            pl.h r3 = r3.n()
            boolean r4 = r3 instanceof pl.e
            if (r4 == 0) goto L_0x0038
            r2 = r3
            pl.e r2 = (pl.e) r2
        L_0x0038:
            if (r2 == 0) goto L_0x004c
            pl.f r3 = r2.getKind()
            pl.f r4 = pl.f.INTERFACE
            if (r3 == r4) goto L_0x004c
            pl.f r2 = r2.getKind()
            pl.f r3 = pl.f.ANNOTATION_CLASS
            if (r2 == r3) goto L_0x004c
            r2 = 1
            goto L_0x004d
        L_0x004c:
            r2 = 0
        L_0x004d:
            if (r2 == 0) goto L_0x0015
            r2 = r1
        L_0x0050:
            kotlin.reflect.p r2 = (kotlin.reflect.p) r2
            if (r2 != 0) goto L_0x005b
            java.lang.Object r5 = kotlin.collections.z.j0(r5)
            r2 = r5
            kotlin.reflect.p r2 = (kotlin.reflect.p) r2
        L_0x005b:
            if (r2 == 0) goto L_0x0063
            kotlin.reflect.d r5 = b(r2)
            if (r5 != 0) goto L_0x0069
        L_0x0063:
            java.lang.Class<java.lang.Object> r5 = java.lang.Object.class
            kotlin.reflect.d r5 = kotlin.jvm.internal.n0.b(r5)
        L_0x0069:
            return r5
        L_0x006a:
            kotlin.reflect.jvm.internal.x r0 = new kotlin.reflect.jvm.internal.x
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Cannot calculate JVM erasure for type: "
            r1.append(r2)
            r1.append(r5)
            java.lang.String r5 = r1.toString()
            r0.<init>(r5)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: jl.b.a(kotlin.reflect.e):kotlin.reflect.d");
    }

    @NotNull
    public static final d<?> b(@NotNull p pVar) {
        d<?> a10;
        e c10 = pVar.c();
        if (c10 != null && (a10 = a(c10)) != null) {
            return a10;
        }
        throw new x("Cannot calculate JVM erasure for type: " + pVar);
    }
}
