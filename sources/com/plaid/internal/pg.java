package com.plaid.internal;

import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.f;
import org.jetbrains.annotations.NotNull;

public final class pg {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final p8 f23117a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final ie f23118b;

    @f(c = "com.plaid.internal.workflow.webview.WebviewFallbackAnalytics", f = "WebviewFallbackAnalytics.kt", l = {31}, m = "trackWebviewFallbackCancel$link_sdk_release")
    public static final class a extends d {

        /* renamed from: a  reason: collision with root package name */
        public Object f23119a;

        /* renamed from: b  reason: collision with root package name */
        public /* synthetic */ Object f23120b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ pg f23121c;

        /* renamed from: d  reason: collision with root package name */
        public int f23122d;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(pg pgVar, kotlin.coroutines.d<? super a> dVar) {
            super(dVar);
            this.f23121c = pgVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f23120b = obj;
            this.f23122d |= Integer.MIN_VALUE;
            return this.f23121c.a(this);
        }
    }

    @f(c = "com.plaid.internal.workflow.webview.WebviewFallbackAnalytics", f = "WebviewFallbackAnalytics.kt", l = {41}, m = "trackWebviewFallbackEmitPreCompletionResult$link_sdk_release")
    public static final class b extends d {

        /* renamed from: a  reason: collision with root package name */
        public Object f23123a;

        /* renamed from: b  reason: collision with root package name */
        public /* synthetic */ Object f23124b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ pg f23125c;

        /* renamed from: d  reason: collision with root package name */
        public int f23126d;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(pg pgVar, kotlin.coroutines.d<? super b> dVar) {
            super(dVar);
            this.f23125c = pgVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f23124b = obj;
            this.f23126d |= Integer.MIN_VALUE;
            return this.f23125c.b(this);
        }
    }

    @f(c = "com.plaid.internal.workflow.webview.WebviewFallbackAnalytics", f = "WebviewFallbackAnalytics.kt", l = {20}, m = "trackWebviewFallbackOpen$link_sdk_release")
    public static final class c extends d {

        /* renamed from: a  reason: collision with root package name */
        public Object f23127a;

        /* renamed from: b  reason: collision with root package name */
        public /* synthetic */ Object f23128b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ pg f23129c;

        /* renamed from: d  reason: collision with root package name */
        public int f23130d;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public c(pg pgVar, kotlin.coroutines.d<? super c> dVar) {
            super(dVar);
            this.f23129c = pgVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f23128b = obj;
            this.f23130d |= Integer.MIN_VALUE;
            return this.f23129c.c(this);
        }
    }

