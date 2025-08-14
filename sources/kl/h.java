package kl;

import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.List;
import kotlin.ranges.IntRange;
import kotlin.reflect.jvm.internal.g0;
import org.jetbrains.annotations.NotNull;

public final class h<M extends Member> implements e<M> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final e<M> f42468a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f42469b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final a f42470c;

    private static final class a {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final IntRange f42471a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final Method[] f42472b;

        /* renamed from: c  reason: collision with root package name */
        private final Method f42473c;

        public a(@NotNull IntRange intRange, @NotNull Method[] methodArr, Method method) {
            this.f42471a = intRange;
            this.f42472b = methodArr;
            this.f42473c = method;
        }

        @NotNull
        public final IntRange a() {
            return this.f42471a;
        }

        @NotNull
        public final Method[] b() {
            return this.f42472b;
        }

        public final Method c() {
            return this.f42473c;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x003b, code lost:
        if ((r12 instanceof kl.d) != false) goto L_0x0056;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public h(@org.jetbrains.annotations.NotNull pl.b r11, @org.jetbrains.annotations.NotNull kl.e<? extends M> r12, boolean r13) {
        /*
            r10 = this;
            r10.<init>()
            r10.f42468a = r12
            r10.f42469b = r13
            kotlin.reflect.jvm.internal.impl.types.g0 r13 = r11.getReturnType()
            java.lang.Class r13 = kl.i.h(r13)
            r0 = 0
            if (r13 == 0) goto L_0x0017
            java.lang.reflect.Method r13 = kl.i.d(r13, r11)
            goto L_0x0018
        L_0x0017:
            r13 = r0
        L_0x0018:
            boolean r1 = pm.g.a(r11)
            r2 = 0
            if (r1 == 0) goto L_0x002e
            kl.h$a r11 = new kl.h$a
            kotlin.ranges.IntRange$a r12 = kotlin.ranges.IntRange.f39170e
            kotlin.ranges.IntRange r12 = r12.a()
            java.lang.reflect.Method[] r0 = new java.lang.reflect.Method[r2]
            r11.<init>(r12, r0, r13)
            goto L_0x012d
        L_0x002e:
            boolean r1 = r12 instanceof kl.f.h.c
            r3 = -1
            r4 = 1
            if (r1 == 0) goto L_0x0035
            goto L_0x0056
        L_0x0035:
            boolean r1 = r11 instanceof pl.l
            if (r1 == 0) goto L_0x003e
            boolean r12 = r12 instanceof kl.d
            if (r12 == 0) goto L_0x0055
            goto L_0x0056
        L_0x003e:
            pl.x0 r1 = r11.I()
            if (r1 == 0) goto L_0x0055
            boolean r12 = r12 instanceof kl.d
            if (r12 != 0) goto L_0x0055
            pl.m r12 = r11.b()
            boolean r12 = pm.g.b(r12)
            if (r12 == 0) goto L_0x0053
            goto L_0x0055
        L_0x0053:
            r3 = 1
            goto L_0x0056
        L_0x0055:
            r3 = 0
        L_0x0056:
            java.util.ArrayList r12 = new java.util.ArrayList
            r12.<init>()
            pl.x0 r1 = r11.L()
            if (r1 == 0) goto L_0x0066
            kotlin.reflect.jvm.internal.impl.types.g0 r1 = r1.getType()
            goto L_0x0067
        L_0x0066:
            r1 = r0
        L_0x0067:
            if (r1 == 0) goto L_0x006d
            r12.add(r1)
            goto L_0x00a3
        L_0x006d:
            boolean r1 = r11 instanceof pl.l
            if (r1 == 0) goto L_0x008c
            r1 = r11
            pl.l r1 = (pl.l) r1
            pl.e r1 = r1.b0()
            boolean r5 = r1.y()
            if (r5 == 0) goto L_0x00a3
            pl.m r1 = r1.b()
            pl.e r1 = (pl.e) r1
            kotlin.reflect.jvm.internal.impl.types.o0 r1 = r1.n()
            r12.add(r1)
            goto L_0x00a3
        L_0x008c:
            pl.m r1 = r11.b()
            boolean r5 = r1 instanceof pl.e
            if (r5 == 0) goto L_0x00a3
            boolean r5 = pm.g.b(r1)
            if (r5 == 0) goto L_0x00a3
            pl.e r1 = (pl.e) r1
            kotlin.reflect.jvm.internal.impl.types.o0 r1 = r1.n()
            r12.add(r1)
        L_0x00a3:
            java.util.List r1 = r11.h()
            java.util.Iterator r1 = r1.iterator()
        L_0x00ab:
            boolean r5 = r1.hasNext()
            if (r5 == 0) goto L_0x00bf
            java.lang.Object r5 = r1.next()
            pl.j1 r5 = (pl.j1) r5
            kotlin.reflect.jvm.internal.impl.types.g0 r5 = r5.getType()
            r12.add(r5)
            goto L_0x00ab
        L_0x00bf:
            boolean r1 = r10.f42469b
            if (r1 == 0) goto L_0x00ce
            int r1 = r12.size()
            int r1 = r1 + 32
            int r1 = r1 - r4
            int r1 = r1 / 32
            int r1 = r1 + r4
            goto L_0x00cf
        L_0x00ce:
            r1 = 0
        L_0x00cf:
            boolean r5 = r11 instanceof pl.y
            if (r5 == 0) goto L_0x00de
            r5 = r11
            pl.y r5 = (pl.y) r5
            boolean r5 = r5.isSuspend()
            if (r5 == 0) goto L_0x00de
            r5 = 1
            goto L_0x00df
        L_0x00de:
            r5 = 0
        L_0x00df:
            int r1 = r1 + r5
            int r5 = r12.size()
            int r5 = r5 + r3
            int r5 = r5 + r1
            int r1 = kl.g.a(r10)
            if (r1 != r5) goto L_0x0130
            int r1 = java.lang.Math.max(r3, r2)
            int r6 = r12.size()
            int r6 = r6 + r3
            kotlin.ranges.IntRange r1 = hl.m.r(r1, r6)
            java.lang.reflect.Method[] r6 = new java.lang.reflect.Method[r5]
            r7 = 0
        L_0x00fc:
            if (r7 >= r5) goto L_0x0128
            int r8 = r1.d()
            int r9 = r1.e()
            if (r7 > r9) goto L_0x010c
            if (r8 > r7) goto L_0x010c
            r8 = 1
            goto L_0x010d
        L_0x010c:
            r8 = 0
        L_0x010d:
            if (r8 == 0) goto L_0x0122
            int r8 = r7 - r3
            java.lang.Object r8 = r12.get(r8)
            kotlin.reflect.jvm.internal.impl.types.g0 r8 = (kotlin.reflect.jvm.internal.impl.types.g0) r8
            java.lang.Class r8 = kl.i.h(r8)
            if (r8 == 0) goto L_0x0122
            java.lang.reflect.Method r8 = kl.i.f(r8, r11)
            goto L_0x0123
        L_0x0122:
            r8 = r0
        L_0x0123:
            r6[r7] = r8
            int r7 = r7 + 1
            goto L_0x00fc
        L_0x0128:
            kl.h$a r11 = new kl.h$a
            r11.<init>(r1, r6, r13)
        L_0x012d:
            r10.f42470c = r11
            return
        L_0x0130:
            kotlin.reflect.jvm.internal.x r12 = new kotlin.reflect.jvm.internal.x
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            java.lang.String r0 = "Inconsistent number of parameters in the descriptor and Java reflection object: "
            r13.append(r0)
            int r0 = kl.g.a(r10)
            r13.append(r0)
            java.lang.String r0 = " != "
            r13.append(r0)
            r13.append(r5)
            java.lang.String r0 = "\nCalling: "
            r13.append(r0)
            r13.append(r11)
            java.lang.String r11 = "\nParameter types: "
            r13.append(r11)
            java.util.List r11 = r10.b()
            r13.append(r11)
            java.lang.String r11 = ")\nDefault: "
            r13.append(r11)
            boolean r11 = r10.f42469b
            r13.append(r11)
            java.lang.String r11 = r13.toString()
            r12.<init>(r11)
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: kl.h.<init>(pl.b, kl.e, boolean):void");
    }

    public M a() {
        return this.f42468a.a();
    }

    @NotNull
    public List<Type> b() {
        return this.f42468a.b();
    }

    public Object call(@NotNull Object[] objArr) {
        Object invoke;
        a aVar = this.f42470c;
        IntRange a10 = aVar.a();
        Method[] b10 = aVar.b();
        Method c10 = aVar.c();
        Object[] copyOf = Arrays.copyOf(objArr, objArr.length);
        int d10 = a10.d();
        int e10 = a10.e();
        if (d10 <= e10) {
            while (true) {
                Method method = b10[d10];
                Object obj = objArr[d10];
                if (method != null) {
                    if (obj != null) {
                        obj = method.invoke(obj, new Object[0]);
                    } else {
                        obj = g0.g(method.getReturnType());
                    }
                }
                copyOf[d10] = obj;
                if (d10 == e10) {
                    break;
                }
                d10++;
            }
        }
        Object call = this.f42468a.call(copyOf);
        if (c10 == null || (invoke = c10.invoke((Object) null, new Object[]{call})) == null) {
            return call;
        }
        return invoke;
    }

    @NotNull
    public Type getReturnType() {
        return this.f42468a.getReturnType();
    }
}
