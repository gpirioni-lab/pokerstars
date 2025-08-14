package jl;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import kotlin.reflect.h;
import kotlin.reflect.jvm.internal.KPropertyImpl;
import kotlin.reflect.jvm.internal.g0;
import kotlin.reflect.jvm.internal.u;
import kotlin.reflect.l;
import kotlin.reflect.p;
import kotlin.reflect.v;
import org.jetbrains.annotations.NotNull;

public final class c {
    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0007, code lost:
        r2 = r2.x();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final <T> java.lang.reflect.Constructor<T> a(@org.jetbrains.annotations.NotNull kotlin.reflect.g<? extends T> r2) {
        /*
            kotlin.reflect.jvm.internal.KCallableImpl r2 = kotlin.reflect.jvm.internal.g0.b(r2)
            r0 = 0
            if (r2 == 0) goto L_0x0012
            kl.e r2 = r2.x()
            if (r2 == 0) goto L_0x0012
            java.lang.reflect.Member r2 = r2.a()
            goto L_0x0013
        L_0x0012:
            r2 = r0
        L_0x0013:
            boolean r1 = r2 instanceof java.lang.reflect.Constructor
            if (r1 == 0) goto L_0x001a
            r0 = r2
            java.lang.reflect.Constructor r0 = (java.lang.reflect.Constructor) r0
        L_0x001a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: jl.c.a(kotlin.reflect.g):java.lang.reflect.Constructor");
    }

    public static final Field b(@NotNull l<?> lVar) {
        KPropertyImpl<?> d10 = g0.d(lVar);
        if (d10 != null) {
            return d10.I();
        }
        return null;
    }

    public static final Method c(@NotNull l<?> lVar) {
        return d(lVar.d());
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0007, code lost:
        r2 = r2.x();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.reflect.Method d(@org.jetbrains.annotations.NotNull kotlin.reflect.g<?> r2) {
        /*
            kotlin.reflect.jvm.internal.KCallableImpl r2 = kotlin.reflect.jvm.internal.g0.b(r2)
            r0 = 0
            if (r2 == 0) goto L_0x0012
            kl.e r2 = r2.x()
            if (r2 == 0) goto L_0x0012
            java.lang.reflect.Member r2 = r2.a()
            goto L_0x0013
        L_0x0012:
            r2 = r0
        L_0x0013:
            boolean r1 = r2 instanceof java.lang.reflect.Method
            if (r1 == 0) goto L_0x001a
            r0 = r2
            java.lang.reflect.Method r0 = (java.lang.reflect.Method) r0
        L_0x001a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: jl.c.d(kotlin.reflect.g):java.lang.reflect.Method");
    }

    public static final Method e(@NotNull h<?> hVar) {
        return d(hVar.g());
    }

    @NotNull
    public static final Type f(@NotNull p pVar) {
        Type f10 = ((u) pVar).f();
        return f10 == null ? v.f(pVar) : f10;
    }
}
