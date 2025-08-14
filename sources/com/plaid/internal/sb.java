package com.plaid.internal;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import ln.m0;
import org.jetbrains.annotations.NotNull;
import sk.u;

public final class sb {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final nd f23269a;

    /* renamed from: b  reason: collision with root package name */
    public rb f23270b;

    @f(c = "com.plaid.internal.globalvalues.PlaidClientSideOnlyConfigurationStore", f = "PlaidClientSideOnlyConfigurationStore.kt", l = {24, 25}, m = "read")
    public static final class a extends d {

        /* renamed from: a  reason: collision with root package name */
        public Object f23271a;

        /* renamed from: b  reason: collision with root package name */
        public Object f23272b;

        /* renamed from: c  reason: collision with root package name */
        public /* synthetic */ Object f23273c;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ sb f23274d;

        /* renamed from: e  reason: collision with root package name */
        public int f23275e;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(sb sbVar, kotlin.coroutines.d<? super a> dVar) {
            super(dVar);
            this.f23274d = sbVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f23273c = obj;
            this.f23275e |= Integer.MIN_VALUE;
            return this.f23274d.a(this);
        }
    }

    @f(c = "com.plaid.internal.globalvalues.PlaidClientSideOnlyConfigurationStore", f = "PlaidClientSideOnlyConfigurationStore.kt", l = {81}, m = "storeStatusBarColor")
    public static final class b extends d {

        /* renamed from: a  reason: collision with root package name */
        public /* synthetic */ Object f23276a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ sb f23277b;

        /* renamed from: c  reason: collision with root package name */
        public int f23278c;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(sb sbVar, kotlin.coroutines.d<? super b> dVar) {
            super(dVar);
            this.f23277b = sbVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f23276a = obj;
            this.f23278c |= Integer.MIN_VALUE;
            return this.f23277b.a((String) null, this);
        }
    }

    @f(c = "com.plaid.internal.globalvalues.PlaidClientSideOnlyConfigurationStore$storeStatusBarColor$3$1", f = "PlaidClientSideOnlyConfigurationStore.kt", l = {}, m = "invokeSuspend")
    public static final class c extends l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ sb f23279a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ String f23280b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public c(sb sbVar, String str, kotlin.coroutines.d<? super c> dVar) {
            super(2, dVar);
            this.f23279a = sbVar;
            this.f23280b = str;
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new c(this.f23279a, this.f23280b, dVar);
        }

