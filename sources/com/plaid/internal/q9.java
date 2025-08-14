package com.plaid.internal;

import com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowPollRequest;
import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.f;
import org.jetbrains.annotations.NotNull;

public final class q9 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final ch f23170a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final p8 f23171b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public final r9 f23172c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public final lh f23173d;

    /* renamed from: e  reason: collision with root package name */
    public final Workflow$LinkWorkflowPollRequest f23174e;

    @f(c = "com.plaid.internal.workflow.OAuthPolling", f = "OAuthPolling.kt", l = {43, 45}, m = "waitForOAuthComplete")
    public static final class a extends d {

        /* renamed from: a  reason: collision with root package name */
        public Object f23175a;

        /* renamed from: b  reason: collision with root package name */
        public long f23176b;

        /* renamed from: c  reason: collision with root package name */
        public /* synthetic */ Object f23177c;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ q9 f23178d;

        /* renamed from: e  reason: collision with root package name */
        public int f23179e;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(q9 q9Var, kotlin.coroutines.d<? super a> dVar) {
            super(dVar);
            this.f23178d = q9Var;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f23177c = obj;
            this.f23179e |= Integer.MIN_VALUE;
            return this.f23178d.a(this);
        }
    }

    public q9(@NotNull ch chVar, @NotNull p8 p8Var, @NotNull r9 r9Var, @NotNull String str, @NotNull lh lhVar) {
        this.f23170a = chVar;
        this.f23171b = p8Var;
        this.f23172c = r9Var;
        this.f23173d = lhVar;
        this.f23174e = (Workflow$LinkWorkflowPollRequest) Workflow$LinkWorkflowPollRequest.newBuilder().a(lhVar.b()).a((Workflow$LinkWorkflowPollRequest.OAuthRedirectComplete) Workflow$LinkWorkflowPollRequest.OAuthRedirectComplete.newBuilder().a(str).build()).build();
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0046  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x00a4  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x00d9 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x00e0  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x0100  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x0109  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0025  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object a(@org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super kotlin.Unit> r14) {
        /*
            r13 = this;
            boolean r0 = r14 instanceof com.plaid.internal.q9.a
            if (r0 == 0) goto L_0x0013
            r0 = r14
            com.plaid.internal.q9$a r0 = (com.plaid.internal.q9.a) r0
            int r1 = r0.f23179e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f23179e = r1
            goto L_0x0018
        L_0x0013:
            com.plaid.internal.q9$a r0 = new com.plaid.internal.q9$a
            r0.<init>(r13, r14)
        L_0x0018:
            java.lang.Object r14 = r0.f23177c
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f23179e
            r3 = 1
            r4 = 2
            r5 = 0
            if (r2 == 0) goto L_0x0046
            if (r2 == r3) goto L_0x003c
            if (r2 != r4) goto L_0x0034
            long r6 = r0.f23176b
            java.lang.Object r2 = r0.f23175a
            com.plaid.internal.q9 r2 = (com.plaid.internal.q9) r2
            sk.u.b(r14)
            goto L_0x00da
        L_0x0034:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r0)
            throw r14
        L_0x003c:
            long r6 = r0.f23176b
            java.lang.Object r2 = r0.f23175a
            com.plaid.internal.q9 r2 = (com.plaid.internal.q9) r2
            sk.u.b(r14)
            goto L_0x00b5
        L_0x0046:
            sk.u.b(r14)
            com.plaid.internal.r9 r14 = r13.f23172c
            boolean r14 = r14.f23218a
            if (r14 != 0) goto L_0x0059
            com.plaid.internal.xd$a r14 = com.plaid.internal.xd.f23627a
            java.lang.String r0 = "Not polling for oAuth result"
            com.plaid.internal.xd.a.a((com.plaid.internal.xd.a) r14, (java.lang.String) r0, (boolean) r5, (int) r4)
            kotlin.Unit r14 = kotlin.Unit.f39065a
            return r14
        L_0x0059:
            long r6 = java.lang.System.currentTimeMillis()
            com.plaid.internal.xd$a r14 = com.plaid.internal.xd.f23627a
            java.lang.String r2 = "Polling for oAuth result - duration: "
            java.lang.StringBuilder r2 = com.plaid.internal.da.a(r2)
            com.plaid.internal.r9 r8 = r13.f23172c
            long r8 = r8.f23220c
            r2.append(r8)
            java.lang.String r8 = " interval: "
            r2.append(r8)
            com.plaid.internal.r9 r8 = r13.f23172c
            long r8 = r8.f23219b
            r2.append(r8)
            java.lang.String r2 = r2.toString()
            com.plaid.internal.xd.a.a((com.plaid.internal.xd.a) r14, (java.lang.String) r2, (boolean) r5, (int) r4)
            com.plaid.internal.p8 r14 = r13.f23171b
            com.plaid.internal.lh r2 = r13.f23173d
            r14.getClass()
            java.lang.String r2 = r2.f22774a
            com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowEventRequest$Event$a r8 = r14.a()
            com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowEventRequest$OAuthLink$a r9 = com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowEventRequest.OAuthLink.newBuilder()
            com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowEventRequest$OAuthLink$PollingStarted r10 = com.plaid.internal.core.protos.link.api.Workflow.LinkWorkflowEventRequest.OAuthLink.PollingStarted.getDefaultInstance()
            com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowEventRequest$OAuthLink$a r9 = r9.a((com.plaid.internal.core.protos.link.api.Workflow.LinkWorkflowEventRequest.OAuthLink.PollingStarted) r10)
            com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowEventRequest$Event$a r8 = r8.a((com.plaid.internal.core.protos.link.api.Workflow.LinkWorkflowEventRequest.OAuthLink.a) r9)
            r14.a((java.lang.String) r2, (com.plaid.internal.core.protos.link.api.Workflow.LinkWorkflowEventRequest.Event.a) r8)
            r2 = r13
            r14 = 0
            r8 = 0
        L_0x00a2:
            if (r14 != 0) goto L_0x0119
            com.plaid.internal.r9 r14 = r2.f23172c
            long r8 = r14.f23219b
            r0.f23175a = r2
            r0.f23176b = r6
            r0.f23179e = r3
            java.lang.Object r14 = ln.w0.a(r8, r0)
            if (r14 != r1) goto L_0x00b5
            return r1
        L_0x00b5:
            com.plaid.internal.xd$a r14 = com.plaid.internal.xd.f23627a
            long r8 = java.lang.System.currentTimeMillis()
            long r8 = r8 - r6
            java.lang.Long r8 = kotlin.coroutines.jvm.internal.b.d(r8)
            java.lang.String r9 = "OAuth polling attempt - "
            java.lang.String r8 = kotlin.jvm.internal.Intrinsics.i(r9, r8)
            com.plaid.internal.xd.a.a((com.plaid.internal.xd.a) r14, (java.lang.String) r8, (boolean) r5, (int) r4)
            com.plaid.internal.ch r14 = r2.f23170a
            com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowPollRequest r8 = r2.f23174e
            r0.f23175a = r2
            r0.f23176b = r6
            r0.f23179e = r4
            java.lang.Object r14 = r14.a((com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowPollRequest) r8, (kotlin.coroutines.d<? super com.plaid.internal.m9<com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowPollResponse, ? extends java.lang.Object>>) r0)
            if (r14 != r1) goto L_0x00da
            return r1
        L_0x00da:
            com.plaid.internal.m9 r14 = (com.plaid.internal.m9) r14
            boolean r8 = r14 instanceof com.plaid.internal.m9.c
            if (r8 == 0) goto L_0x00fd
            com.plaid.internal.m9$c r14 = (com.plaid.internal.m9.c) r14
            T r14 = r14.f22821a
            com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowPollResponse r14 = (com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowPollResponse) r14
            r2.getClass()
            boolean r8 = r14.hasOauthRedirectComplete()
            if (r8 == 0) goto L_0x00f8
            com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowPollResponse$OAuthRedirectComplete r14 = r14.getOauthRedirectComplete()
            boolean r14 = r14.getIsComplete()
            goto L_0x00f9
        L_0x00f8:
            r14 = 0
        L_0x00f9:
            if (r14 == 0) goto L_0x00fd
            r8 = 1
            goto L_0x00fe
        L_0x00fd:
            r8 = 0
        L_0x00fe:
            if (r8 == 0) goto L_0x0109
            com.plaid.internal.xd$a r14 = com.plaid.internal.xd.f23627a
            java.lang.String r9 = "OAuth polling detected OAuth session completion"
            com.plaid.internal.xd.a.a((com.plaid.internal.xd.a) r14, (java.lang.String) r9, (boolean) r5, (int) r4)
        L_0x0107:
            r14 = 1
            goto L_0x00a2
        L_0x0109:
            long r9 = java.lang.System.currentTimeMillis()
            long r9 = r9 - r6
            com.plaid.internal.r9 r14 = r2.f23172c
            long r11 = r14.f23220c
            int r14 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r14 <= 0) goto L_0x0117
            goto L_0x0107
        L_0x0117:
            r14 = 0
            goto L_0x00a2
        L_0x0119:
            com.plaid.internal.p8 r14 = r2.f23171b
            com.plaid.internal.lh r0 = r2.f23173d
            r14.getClass()
            java.lang.String r0 = r0.f22774a
            com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowEventRequest$Event$a r1 = r14.a()
            com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowEventRequest$OAuthLink$a r2 = com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowEventRequest.OAuthLink.newBuilder()
            com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowEventRequest$OAuthLink$PollingComplete r3 = com.plaid.internal.core.protos.link.api.Workflow.LinkWorkflowEventRequest.OAuthLink.PollingComplete.getDefaultInstance()
            com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowEventRequest$OAuthLink$a r2 = r2.a((com.plaid.internal.core.protos.link.api.Workflow.LinkWorkflowEventRequest.OAuthLink.PollingComplete) r3)
            com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowEventRequest$Event$a r1 = r1.a((com.plaid.internal.core.protos.link.api.Workflow.LinkWorkflowEventRequest.OAuthLink.a) r2)
            r14.a((java.lang.String) r0, (com.plaid.internal.core.protos.link.api.Workflow.LinkWorkflowEventRequest.Event.a) r1)
            com.plaid.internal.xd$a r14 = com.plaid.internal.xd.f23627a
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.b.a(r8)
            java.lang.String r1 = "Stopped polling, session was completed: "
            java.lang.String r0 = kotlin.jvm.internal.Intrinsics.i(r1, r0)
            com.plaid.internal.xd.a.a((com.plaid.internal.xd.a) r14, (java.lang.String) r0, (boolean) r5, (int) r4)
            kotlin.Unit r14 = kotlin.Unit.f39065a
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.plaid.internal.q9.a(kotlin.coroutines.d):java.lang.Object");
    }
}
