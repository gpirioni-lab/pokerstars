package com.plaid.internal;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.k0;
import ln.m0;
import org.jetbrains.annotations.NotNull;

public final class v4 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final v4 f23429a = new v4();

    @f(c = "com.plaid.internal.workflow.network.ExponentialBackoffRetry", f = "ExponentialBackoffRetry.kt", l = {22, 24}, m = "doNetworkCallWithRetries$link_sdk_release")
    public static final class a<T> extends d {

        /* renamed from: a  reason: collision with root package name */
        public Object f23430a;

        /* renamed from: b  reason: collision with root package name */
        public Object f23431b;

        /* renamed from: c  reason: collision with root package name */
        public Object f23432c;

        /* renamed from: d  reason: collision with root package name */
        public /* synthetic */ Object f23433d;

        /* renamed from: e  reason: collision with root package name */
        public final /* synthetic */ v4 f23434e;

        /* renamed from: f  reason: collision with root package name */
        public int f23435f;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(v4 v4Var, kotlin.coroutines.d<? super a> dVar) {
            super(dVar);
            this.f23434e = v4Var;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f23433d = obj;
            this.f23435f |= Integer.MIN_VALUE;
            return this.f23434e.a((Function1) null, this);
        }
    }

    @f(c = "com.plaid.internal.workflow.network.ExponentialBackoffRetry$doNetworkCallWithRetries$2", f = "ExponentialBackoffRetry.kt", l = {32, 33}, m = "invokeSuspend")
    public static final class b extends l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        public Object f23436a;

        /* renamed from: b  reason: collision with root package name */
        public int f23437b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ k0 f23438c;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ kotlin.jvm.internal.m0<m9<T, Object>> f23439d;

        /* renamed from: e  reason: collision with root package name */
        public final /* synthetic */ Function1<kotlin.coroutines.d<? super m9<? extends T, ? extends Object>>, Object> f23440e;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(k0 k0Var, kotlin.jvm.internal.m0<m9<T, Object>> m0Var, Function1<? super kotlin.coroutines.d<? super m9<? extends T, ? extends Object>>, ? extends Object> function1, kotlin.coroutines.d<? super b> dVar) {
            super(2, dVar);
            this.f23438c = k0Var;
            this.f23439d = m0Var;
            this.f23440e = function1;
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new b(this.f23438c, this.f23439d, this.f23440e, dVar);
        }

        public Object invoke(Object obj, Object obj2) {
            m0 m0Var = (m0) obj;
            return new b(this.f23438c, this.f23439d, this.f23440e, (kotlin.coroutines.d) obj2).invokeSuspend(Unit.f39065a);
        }

        /* JADX WARNING: Removed duplicated region for block: B:17:0x0052  */
        /* JADX WARNING: Removed duplicated region for block: B:18:0x0054  */
        /* JADX WARNING: Removed duplicated region for block: B:20:0x0057  */
        /* JADX WARNING: Removed duplicated region for block: B:25:0x0091 A[RETURN] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r9) {
            /*
                r8 = this;
                java.lang.Object r0 = vk.d.f()
                int r1 = r8.f23437b
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L_0x0026
                if (r1 == r3) goto L_0x0021
                if (r1 != r2) goto L_0x0019
                java.lang.Object r1 = r8.f23436a
                kotlin.jvm.internal.m0 r1 = (kotlin.jvm.internal.m0) r1
                sk.u.b(r9)
                r4 = r9
                r9 = r8
                goto L_0x0092
            L_0x0019:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r0)
                throw r9
            L_0x0021:
                sk.u.b(r9)
                r9 = r8
                goto L_0x0083
            L_0x0026:
                sk.u.b(r9)
                r9 = r8
            L_0x002a:
                kotlin.jvm.internal.k0 r1 = r9.f23438c
                int r1 = r1.f39146a
                r4 = 4
                if (r1 >= r4) goto L_0x009c
                kotlin.jvm.internal.m0<com.plaid.internal.m9<T, java.lang.Object>> r1 = r9.f23439d
                T r1 = r1.f39149a
                com.plaid.internal.m9 r1 = (com.plaid.internal.m9) r1
                boolean r1 = r1.a()
                if (r1 == 0) goto L_0x009c
                kotlin.jvm.internal.m0<com.plaid.internal.m9<T, java.lang.Object>> r1 = r9.f23439d
                T r1 = r1.f39149a
                com.plaid.internal.m9 r1 = (com.plaid.internal.m9) r1
                r1.getClass()
                boolean r4 = r1 instanceof com.plaid.internal.m9.a
                if (r4 == 0) goto L_0x0054
                com.plaid.internal.m9$a r1 = (com.plaid.internal.m9.a) r1
                int r1 = r1.f22819b
                r4 = 400(0x190, float:5.6E-43)
                if (r1 != r4) goto L_0x0054
                r1 = 1
                goto L_0x0055
            L_0x0054:
                r1 = 0
            L_0x0055:
                if (r1 != 0) goto L_0x009c
                kotlin.jvm.internal.k0 r1 = r9.f23438c
                int r1 = r1.f39146a
                double r4 = (double) r1
                r6 = 4611686018427387904(0x4000000000000000, double:2.0)
                double r4 = java.lang.Math.pow(r6, r4)
                long r4 = (long) r4
                r1 = 1000(0x3e8, float:1.401E-42)
                long r6 = (long) r1
                long r4 = r4 * r6
                kotlin.random.c$a r1 = kotlin.random.c.f39167a
                r6 = 0
                long r6 = r1.g(r6, r4)
                long r6 = r6 + r4
                r4 = 32000(0x7d00, double:1.581E-319)
                long r4 = java.lang.Math.min(r6, r4)
                r1 = 0
                r9.f23436a = r1
                r9.f23437b = r3
                java.lang.Object r1 = ln.w0.a(r4, r9)
                if (r1 != r0) goto L_0x0083
                return r0
            L_0x0083:
                kotlin.jvm.internal.m0<com.plaid.internal.m9<T, java.lang.Object>> r1 = r9.f23439d
                kotlin.jvm.functions.Function1<kotlin.coroutines.d<? super com.plaid.internal.m9<? extends T, ? extends java.lang.Object>>, java.lang.Object> r4 = r9.f23440e
                r9.f23436a = r1
                r9.f23437b = r2
                java.lang.Object r4 = r4.invoke(r9)
                if (r4 != r0) goto L_0x0092
                return r0
            L_0x0092:
                r1.f39149a = r4
                kotlin.jvm.internal.k0 r1 = r9.f23438c
                int r4 = r1.f39146a
                int r4 = r4 + r3
                r1.f39146a = r4
                goto L_0x002a
            L_0x009c:
                kotlin.Unit r9 = kotlin.Unit.f39065a
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.plaid.internal.v4.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x004b  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0086 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0087  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final <T> java.lang.Object a(@org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super kotlin.coroutines.d<? super com.plaid.internal.m9<? extends T, ? extends java.lang.Object>>, ? extends java.lang.Object> r9, @org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super com.plaid.internal.m9<? extends T, ? extends java.lang.Object>> r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof com.plaid.internal.v4.a
            if (r0 == 0) goto L_0x0013
            r0 = r10
            com.plaid.internal.v4$a r0 = (com.plaid.internal.v4.a) r0
            int r1 = r0.f23435f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f23435f = r1
            goto L_0x0018
        L_0x0013:
            com.plaid.internal.v4$a r0 = new com.plaid.internal.v4$a
            r0.<init>(r8, r10)
        L_0x0018:
            java.lang.Object r10 = r0.f23433d
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f23435f
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L_0x004b
            if (r2 == r4) goto L_0x0038
            if (r2 != r3) goto L_0x0030
            java.lang.Object r9 = r0.f23430a
            kotlin.jvm.internal.m0 r9 = (kotlin.jvm.internal.m0) r9
            sk.u.b(r10)
            goto L_0x0088
        L_0x0030:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L_0x0038:
            java.lang.Object r9 = r0.f23432c
            kotlin.jvm.internal.m0 r9 = (kotlin.jvm.internal.m0) r9
            java.lang.Object r2 = r0.f23431b
            kotlin.jvm.internal.m0 r2 = (kotlin.jvm.internal.m0) r2
            java.lang.Object r4 = r0.f23430a
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
            sk.u.b(r10)
            r7 = r2
            r2 = r10
            r10 = r7
            goto L_0x0067
        L_0x004b:
            sk.u.b(r10)
            kotlin.jvm.internal.m0 r10 = new kotlin.jvm.internal.m0
            r10.<init>()
            r0.f23430a = r9
            r0.f23431b = r10
            r0.f23432c = r10
            r0.f23435f = r4
            r4 = r9
            com.plaid.internal.l8$g r4 = (com.plaid.internal.l8.g) r4
            java.lang.Object r9 = r4.invoke(r0)
            if (r9 != r1) goto L_0x0065
            return r1
        L_0x0065:
            r2 = r9
            r9 = r10
        L_0x0067:
            r9.f39149a = r2
            kotlin.jvm.internal.k0 r9 = new kotlin.jvm.internal.k0
            r9.<init>()
            ln.j0 r2 = ln.c1.b()
            com.plaid.internal.v4$b r5 = new com.plaid.internal.v4$b
            r6 = 0
            r5.<init>(r9, r10, r4, r6)
            r0.f23430a = r10
            r0.f23431b = r6
            r0.f23432c = r6
            r0.f23435f = r3
            java.lang.Object r9 = ln.i.g(r2, r5, r0)
            if (r9 != r1) goto L_0x0087
            return r1
        L_0x0087:
            r9 = r10
        L_0x0088:
            T r9 = r9.f39149a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.plaid.internal.v4.a(kotlin.jvm.functions.Function1, kotlin.coroutines.d):java.lang.Object");
    }
}
