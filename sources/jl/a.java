package jl;

public final class a {
    /* JADX WARNING: Removed duplicated region for block: B:29:0x0058 A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final boolean a(@org.jetbrains.annotations.NotNull kotlin.reflect.c<?> r5) {
        /*
            boolean r0 = r5 instanceof kotlin.reflect.h
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L_0x0036
            r0 = r5
            kotlin.reflect.l r0 = (kotlin.reflect.l) r0
            java.lang.reflect.Field r3 = jl.c.b(r0)
            if (r3 == 0) goto L_0x0014
            boolean r3 = r3.isAccessible()
            goto L_0x0015
        L_0x0014:
            r3 = 1
        L_0x0015:
            if (r3 == 0) goto L_0x00f8
            java.lang.reflect.Method r0 = jl.c.c(r0)
            if (r0 == 0) goto L_0x0022
            boolean r0 = r0.isAccessible()
            goto L_0x0023
        L_0x0022:
            r0 = 1
        L_0x0023:
            if (r0 == 0) goto L_0x00f8
            kotlin.reflect.h r5 = (kotlin.reflect.h) r5
            java.lang.reflect.Method r5 = jl.c.e(r5)
            if (r5 == 0) goto L_0x0032
            boolean r5 = r5.isAccessible()
            goto L_0x0033
        L_0x0032:
            r5 = 1
        L_0x0033:
            if (r5 == 0) goto L_0x00f8
            goto L_0x0058
        L_0x0036:
            boolean r0 = r5 instanceof kotlin.reflect.l
            if (r0 == 0) goto L_0x005b
            kotlin.reflect.l r5 = (kotlin.reflect.l) r5
            java.lang.reflect.Field r0 = jl.c.b(r5)
            if (r0 == 0) goto L_0x0047
            boolean r0 = r0.isAccessible()
            goto L_0x0048
        L_0x0047:
            r0 = 1
        L_0x0048:
            if (r0 == 0) goto L_0x00f8
            java.lang.reflect.Method r5 = jl.c.c(r5)
            if (r5 == 0) goto L_0x0055
            boolean r5 = r5.isAccessible()
            goto L_0x0056
        L_0x0055:
            r5 = 1
        L_0x0056:
            if (r5 == 0) goto L_0x00f8
        L_0x0058:
            r1 = 1
            goto L_0x00f8
        L_0x005b:
            boolean r0 = r5 instanceof kotlin.reflect.l.b
            if (r0 == 0) goto L_0x0085
            r0 = r5
            kotlin.reflect.l$b r0 = (kotlin.reflect.l.b) r0
            kotlin.reflect.l r0 = r0.j()
            java.lang.reflect.Field r0 = jl.c.b(r0)
            if (r0 == 0) goto L_0x0071
            boolean r0 = r0.isAccessible()
            goto L_0x0072
        L_0x0071:
            r0 = 1
        L_0x0072:
            if (r0 == 0) goto L_0x00f8
            kotlin.reflect.g r5 = (kotlin.reflect.g) r5
            java.lang.reflect.Method r5 = jl.c.d(r5)
            if (r5 == 0) goto L_0x0081
            boolean r5 = r5.isAccessible()
            goto L_0x0082
        L_0x0081:
            r5 = 1
        L_0x0082:
            if (r5 == 0) goto L_0x00f8
            goto L_0x0058
        L_0x0085:
            boolean r0 = r5 instanceof kotlin.reflect.h.a
            if (r0 == 0) goto L_0x00af
            r0 = r5
            kotlin.reflect.h$a r0 = (kotlin.reflect.h.a) r0
            kotlin.reflect.l r0 = r0.j()
            java.lang.reflect.Field r0 = jl.c.b(r0)
            if (r0 == 0) goto L_0x009b
            boolean r0 = r0.isAccessible()
            goto L_0x009c
        L_0x009b:
            r0 = 1
        L_0x009c:
            if (r0 == 0) goto L_0x00f8
            kotlin.reflect.g r5 = (kotlin.reflect.g) r5
            java.lang.reflect.Method r5 = jl.c.d(r5)
            if (r5 == 0) goto L_0x00ab
            boolean r5 = r5.isAccessible()
            goto L_0x00ac
        L_0x00ab:
            r5 = 1
        L_0x00ac:
            if (r5 == 0) goto L_0x00f8
            goto L_0x0058
        L_0x00af:
            boolean r0 = r5 instanceof kotlin.reflect.g
            if (r0 == 0) goto L_0x00f9
            r0 = r5
            kotlin.reflect.g r0 = (kotlin.reflect.g) r0
            java.lang.reflect.Method r3 = jl.c.d(r0)
            if (r3 == 0) goto L_0x00c1
            boolean r3 = r3.isAccessible()
            goto L_0x00c2
        L_0x00c1:
            r3 = 1
        L_0x00c2:
            if (r3 == 0) goto L_0x00f8
            kotlin.reflect.jvm.internal.KCallableImpl r5 = kotlin.reflect.jvm.internal.g0.b(r5)
            r3 = 0
            if (r5 == 0) goto L_0x00d6
            kl.e r5 = r5.z()
            if (r5 == 0) goto L_0x00d6
            java.lang.reflect.Member r5 = r5.a()
            goto L_0x00d7
        L_0x00d6:
            r5 = r3
        L_0x00d7:
            boolean r4 = r5 instanceof java.lang.reflect.AccessibleObject
            if (r4 == 0) goto L_0x00de
            r3 = r5
            java.lang.reflect.AccessibleObject r3 = (java.lang.reflect.AccessibleObject) r3
        L_0x00de:
            if (r3 == 0) goto L_0x00e5
            boolean r5 = r3.isAccessible()
            goto L_0x00e6
        L_0x00e5:
            r5 = 1
        L_0x00e6:
            if (r5 == 0) goto L_0x00f8
            java.lang.reflect.Constructor r5 = jl.c.a(r0)
            if (r5 == 0) goto L_0x00f3
            boolean r5 = r5.isAccessible()
            goto L_0x00f4
        L_0x00f3:
            r5 = 1
        L_0x00f4:
            if (r5 == 0) goto L_0x00f8
            goto L_0x0058
        L_0x00f8:
            return r1
        L_0x00f9:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Unknown callable: "
            r1.append(r2)
            r1.append(r5)
            java.lang.String r2 = " ("
            r1.append(r2)
            java.lang.Class r5 = r5.getClass()
            r1.append(r5)
            r5 = 41
            r1.append(r5)
            java.lang.String r5 = r1.toString()
            r0.<init>(r5)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: jl.a.a(kotlin.reflect.c):boolean");
    }
}
