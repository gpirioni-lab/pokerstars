package com.plaid.internal;

import android.util.Base64;
import com.plaid.internal.core.protos.link.channel.Channel$Message;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.f;
import org.jetbrains.annotations.NotNull;

public final class yd implements ge, th {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final d9 f23660a;

    @f(c = "com.plaid.internal.workflow.di.PreCompletionResultStore", f = "PreCompletionResultStore.kt", l = {24}, m = "readPreCompletionResult")
    public static final class a extends d {

        /* renamed from: a  reason: collision with root package name */
        public /* synthetic */ Object f23661a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ yd f23662b;

        /* renamed from: c  reason: collision with root package name */
        public int f23663c;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(yd ydVar, kotlin.coroutines.d<? super a> dVar) {
            super(dVar);
            this.f23662b = ydVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f23661a = obj;
            this.f23663c |= Integer.MIN_VALUE;
            return this.f23662b.a(this);
        }
    }

    public yd(@NotNull d9 d9Var) {
        this.f23660a = d9Var;
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0031  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0047 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0049  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object a(@org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super com.plaid.internal.core.protos.link.channel.Channel$Message.SDKResult> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.plaid.internal.yd.a
            if (r0 == 0) goto L_0x0013
            r0 = r5
            com.plaid.internal.yd$a r0 = (com.plaid.internal.yd.a) r0
            int r1 = r0.f23663c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f23663c = r1
            goto L_0x0018
        L_0x0013:
            com.plaid.internal.yd$a r0 = new com.plaid.internal.yd$a
            r0.<init>(r4, r5)
        L_0x0018:
            java.lang.Object r5 = r0.f23661a
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f23663c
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
            com.plaid.internal.d9 r5 = r4.f23660a
            r0.f23663c = r3
            java.lang.String r2 = "pre_completion_result_state"
            java.lang.String r3 = "pre_completion_result"
            java.lang.Object r5 = r5.a(r2, r3, r0)
            if (r5 != r1) goto L_0x0043
            return r1
        L_0x0043:
            java.lang.String r5 = (java.lang.String) r5
            if (r5 != 0) goto L_0x0049
            r5 = 0
            return r5
        L_0x0049:
            r0 = 0
            byte[] r5 = android.util.Base64.decode(r5, r0)
            com.plaid.internal.core.protos.link.channel.Channel$Message$SDKResult r5 = com.plaid.internal.core.protos.link.channel.Channel$Message.SDKResult.parseFrom((byte[]) r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.plaid.internal.yd.a(kotlin.coroutines.d):java.lang.Object");
    }

    public Object b(@NotNull kotlin.coroutines.d<? super Unit> dVar) {
        Object a10 = this.f23660a.a("pre_completion_result_state", dVar);
        return a10 == d.f() ? a10 : Unit.f39065a;
    }

    public Object a(@NotNull Channel$Message.SDKResult sDKResult, @NotNull kotlin.coroutines.d<? super Unit> dVar) {
        Object a10 = this.f23660a.a("pre_completion_result_state", "pre_completion_result", Base64.encodeToString(sDKResult.toByteArray(), 0), dVar);
        return a10 == d.f() ? a10 : Unit.f39065a;
    }
}