    public pg(@NotNull p8 p8Var, @NotNull ie ieVar) {
        this.f23117a = p8Var;
        this.f23118b = ieVar;
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0035  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x004c  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0054  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object a(@org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super kotlin.Unit> r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.plaid.internal.pg.a
            if (r0 == 0) goto L_0x0013
            r0 = r7
            com.plaid.internal.pg$a r0 = (com.plaid.internal.pg.a) r0
            int r1 = r0.f23122d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f23122d = r1
            goto L_0x0018
        L_0x0013:
            com.plaid.internal.pg$a r0 = new com.plaid.internal.pg$a
            r0.<init>(r6, r7)
        L_0x0018:
            java.lang.Object r7 = r0.f23120b
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f23122d
            r3 = 1
            if (r2 == 0) goto L_0x0035
            if (r2 != r3) goto L_0x002d
            java.lang.Object r0 = r0.f23119a
            com.plaid.internal.pg r0 = (com.plaid.internal.pg) r0
            sk.u.b(r7)
            goto L_0x0046
        L_0x002d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L_0x0035:
            sk.u.b(r7)
            com.plaid.internal.ie r7 = r6.f23118b
            r0.f23119a = r6
            r0.f23122d = r3
            java.lang.Object r7 = r7.a(r0)
            if (r7 != r1) goto L_0x0045
            return r1
        L_0x0045:
            r0 = r6
        L_0x0046:
            java.lang.String r7 = (java.lang.String) r7
            r1 = 2
            r2 = 0
            if (r7 != 0) goto L_0x0054
            com.plaid.internal.xd$a r7 = com.plaid.internal.xd.f23627a
            java.lang.String r0 = "WebviewFallback ID missing from pane store --skipping WebviewFallbackCancelEvent"
            com.plaid.internal.xd.a.c(r7, r0, r2, r1)
            goto L_0x0085
        L_0x0054:
            com.plaid.internal.p8 r0 = r0.f23117a
            r0.getClass()
            com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowEventRequest$Event$a r3 = r0.a()
            com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowEventRequest$WebviewFallbackCancel$a r4 = com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowEventRequest.WebviewFallbackCancel.newBuilder()
            com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowEventRequest$WebviewFallbackCancel$b r5 = com.plaid.internal.core.protos.link.api.Workflow.LinkWorkflowEventRequest.WebviewFallbackCancel.b.LINK_WORKFLOW_EVENT_WEBVIEW_FALLBACK_CANCEL_REASON_UNKNOWN
            com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowEventRequest$WebviewFallbackCancel$a r4 = r4.a(r5)
            com.google.protobuf.GeneratedMessageLite r4 = r4.build()
            com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowEventRequest$WebviewFallbackCancel r4 = (com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowEventRequest.WebviewFallbackCancel) r4
            com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowEventRequest$Event$a r3 = r3.a((com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowEventRequest.WebviewFallbackCancel) r4)
            com.google.protobuf.GeneratedMessageLite r3 = r3.build()
            com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowEventRequest$Event r3 = (com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowEventRequest.Event) r3
            r0.a((com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowEventRequest.Event) r3, (java.lang.String) r7)
            com.plaid.internal.xd$a r0 = com.plaid.internal.xd.f23627a
            java.lang.String r3 = "WebviewFallbackCancel webviewFallbackId="
            java.lang.String r7 = kotlin.jvm.internal.Intrinsics.i(r3, r7)
            com.plaid.internal.xd.a.a((com.plaid.internal.xd.a) r0, (java.lang.String) r7, (boolean) r2, (int) r1)
        L_0x0085:
            kotlin.Unit r7 = kotlin.Unit.f39065a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.plaid.internal.pg.a(kotlin.coroutines.d):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0035  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x004c  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0054  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object b(@org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super kotlin.Unit> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.plaid.internal.pg.b
            if (r0 == 0) goto L_0x0013
            r0 = r6
            com.plaid.internal.pg$b r0 = (com.plaid.internal.pg.b) r0
            int r1 = r0.f23126d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f23126d = r1
            goto L_0x0018
        L_0x0013:
            com.plaid.internal.pg$b r0 = new com.plaid.internal.pg$b
            r0.<init>(r5, r6)
        L_0x0018:
            java.lang.Object r6 = r0.f23124b
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f23126d
            r3 = 1
            if (r2 == 0) goto L_0x0035
            if (r2 != r3) goto L_0x002d
            java.lang.Object r0 = r0.f23123a
            com.plaid.internal.pg r0 = (com.plaid.internal.pg) r0
            sk.u.b(r6)
            goto L_0x0046
        L_0x002d:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L_0x0035:
            sk.u.b(r6)
            com.plaid.internal.ie r6 = r5.f23118b
            r0.f23123a = r5
            r0.f23126d = r3
            java.lang.Object r6 = r6.a(r0)
            if (r6 != r1) goto L_0x0045
            return r1
        L_0x0045:
            r0 = r5
        L_0x0046:
            java.lang.String r6 = (java.lang.String) r6
            r1 = 2
            r2 = 0
            if (r6 != 0) goto L_0x0054
            com.plaid.internal.xd$a r6 = com.plaid.internal.xd.f23627a
            java.lang.String r0 = "WebviewFallback ID missing from pane store --skipping WebviewFallbackEmitPreCompletionResultEvent"
            com.plaid.internal.xd.a.c(r6, r0, r2, r1)
            goto L_0x0079
        L_0x0054:
            com.plaid.internal.p8 r0 = r0.f23117a
            r0.getClass()
            com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowEventRequest$Event$a r3 = r0.a()
            com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowEventRequest$WebviewFallbackEmitPreCompletionResult r4 = com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowEventRequest.WebviewFallbackEmitPreCompletionResult.getDefaultInstance()
            com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowEventRequest$Event$a r3 = r3.a((com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowEventRequest.WebviewFallbackEmitPreCompletionResult) r4)
            com.google.protobuf.GeneratedMessageLite r3 = r3.build()
            com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowEventRequest$Event r3 = (com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowEventRequest.Event) r3
            r0.a((com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowEventRequest.Event) r3, (java.lang.String) r6)
            com.plaid.internal.xd$a r0 = com.plaid.internal.xd.f23627a
            java.lang.String r3 = "WebviewFallbackEmitPreCompletionResult webviewFallbackId="
            java.lang.String r6 = kotlin.jvm.internal.Intrinsics.i(r3, r6)
            com.plaid.internal.xd.a.a((com.plaid.internal.xd.a) r0, (java.lang.String) r6, (boolean) r2, (int) r1)
        L_0x0079:
            kotlin.Unit r6 = kotlin.Unit.f39065a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.plaid.internal.pg.b(kotlin.coroutines.d):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0035  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x004f  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0057  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object c(@org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super kotlin.Unit> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.plaid.internal.pg.c
            if (r0 == 0) goto L_0x0013
            r0 = r6
            com.plaid.internal.pg$c r0 = (com.plaid.internal.pg.c) r0
            int r1 = r0.f23130d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f23130d = r1
            goto L_0x0018
        L_0x0013:
            com.plaid.internal.pg$c r0 = new com.plaid.internal.pg$c
            r0.<init>(r5, r6)
        L_0x0018:
            java.lang.Object r6 = r0.f23128b
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f23130d
            r3 = 1
            if (r2 == 0) goto L_0x0035
            if (r2 != r3) goto L_0x002d
            java.lang.Object r0 = r0.f23127a
            com.plaid.internal.pg r0 = (com.plaid.internal.pg) r0
            sk.u.b(r6)
            goto L_0x0046
        L_0x002d:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L_0x0035:
            sk.u.b(r6)
            com.plaid.internal.ie r6 = r5.f23118b
            r0.f23127a = r5
            r0.f23130d = r3
            java.lang.Object r6 = r6.a(r0)
            if (r6 != r1) goto L_0x0045
            return r1
        L_0x0045:
            r0 = r5
        L_0x0046:
            java.lang.String r6 = (java.lang.String) r6
            r0.getClass()
            r1 = 2
            r2 = 0
            if (r6 != 0) goto L_0x0057
            com.plaid.internal.xd$a r6 = com.plaid.internal.xd.f23627a
            java.lang.String r0 = "WebviewFallback ID missing from pane store --skipping WebviewFallbackOpenEvent"
            com.plaid.internal.xd.a.c(r6, r0, r2, r1)
            goto L_0x007c
        L_0x0057:
            com.plaid.internal.p8 r0 = r0.f23117a
            r0.getClass()
            com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowEventRequest$Event$a r3 = r0.a()
            com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowEventRequest$WebviewFallbackOpen r4 = com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowEventRequest.WebviewFallbackOpen.getDefaultInstance()
            com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowEventRequest$Event$a r3 = r3.a((com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowEventRequest.WebviewFallbackOpen) r4)
            com.google.protobuf.GeneratedMessageLite r3 = r3.build()
            com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowEventRequest$Event r3 = (com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowEventRequest.Event) r3
            r0.a((com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowEventRequest.Event) r3, (java.lang.String) r6)
            com.plaid.internal.xd$a r0 = com.plaid.internal.xd.f23627a
            java.lang.String r3 = "WebviewFallbackOpen webviewFallbackId="
            java.lang.String r6 = kotlin.jvm.internal.Intrinsics.i(r3, r6)
            com.plaid.internal.xd.a.a((com.plaid.internal.xd.a) r0, (java.lang.String) r6, (boolean) r2, (int) r1)
        L_0x007c:
            kotlin.Unit r6 = kotlin.Unit.f39065a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.plaid.internal.pg.c(kotlin.coroutines.d):java.lang.Object");
    }
}
