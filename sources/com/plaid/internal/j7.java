package com.plaid.internal;

import androidx.lifecycle.u0;
import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.f;
import org.jetbrains.annotations.NotNull;

public final class j7 extends u0 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final y5 f22516a;

    /* renamed from: b  reason: collision with root package name */
    public z7 f22517b;

    /* renamed from: c  reason: collision with root package name */
    public q7 f22518c;

    /* renamed from: d  reason: collision with root package name */
    public m8 f22519d;

    /* renamed from: e  reason: collision with root package name */
    public sb f22520e;

    @f(c = "com.plaid.internal.link.LinkActivityViewModel", f = "LinkActivityViewModel.kt", l = {73}, m = "onBackPressed")
    public static final class a extends d {

        /* renamed from: a  reason: collision with root package name */
        public /* synthetic */ Object f22521a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ j7 f22522b;

        /* renamed from: c  reason: collision with root package name */
        public int f22523c;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(j7 j7Var, kotlin.coroutines.d<? super a> dVar) {
            super(dVar);
            this.f22522b = j7Var;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f22521a = obj;
            this.f22523c |= Integer.MIN_VALUE;
            return this.f22522b.a(this);
        }
    }

    public j7(@NotNull h7 h7Var) {
        y5 a10 = j4.q().a(h7Var).a(new a6()).a();
        ((j4) a10).a(this);
        this.f22516a = a10;
    }

    @NotNull
    public final q7 a() {
        q7 q7Var = this.f22518c;
        if (q7Var != null) {
            return q7Var;
        }
        return null;
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0031  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object a(@org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super java.lang.Boolean> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.plaid.internal.j7.a
            if (r0 == 0) goto L_0x0013
            r0 = r5
            com.plaid.internal.j7$a r0 = (com.plaid.internal.j7.a) r0
            int r1 = r0.f22523c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f22523c = r1
            goto L_0x0018
        L_0x0013:
            com.plaid.internal.j7$a r0 = new com.plaid.internal.j7$a
            r0.<init>(r4, r5)
        L_0x0018:
            java.lang.Object r5 = r0.f22521a
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f22523c
            r3 = 1
            if (r2 == 0) goto L_0x0031
            if (r2 != r3) goto L_0x0029
            sk.u.b(r5)
            goto L_0x0041
        L_0x0029:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L_0x0031:
            sk.u.b(r5)
            com.plaid.internal.q7 r5 = r4.a()
            r0.f22523c = r3
            java.lang.Object r5 = r5.a((kotlin.coroutines.d<? super kotlin.Unit>) r0)
            if (r5 != r1) goto L_0x0041
            return r1
        L_0x0041:
            java.lang.Boolean r5 = kotlin.coroutines.jvm.internal.b.a(r3)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.plaid.internal.j7.a(kotlin.coroutines.d):java.lang.Object");
    }
}
