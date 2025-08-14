package com.plaid.internal;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.f;
import org.jetbrains.annotations.NotNull;

public final class ng implements he, uh {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final d9 f22946a;

    @f(c = "com.plaid.internal.workflow.di.WebviewBackgroundTransparencyStore", f = "WebviewBackgroundTransparencyStore.kt", l = {21}, m = "readWebviewBackgroundTransparencyState")
    public static final class a extends d {

        /* renamed from: a  reason: collision with root package name */
        public /* synthetic */ Object f22947a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ ng f22948b;

        /* renamed from: c  reason: collision with root package name */
        public int f22949c;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(ng ngVar, kotlin.coroutines.d<? super a> dVar) {
            super(dVar);
            this.f22948b = ngVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f22947a = obj;
            this.f22949c |= Integer.MIN_VALUE;
            return this.f22948b.b(this);
        }
    }

    public ng(@NotNull d9 d9Var) {
        this.f22946a = d9Var;
    }

    public Object a(boolean z10, @NotNull kotlin.coroutines.d<? super Unit> dVar) {
        Object a10 = this.f22946a.a("webview_background_transparency_state", "webview_background_is_transparent", String.valueOf(z10), dVar);
        return a10 == d.f() ? a10 : Unit.f39065a;
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0031  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0047  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x004d  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object b(@org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super java.lang.Boolean> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.plaid.internal.ng.a
            if (r0 == 0) goto L_0x0013
            r0 = r5
            com.plaid.internal.ng$a r0 = (com.plaid.internal.ng.a) r0
            int r1 = r0.f22949c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f22949c = r1
            goto L_0x0018
        L_0x0013:
            com.plaid.internal.ng$a r0 = new com.plaid.internal.ng$a
            r0.<init>(r4, r5)
        L_0x0018:
            java.lang.Object r5 = r0.f22947a
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f22949c
            r3 = 1
            if (r2 == 0) goto L_0x0031
            if (r2 != r3) goto L_0x0029
            sk.u.b(r5)
            goto L_0x0043
        L_0x0029:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L_0x0031:
            sk.u.b(r5)
            com.plaid.internal.d9 r5 = r4.f22946a
            r0.f22949c = r3
            java.lang.String r2 = "webview_background_transparency_state"
            java.lang.String r3 = "webview_background_is_transparent"
            java.lang.Object r5 = r5.a(r2, r3, r0)
            if (r5 != r1) goto L_0x0043
            return r1
        L_0x0043:
            java.lang.String r5 = (java.lang.String) r5
            if (r5 != 0) goto L_0x004d
            r5 = 0
            java.lang.Boolean r5 = kotlin.coroutines.jvm.internal.b.a(r5)
            return r5
        L_0x004d:
            boolean r5 = java.lang.Boolean.parseBoolean(r5)
            java.lang.Boolean r5 = kotlin.coroutines.jvm.internal.b.a(r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.plaid.internal.ng.b(kotlin.coroutines.d):java.lang.Object");
    }

    public Object a(@NotNull kotlin.coroutines.d<? super Unit> dVar) {
        Object a10 = this.f22946a.a("webview_background_transparency_state", dVar);
        return a10 == d.f() ? a10 : Unit.f39065a;
    }
}