        public Object invoke(Object obj, Object obj2) {
            m0 m0Var = (m0) obj;
            return new c(this.f23279a, this.f23280b, (kotlin.coroutines.d) obj2).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object unused = d.f();
            u.b(obj);
            this.f23279a.f23269a.a("plaid_status_bar_color", this.f23280b);
            return Unit.f39065a;
        }
    }

    public sb(@NotNull nd ndVar) {
        this.f23269a = ndVar;
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0047  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x007f  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x0081  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0089  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x0099  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x00a8 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x00a9  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0026  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object a(@org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super com.plaid.internal.rb> r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof com.plaid.internal.sb.a
            if (r0 == 0) goto L_0x0013
            r0 = r8
            com.plaid.internal.sb$a r0 = (com.plaid.internal.sb.a) r0
            int r1 = r0.f23275e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f23275e = r1
            goto L_0x0018
        L_0x0013:
            com.plaid.internal.sb$a r0 = new com.plaid.internal.sb$a
            r0.<init>(r7, r8)
        L_0x0018:
            java.lang.Object r8 = r0.f23273c
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f23275e
            r3 = 0
            r4 = 2
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L_0x0047
            if (r2 == r5) goto L_0x003f
            if (r2 != r4) goto L_0x0037
            java.lang.Object r1 = r0.f23272b
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r0 = r0.f23271a
            com.plaid.internal.sb r0 = (com.plaid.internal.sb) r0
            sk.u.b(r8)
            goto L_0x00ac
        L_0x0037:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L_0x003f:
            java.lang.Object r2 = r0.f23271a
            com.plaid.internal.sb r2 = (com.plaid.internal.sb) r2
            sk.u.b(r8)
            goto L_0x0073
        L_0x0047:
            sk.u.b(r8)
            com.plaid.internal.rb r8 = r7.f23270b
            if (r8 == 0) goto L_0x004f
            return r8
        L_0x004f:
            r0.f23271a = r7
            r0.f23275e = r5
            if (r8 != 0) goto L_0x0057
            r2 = r6
            goto L_0x0059
        L_0x0057:
            java.lang.String r2 = r8.f23226b
        L_0x0059:
            if (r2 == 0) goto L_0x0062
            if (r8 != 0) goto L_0x005f
            r8 = r6
            goto L_0x006f
        L_0x005f:
            java.lang.String r8 = r8.f23226b
            goto L_0x006f
        L_0x0062:
            ln.j0 r8 = ln.c1.b()
            com.plaid.internal.ub r2 = new com.plaid.internal.ub
            r2.<init>(r7, r6)
            java.lang.Object r8 = ln.i.g(r8, r2, r0)
        L_0x006f:
            if (r8 != r1) goto L_0x0072
            return r1
        L_0x0072:
            r2 = r7
        L_0x0073:
            java.lang.String r8 = (java.lang.String) r8
            r0.f23271a = r2
            r0.f23272b = r8
            r0.f23275e = r4
            com.plaid.internal.rb r4 = r2.f23270b
            if (r4 != 0) goto L_0x0081
            r4 = r6
            goto L_0x0087
        L_0x0081:
            boolean r4 = r4.f23225a
            java.lang.Boolean r4 = kotlin.coroutines.jvm.internal.b.a(r4)
        L_0x0087:
            if (r4 == 0) goto L_0x0099
            com.plaid.internal.rb r0 = r2.f23270b
            if (r0 != 0) goto L_0x008e
            goto L_0x0093
        L_0x008e:
            boolean r0 = r0.f23225a
            if (r0 != r5) goto L_0x0093
            goto L_0x0094
        L_0x0093:
            r5 = 0
        L_0x0094:
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.b.a(r5)
            goto L_0x00a6
        L_0x0099:
            ln.j0 r4 = ln.c1.b()
            com.plaid.internal.tb r5 = new com.plaid.internal.tb
            r5.<init>(r2, r6)
            java.lang.Object r0 = ln.i.g(r4, r5, r0)
        L_0x00a6:
            if (r0 != r1) goto L_0x00a9
            return r1
        L_0x00a9:
            r1 = r8
            r8 = r0
            r0 = r2
        L_0x00ac:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            com.plaid.internal.rb r2 = new com.plaid.internal.rb
            r4 = 4
            r2.<init>(r8, r1, r3, r4)
            r0.f23270b = r2
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.plaid.internal.sb.a(kotlin.coroutines.d):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0031  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object a(java.lang.String r6, @org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super kotlin.Unit> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.plaid.internal.sb.b
            if (r0 == 0) goto L_0x0013
            r0 = r7
            com.plaid.internal.sb$b r0 = (com.plaid.internal.sb.b) r0
            int r1 = r0.f23278c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f23278c = r1
            goto L_0x0018
        L_0x0013:
            com.plaid.internal.sb$b r0 = new com.plaid.internal.sb$b
            r0.<init>(r5, r7)
        L_0x0018:
            java.lang.Object r7 = r0.f23276a
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f23278c
            r3 = 1
            if (r2 == 0) goto L_0x0031
            if (r2 != r3) goto L_0x0029
            sk.u.b(r7)
            goto L_0x0057
        L_0x0029:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L_0x0031:
            sk.u.b(r7)
            com.plaid.internal.rb r7 = r5.f23270b
            if (r7 != 0) goto L_0x0039
            goto L_0x0041
        L_0x0039:
            r2 = 5
            r4 = 0
            com.plaid.internal.rb r7 = com.plaid.internal.rb.a(r7, r4, r6, r4, r2)
            r5.f23270b = r7
        L_0x0041:
            if (r6 != 0) goto L_0x0044
            goto L_0x0057
        L_0x0044:
            ln.j0 r7 = ln.c1.b()
            com.plaid.internal.sb$c r2 = new com.plaid.internal.sb$c
            r4 = 0
            r2.<init>(r5, r6, r4)
            r0.f23278c = r3
            java.lang.Object r6 = ln.i.g(r7, r2, r0)
            if (r6 != r1) goto L_0x0057
            return r1
        L_0x0057:
            kotlin.Unit r6 = kotlin.Unit.f39065a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.plaid.internal.sb.a(java.lang.String, kotlin.coroutines.d):java.lang.Object");
    }
}
