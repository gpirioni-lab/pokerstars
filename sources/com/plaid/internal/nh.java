package com.plaid.internal;

import androidx.lifecycle.u0;
import androidx.lifecycle.v0;
import com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowEventRequest;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$ButtonContent;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$LocalAction;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$SDKEvent;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$Navigation;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneOutput;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$Transition;
import com.plaid.link.Plaid;
import com.plaid.link.event.LinkEvent;
import java.util.Collection;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import ln.c1;
import ln.m0;
import ln.o0;
import ln.y1;
import org.jetbrains.annotations.NotNull;
import sk.u;

public abstract class nh extends u0 {

    /* renamed from: g  reason: collision with root package name */
    public static final /* synthetic */ int f22950g = 0;
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final lh f22951a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final xa f22952b;

    /* renamed from: c  reason: collision with root package name */
    public q7 f22953c;

    /* renamed from: d  reason: collision with root package name */
    public fe f22954d;

    /* renamed from: e  reason: collision with root package name */
    public p8 f22955e;

    /* renamed from: f  reason: collision with root package name */
    public Function1<? super Pane$Transition, Unit> f22956f;

    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f22957a;

        static {
            int[] iArr = new int[Common$LocalAction.a.values().length];
            iArr[Common$LocalAction.a.NAVIGATE_TO_URL.ordinal()] = 1;
            iArr[Common$LocalAction.a.CALL_PHONE_NUMBER.ordinal()] = 2;
            iArr[Common$LocalAction.a.GO_BACK.ordinal()] = 3;
            iArr[Common$LocalAction.a.SHOW_MODAL.ordinal()] = 4;
            iArr[Common$LocalAction.a.HIDE_MODAL.ordinal()] = 5;
            iArr[Common$LocalAction.a.FOCUS_INPUT.ordinal()] = 6;
            iArr[Common$LocalAction.a.ACTION_NOT_SET.ordinal()] = 7;
            iArr[Common$LocalAction.a.EXECUTE_RECAPTCHA_ENTERPRISE.ordinal()] = 8;
            f22957a = iArr;
        }
    }

    @kotlin.coroutines.jvm.internal.f(c = "com.plaid.internal.workflow.panes.WorkflowViewModel", f = "WorkflowViewModel.kt", l = {153}, m = "getNavigation")
    public static final class b extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: a  reason: collision with root package name */
        public /* synthetic */ Object f22958a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ nh f22959b;

        /* renamed from: c  reason: collision with root package name */
        public int f22960c;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(nh nhVar, kotlin.coroutines.d<? super b> dVar) {
            super(dVar);
            this.f22959b = nhVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f22958a = obj;
            this.f22960c |= Integer.MIN_VALUE;
            return this.f22959b.a((kotlin.coroutines.d<? super Pane$Navigation>) this);
        }
    }

    @kotlin.coroutines.jvm.internal.f(c = "com.plaid.internal.workflow.panes.WorkflowViewModel", f = "WorkflowViewModel.kt", l = {149}, m = "getNavigationLogo$link_sdk_release")
    public static final class c extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: a  reason: collision with root package name */
        public /* synthetic */ Object f22961a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ nh f22962b;

        /* renamed from: c  reason: collision with root package name */
        public int f22963c;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public c(nh nhVar, kotlin.coroutines.d<? super c> dVar) {
            super(dVar);
            this.f22962b = nhVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f22961a = obj;
            this.f22963c |= Integer.MIN_VALUE;
            return this.f22962b.b(this);
        }
    }

    @kotlin.coroutines.jvm.internal.f(c = "com.plaid.internal.workflow.panes.WorkflowViewModel$getPane$2", f = "WorkflowViewModel.kt", l = {46}, m = "invokeSuspend")
    public static final class d extends l implements Function2<m0, kotlin.coroutines.d<? super Pane$PaneRendering>, Object> {

        /* renamed from: a  reason: collision with root package name */
        public int f22964a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ nh f22965b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ lh f22966c;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public d(nh nhVar, lh lhVar, kotlin.coroutines.d<? super d> dVar) {
            super(2, dVar);
            this.f22965b = nhVar;
            this.f22966c = lhVar;
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new d(this.f22965b, this.f22966c, dVar);
        }

        public Object invoke(Object obj, Object obj2) {
            m0 m0Var = (m0) obj;
            return new d(this.f22965b, this.f22966c, (kotlin.coroutines.d) obj2).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f22964a;
            if (i10 == 0) {
                u.b(obj);
                fe feVar = this.f22965b.f22954d;
                if (feVar == null) {
                    feVar = null;
                }
                lh lhVar = this.f22966c;
                this.f22964a = 1;
                obj = feVar.a(lhVar, this);
                if (obj == f10) {
                    return f10;
                }
            } else if (i10 == 1) {
                u.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Pane$PaneRendering pane$PaneRendering = (Pane$PaneRendering) obj;
            if (pane$PaneRendering != null) {
                return pane$PaneRendering;
            }
            StringBuilder a10 = da.a("No pane rendering found for ");
            a10.append(this.f22966c);
            a10.append(".first: ");
            a10.append(this.f22966c);
            a10.append(".second");
            throw new y7(a10.toString());
        }
    }

    @kotlin.coroutines.jvm.internal.f(c = "com.plaid.internal.workflow.panes.WorkflowViewModel$next$1", f = "WorkflowViewModel.kt", l = {61, 63}, m = "invokeSuspend")
    public static final class e extends l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        public Object f22967a;

        /* renamed from: b  reason: collision with root package name */
        public int f22968b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ Collection<Common$SDKEvent> f22969c;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ nh f22970d;

        /* renamed from: e  reason: collision with root package name */
        public final /* synthetic */ Pane$PaneOutput.a f22971e;

        /* renamed from: f  reason: collision with root package name */
        public final /* synthetic */ String f22972f;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public e(Collection<Common$SDKEvent> collection, nh nhVar, Pane$PaneOutput.a aVar, String str, kotlin.coroutines.d<? super e> dVar) {
            super(2, dVar);
            this.f22969c = collection;
            this.f22970d = nhVar;
            this.f22971e = aVar;
            this.f22972f = str;
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new e(this.f22969c, this.f22970d, this.f22971e, this.f22972f, dVar);
        }

        public Object invoke(Object obj, Object obj2) {
            m0 m0Var = (m0) obj;
            return new e(this.f22969c, this.f22970d, this.f22971e, this.f22972f, (kotlin.coroutines.d) obj2).invokeSuspend(Unit.f39065a);
        }

        /* JADX WARNING: Removed duplicated region for block: B:19:0x0072 A[RETURN] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = vk.d.f()
                int r1 = r6.f22968b
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L_0x0022
                if (r1 == r3) goto L_0x001a
                if (r1 != r2) goto L_0x0012
                sk.u.b(r7)
                goto L_0x0073
            L_0x0012:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L_0x001a:
                java.lang.Object r1 = r6.f22967a
                kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
                sk.u.b(r7)
                goto L_0x0041
            L_0x0022:
                sk.u.b(r7)
                java.util.Collection<com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$SDKEvent> r7 = r6.f22969c
                if (r7 != 0) goto L_0x002a
                goto L_0x002f
            L_0x002a:
                com.plaid.internal.nh r1 = r6.f22970d
                r1.a((java.util.Collection<com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$SDKEvent>) r7)
            L_0x002f:
                com.plaid.internal.nh r7 = r6.f22970d
                kotlin.jvm.functions.Function1<? super com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$Transition, kotlin.Unit> r1 = r7.f22956f
                if (r1 != 0) goto L_0x0036
                goto L_0x0044
            L_0x0036:
                r6.f22967a = r1
                r6.f22968b = r3
                java.lang.Object r7 = com.plaid.internal.nh.a((com.plaid.internal.nh) r7, (kotlin.coroutines.d) r6)
                if (r7 != r0) goto L_0x0041
                return r0
            L_0x0041:
                r1.invoke(r7)
            L_0x0044:
                com.plaid.internal.nh r7 = r6.f22970d
                com.plaid.internal.q7 r7 = r7.b()
                com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneOutput[] r1 = new com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneOutput[r3]
                r3 = 0
                com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneOutput$a r4 = r6.f22971e
                com.plaid.internal.nh r5 = r6.f22970d
                com.plaid.internal.lh r5 = r5.f22951a
                java.lang.String r5 = r5.f22775b
                com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneOutput$a r4 = r4.b(r5)
                java.lang.String r5 = r6.f22972f
                com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneOutput$a r4 = r4.a((java.lang.String) r5)
                com.google.protobuf.GeneratedMessageLite r4 = r4.build()
                com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneOutput r4 = (com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneOutput) r4
                r1[r3] = r4
                r3 = 0
                r6.f22967a = r3
                r6.f22968b = r2
                java.lang.Object r7 = r7.a((com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneOutput[]) r1, (kotlin.coroutines.d<? super kotlin.Unit>) r6)
                if (r7 != r0) goto L_0x0073
                return r0
            L_0x0073:
                kotlin.Unit r7 = kotlin.Unit.f39065a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.plaid.internal.nh.e.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @kotlin.coroutines.jvm.internal.f(c = "com.plaid.internal.workflow.panes.WorkflowViewModel", f = "WorkflowViewModel.kt", l = {147}, m = "shouldShowBackButton$link_sdk_release")
    public static final class f extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: a  reason: collision with root package name */
        public /* synthetic */ Object f22973a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ nh f22974b;

        /* renamed from: c  reason: collision with root package name */
        public int f22975c;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public f(nh nhVar, kotlin.coroutines.d<? super f> dVar) {
            super(dVar);
            this.f22974b = nhVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f22973a = obj;
            this.f22975c |= Integer.MIN_VALUE;
            return this.f22974b.c(this);
        }
    }

    @kotlin.coroutines.jvm.internal.f(c = "com.plaid.internal.workflow.panes.WorkflowViewModel", f = "WorkflowViewModel.kt", l = {148}, m = "shouldShowExitButton$link_sdk_release")
    public static final class g extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: a  reason: collision with root package name */
        public /* synthetic */ Object f22976a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ nh f22977b;

        /* renamed from: c  reason: collision with root package name */
        public int f22978c;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public g(nh nhVar, kotlin.coroutines.d<? super g> dVar) {
            super(dVar);
            this.f22977b = nhVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f22976a = obj;
            this.f22978c |= Integer.MIN_VALUE;
            return this.f22977b.d(this);
        }
    }

    @kotlin.coroutines.jvm.internal.f(c = "com.plaid.internal.workflow.panes.WorkflowViewModel$shouldSubmitAfterTryToHandleOverride$1$1", f = "WorkflowViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class h extends l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ nh f22979a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ Common$LocalAction f22980b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public h(nh nhVar, Common$LocalAction common$LocalAction, kotlin.coroutines.d<? super h> dVar) {
            super(2, dVar);
            this.f22979a = nhVar;
            this.f22980b = common$LocalAction;
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new h(this.f22979a, this.f22980b, dVar);
        }

        public Object invoke(Object obj, Object obj2) {
            m0 m0Var = (m0) obj;
            return new h(this.f22979a, this.f22980b, (kotlin.coroutines.d) obj2).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object unused = d.f();
            u.b(obj);
            p8 p8Var = this.f22979a.f22955e;
            if (p8Var == null) {
                p8Var = null;
            }
            lh lhVar = this.f22979a.f22951a;
            String id2 = this.f22980b.getId();
            p8Var.getClass();
            p8Var.a(lhVar.f22774a, p8Var.a().a(Workflow$LinkWorkflowEventRequest.ActionOverride.newBuilder().a(lhVar.f22776c).b(id2)));
            return Unit.f39065a;
        }
    }

    @kotlin.coroutines.jvm.internal.f(c = "com.plaid.internal.workflow.panes.WorkflowViewModel$shouldSubmitAfterTryToHandleOverride$4", f = "WorkflowViewModel.kt", l = {123}, m = "invokeSuspend")
    public static final class i extends l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        public int f22981a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ nh f22982b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public i(nh nhVar, kotlin.coroutines.d<? super i> dVar) {
            super(2, dVar);
            this.f22982b = nhVar;
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new i(this.f22982b, dVar);
        }

        public Object invoke(Object obj, Object obj2) {
            m0 m0Var = (m0) obj;
            return new i(this.f22982b, (kotlin.coroutines.d) obj2).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f22981a;
            if (i10 == 0) {
                u.b(obj);
                q7 b10 = this.f22982b.b();
                this.f22981a = 1;
                if (b10.a((kotlin.coroutines.d<? super Unit>) this) == f10) {
                    return f10;
                }
            } else if (i10 == 1) {
                u.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.f39065a;
        }
    }

    public nh(@NotNull lh lhVar, @NotNull xa xaVar) {
        this.f22951a = lhVar;
        this.f22952b = xaVar;
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0040  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0056  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0068  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0028  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object a(com.plaid.internal.nh r6, kotlin.coroutines.d r7) {
        /*
            r6.getClass()
            boolean r0 = r7 instanceof com.plaid.internal.oh
            if (r0 == 0) goto L_0x0016
            r0 = r7
            com.plaid.internal.oh r0 = (com.plaid.internal.oh) r0
            int r1 = r0.f23011d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0016
            int r1 = r1 - r2
            r0.f23011d = r1
            goto L_0x001b
        L_0x0016:
            com.plaid.internal.oh r0 = new com.plaid.internal.oh
            r0.<init>(r6, r7)
        L_0x001b:
            java.lang.Object r7 = r0.f23009b
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f23011d
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L_0x0040
            if (r2 == r5) goto L_0x0038
            if (r2 != r4) goto L_0x0030
            sk.u.b(r7)
            goto L_0x0061
        L_0x0030:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L_0x0038:
            java.lang.Object r6 = r0.f23008a
            com.plaid.internal.nh r6 = (com.plaid.internal.nh) r6
            sk.u.b(r7)
            goto L_0x004e
        L_0x0040:
            sk.u.b(r7)
            r0.f23008a = r6
            r0.f23011d = r5
            java.lang.Object r7 = r6.a((kotlin.coroutines.d<? super com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$Navigation>) r0)
            if (r7 != r1) goto L_0x004e
            goto L_0x0069
        L_0x004e:
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$Navigation r7 = (com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$Navigation) r7
            boolean r7 = r7.hasTransition()
            if (r7 == 0) goto L_0x0068
            r0.f23008a = r3
            r0.f23011d = r4
            java.lang.Object r7 = r6.a((kotlin.coroutines.d<? super com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$Navigation>) r0)
            if (r7 != r1) goto L_0x0061
            goto L_0x0069
        L_0x0061:
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$Navigation r7 = (com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$Navigation) r7
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$Transition r1 = r7.getTransition()
            goto L_0x0069
        L_0x0068:
            r1 = r3
        L_0x0069:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.plaid.internal.nh.a(com.plaid.internal.nh, kotlin.coroutines.d):java.lang.Object");
    }

    public abstract void a();

    @NotNull
    public final q7 b() {
        q7 q7Var = this.f22953c;
        if (q7Var != null) {
            return q7Var;
        }
        return null;
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0031  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object c(@org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super java.lang.Boolean> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.plaid.internal.nh.f
            if (r0 == 0) goto L_0x0013
            r0 = r5
            com.plaid.internal.nh$f r0 = (com.plaid.internal.nh.f) r0
            int r1 = r0.f22975c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f22975c = r1
            goto L_0x0018
        L_0x0013:
            com.plaid.internal.nh$f r0 = new com.plaid.internal.nh$f
            r0.<init>(r4, r5)
        L_0x0018:
            java.lang.Object r5 = r0.f22973a
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f22975c
            r3 = 1
            if (r2 == 0) goto L_0x0031
            if (r2 != r3) goto L_0x0029
            sk.u.b(r5)
            goto L_0x003d
        L_0x0029:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L_0x0031:
            sk.u.b(r5)
            r0.f22975c = r3
            java.lang.Object r5 = r4.a((kotlin.coroutines.d<? super com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$Navigation>) r0)
            if (r5 != r1) goto L_0x003d
            return r1
        L_0x003d:
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$Navigation r5 = (com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$Navigation) r5
            boolean r5 = r5.getBackVisible()
            java.lang.Boolean r5 = kotlin.coroutines.jvm.internal.b.a(r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.plaid.internal.nh.c(kotlin.coroutines.d):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0031  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object d(@org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super java.lang.Boolean> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.plaid.internal.nh.g
            if (r0 == 0) goto L_0x0013
            r0 = r5
            com.plaid.internal.nh$g r0 = (com.plaid.internal.nh.g) r0
            int r1 = r0.f22978c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f22978c = r1
            goto L_0x0018
        L_0x0013:
            com.plaid.internal.nh$g r0 = new com.plaid.internal.nh$g
            r0.<init>(r4, r5)
        L_0x0018:
            java.lang.Object r5 = r0.f22976a
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f22978c
            r3 = 1
            if (r2 == 0) goto L_0x0031
            if (r2 != r3) goto L_0x0029
            sk.u.b(r5)
            goto L_0x003d
        L_0x0029:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L_0x0031:
            sk.u.b(r5)
            r0.f22978c = r3
            java.lang.Object r5 = r4.a((kotlin.coroutines.d<? super com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$Navigation>) r0)
            if (r5 != r1) goto L_0x003d
            return r1
        L_0x003d:
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$Navigation r5 = (com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$Navigation) r5
            boolean r5 = r5.getExitVisible()
            java.lang.Boolean r5 = kotlin.coroutines.jvm.internal.b.a(r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.plaid.internal.nh.d(kotlin.coroutines.d):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0031  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object b(@org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super com.plaid.internal.f> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.plaid.internal.nh.c
            if (r0 == 0) goto L_0x0013
            r0 = r5
            com.plaid.internal.nh$c r0 = (com.plaid.internal.nh.c) r0
            int r1 = r0.f22963c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f22963c = r1
            goto L_0x0018
        L_0x0013:
            com.plaid.internal.nh$c r0 = new com.plaid.internal.nh$c
            r0.<init>(r4, r5)
        L_0x0018:
            java.lang.Object r5 = r0.f22961a
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f22963c
            r3 = 1
            if (r2 == 0) goto L_0x0031
            if (r2 != r3) goto L_0x0029
            sk.u.b(r5)
            goto L_0x003d
        L_0x0029:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L_0x0031:
            sk.u.b(r5)
            r0.f22963c = r3
            java.lang.Object r5 = r4.a((kotlin.coroutines.d<? super com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$Navigation>) r0)
            if (r5 != r1) goto L_0x003d
            return r1
        L_0x003d:
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$Navigation r5 = (com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$Navigation) r5
            com.plaid.internal.f r5 = r5.getLogo()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.plaid.internal.nh.b(kotlin.coroutines.d):java.lang.Object");
    }

    public final Object a(@NotNull lh lhVar, @NotNull kotlin.coroutines.d<? super Pane$PaneRendering> dVar) {
        return ln.i.g(c1.b(), new d(this, lhVar, (kotlin.coroutines.d<? super d>) null), dVar);
    }

    @NotNull
    public final y1 a(@NotNull String str, @NotNull Pane$PaneOutput.a aVar, Collection<Common$SDKEvent> collection) {
        return k.d(v0.a(this), (CoroutineContext) null, (o0) null, new e(collection, this, aVar, str, (kotlin.coroutines.d<? super e>) null), 3, (Object) null);
    }

    public final boolean a(Common$ButtonContent common$ButtonContent, Function1<? super Common$LocalAction, Boolean> function1) {
        Common$LocalAction actionOverride;
        if (!(common$ButtonContent != null && common$ButtonContent.hasActionOverride()) || (actionOverride = common$ButtonContent.getActionOverride()) == null) {
            return true;
        }
        y1 unused = k.d(v0.a(this), (CoroutineContext) null, (o0) null, new h(this, actionOverride, (kotlin.coroutines.d<? super h>) null), 3, (Object) null);
        return a(actionOverride, function1);
    }

    /* JADX WARNING: Removed duplicated region for block: B:42:0x008d A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean a(@org.jetbrains.annotations.NotNull com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$LocalAction r11, kotlin.jvm.functions.Function1<? super com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$LocalAction, java.lang.Boolean> r12) {
        /*
            r10 = this;
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$LocalAction$a r0 = r11.getActionCase()
            if (r0 != 0) goto L_0x0008
            r0 = -1
            goto L_0x0010
        L_0x0008:
            int[] r1 = com.plaid.internal.nh.a.f22957a
            int r0 = r0.ordinal()
            r0 = r1[r0]
        L_0x0010:
            r1 = 0
            r2 = 0
            r3 = 1
            switch(r0) {
                case 1: goto L_0x00b7;
                case 2: goto L_0x00a4;
                case 3: goto L_0x008f;
                case 4: goto L_0x0073;
                case 5: goto L_0x0058;
                case 6: goto L_0x003d;
                case 7: goto L_0x0022;
                case 8: goto L_0x001c;
                default: goto L_0x0016;
            }
        L_0x0016:
            sk.r r11 = new sk.r
            r11.<init>()
            throw r11
        L_0x001c:
            sk.s r11 = new sk.s
            r11.<init>(r1, r3, r1)
            throw r11
        L_0x0022:
            if (r12 != 0) goto L_0x0025
            goto L_0x0033
        L_0x0025:
            java.lang.Object r12 = r12.invoke(r11)
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r12 = r12.booleanValue()
            if (r12 != r3) goto L_0x0033
            r12 = 1
            goto L_0x0034
        L_0x0033:
            r12 = 0
        L_0x0034:
            if (r12 != 0) goto L_0x008d
            boolean r11 = r11.getAlsoSubmitAction()
            if (r11 == 0) goto L_0x00c9
            goto L_0x008d
        L_0x003d:
            if (r12 != 0) goto L_0x0040
            goto L_0x004e
        L_0x0040:
            java.lang.Object r12 = r12.invoke(r11)
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r12 = r12.booleanValue()
            if (r12 != r3) goto L_0x004e
            r12 = 1
            goto L_0x004f
        L_0x004e:
            r12 = 0
        L_0x004f:
            if (r12 != 0) goto L_0x008d
            boolean r11 = r11.getAlsoSubmitAction()
            if (r11 == 0) goto L_0x00c9
            goto L_0x008d
        L_0x0058:
            if (r12 != 0) goto L_0x005b
            goto L_0x0069
        L_0x005b:
            java.lang.Object r12 = r12.invoke(r11)
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r12 = r12.booleanValue()
            if (r12 != r3) goto L_0x0069
            r12 = 1
            goto L_0x006a
        L_0x0069:
            r12 = 0
        L_0x006a:
            if (r12 != 0) goto L_0x008d
            boolean r11 = r11.getAlsoSubmitAction()
            if (r11 == 0) goto L_0x00c9
            goto L_0x008d
        L_0x0073:
            if (r12 != 0) goto L_0x0076
            goto L_0x0084
        L_0x0076:
            java.lang.Object r12 = r12.invoke(r11)
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r12 = r12.booleanValue()
            if (r12 != r3) goto L_0x0084
            r12 = 1
            goto L_0x0085
        L_0x0084:
            r12 = 0
        L_0x0085:
            if (r12 != 0) goto L_0x008d
            boolean r11 = r11.getAlsoSubmitAction()
            if (r11 == 0) goto L_0x00c9
        L_0x008d:
            r2 = 1
            goto L_0x00c9
        L_0x008f:
            ln.m0 r4 = androidx.lifecycle.v0.a(r10)
            com.plaid.internal.nh$i r7 = new com.plaid.internal.nh$i
            r7.<init>(r10, r1)
            r5 = 0
            r6 = 0
            r8 = 3
            r9 = 0
            ln.y1 unused = ln.k.d(r4, r5, r6, r7, r8, r9)
            boolean r2 = r11.getAlsoSubmitAction()
            goto L_0x00c9
        L_0x00a4:
            java.lang.String r12 = r11.getCallPhoneNumber()
            if (r12 != 0) goto L_0x00ab
            goto L_0x00b2
        L_0x00ab:
            com.plaid.internal.q7 r0 = r10.b()
            r0.b((java.lang.String) r12)
        L_0x00b2:
            boolean r2 = r11.getAlsoSubmitAction()
            goto L_0x00c9
        L_0x00b7:
            java.lang.String r12 = r11.getNavigateToUrl()
            if (r12 != 0) goto L_0x00be
            goto L_0x00c5
        L_0x00be:
            com.plaid.internal.q7 r0 = r10.b()
            r0.a((java.lang.String) r12)
        L_0x00c5:
            boolean r2 = r11.getAlsoSubmitAction()
        L_0x00c9:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.plaid.internal.nh.a(com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$LocalAction, kotlin.jvm.functions.Function1):boolean");
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0031  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object a(kotlin.coroutines.d<? super com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$Navigation> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.plaid.internal.nh.b
            if (r0 == 0) goto L_0x0013
            r0 = r5
            com.plaid.internal.nh$b r0 = (com.plaid.internal.nh.b) r0
            int r1 = r0.f22960c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f22960c = r1
            goto L_0x0018
        L_0x0013:
            com.plaid.internal.nh$b r0 = new com.plaid.internal.nh$b
            r0.<init>(r4, r5)
        L_0x0018:
            java.lang.Object r5 = r0.f22958a
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f22960c
            r3 = 1
            if (r2 == 0) goto L_0x0031
            if (r2 != r3) goto L_0x0029
            sk.u.b(r5)
            goto L_0x003f
        L_0x0029:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L_0x0031:
            sk.u.b(r5)
            com.plaid.internal.lh r5 = r4.f22951a
            r0.f22960c = r3
            java.lang.Object r5 = r4.a((com.plaid.internal.lh) r5, (kotlin.coroutines.d<? super com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering>) r0)
            if (r5 != r1) goto L_0x003f
            return r1
        L_0x003f:
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering r5 = (com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering) r5
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$Navigation r5 = r5.getNavigation()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.plaid.internal.nh.a(kotlin.coroutines.d):java.lang.Object");
    }

    public final void a(Collection<Common$SDKEvent> collection) {
        Function1<LinkEvent, Unit> linkEventListenerInternal$link_sdk_release;
        if (collection != null) {
            for (Common$SDKEvent common$SDKEvent : collection) {
                if (!Intrinsics.a(common$SDKEvent, Common$SDKEvent.getDefaultInstance()) && (linkEventListenerInternal$link_sdk_release = Plaid.INSTANCE.getLinkEventListenerInternal$link_sdk_release()) != null) {
                    linkEventListenerInternal$link_sdk_release.invoke(oe.a(common$SDKEvent));
                }
            }
        }
    }
}
