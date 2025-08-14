package com.plaid.internal;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.f;
import org.jetbrains.annotations.NotNull;

public final class s9 implements rh, de {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final d9 f23263a;

    @f(c = "com.plaid.internal.workflow.di.OAuthRedirectUriStore", f = "OAuthRedirectUriStore.kt", l = {20, 24}, m = "readOAuthRedirectUri")
    public static final class a extends d {

        /* renamed from: a  reason: collision with root package name */
        public Object f23264a;

        /* renamed from: b  reason: collision with root package name */
        public /* synthetic */ Object f23265b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ s9 f23266c;

        /* renamed from: d  reason: collision with root package name */
        public int f23267d;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(s9 s9Var, kotlin.coroutines.d<? super a> dVar) {
            super(dVar);
            this.f23266c = s9Var;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f23265b = obj;
            this.f23267d |= Integer.MIN_VALUE;
            return this.f23266c.a(this);
        }
    }

    public s9(@NotNull d9 d9Var) {
        this.f23263a = d9Var;
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0042  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0063 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0064  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0026  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object a(@org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super java.lang.String> r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.plaid.internal.s9.a
            if (r0 == 0) goto L_0x0013
            r0 = r7
            com.plaid.internal.s9$a r0 = (com.plaid.internal.s9.a) r0
            int r1 = r0.f23267d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f23267d = r1
            goto L_0x0018
        L_0x0013:
            com.plaid.internal.s9$a r0 = new com.plaid.internal.s9$a
            r0.<init>(r6, r7)
        L_0x0018:
            java.lang.Object r7 = r0.f23265b
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f23267d
            r3 = 2
            java.lang.String r4 = "oauth_pane_state"
            r5 = 1
            if (r2 == 0) goto L_0x0042
            if (r2 == r5) goto L_0x003a
            if (r2 != r3) goto L_0x0032
            java.lang.Object r0 = r0.f23264a
            java.lang.String r0 = (java.lang.String) r0
            sk.u.b(r7)
            goto L_0x0065
        L_0x0032:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L_0x003a:
            java.lang.Object r2 = r0.f23264a
            com.plaid.internal.s9 r2 = (com.plaid.internal.s9) r2
            sk.u.b(r7)
            goto L_0x0055
        L_0x0042:
            sk.u.b(r7)
            com.plaid.internal.d9 r7 = r6.f23263a
            r0.f23264a = r6
            r0.f23267d = r5
            java.lang.String r2 = "received_redirect_uri"
            java.lang.Object r7 = r7.a(r4, r2, r0)
            if (r7 != r1) goto L_0x0054
            return r1
        L_0x0054:
            r2 = r6
        L_0x0055:
            java.lang.String r7 = (java.lang.String) r7
            com.plaid.internal.d9 r2 = r2.f23263a
            r0.f23264a = r7
            r0.f23267d = r3
            java.lang.Object r0 = r2.a(r4, r0)
            if (r0 != r1) goto L_0x0064
            return r1
        L_0x0064:
            r0 = r7
        L_0x0065:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.plaid.internal.s9.a(kotlin.coroutines.d):java.lang.Object");
    }

    public Object a(@NotNull String str, @NotNull kotlin.coroutines.d<? super Unit> dVar) {
        Object a10 = this.f23263a.a("oauth_pane_state", "received_redirect_uri", str, dVar);
        return a10 == d.f() ? a10 : Unit.f39065a;
    }
}
