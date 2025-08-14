package com.plaid.internal;

import com.google.gson.internal.LinkedTreeMap;
import com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowNextRequest;
import com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowNextResponse;
import com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowStartRequest;
import com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowStartResponse;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneOutput;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering;
import com.plaid.internal.j8;
import com.plaid.internal.m9;
import com.plaid.internal.xd;
import com.plaid.link.R;
import com.plaid.link.result.LinkErrorCode;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import ln.c1;
import ln.j0;
import ln.m0;
import org.jetbrains.annotations.NotNull;
import sk.r;
import sk.u;

public final class l8 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final ch f22683a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final za f22684b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public final p8 f22685c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public final t4 f22686d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public final dh f22687e;

    @kotlin.coroutines.jvm.internal.f(c = "com.plaid.internal.workflow.LinkStateReducer", f = "LinkStateReducer.kt", l = {102, 104, 115, 128}, m = "callWorkflowStart")
    public static final class a extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: a  reason: collision with root package name */
        public Object f22688a;

        /* renamed from: b  reason: collision with root package name */
        public Object f22689b;

        /* renamed from: c  reason: collision with root package name */
        public Object f22690c;

        /* renamed from: d  reason: collision with root package name */
        public Object f22691d;

        /* renamed from: e  reason: collision with root package name */
        public /* synthetic */ Object f22692e;

        /* renamed from: f  reason: collision with root package name */
        public final /* synthetic */ l8 f22693f;

        /* renamed from: g  reason: collision with root package name */
        public int f22694g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(l8 l8Var, kotlin.coroutines.d<? super a> dVar) {
            super(dVar);
            this.f22693f = l8Var;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f22692e = obj;
            this.f22694g |= Integer.MIN_VALUE;
            return this.f22693f.a((Workflow$LinkWorkflowStartRequest) null, (String) null, (String) null, (String) null, (kotlin.coroutines.d<? super j8>) this);
        }
    }

    @kotlin.coroutines.jvm.internal.f(c = "com.plaid.internal.workflow.LinkStateReducer$callWorkflowStart$networkResponse$1", f = "LinkStateReducer.kt", l = {102}, m = "invokeSuspend")
    public static final class b extends l implements Function2<m0, kotlin.coroutines.d<? super m9<? extends Workflow$LinkWorkflowStartResponse, ? extends Object>>, Object> {

        /* renamed from: a  reason: collision with root package name */
        public int f22695a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ l8 f22696b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ Workflow$LinkWorkflowStartRequest f22697c;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(l8 l8Var, Workflow$LinkWorkflowStartRequest workflow$LinkWorkflowStartRequest, kotlin.coroutines.d<? super b> dVar) {
            super(2, dVar);
            this.f22696b = l8Var;
            this.f22697c = workflow$LinkWorkflowStartRequest;
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new b(this.f22696b, this.f22697c, dVar);
        }

        public Object invoke(Object obj, Object obj2) {
            m0 m0Var = (m0) obj;
            return new b(this.f22696b, this.f22697c, (kotlin.coroutines.d) obj2).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f22695a;
            if (i10 == 0) {
                u.b(obj);
                ch chVar = this.f22696b.f22683a;
                Workflow$LinkWorkflowStartRequest workflow$LinkWorkflowStartRequest = this.f22697c;
                this.f22695a = 1;
                obj = chVar.a(workflow$LinkWorkflowStartRequest, (kotlin.coroutines.d<? super m9<Workflow$LinkWorkflowStartResponse, ? extends Object>>) this);
                if (obj == f10) {
                    return f10;
                }
            } else if (i10 == 1) {
                u.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return obj;
        }
    }

    @kotlin.coroutines.jvm.internal.f(c = "com.plaid.internal.workflow.LinkStateReducer", f = "LinkStateReducer.kt", l = {342, 342, 349, 357}, m = "exitFromCurrentState")
    public static final class c extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: a  reason: collision with root package name */
        public Object f22698a;

        /* renamed from: b  reason: collision with root package name */
        public Object f22699b;

        /* renamed from: c  reason: collision with root package name */
        public Object f22700c;

        /* renamed from: d  reason: collision with root package name */
        public Object f22701d;

        /* renamed from: e  reason: collision with root package name */
        public /* synthetic */ Object f22702e;

        /* renamed from: f  reason: collision with root package name */
        public final /* synthetic */ l8 f22703f;

        /* renamed from: g  reason: collision with root package name */
        public int f22704g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public c(l8 l8Var, kotlin.coroutines.d<? super c> dVar) {
            super(dVar);
            this.f22703f = l8Var;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f22702e = obj;
            this.f22704g |= Integer.MIN_VALUE;
            return this.f22703f.a((j8) null, this);
        }
    }

    @kotlin.coroutines.jvm.internal.f(c = "com.plaid.internal.workflow.LinkStateReducer", f = "LinkStateReducer.kt", l = {481}, m = "handleError")
    public static final class d extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: a  reason: collision with root package name */
        public Object f22705a;

        /* renamed from: b  reason: collision with root package name */
        public /* synthetic */ Object f22706b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ l8 f22707c;

        /* renamed from: d  reason: collision with root package name */
        public int f22708d;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public d(l8 l8Var, kotlin.coroutines.d<? super d> dVar) {
            super(dVar);
            this.f22707c = l8Var;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f22706b = obj;
            this.f22708d |= Integer.MIN_VALUE;
            return this.f22707c.a((String) null, (s4) null, (kotlin.coroutines.d<? super j8.i>) this);
        }
    }

    @kotlin.coroutines.jvm.internal.f(c = "com.plaid.internal.workflow.LinkStateReducer", f = "LinkStateReducer.kt", l = {428, 436, 438}, m = "handleSuccess")
    public static final class e extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: a  reason: collision with root package name */
        public Object f22709a;

        /* renamed from: b  reason: collision with root package name */
        public Object f22710b;

        /* renamed from: c  reason: collision with root package name */
        public Object f22711c;

        /* renamed from: d  reason: collision with root package name */
        public Object f22712d;

        /* renamed from: e  reason: collision with root package name */
        public Object f22713e;

        /* renamed from: f  reason: collision with root package name */
        public Object f22714f;

        /* renamed from: g  reason: collision with root package name */
        public Object f22715g;

        /* renamed from: h  reason: collision with root package name */
        public Object f22716h;

        /* renamed from: i  reason: collision with root package name */
        public Object f22717i;

        /* renamed from: j  reason: collision with root package name */
        public Object f22718j;

        /* renamed from: k  reason: collision with root package name */
        public /* synthetic */ Object f22719k;

        /* renamed from: l  reason: collision with root package name */
        public final /* synthetic */ l8 f22720l;

        /* renamed from: m  reason: collision with root package name */
        public int f22721m;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public e(l8 l8Var, kotlin.coroutines.d<? super e> dVar) {
            super(dVar);
            this.f22720l = l8Var;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f22719k = obj;
            this.f22721m |= Integer.MIN_VALUE;
            return this.f22720l.a((String) null, (String) null, (String) null, (String) null, (Pane$PaneRendering) null, (List<Pane$PaneRendering>) null, (List<lh>) null, (String) null, this);
        }
    }

    @kotlin.coroutines.jvm.internal.f(c = "com.plaid.internal.workflow.LinkStateReducer", f = "LinkStateReducer.kt", l = {223, 230, 239}, m = "next")
    public static final class f extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: a  reason: collision with root package name */
        public Object f22722a;

        /* renamed from: b  reason: collision with root package name */
        public Object f22723b;

        /* renamed from: c  reason: collision with root package name */
        public Object f22724c;

        /* renamed from: d  reason: collision with root package name */
        public Object f22725d;

        /* renamed from: e  reason: collision with root package name */
        public /* synthetic */ Object f22726e;

        /* renamed from: f  reason: collision with root package name */
        public final /* synthetic */ l8 f22727f;

        /* renamed from: g  reason: collision with root package name */
        public int f22728g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public f(l8 l8Var, kotlin.coroutines.d<? super f> dVar) {
            super(dVar);
            this.f22727f = l8Var;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f22726e = obj;
            this.f22728g |= Integer.MIN_VALUE;
            return this.f22727f.a((j8) null, (List<Pane$PaneOutput>) null, (kotlin.coroutines.d<? super j8>) this);
        }
    }

    @kotlin.coroutines.jvm.internal.f(c = "com.plaid.internal.workflow.LinkStateReducer$next$networkResponse$1", f = "LinkStateReducer.kt", l = {224}, m = "invokeSuspend")
    public static final class g extends l implements Function1<kotlin.coroutines.d<? super m9<? extends Workflow$LinkWorkflowNextResponse, ? extends Object>>, Object> {

        /* renamed from: a  reason: collision with root package name */
        public int f22729a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ l8 f22730b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ Workflow$LinkWorkflowNextRequest f22731c;

        @kotlin.coroutines.jvm.internal.f(c = "com.plaid.internal.workflow.LinkStateReducer$next$networkResponse$1$1", f = "LinkStateReducer.kt", l = {225}, m = "invokeSuspend")
        public static final class a extends l implements Function2<m0, kotlin.coroutines.d<? super m9<? extends Workflow$LinkWorkflowNextResponse, ? extends Object>>, Object> {

            /* renamed from: a  reason: collision with root package name */
            public int f22732a;

            /* renamed from: b  reason: collision with root package name */
            public final /* synthetic */ l8 f22733b;

            /* renamed from: c  reason: collision with root package name */
            public final /* synthetic */ Workflow$LinkWorkflowNextRequest f22734c;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            public a(l8 l8Var, Workflow$LinkWorkflowNextRequest workflow$LinkWorkflowNextRequest, kotlin.coroutines.d<? super a> dVar) {
                super(2, dVar);
                this.f22733b = l8Var;
                this.f22734c = workflow$LinkWorkflowNextRequest;
            }

            @NotNull
            public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
                return new a(this.f22733b, this.f22734c, dVar);
            }

            public Object invoke(Object obj, Object obj2) {
                m0 m0Var = (m0) obj;
                return new a(this.f22733b, this.f22734c, (kotlin.coroutines.d) obj2).invokeSuspend(Unit.f39065a);
            }

            public final Object invokeSuspend(@NotNull Object obj) {
                Object f10 = d.f();
                int i10 = this.f22732a;
                if (i10 == 0) {
                    u.b(obj);
                    ch chVar = this.f22733b.f22683a;
                    Workflow$LinkWorkflowNextRequest workflow$LinkWorkflowNextRequest = this.f22734c;
                    this.f22732a = 1;
                    obj = chVar.a(workflow$LinkWorkflowNextRequest, (kotlin.coroutines.d<? super m9<Workflow$LinkWorkflowNextResponse, ? extends Object>>) this);
                    if (obj == f10) {
                        return f10;
                    }
                } else if (i10 == 1) {
                    u.b(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                return obj;
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public g(l8 l8Var, Workflow$LinkWorkflowNextRequest workflow$LinkWorkflowNextRequest, kotlin.coroutines.d<? super g> dVar) {
            super(1, dVar);
            this.f22730b = l8Var;
            this.f22731c = workflow$LinkWorkflowNextRequest;
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(@NotNull kotlin.coroutines.d<?> dVar) {
            return new g(this.f22730b, this.f22731c, dVar);
        }

        public Object invoke(Object obj) {
            return new g(this.f22730b, this.f22731c, (kotlin.coroutines.d) obj).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f22729a;
            if (i10 == 0) {
                u.b(obj);
                j0 b10 = c1.b();
                a aVar = new a(this.f22730b, this.f22731c, (kotlin.coroutines.d<? super a>) null);
                this.f22729a = 1;
                obj = ln.i.g(b10, aVar, this);
                if (obj == f10) {
                    return f10;
                }
            } else if (i10 == 1) {
                u.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return obj;
        }
    }

    @kotlin.coroutines.jvm.internal.f(c = "com.plaid.internal.workflow.LinkStateReducer", f = "LinkStateReducer.kt", l = {293, 298, 305, 332}, m = "previous")
    public static final class h extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: a  reason: collision with root package name */
        public Object f22735a;

        /* renamed from: b  reason: collision with root package name */
        public Object f22736b;

        /* renamed from: c  reason: collision with root package name */
        public Object f22737c;

        /* renamed from: d  reason: collision with root package name */
        public Object f22738d;

        /* renamed from: e  reason: collision with root package name */
        public Object f22739e;

        /* renamed from: f  reason: collision with root package name */
        public /* synthetic */ Object f22740f;

        /* renamed from: g  reason: collision with root package name */
        public final /* synthetic */ l8 f22741g;

        /* renamed from: h  reason: collision with root package name */
        public int f22742h;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public h(l8 l8Var, kotlin.coroutines.d<? super h> dVar) {
            super(dVar);
            this.f22741g = l8Var;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f22740f = obj;
            this.f22742h |= Integer.MIN_VALUE;
            return this.f22741g.b((j8) null, this);
        }
    }

    @kotlin.coroutines.jvm.internal.f(c = "com.plaid.internal.workflow.LinkStateReducer", f = "LinkStateReducer.kt", l = {368, 386, 395, 403, 405}, m = "resume")
    public static final class i extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: a  reason: collision with root package name */
        public Object f22743a;

        /* renamed from: b  reason: collision with root package name */
        public Object f22744b;

        /* renamed from: c  reason: collision with root package name */
        public /* synthetic */ Object f22745c;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ l8 f22746d;

        /* renamed from: e  reason: collision with root package name */
        public int f22747e;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public i(l8 l8Var, kotlin.coroutines.d<? super i> dVar) {
            super(dVar);
            this.f22746d = l8Var;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f22745c = obj;
            this.f22747e |= Integer.MIN_VALUE;
            return this.f22746d.a((j8) null, (le) null, (kotlin.coroutines.d<? super j8>) this);
        }
    }

    @kotlin.coroutines.jvm.internal.f(c = "com.plaid.internal.workflow.LinkStateReducer", f = "LinkStateReducer.kt", l = {52, 60, 60, 70, 71, 76, 82}, m = "start")
    public static final class j extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: a  reason: collision with root package name */
        public Object f22748a;

        /* renamed from: b  reason: collision with root package name */
        public Object f22749b;

        /* renamed from: c  reason: collision with root package name */
        public /* synthetic */ Object f22750c;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ l8 f22751d;

        /* renamed from: e  reason: collision with root package name */
        public int f22752e;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public j(l8 l8Var, kotlin.coroutines.d<? super j> dVar) {
            super(dVar);
            this.f22751d = l8Var;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f22750c = obj;
            this.f22752e |= Integer.MIN_VALUE;
            return this.f22751d.c((j8) null, this);
        }
    }

    public l8(@NotNull ch chVar, @NotNull za zaVar, @NotNull p8 p8Var, @NotNull t4 t4Var, @NotNull dh dhVar) {
        this.f22683a = chVar;
        this.f22684b = zaVar;
        this.f22685c = p8Var;
        this.f22686d = t4Var;
        this.f22687e = dhVar;
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x0063  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0095  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x00b0  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x002c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object a(com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowStartRequest r24, java.lang.String r25, java.lang.String r26, java.lang.String r27, kotlin.coroutines.d<? super com.plaid.internal.j8> r28) {
        /*
            r23 = this;
            r0 = r23
            r1 = r28
            boolean r2 = r1 instanceof com.plaid.internal.l8.a
            if (r2 == 0) goto L_0x0017
            r2 = r1
            com.plaid.internal.l8$a r2 = (com.plaid.internal.l8.a) r2
            int r3 = r2.f22694g
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L_0x0017
            int r3 = r3 - r4
            r2.f22694g = r3
            goto L_0x001c
        L_0x0017:
            com.plaid.internal.l8$a r2 = new com.plaid.internal.l8$a
            r2.<init>(r0, r1)
        L_0x001c:
            r12 = r2
            java.lang.Object r1 = r12.f22692e
            java.lang.Object r2 = vk.d.f()
            int r3 = r12.f22694g
            r4 = 4
            r5 = 3
            r6 = 2
            r7 = 1
            r8 = 0
            if (r3 == 0) goto L_0x0063
            if (r3 == r7) goto L_0x004b
            if (r3 == r6) goto L_0x0046
            if (r3 == r5) goto L_0x0041
            if (r3 != r4) goto L_0x0039
            sk.u.b(r1)
            goto L_0x0235
        L_0x0039:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L_0x0041:
            sk.u.b(r1)
            goto L_0x01a5
        L_0x0046:
            sk.u.b(r1)
            goto L_0x00af
        L_0x004b:
            java.lang.Object r3 = r12.f22691d
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r9 = r12.f22690c
            java.lang.String r9 = (java.lang.String) r9
            java.lang.Object r10 = r12.f22689b
            java.lang.String r10 = (java.lang.String) r10
            java.lang.Object r11 = r12.f22688a
            com.plaid.internal.l8 r11 = (com.plaid.internal.l8) r11
            sk.u.b(r1)
            r17 = r3
            r14 = r9
            r3 = r11
            goto L_0x008d
        L_0x0063:
            sk.u.b(r1)
            ln.j0 r1 = ln.c1.b()
            com.plaid.internal.l8$b r3 = new com.plaid.internal.l8$b
            r9 = r24
            r3.<init>(r0, r9, r8)
            r12.f22688a = r0
            r9 = r25
            r12.f22689b = r9
            r10 = r26
            r12.f22690c = r10
            r11 = r27
            r12.f22691d = r11
            r12.f22694g = r7
            java.lang.Object r1 = ln.i.g(r1, r3, r12)
            if (r1 != r2) goto L_0x0088
            return r2
        L_0x0088:
            r3 = r0
            r14 = r10
            r17 = r11
            r10 = r9
        L_0x008d:
            com.plaid.internal.m9 r1 = (com.plaid.internal.m9) r1
            boolean r9 = r1.a()
            if (r9 == 0) goto L_0x00b0
            java.util.List r7 = kotlin.collections.r.j()
            r12.f22688a = r8
            r12.f22689b = r8
            r12.f22690c = r8
            r12.f22691d = r8
            r12.f22694g = r6
            java.lang.String r6 = ""
            r4 = r10
            r5 = r1
            r8 = r12
            java.lang.Object r1 = r3.a((java.lang.String) r4, r5, (java.lang.String) r6, (java.util.List<com.plaid.internal.lh>) r7, (kotlin.coroutines.d<? super com.plaid.internal.j8.i>) r8)
            if (r1 != r2) goto L_0x00af
            return r2
        L_0x00af:
            return r1
        L_0x00b0:
            com.plaid.internal.m9$c r1 = (com.plaid.internal.m9.c) r1
            T r1 = r1.f22821a
            com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowStartResponse r1 = (com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowStartResponse) r1
            boolean r9 = r1.hasWebviewFallback()
            r11 = 0
            if (r9 == 0) goto L_0x01a6
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$WebviewFallback r9 = r1.getWebviewFallback()
            java.lang.String r9 = r9.getUrl()
            int r9 = r9.length()
            if (r9 <= 0) goto L_0x00cd
            r9 = 1
            goto L_0x00ce
        L_0x00cd:
            r9 = 0
        L_0x00ce:
            if (r9 == 0) goto L_0x01a6
            java.lang.String r15 = r1.getWorkflowSessionId()
            java.lang.String r16 = r1.getRequestId()
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$WebviewFallback r1 = r1.getWebviewFallback()
            r12.f22688a = r8
            r12.f22689b = r8
            r12.f22690c = r8
            r12.f22691d = r8
            r12.f22694g = r5
            r3.getClass()
            java.lang.String r18 = r1.getUrl()
            int r8 = r18.length()
            if (r8 != 0) goto L_0x00f5
            r8 = 1
            goto L_0x00f6
        L_0x00f5:
            r8 = 0
        L_0x00f6:
            if (r8 == 0) goto L_0x010f
            java.lang.Throwable r6 = new java.lang.Throwable
            java.lang.String r1 = "Webview fallback URL was null"
            r6.<init>(r1)
            java.util.List r8 = kotlin.collections.r.j()
            java.lang.String r7 = ""
            r4 = r16
            r5 = r15
            r9 = r12
            java.lang.Object r1 = r3.a(r4, r5, r6, r7, r8, r9)
            goto L_0x01a2
        L_0x010f:
            com.plaid.internal.y2 r8 = r1.getMode()
            com.plaid.internal.y2 r9 = com.plaid.internal.y2.WEBVIEW_FALLBACK_MODE_OUT_OF_PROCESS
            if (r8 != r9) goto L_0x0145
            com.plaid.internal.j8$k r3 = new com.plaid.internal.j8$k
            java.lang.String r19 = r1.getWebviewFallbackId()
            com.plaid.internal.aa r4 = new com.plaid.internal.aa
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$WebviewFallback$Channel r5 = r1.getChannelFromWebview()
            java.lang.String r5 = r5.getId()
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$WebviewFallback$Channel r6 = r1.getChannelFromWebview()
            java.lang.String r6 = r6.getSecret()
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$WebviewFallback$Channel r1 = r1.getChannelFromWebview()
            long r7 = r1.getPollingIntervalMs()
            r4.<init>(r5, r6, r7)
            r21 = 0
            r22 = 128(0x80, float:1.794E-43)
            r13 = r3
            r20 = r4
            r13.<init>(r14, r15, r16, r17, r18, r19, r20, r21, r22)
            goto L_0x017e
        L_0x0145:
            com.plaid.internal.y2 r8 = r1.getMode()
            com.plaid.internal.y2 r9 = com.plaid.internal.y2.WEBVIEW_FALLBACK_MODE_IN_PROCESS
            if (r8 != r9) goto L_0x0180
            java.lang.String r19 = r1.getWebviewFallbackId()
            com.plaid.internal.w2 r1 = r1.getWebviewFallbackBackground()
            int[] r3 = com.plaid.internal.rg.f23235a
            int r1 = r1.ordinal()
            r1 = r3[r1]
            if (r1 == r7) goto L_0x0172
            if (r1 == r6) goto L_0x016f
            if (r1 == r5) goto L_0x016f
            if (r1 == r4) goto L_0x016f
            r3 = 5
            if (r1 != r3) goto L_0x0169
            goto L_0x016f
        L_0x0169:
            sk.r r1 = new sk.r
            r1.<init>()
            throw r1
        L_0x016f:
            r21 = 0
            goto L_0x0174
        L_0x0172:
            r21 = 1
        L_0x0174:
            com.plaid.internal.j8$k r3 = new com.plaid.internal.j8$k
            r20 = 0
            r22 = 64
            r13 = r3
            r13.<init>(r14, r15, r16, r17, r18, r19, r20, r21, r22)
        L_0x017e:
            r1 = r3
            goto L_0x01a2
        L_0x0180:
            java.lang.Throwable r6 = new java.lang.Throwable
            com.plaid.internal.y2 r1 = r1.getMode()
            java.lang.String r4 = "Unsupported webview fallback mode: "
            java.lang.String r1 = kotlin.jvm.internal.Intrinsics.i(r4, r1)
            r6.<init>(r1)
            com.plaid.internal.i9 r1 = com.plaid.internal.xd.f23628b
            r1.a(r6, r7)
            java.util.List r8 = kotlin.collections.r.j()
            java.lang.String r7 = ""
            r4 = r16
            r5 = r15
            r9 = r12
            java.lang.Object r1 = r3.a(r4, r5, r6, r7, r8, r9)
        L_0x01a2:
            if (r1 != r2) goto L_0x01a5
            return r2
        L_0x01a5:
            return r1
        L_0x01a6:
            com.plaid.internal.p8 r5 = r3.f22685c
            r5.getClass()
            java.lang.Long r7 = r5.f23076d
            if (r7 != 0) goto L_0x01b1
            r5 = r8
            goto L_0x01ce
        L_0x01b1:
            long r15 = r7.longValue()
            com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowEventRequest$Event$a r7 = r5.a()
            com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowEventRequest$ClientOpenDelay$a r9 = com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowEventRequest.ClientOpenDelay.newBuilder()
            java.lang.String r13 = java.lang.String.valueOf(r15)
            com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowEventRequest$ClientOpenDelay$a r9 = r9.a(r13)
            com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowEventRequest$Event$a r7 = r7.a((com.plaid.internal.core.protos.link.api.Workflow.LinkWorkflowEventRequest.ClientOpenDelay.a) r9)
            r5.a((java.lang.String) r10, (com.plaid.internal.core.protos.link.api.Workflow.LinkWorkflowEventRequest.Event.a) r7)
            kotlin.Unit r5 = kotlin.Unit.f39065a
        L_0x01ce:
            if (r5 != 0) goto L_0x01d7
            com.plaid.internal.xd$a r5 = com.plaid.internal.xd.f23627a
            java.lang.String r7 = "markOpenStart was not called before tracking open delay"
            com.plaid.internal.xd.a.c(r5, r7, r11, r6)
        L_0x01d7:
            com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowStartResponse$Events r5 = r1.getEvents()
            if (r5 != 0) goto L_0x01de
            goto L_0x0206
        L_0x01de:
            java.util.List r5 = r5.getOnAppearList()
            if (r5 != 0) goto L_0x01e5
            goto L_0x0206
        L_0x01e5:
            java.util.Iterator r5 = r5.iterator()
        L_0x01e9:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L_0x0206
            java.lang.Object r6 = r5.next()
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$SDKEvent r6 = (com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$SDKEvent) r6
            com.plaid.link.Plaid r7 = com.plaid.link.Plaid.INSTANCE
            kotlin.jvm.functions.Function1 r7 = r7.getLinkEventListenerInternal$link_sdk_release()
            if (r7 != 0) goto L_0x01fe
            goto L_0x01e9
        L_0x01fe:
            com.plaid.link.event.LinkEvent r6 = com.plaid.internal.oe.a(r6)
            r7.invoke(r6)
            goto L_0x01e9
        L_0x0206:
            java.lang.String r5 = r1.getWorkflowSessionId()
            java.lang.String r6 = r1.getContinuationToken()
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering r9 = r1.getNextPane()
            java.util.List r10 = r1.getAdditionalPanesList()
            java.lang.String r11 = r1.getRequestId()
            r12.f22688a = r8
            r12.f22689b = r8
            r12.f22690c = r8
            r12.f22691d = r8
            r12.f22694g = r4
            java.util.List r1 = kotlin.collections.r.j()
            r4 = r14
            r7 = r17
            r8 = r9
            r9 = r10
            r10 = r1
            java.lang.Object r1 = r3.a(r4, r5, r6, r7, r8, r9, r10, r11, r12)
            if (r1 != r2) goto L_0x0235
            return r2
        L_0x0235:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.plaid.internal.l8.a(com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowStartRequest, java.lang.String, java.lang.String, java.lang.String, kotlin.coroutines.d):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x007c  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x00fe  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x0100  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x0103  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x0118  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x012d  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x0151  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x015d  */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x01c9 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x01ca A[PHI: r2 
      PHI: (r2v2 java.lang.Object) = (r2v3 java.lang.Object), (r2v1 java.lang.Object) binds: [B:75:0x01c7, B:12:0x0038] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0030  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object b(@org.jetbrains.annotations.NotNull com.plaid.internal.j8 r27, @org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super com.plaid.internal.j8> r28) {
        /*
            r26 = this;
            r0 = r26
            r1 = r27
            r2 = r28
            boolean r3 = r2 instanceof com.plaid.internal.l8.h
            if (r3 == 0) goto L_0x0019
            r3 = r2
            com.plaid.internal.l8$h r3 = (com.plaid.internal.l8.h) r3
            int r4 = r3.f22742h
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L_0x0019
            int r4 = r4 - r5
            r3.f22742h = r4
            goto L_0x001e
        L_0x0019:
            com.plaid.internal.l8$h r3 = new com.plaid.internal.l8$h
            r3.<init>(r0, r2)
        L_0x001e:
            java.lang.Object r2 = r3.f22740f
            java.lang.Object r4 = vk.d.f()
            int r5 = r3.f22742h
            r6 = 0
            r7 = 4
            r8 = 3
            java.lang.String r9 = ""
            r10 = 2
            r11 = 1
            r12 = 0
            if (r5 == 0) goto L_0x007c
            if (r5 == r11) goto L_0x0065
            if (r5 == r10) goto L_0x0060
            if (r5 == r8) goto L_0x0045
            if (r5 != r7) goto L_0x003d
            sk.u.b(r2)
            goto L_0x01ca
        L_0x003d:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L_0x0045:
            java.lang.Object r1 = r3.f22739e
            com.plaid.internal.lh r1 = (com.plaid.internal.lh) r1
            java.lang.Object r5 = r3.f22738d
            java.util.List r5 = (java.util.List) r5
            java.lang.Object r13 = r3.f22737c
            com.plaid.internal.lh r13 = (com.plaid.internal.lh) r13
            java.lang.Object r14 = r3.f22736b
            com.plaid.internal.j8 r14 = (com.plaid.internal.j8) r14
            java.lang.Object r15 = r3.f22735a
            com.plaid.internal.l8 r15 = (com.plaid.internal.l8) r15
            sk.u.b(r2)
        L_0x005c:
            r23 = r5
            goto L_0x014d
        L_0x0060:
            sk.u.b(r2)
            goto L_0x0117
        L_0x0065:
            java.lang.Object r1 = r3.f22737c
            com.plaid.internal.lh r1 = (com.plaid.internal.lh) r1
            java.lang.Object r5 = r3.f22736b
            com.plaid.internal.j8 r5 = (com.plaid.internal.j8) r5
            java.lang.Object r13 = r3.f22735a
            com.plaid.internal.l8 r13 = (com.plaid.internal.l8) r13
            sk.u.b(r2)
            r25 = r2
            r2 = r1
            r1 = r5
            r5 = r25
            goto L_0x00ec
        L_0x007c:
            sk.u.b(r2)
            boolean r2 = r1 instanceof com.plaid.internal.j8.f
            if (r2 != 0) goto L_0x00d3
            boolean r2 = r1 instanceof com.plaid.internal.j8.h
            if (r2 == 0) goto L_0x0090
            r2 = r1
            com.plaid.internal.j8$h r2 = (com.plaid.internal.j8.h) r2
            java.lang.String r2 = r2.a()
            r7 = r2
            goto L_0x0091
        L_0x0090:
            r7 = r12
        L_0x0091:
            com.plaid.internal.j8$e r2 = new com.plaid.internal.j8$e
            java.lang.String r10 = r27.h()
            com.plaid.link.result.LinkExit r11 = new com.plaid.link.result.LinkExit
            com.plaid.link.result.LinkExitMetadata r13 = new com.plaid.link.result.LinkExitMetadata
            com.plaid.link.result.LinkExitMetadataStatus$REQUIRES_CREDENTIALS r4 = com.plaid.link.result.LinkExitMetadataStatus.REQUIRES_CREDENTIALS.INSTANCE
            r5 = 0
            java.lang.String r6 = r27.g()
            java.lang.String r1 = r27.g()
            if (r7 != 0) goto L_0x00a9
            goto L_0x00aa
        L_0x00a9:
            r9 = r7
        L_0x00aa:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r8 = "{\"link_session_id\":\""
            r3.append(r8)
            r3.append(r1)
            java.lang.String r1 = "\",\"request_id\":\""
            r3.append(r1)
            r3.append(r9)
            java.lang.String r1 = "\"}"
            r3.append(r1)
            java.lang.String r8 = r3.toString()
            r3 = r13
            r3.<init>(r4, r5, r6, r7, r8)
            r11.<init>(r12, r13)
            r2.<init>(r10, r11)
            return r2
        L_0x00d3:
            r2 = r1
            com.plaid.internal.j8$f r2 = (com.plaid.internal.j8.f) r2
            com.plaid.internal.lh r2 = r2.e()
            com.plaid.internal.za r5 = r0.f22684b
            r3.f22735a = r0
            r3.f22736b = r1
            r3.f22737c = r2
            r3.f22742h = r11
            java.lang.Object r5 = r5.a(r2, r3)
            if (r5 != r4) goto L_0x00eb
            return r4
        L_0x00eb:
            r13 = r0
        L_0x00ec:
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering r5 = (com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering) r5
            if (r5 != 0) goto L_0x00f1
            goto L_0x0100
        L_0x00f1:
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$Navigation r5 = r5.getNavigation()
            if (r5 != 0) goto L_0x00f8
            goto L_0x0100
        L_0x00f8:
            boolean r5 = r5.getBackVisible()
            if (r5 != 0) goto L_0x0100
            r5 = 1
            goto L_0x0101
        L_0x0100:
            r5 = 0
        L_0x0101:
            if (r5 == 0) goto L_0x0118
            com.plaid.internal.p8 r5 = r13.f22685c
            r5.a((com.plaid.internal.lh) r2, (com.plaid.internal.lh) r12)
            r3.f22735a = r12
            r3.f22736b = r12
            r3.f22737c = r12
            r3.f22742h = r10
            java.lang.Object r2 = r13.a(r1, r3)
            if (r2 != r4) goto L_0x0117
            return r4
        L_0x0117:
            return r2
        L_0x0118:
            r5 = r1
            com.plaid.internal.j8$f r5 = (com.plaid.internal.j8.f) r5
            java.util.List r5 = r5.c()
            java.util.List r5 = kotlin.collections.z.V0(r5)
            r14 = r1
            r15 = r13
            r13 = r2
        L_0x0126:
            boolean r1 = r5.isEmpty()
            r1 = r1 ^ r11
            if (r1 == 0) goto L_0x01b2
            int r1 = r5.size()
            int r1 = r1 - r11
            java.lang.Object r1 = r5.remove(r1)
            com.plaid.internal.lh r1 = (com.plaid.internal.lh) r1
            com.plaid.internal.za r2 = r15.f22684b
            r3.f22735a = r15
            r3.f22736b = r14
            r3.f22737c = r13
            r3.f22738d = r5
            r3.f22739e = r1
            r3.f22742h = r8
            java.lang.Object r2 = r2.a(r1, r3)
            if (r2 != r4) goto L_0x005c
            return r4
        L_0x014d:
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering r2 = (com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering) r2
            if (r2 != 0) goto L_0x015d
            com.plaid.internal.xd$a r2 = com.plaid.internal.xd.f23627a
            java.lang.String r5 = "Could not find pane for workflowId: "
            java.lang.String r1 = kotlin.jvm.internal.Intrinsics.i(r5, r1)
            com.plaid.internal.xd.a.c(r2, r1, r6, r10)
            goto L_0x0171
        L_0x015d:
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$Navigation r2 = r2.getNavigation()
            if (r2 != 0) goto L_0x0165
            r2 = r12
            goto L_0x0169
        L_0x0165:
            com.plaid.internal.ta r2 = r2.getBackStackBehavior()
        L_0x0169:
            if (r2 != 0) goto L_0x016d
            com.plaid.internal.ta r2 = com.plaid.internal.ta.BACK_STACK_BEHAVIOR_UNKNOWN
        L_0x016d:
            com.plaid.internal.ta r5 = com.plaid.internal.ta.BACK_STACK_BEHAVIOR_PERSISTENT
            if (r2 == r5) goto L_0x0174
        L_0x0171:
            r5 = r23
            goto L_0x0126
        L_0x0174:
            com.plaid.internal.p8 r2 = r15.f22685c
            r2.a((com.plaid.internal.lh) r13, (com.plaid.internal.lh) r1)
            boolean r2 = r14 instanceof com.plaid.internal.j8.h
            if (r2 == 0) goto L_0x0187
            r2 = r14
            com.plaid.internal.j8$h r2 = (com.plaid.internal.j8.h) r2
            java.lang.String r2 = r2.a()
            r24 = r2
            goto L_0x0189
        L_0x0187:
            r24 = r9
        L_0x0189:
            com.plaid.internal.j8$l r2 = new com.plaid.internal.j8$l
            java.lang.String r17 = r14.g()
            java.lang.String r18 = r14.h()
            r3 = r14
            com.plaid.internal.j8$f r3 = (com.plaid.internal.j8.f) r3
            java.lang.String r19 = r3.d()
            boolean r3 = r14 instanceof com.plaid.internal.j8.g
            if (r3 == 0) goto L_0x01a4
            com.plaid.internal.j8$g r14 = (com.plaid.internal.j8.g) r14
            java.lang.String r9 = r14.b()
        L_0x01a4:
            r20 = r9
            java.util.List r22 = kotlin.collections.r.j()
            r16 = r2
            r21 = r1
            r16.<init>(r17, r18, r19, r20, r21, r22, r23, r24)
            return r2
        L_0x01b2:
            com.plaid.internal.p8 r1 = r15.f22685c
            r1.a((com.plaid.internal.lh) r13, (com.plaid.internal.lh) r12)
            r3.f22735a = r12
            r3.f22736b = r12
            r3.f22737c = r12
            r3.f22738d = r12
            r3.f22739e = r12
            r3.f22742h = r7
            java.lang.Object r2 = r15.a(r14, r3)
            if (r2 != r4) goto L_0x01ca
            return r4
        L_0x01ca:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.plaid.internal.l8.b(com.plaid.internal.j8, kotlin.coroutines.d):java.lang.Object");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:105:0x035f, code lost:
        return r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:113:0x037c, code lost:
        if (((com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering) r1) != null) goto L_0x03a6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:114:0x037e, code lost:
        r9 = ((com.plaid.internal.j8.l) r0).f22574j;
        r10 = r0.h();
        r11 = new java.lang.Throwable("Current pane is null");
        r12 = ((com.plaid.internal.j8.l) r0).f22569e;
        r13 = kotlin.collections.r.j();
        r14.f22748a = null;
        r14.f22749b = null;
        r14.f22752e = 3;
        r1 = r8.a(r9, r10, r11, r12, r13, r14);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:115:0x03a2, code lost:
        if (r1 != r15) goto L_0x03a5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:116:0x03a4, code lost:
        return r15;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:117:0x03a5, code lost:
        return r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:118:0x03a6, code lost:
        return r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:125:0x03c2, code lost:
        if (r1 != null) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:126:0x03c4, code lost:
        r1 = r2.f22684b;
        r3 = r0.f();
        r2 = r2.f22686d;
        r4 = (com.plaid.internal.j8.i) r0;
        r2.getClass();
        r2 = r2.a(r2.f23297a.getString(com.plaid.link.R.string.plaid_error_fallback_header), r2.f23297a.getString(com.plaid.link.R.string.plaid_error_fallback_content), r2.f23297a.getString(com.plaid.link.R.string.plaid_error_fallback_button_text));
        r14.f22748a = r0;
        r14.f22749b = null;
        r14.f22752e = 5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:127:0x03fa, code lost:
        if (r1.a(r3, r2, r14) != r15) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:128:0x03fc, code lost:
        return r15;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:134:0x043e, code lost:
        return r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:141:0x046a, code lost:
        return r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:149:?, code lost:
        return r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:150:?, code lost:
        return r0;
     */
    /* JADX WARNING: Removed duplicated region for block: B:10:0x0033  */
    /* JADX WARNING: Removed duplicated region for block: B:11:0x0038  */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x003d  */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x0046  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0053  */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0058  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0066  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x006b  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x002b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object c(@org.jetbrains.annotations.NotNull com.plaid.internal.j8 r24, @org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super com.plaid.internal.j8> r25) {
        /*
            r23 = this;
            r7 = r23
            r0 = r24
            r1 = r25
            boolean r2 = r1 instanceof com.plaid.internal.l8.j
            if (r2 == 0) goto L_0x0019
            r2 = r1
            com.plaid.internal.l8$j r2 = (com.plaid.internal.l8.j) r2
            int r3 = r2.f22752e
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L_0x0019
            int r3 = r3 - r4
            r2.f22752e = r3
            goto L_0x001e
        L_0x0019:
            com.plaid.internal.l8$j r2 = new com.plaid.internal.l8$j
            r2.<init>(r7, r1)
        L_0x001e:
            r14 = r2
            java.lang.Object r1 = r14.f22750c
            java.lang.Object r15 = vk.d.f()
            int r2 = r14.f22752e
            r3 = 0
            switch(r2) {
                case 0: goto L_0x006b;
                case 1: goto L_0x0066;
                case 2: goto L_0x0058;
                case 3: goto L_0x0053;
                case 4: goto L_0x0046;
                case 5: goto L_0x003d;
                case 6: goto L_0x0038;
                case 7: goto L_0x0033;
                default: goto L_0x002b;
            }
        L_0x002b:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x0033:
            sk.u.b(r1)
            goto L_0x046a
        L_0x0038:
            sk.u.b(r1)
            goto L_0x043e
        L_0x003d:
            java.lang.Object r0 = r14.f22748a
            com.plaid.internal.j8 r0 = (com.plaid.internal.j8) r0
            sk.u.b(r1)
            goto L_0x03fd
        L_0x0046:
            java.lang.Object r0 = r14.f22749b
            com.plaid.internal.j8 r0 = (com.plaid.internal.j8) r0
            java.lang.Object r2 = r14.f22748a
            com.plaid.internal.l8 r2 = (com.plaid.internal.l8) r2
            sk.u.b(r1)
            goto L_0x03c2
        L_0x0053:
            sk.u.b(r1)
            goto L_0x03a5
        L_0x0058:
            java.lang.Object r0 = r14.f22749b
            com.plaid.internal.j8 r0 = (com.plaid.internal.j8) r0
            java.lang.Object r2 = r14.f22748a
            com.plaid.internal.l8 r2 = (com.plaid.internal.l8) r2
            sk.u.b(r1)
            r8 = r2
            goto L_0x037a
        L_0x0066:
            sk.u.b(r1)
            goto L_0x035f
        L_0x006b:
            sk.u.b(r1)
            boolean r1 = r0 instanceof com.plaid.internal.j8.a
            r2 = 2
            if (r1 == 0) goto L_0x0360
            com.plaid.internal.p8 r1 = r7.f22685c
            r1.getClass()
            long r4 = java.lang.System.currentTimeMillis()
            java.lang.Long r4 = java.lang.Long.valueOf(r4)
            r1.f23076d = r4
            com.plaid.internal.dh r1 = r7.f22687e
            r4 = r0
            com.plaid.internal.j8$a r4 = (com.plaid.internal.j8.a) r4
            r1.getClass()
            com.plaid.link.configuration.LinkPublicKeyConfiguration r5 = r4.f22527d
            java.lang.String r5 = r5.getToken()
            r6 = 1
            java.lang.String r8 = "institution"
            java.lang.String r9 = ""
            if (r5 == 0) goto L_0x012f
            java.lang.String r10 = "link-"
            r11 = 0
            boolean r2 = kotlin.text.r.R(r5, r10, r11, r2, r3)
            if (r2 == 0) goto L_0x012f
            com.plaid.internal.core.protos.link.workflow.primitives.Configuration$LinkTokenConfiguration$a r2 = com.plaid.internal.core.protos.link.workflow.primitives.Configuration$LinkTokenConfiguration.newBuilder()
            java.lang.String r3 = r4.f22526c
            com.plaid.internal.core.protos.link.workflow.primitives.Configuration$LinkTokenConfiguration$a r2 = r2.b(r3)
            com.plaid.internal.core.protos.link.workflow.primitives.Configuration$LinkTokenConfiguration$a r2 = r2.d(r5)
            java.lang.String r3 = r1.f22052c
            if (r3 != 0) goto L_0x00b3
            goto L_0x00b4
        L_0x00b3:
            r9 = r3
        L_0x00b4:
            com.plaid.internal.core.protos.link.workflow.primitives.Configuration$LinkTokenConfiguration$a r2 = r2.c(r9)
            com.plaid.link.configuration.LinkPublicKeyConfiguration r3 = r4.f22527d
            java.util.Map r3 = r3.getExtraParams()
            boolean r3 = r3.containsKey(r8)
            if (r3 == 0) goto L_0x00d3
            com.plaid.link.configuration.LinkPublicKeyConfiguration r3 = r4.f22527d
            java.util.Map r3 = r3.getExtraParams()
            java.lang.Object r3 = r3.get(r8)
            java.lang.String r3 = (java.lang.String) r3
            r2.a(r3)
        L_0x00d3:
            long r3 = java.lang.System.currentTimeMillis()
            com.google.protobuf.Timestamp$Builder r5 = com.google.protobuf.Timestamp.newBuilder()
            r8 = 1000(0x3e8, float:1.401E-42)
            long r8 = (long) r8
            long r12 = r3 / r8
            com.google.protobuf.Timestamp$Builder r5 = r5.setSeconds(r12)
            long r3 = r3 % r8
            r8 = 1000000(0xf4240, float:1.401298E-39)
            long r8 = (long) r8
            long r3 = r3 * r8
            int r4 = (int) r3
            com.google.protobuf.Timestamp$Builder r3 = r5.setNanos(r4)
            com.google.protobuf.GeneratedMessageLite r3 = r3.build()
            com.google.protobuf.Timestamp r3 = (com.google.protobuf.Timestamp) r3
            android.content.pm.PackageManager r4 = r1.f22055f
            android.content.Intent r5 = new android.content.Intent
            java.lang.String r8 = "android.support.customtabs.action.CustomTabsService"
            r5.<init>(r8)
            java.util.List r4 = r4.queryIntentServices(r5, r11)
            boolean r4 = r4.isEmpty()
            r4 = r4 ^ r6
            r4 = r4 ^ r6
            com.plaid.internal.core.protos.link.workflow.primitives.Configuration$ClientCapabilities$a r5 = com.plaid.internal.core.protos.link.workflow.primitives.Configuration$ClientCapabilities.newBuilder()
            com.plaid.internal.core.protos.link.workflow.primitives.Configuration$ClientCapabilities$a r4 = r5.a(r4)
            com.google.protobuf.GeneratedMessageLite r4 = r4.build()
            com.plaid.internal.core.protos.link.workflow.primitives.Configuration$ClientCapabilities r4 = (com.plaid.internal.core.protos.link.workflow.primitives.Configuration$ClientCapabilities) r4
            com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowStartRequest$a r1 = r1.a()
            com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowStartRequest$a r1 = r1.a((com.google.protobuf.Timestamp) r3)
            com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowStartRequest$a r1 = r1.a((com.plaid.internal.core.protos.link.workflow.primitives.Configuration$LinkTokenConfiguration.a) r2)
            com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowStartRequest$a r1 = r1.a((com.plaid.internal.core.protos.link.workflow.primitives.Configuration$ClientCapabilities) r4)
            com.google.protobuf.GeneratedMessageLite r1 = r1.build()
            com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowStartRequest r1 = (com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowStartRequest) r1
            goto L_0x0346
        L_0x012f:
            com.plaid.internal.core.protos.link.workflow.primitives.LocaleOuterClass$Locale$a r2 = com.plaid.internal.core.protos.link.workflow.primitives.LocaleOuterClass$Locale.newBuilder()
            com.plaid.link.configuration.LinkPublicKeyConfiguration r5 = r4.f22527d
            java.lang.String r5 = r5.getLanguage()
            com.plaid.internal.core.protos.link.workflow.primitives.LocaleOuterClass$Locale$a r2 = r2.a((java.lang.String) r5)
            com.plaid.link.configuration.LinkPublicKeyConfiguration r5 = r4.f22527d
            java.util.List r5 = r5.getCountryCodes()
            com.plaid.internal.core.protos.link.workflow.primitives.LocaleOuterClass$Locale$a r2 = r2.a((java.lang.Iterable<java.lang.String>) r5)
            com.plaid.internal.core.protos.link.workflow.primitives.Configuration$LinkConfiguration$b r5 = com.plaid.internal.core.protos.link.workflow.primitives.Configuration$LinkConfiguration.newBuilder()
            java.lang.String r10 = r4.f22526c
            com.plaid.internal.core.protos.link.workflow.primitives.Configuration$LinkConfiguration$b r5 = r5.d(r10)
            java.lang.String r10 = r1.f22052c
            if (r10 != 0) goto L_0x0156
            r10 = r9
        L_0x0156:
            com.plaid.internal.core.protos.link.workflow.primitives.Configuration$LinkConfiguration$b r5 = r5.e(r10)
            java.lang.String r10 = r1.f22054e
            com.plaid.internal.core.protos.link.workflow.primitives.Configuration$LinkConfiguration$b r5 = r5.g(r10)
            java.util.UUID r10 = java.util.UUID.randomUUID()
            java.lang.String r10 = r10.toString()
            com.plaid.internal.core.protos.link.workflow.primitives.Configuration$LinkConfiguration$b r5 = r5.f(r10)
            com.plaid.internal.core.protos.link.workflow.primitives.Configuration$LinkConfiguration$b r2 = r5.a((com.plaid.internal.core.protos.link.workflow.primitives.LocaleOuterClass$Locale.a) r2)
            com.plaid.link.configuration.LinkPublicKeyConfiguration r5 = r4.f22527d
            java.util.List r5 = r5.getProducts()
            java.util.ArrayList r10 = new java.util.ArrayList
            r11 = 10
            int r12 = kotlin.collections.s.u(r5, r11)
            r10.<init>(r12)
            java.util.Iterator r5 = r5.iterator()
        L_0x0185:
            boolean r12 = r5.hasNext()
            if (r12 == 0) goto L_0x019f
            java.lang.Object r12 = r5.next()
            com.plaid.link.configuration.PlaidProduct r12 = (com.plaid.link.configuration.PlaidProduct) r12
            java.lang.String r12 = r12.name()
            java.util.Locale r13 = java.util.Locale.ENGLISH
            java.lang.String r12 = r12.toLowerCase(r13)
            r10.add(r12)
            goto L_0x0185
        L_0x019f:
            com.plaid.internal.core.protos.link.workflow.primitives.Configuration$LinkConfiguration$b r2 = r2.a((java.lang.Iterable<java.lang.String>) r10)
            com.plaid.link.configuration.LinkPublicKeyConfiguration r5 = r4.f22527d
            java.util.Map r5 = r5.getExtraParams()
            boolean r5 = r5.containsKey(r8)
            if (r5 == 0) goto L_0x01be
            com.plaid.link.configuration.LinkPublicKeyConfiguration r5 = r4.f22527d
            java.util.Map r5 = r5.getExtraParams()
            java.lang.Object r5 = r5.get(r8)
            java.lang.String r5 = (java.lang.String) r5
            r2.b(r5)
        L_0x01be:
            com.plaid.link.configuration.LinkPublicKeyConfiguration r5 = r4.f22527d
            java.util.Map r5 = r5.getExtraParams()
            java.lang.String r10 = "selectAccount"
            boolean r5 = r5.containsKey(r10)
            java.lang.String r12 = "true"
            if (r5 == 0) goto L_0x01df
            com.plaid.link.configuration.LinkPublicKeyConfiguration r5 = r4.f22527d
            java.util.Map r5 = r5.getExtraParams()
            java.lang.Object r5 = r5.get(r10)
            boolean r5 = kotlin.jvm.internal.Intrinsics.a(r5, r12)
            r2.a((boolean) r5)
        L_0x01df:
            com.plaid.link.configuration.LinkPublicKeyConfiguration r5 = r4.f22527d
            java.util.List r5 = r5.getAccountSubtypes()
            if (r5 != 0) goto L_0x01eb
            r19 = r9
            goto L_0x0295
        L_0x01eb:
            java.util.LinkedHashMap r13 = new java.util.LinkedHashMap
            r13.<init>()
            java.util.Iterator r5 = r5.iterator()
        L_0x01f4:
            boolean r16 = r5.hasNext()
            if (r16 == 0) goto L_0x0226
            java.lang.Object r3 = r5.next()
            r16 = r3
            com.plaid.link.result.LinkAccountSubtype r16 = (com.plaid.link.result.LinkAccountSubtype) r16
            com.plaid.link.result.LinkAccountType r16 = r16.getAccountType()
            java.lang.String r6 = r16.getJson()
            java.lang.Object r16 = r13.get(r6)
            if (r16 != 0) goto L_0x021a
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>()
            r13.put(r6, r11)
            r16 = r11
        L_0x021a:
            r6 = r16
            java.util.List r6 = (java.util.List) r6
            r6.add(r3)
            r3 = 0
            r6 = 1
            r11 = 10
            goto L_0x01f4
        L_0x0226:
            java.util.LinkedHashMap r3 = new java.util.LinkedHashMap
            int r5 = r13.size()
            int r5 = kotlin.collections.m0.e(r5)
            r3.<init>(r5)
            java.util.Set r5 = r13.entrySet()
            java.util.Iterator r5 = r5.iterator()
        L_0x023b:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L_0x0290
            java.lang.Object r6 = r5.next()
            java.util.Map$Entry r6 = (java.util.Map.Entry) r6
            java.lang.Object r11 = r6.getKey()
            com.plaid.internal.core.protos.link.workflow.primitives.Configuration$LinkConfiguration$RepeatedAccountSubtype$a r13 = com.plaid.internal.core.protos.link.workflow.primitives.Configuration$LinkConfiguration.RepeatedAccountSubtype.newBuilder()
            java.lang.Object r6 = r6.getValue()
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            r16 = r5
            java.util.ArrayList r5 = new java.util.ArrayList
            r19 = r9
            r9 = 10
            int r7 = kotlin.collections.s.u(r6, r9)
            r5.<init>(r7)
            java.util.Iterator r6 = r6.iterator()
        L_0x0268:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L_0x027c
            java.lang.Object r7 = r6.next()
            com.plaid.link.result.LinkAccountSubtype r7 = (com.plaid.link.result.LinkAccountSubtype) r7
            java.lang.String r7 = r7.getJson()
            r5.add(r7)
            goto L_0x0268
        L_0x027c:
            com.plaid.internal.core.protos.link.workflow.primitives.Configuration$LinkConfiguration$RepeatedAccountSubtype$a r5 = r13.a(r5)
            com.google.protobuf.GeneratedMessageLite r5 = r5.build()
            com.plaid.internal.core.protos.link.workflow.primitives.Configuration$LinkConfiguration$RepeatedAccountSubtype r5 = (com.plaid.internal.core.protos.link.workflow.primitives.Configuration$LinkConfiguration.RepeatedAccountSubtype) r5
            r3.put(r11, r5)
            r7 = r23
            r5 = r16
            r9 = r19
            goto L_0x023b
        L_0x0290:
            r19 = r9
            r2.a((java.util.Map<java.lang.String, com.plaid.internal.core.protos.link.workflow.primitives.Configuration$LinkConfiguration.RepeatedAccountSubtype>) r3)
        L_0x0295:
            com.plaid.link.configuration.LinkPublicKeyConfiguration r3 = r4.f22527d
            java.lang.String r3 = r3.getPublicKey()
            if (r3 != 0) goto L_0x029e
            goto L_0x02a1
        L_0x029e:
            r2.h(r3)
        L_0x02a1:
            com.plaid.link.configuration.LinkPublicKeyConfiguration r3 = r4.f22527d
            java.lang.String r3 = r3.getToken()
            if (r3 != 0) goto L_0x02aa
            goto L_0x02ad
        L_0x02aa:
            r2.i(r3)
        L_0x02ad:
            com.plaid.link.configuration.LinkPublicKeyConfiguration r3 = r4.f22527d
            java.lang.String r3 = r3.getClientName()
            if (r3 != 0) goto L_0x02b6
            goto L_0x02b9
        L_0x02b6:
            r2.a((java.lang.String) r3)
        L_0x02b9:
            com.plaid.link.configuration.LinkPublicKeyConfiguration r3 = r4.f22527d
            java.lang.String r3 = r3.getLinkCustomizationName()
            if (r3 != 0) goto L_0x02c2
            goto L_0x02c5
        L_0x02c2:
            r2.c(r3)
        L_0x02c5:
            com.plaid.link.configuration.LinkPublicKeyConfiguration r3 = r4.f22527d
            java.util.Map r3 = r3.getExtraParams()
            java.lang.Object r3 = r3.get(r8)
            java.lang.String r3 = (java.lang.String) r3
            if (r3 != 0) goto L_0x02d4
            goto L_0x02d7
        L_0x02d4:
            r2.b(r3)
        L_0x02d7:
            com.plaid.link.configuration.LinkPublicKeyConfiguration r3 = r4.f22527d
            java.util.Map r3 = r3.getExtraParams()
            java.lang.Object r3 = r3.get(r10)
            boolean r3 = kotlin.jvm.internal.Intrinsics.a(r3, r12)
            if (r3 == 0) goto L_0x02eb
            r3 = 1
            r2.a((boolean) r3)
        L_0x02eb:
            com.plaid.link.configuration.LinkPublicKeyConfiguration r3 = r4.f22527d
            java.lang.String r3 = r3.getWebhook()
            if (r3 != 0) goto L_0x02f4
            goto L_0x02f7
        L_0x02f4:
            r2.j(r3)
        L_0x02f7:
            com.plaid.link.configuration.LinkPublicKeyConfiguration r3 = r4.f22527d
            java.lang.String r3 = r3.getUserLegalName()
            com.plaid.link.configuration.LinkPublicKeyConfiguration r5 = r4.f22527d
            java.lang.String r5 = r5.getUserEmailAddress()
            com.plaid.link.configuration.LinkPublicKeyConfiguration r4 = r4.f22527d
            java.lang.String r4 = r4.getUserPhoneNumber()
            if (r3 != 0) goto L_0x0311
            if (r5 != 0) goto L_0x0311
            if (r4 != 0) goto L_0x0311
            r3 = 0
            goto L_0x0332
        L_0x0311:
            com.plaid.internal.core.protos.link.workflow.primitives.Configuration$LinkConfiguration$User$a r6 = com.plaid.internal.core.protos.link.workflow.primitives.Configuration$LinkConfiguration.User.newBuilder()
            if (r3 != 0) goto L_0x0319
            r3 = r19
        L_0x0319:
            r6.b(r3)
            if (r5 != 0) goto L_0x0320
            r5 = r19
        L_0x0320:
            r6.a(r5)
            if (r4 != 0) goto L_0x0328
            r9 = r19
            goto L_0x0329
        L_0x0328:
            r9 = r4
        L_0x0329:
            r6.c(r9)
            com.google.protobuf.GeneratedMessageLite r3 = r6.build()
            com.plaid.internal.core.protos.link.workflow.primitives.Configuration$LinkConfiguration$User r3 = (com.plaid.internal.core.protos.link.workflow.primitives.Configuration$LinkConfiguration.User) r3
        L_0x0332:
            if (r3 != 0) goto L_0x0335
            goto L_0x0338
        L_0x0335:
            r2.a((com.plaid.internal.core.protos.link.workflow.primitives.Configuration$LinkConfiguration.User) r3)
        L_0x0338:
            com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowStartRequest$a r1 = r1.a()
            com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowStartRequest$a r1 = r1.a((com.plaid.internal.core.protos.link.workflow.primitives.Configuration$LinkConfiguration.b) r2)
            com.google.protobuf.GeneratedMessageLite r1 = r1.build()
            com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowStartRequest r1 = (com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowStartRequest) r1
        L_0x0346:
            java.lang.String r2 = r24.h()
            java.lang.String r3 = r24.g()
            com.plaid.internal.j8$a r0 = (com.plaid.internal.j8.a) r0
            java.lang.String r4 = r0.f22529f
            r0 = 1
            r14.f22752e = r0
            r0 = r23
            r5 = r14
            java.lang.Object r1 = r0.a((com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowStartRequest) r1, (java.lang.String) r2, (java.lang.String) r3, (java.lang.String) r4, (kotlin.coroutines.d<? super com.plaid.internal.j8>) r5)
            if (r1 != r15) goto L_0x035f
            return r15
        L_0x035f:
            return r1
        L_0x0360:
            boolean r1 = r0 instanceof com.plaid.internal.j8.l
            if (r1 == 0) goto L_0x03a7
            r7 = r23
            com.plaid.internal.za r1 = r7.f22684b
            com.plaid.internal.lh r3 = r24.f()
            r14.f22748a = r7
            r14.f22749b = r0
            r14.f22752e = r2
            java.lang.Object r1 = r1.a(r3, r14)
            if (r1 != r15) goto L_0x0379
            return r15
        L_0x0379:
            r8 = r7
        L_0x037a:
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering r1 = (com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering) r1
            if (r1 != 0) goto L_0x03a6
            r1 = r0
            com.plaid.internal.j8$l r1 = (com.plaid.internal.j8.l) r1
            java.lang.String r9 = r1.f22574j
            java.lang.String r10 = r0.h()
            java.lang.Throwable r11 = new java.lang.Throwable
            java.lang.String r1 = "Current pane is null"
            r11.<init>(r1)
            com.plaid.internal.j8$l r0 = (com.plaid.internal.j8.l) r0
            java.lang.String r12 = r0.f22569e
            java.util.List r13 = kotlin.collections.r.j()
            r0 = 0
            r14.f22748a = r0
            r14.f22749b = r0
            r0 = 3
            r14.f22752e = r0
            java.lang.Object r1 = r8.a(r9, r10, r11, r12, r13, r14)
            if (r1 != r15) goto L_0x03a5
            return r15
        L_0x03a5:
            return r1
        L_0x03a6:
            return r0
        L_0x03a7:
            r7 = r23
            boolean r1 = r0 instanceof com.plaid.internal.j8.i
            if (r1 == 0) goto L_0x03fe
            com.plaid.internal.za r1 = r7.f22684b
            com.plaid.internal.lh r2 = r24.f()
            r14.f22748a = r7
            r14.f22749b = r0
            r3 = 4
            r14.f22752e = r3
            java.lang.Object r1 = r1.a(r2, r14)
            if (r1 != r15) goto L_0x03c1
            return r15
        L_0x03c1:
            r2 = r7
        L_0x03c2:
            if (r1 != 0) goto L_0x03fd
            com.plaid.internal.za r1 = r2.f22684b
            com.plaid.internal.lh r3 = r0.f()
            com.plaid.internal.t4 r2 = r2.f22686d
            r4 = r0
            com.plaid.internal.j8$i r4 = (com.plaid.internal.j8.i) r4
            r2.getClass()
            android.content.res.Resources r4 = r2.f23297a
            int r5 = com.plaid.link.R.string.plaid_error_fallback_header
            java.lang.String r4 = r4.getString(r5)
            android.content.res.Resources r5 = r2.f23297a
            int r6 = com.plaid.link.R.string.plaid_error_fallback_content
            java.lang.String r5 = r5.getString(r6)
            android.content.res.Resources r6 = r2.f23297a
            int r8 = com.plaid.link.R.string.plaid_error_fallback_button_text
            java.lang.String r6 = r6.getString(r8)
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering r2 = r2.a(r4, r5, r6)
            r14.f22748a = r0
            r4 = 0
            r14.f22749b = r4
            r4 = 5
            r14.f22752e = r4
            java.lang.Object r1 = r1.a(r3, r2, r14)
            if (r1 != r15) goto L_0x03fd
            return r15
        L_0x03fd:
            return r0
        L_0x03fe:
            boolean r1 = r0 instanceof com.plaid.internal.j8.j
            if (r1 == 0) goto L_0x043f
            com.plaid.internal.t4 r0 = r7.f22686d
            android.content.res.Resources r1 = r0.f23297a
            int r2 = com.plaid.link.R.string.plaid_error_initialization_header
            java.lang.String r1 = r1.getString(r2)
            android.content.res.Resources r2 = r0.f23297a
            int r3 = com.plaid.link.R.string.plaid_error_initialization_content
            java.lang.String r2 = r2.getString(r3)
            android.content.res.Resources r3 = r0.f23297a
            int r4 = com.plaid.link.R.string.plaid_error_initialization_button_text
            java.lang.String r3 = r3.getString(r4)
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering r17 = r0.a(r1, r2, r3)
            java.util.List r21 = kotlin.collections.r.j()
            com.plaid.link.result.LinkErrorCode$ApiError$INTERNAL_SERVER_ERROR r22 = com.plaid.link.result.LinkErrorCode.ApiError.INTERNAL_SERVER_ERROR.INSTANCE
            java.lang.String r18 = ""
            java.lang.String r19 = "unknown"
            java.lang.String r20 = ""
            r16 = r0
            com.plaid.internal.s4 r0 = r16.a(r17, r18, r19, r20, r21, r22)
            r1 = 6
            r14.f22752e = r1
            java.lang.String r1 = "unknown"
            java.lang.Object r1 = r7.a((java.lang.String) r1, (com.plaid.internal.s4) r0, (kotlin.coroutines.d<? super com.plaid.internal.j8.i>) r14)
            if (r1 != r15) goto L_0x043e
            return r15
        L_0x043e:
            return r1
        L_0x043f:
            boolean r1 = r0 instanceof com.plaid.internal.j8.k
            if (r1 == 0) goto L_0x0444
            return r0
        L_0x0444:
            java.lang.String r1 = com.plaid.internal.k8.a(r24)
            java.lang.String r2 = r24.h()
            java.lang.Throwable r3 = new java.lang.Throwable
            java.lang.String r4 = "Should not call workflow.start with state: "
            java.lang.String r0 = kotlin.jvm.internal.Intrinsics.i(r4, r0)
            r3.<init>(r0)
            java.util.List r5 = kotlin.collections.r.j()
            r0 = 7
            r14.f22752e = r0
            java.lang.String r4 = ""
            r0 = r23
            r6 = r14
            java.lang.Object r1 = r0.a(r1, r2, r3, r4, r5, r6)
            if (r1 != r15) goto L_0x046a
            return r15
        L_0x046a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.plaid.internal.l8.c(com.plaid.internal.j8, kotlin.coroutines.d):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x005a  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x011d  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x0137  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0029  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object a(@org.jetbrains.annotations.NotNull com.plaid.internal.j8 r13, @org.jetbrains.annotations.NotNull java.util.List<com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneOutput> r14, @org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super com.plaid.internal.j8> r15) {
        /*
            r12 = this;
            boolean r0 = r15 instanceof com.plaid.internal.l8.f
            if (r0 == 0) goto L_0x0013
            r0 = r15
            com.plaid.internal.l8$f r0 = (com.plaid.internal.l8.f) r0
            int r1 = r0.f22728g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f22728g = r1
            goto L_0x0018
        L_0x0013:
            com.plaid.internal.l8$f r0 = new com.plaid.internal.l8$f
            r0.<init>(r12, r15)
        L_0x0018:
            r10 = r0
            java.lang.Object r15 = r10.f22726e
            java.lang.Object r0 = vk.d.f()
            int r1 = r10.f22728g
            java.lang.String r2 = ""
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            if (r1 == 0) goto L_0x005a
            if (r1 == r5) goto L_0x0041
            if (r1 == r4) goto L_0x003c
            if (r1 != r3) goto L_0x0034
            sk.u.b(r15)
            goto L_0x0179
        L_0x0034:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L_0x003c:
            sk.u.b(r15)
            goto L_0x0136
        L_0x0041:
            java.lang.Object r13 = r10.f22725d
            java.lang.String r13 = (java.lang.String) r13
            java.lang.Object r14 = r10.f22724c
            java.util.List r14 = (java.util.List) r14
            java.lang.Object r1 = r10.f22723b
            com.plaid.internal.j8 r1 = (com.plaid.internal.j8) r1
            java.lang.Object r5 = r10.f22722a
            com.plaid.internal.l8 r5 = (com.plaid.internal.l8) r5
            sk.u.b(r15)
            r8 = r14
            r14 = r13
            r13 = r1
            r1 = r5
            goto L_0x0115
        L_0x005a:
            sk.u.b(r15)
            boolean r15 = r13 instanceof com.plaid.internal.j8.i
            if (r15 == 0) goto L_0x00b6
            com.plaid.internal.j8$i r13 = (com.plaid.internal.j8.i) r13
            com.plaid.internal.h8 r14 = com.plaid.internal.h8.f22245a
            java.lang.String r15 = r13.f22548g
            java.lang.String r0 = r13.f22547f
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "{\"error_code\":\""
            r1.append(r2)
            r1.append(r15)
            java.lang.String r2 = "\",\"error_message\":\""
            r1.append(r2)
            r1.append(r0)
            java.lang.String r2 = "\",\"display_message\":\""
            r1.append(r2)
            r1.append(r0)
            java.lang.String r2 = "\"}"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            com.plaid.link.result.LinkError r15 = r14.a(r15, r0, r0, r1)
            com.plaid.link.result.LinkExitMetadataStatus$Companion r0 = com.plaid.link.result.LinkExitMetadataStatus.Companion
            java.lang.String r1 = r13.f22548g
            com.plaid.link.result.LinkExitMetadataStatus r5 = r0.fromString(r1)
            java.lang.String r1 = r13.f22544c
            java.lang.String r4 = r13.f22550i
            java.lang.String r6 = r14.a((java.lang.String) r1, (java.lang.String) r4)
            r2 = 0
            r3 = 0
            r0 = r14
            com.plaid.link.result.LinkExitMetadata r0 = r0.a(r1, r2, r3, r4, r5, r6)
            com.plaid.internal.j8$e r1 = new com.plaid.internal.j8$e
            java.lang.String r13 = r13.f22544c
            com.plaid.link.result.LinkExit r14 = r14.a((com.plaid.link.result.LinkError) r15, (com.plaid.link.result.LinkExitMetadata) r0)
            r1.<init>(r13, r14)
            return r1
        L_0x00b6:
            boolean r15 = r13 instanceof com.plaid.internal.j8.l
            if (r15 == 0) goto L_0x00cd
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r7 = r13
            com.plaid.internal.j8$l r7 = (com.plaid.internal.j8.l) r7
            java.util.List<com.plaid.internal.lh> r8 = r7.f22573i
            r1.addAll(r8)
            com.plaid.internal.lh r7 = r7.f22571g
            r1.add(r7)
            goto L_0x00d1
        L_0x00cd:
            java.util.List r1 = kotlin.collections.r.j()
        L_0x00d1:
            if (r15 == 0) goto L_0x00d9
            r15 = r13
            com.plaid.internal.j8$l r15 = (com.plaid.internal.j8.l) r15
            java.lang.String r15 = r15.f22569e
            goto L_0x00da
        L_0x00d9:
            r15 = r2
        L_0x00da:
            com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowNextRequest$a r7 = com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowNextRequest.newBuilder()
            java.lang.String r8 = r13.h()
            r7.b(r8)
            r7.a((java.lang.String) r15)
            boolean r8 = r14.isEmpty()
            r8 = r8 ^ r5
            if (r8 == 0) goto L_0x00f2
            r7.a((java.lang.Iterable<? extends com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneOutput>) r14)
        L_0x00f2:
            com.google.protobuf.GeneratedMessageLite r14 = r7.build()
            com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowNextRequest r14 = (com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowNextRequest) r14
            com.plaid.internal.v4 r7 = com.plaid.internal.v4.f23429a
            com.plaid.internal.l8$g r8 = new com.plaid.internal.l8$g
            r8.<init>(r12, r14, r6)
            r10.f22722a = r12
            r10.f22723b = r13
            r10.f22724c = r1
            r10.f22725d = r15
            r10.f22728g = r5
            java.lang.Object r14 = r7.a(r8, r10)
            if (r14 != r0) goto L_0x0110
            return r0
        L_0x0110:
            r8 = r1
            r1 = r12
            r11 = r15
            r15 = r14
            r14 = r11
        L_0x0115:
            com.plaid.internal.m9 r15 = (com.plaid.internal.m9) r15
            boolean r5 = r15.a()
            if (r5 == 0) goto L_0x0137
            java.lang.String r2 = r13.h()
            r10.f22722a = r6
            r10.f22723b = r6
            r10.f22724c = r6
            r10.f22725d = r6
            r10.f22728g = r4
            r3 = r15
            r4 = r14
            r5 = r8
            r6 = r10
            java.lang.Object r15 = r1.a((java.lang.String) r2, r3, (java.lang.String) r4, (java.util.List<com.plaid.internal.lh>) r5, (kotlin.coroutines.d<? super com.plaid.internal.j8.i>) r6)
            if (r15 != r0) goto L_0x0136
            return r0
        L_0x0136:
            return r15
        L_0x0137:
            com.plaid.internal.m9$c r15 = (com.plaid.internal.m9.c) r15
            T r14 = r15.f22821a
            com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowNextResponse r14 = (com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowNextResponse) r14
            java.lang.String r15 = r13.g()
            java.lang.String r4 = r14.getWorkflowSessionId()
            java.lang.String r5 = r14.getContinuationToken()
            boolean r7 = r13 instanceof com.plaid.internal.j8.g
            if (r7 == 0) goto L_0x0154
            com.plaid.internal.j8$g r13 = (com.plaid.internal.j8.g) r13
            java.lang.String r13 = r13.b()
            goto L_0x0155
        L_0x0154:
            r13 = r2
        L_0x0155:
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering r7 = r14.getNextPane()
            java.util.List r9 = r14.getAdditionalPanesList()
            java.lang.String r14 = r14.getRequestId()
            r10.f22722a = r6
            r10.f22723b = r6
            r10.f22724c = r6
            r10.f22725d = r6
            r10.f22728g = r3
            r2 = r15
            r3 = r4
            r4 = r5
            r5 = r13
            r6 = r7
            r7 = r9
            r9 = r14
            java.lang.Object r15 = r1.a(r2, r3, r4, r5, r6, r7, r8, r9, r10)
            if (r15 != r0) goto L_0x0179
            return r0
        L_0x0179:
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.plaid.internal.l8.a(com.plaid.internal.j8, java.util.List, kotlin.coroutines.d):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x005f  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x009d  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x00bf  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0027  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object a(com.plaid.internal.j8 r13, kotlin.coroutines.d<? super com.plaid.internal.j8> r14) {
        /*
            r12 = this;
            boolean r0 = r14 instanceof com.plaid.internal.l8.c
            if (r0 == 0) goto L_0x0013
            r0 = r14
            com.plaid.internal.l8$c r0 = (com.plaid.internal.l8.c) r0
            int r1 = r0.f22704g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f22704g = r1
            goto L_0x0018
        L_0x0013:
            com.plaid.internal.l8$c r0 = new com.plaid.internal.l8$c
            r0.<init>(r12, r14)
        L_0x0018:
            r7 = r0
            java.lang.Object r14 = r7.f22702e
            java.lang.Object r0 = vk.d.f()
            int r1 = r7.f22704g
            r2 = 4
            r3 = 3
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L_0x005f
            if (r1 == r5) goto L_0x0046
            if (r1 == r4) goto L_0x0041
            if (r1 == r3) goto L_0x003c
            if (r1 != r2) goto L_0x0034
            sk.u.b(r14)
            goto L_0x024b
        L_0x0034:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L_0x003c:
            sk.u.b(r14)
            goto L_0x0231
        L_0x0041:
            sk.u.b(r14)
            goto L_0x00be
        L_0x0046:
            java.lang.Object r13 = r7.f22701d
            java.util.List r13 = (java.util.List) r13
            java.lang.Object r1 = r7.f22700c
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r5 = r7.f22699b
            com.plaid.internal.j8 r5 = (com.plaid.internal.j8) r5
            java.lang.Object r6 = r7.f22698a
            com.plaid.internal.l8 r6 = (com.plaid.internal.l8) r6
            sk.u.b(r14)
            r11 = r6
            r6 = r13
            r13 = r5
            r5 = r1
            r1 = r11
            goto L_0x0098
        L_0x005f:
            sk.u.b(r14)
            com.plaid.internal.lh r14 = r13.f()
            boolean r1 = r13 instanceof com.plaid.internal.j8.f
            if (r1 == 0) goto L_0x0072
            r6 = r13
            com.plaid.internal.j8$f r6 = (com.plaid.internal.j8.f) r6
            java.lang.String r6 = r6.d()
            goto L_0x0074
        L_0x0072:
            java.lang.String r6 = ""
        L_0x0074:
            if (r1 == 0) goto L_0x007e
            r1 = r13
            com.plaid.internal.j8$f r1 = (com.plaid.internal.j8.f) r1
            java.util.List r1 = r1.c()
            goto L_0x0082
        L_0x007e:
            java.util.List r1 = kotlin.collections.r.j()
        L_0x0082:
            com.plaid.internal.za r8 = r12.f22684b
            r7.f22698a = r12
            r7.f22699b = r13
            r7.f22700c = r6
            r7.f22701d = r1
            r7.f22704g = r5
            java.lang.Object r14 = r8.a(r14, r7)
            if (r14 != r0) goto L_0x0095
            return r0
        L_0x0095:
            r5 = r6
            r6 = r1
            r1 = r12
        L_0x0098:
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering r14 = (com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering) r14
            r8 = 0
            if (r14 != 0) goto L_0x00bf
            java.lang.String r2 = com.plaid.internal.k8.a(r13)
            java.lang.String r3 = r13.h()
            java.lang.Throwable r13 = new java.lang.Throwable
            java.lang.String r14 = "Current pane is null"
            r13.<init>(r14)
            r7.f22698a = r8
            r7.f22699b = r8
            r7.f22700c = r8
            r7.f22701d = r8
            r7.f22704g = r4
            r4 = r13
            java.lang.Object r14 = r1.a(r2, r3, r4, r5, r6, r7)
            if (r14 != r0) goto L_0x00be
            return r0
        L_0x00be:
            return r14
        L_0x00bf:
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneOutput$a r4 = com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneOutput.newBuilder()
            java.lang.String r9 = r14.getPaneNodeId()
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneOutput$a r4 = r4.a((java.lang.String) r9)
            java.lang.String r9 = r14.getId()
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneOutput$a r4 = r4.b(r9)
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering$b r9 = r14.getRenderingCase()
            if (r9 != 0) goto L_0x00db
            r9 = -1
            goto L_0x00e3
        L_0x00db:
            int[] r10 = com.plaid.internal.ya.f23654a
            int r9 = r9.ordinal()
            r9 = r10[r9]
        L_0x00e3:
            switch(r9) {
                case -1: goto L_0x0205;
                case 0: goto L_0x00e6;
                case 1: goto L_0x0205;
                case 2: goto L_0x0205;
                case 3: goto L_0x01f4;
                case 4: goto L_0x01e3;
                case 5: goto L_0x01d2;
                case 6: goto L_0x01c1;
                case 7: goto L_0x01b0;
                case 8: goto L_0x019f;
                case 9: goto L_0x018e;
                case 10: goto L_0x017c;
                case 11: goto L_0x016a;
                case 12: goto L_0x0158;
                case 13: goto L_0x0146;
                case 14: goto L_0x0134;
                case 15: goto L_0x0122;
                case 16: goto L_0x0110;
                case 17: goto L_0x00fe;
                case 18: goto L_0x0205;
                case 19: goto L_0x00ec;
                case 20: goto L_0x0205;
                case 21: goto L_0x0205;
                case 22: goto L_0x0205;
                case 23: goto L_0x0205;
                case 24: goto L_0x0205;
                case 25: goto L_0x0205;
                case 26: goto L_0x0205;
                case 27: goto L_0x0205;
                case 28: goto L_0x0205;
                case 29: goto L_0x0205;
                case 30: goto L_0x0205;
                case 31: goto L_0x0205;
                case 32: goto L_0x0205;
                case 33: goto L_0x0205;
                case 34: goto L_0x0205;
                case 35: goto L_0x0205;
                case 36: goto L_0x0205;
                case 37: goto L_0x0205;
                case 38: goto L_0x0205;
                case 39: goto L_0x0205;
                case 40: goto L_0x0205;
                default: goto L_0x00e6;
            }
        L_0x00e6:
            sk.r r13 = new sk.r
            r13.<init>()
            throw r13
        L_0x00ec:
            com.plaid.internal.core.protos.link.workflow.nodes.panes.QrCodePane$QRCodePane$Actions$b r9 = com.plaid.internal.core.protos.link.workflow.nodes.panes.QrCodePane$QRCodePane.Actions.newBuilder()
            com.plaid.internal.core.protos.link.workflow.nodes.panes.QrCodePane$QRCodePane$Actions$ExitAction r10 = com.plaid.internal.core.protos.link.workflow.nodes.panes.QrCodePane.QRCodePane.Actions.ExitAction.getDefaultInstance()
            com.plaid.internal.core.protos.link.workflow.nodes.panes.QrCodePane$QRCodePane$Actions$b r9 = r9.a(r10)
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneOutput$a r4 = r4.a((com.plaid.internal.core.protos.link.workflow.nodes.panes.QrCodePane.QRCodePane.Actions.b) r9)
            goto L_0x0206
        L_0x00fe:
            com.plaid.internal.core.protos.link.workflow.nodes.panes.ChallengePaneOuterClass$ChallengePane$Actions$b r9 = com.plaid.internal.core.protos.link.workflow.nodes.panes.ChallengePaneOuterClass$ChallengePane.Actions.newBuilder()
            com.plaid.internal.core.protos.link.workflow.nodes.panes.ChallengePaneOuterClass$ChallengePane$Actions$ExitAction r10 = com.plaid.internal.core.protos.link.workflow.nodes.panes.ChallengePaneOuterClass.ChallengePane.Actions.ExitAction.getDefaultInstance()
            com.plaid.internal.core.protos.link.workflow.nodes.panes.ChallengePaneOuterClass$ChallengePane$Actions$b r9 = r9.a((com.plaid.internal.core.protos.link.workflow.nodes.panes.ChallengePaneOuterClass.ChallengePane.Actions.ExitAction) r10)
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneOutput$a r4 = r4.a((com.plaid.internal.core.protos.link.workflow.nodes.panes.ChallengePaneOuterClass.ChallengePane.Actions.b) r9)
            goto L_0x0206
        L_0x0110:
            com.plaid.internal.core.protos.link.workflow.nodes.panes.OrderedListPaneOuterClass$OrderedListPane$Actions$b r9 = com.plaid.internal.core.protos.link.workflow.nodes.panes.OrderedListPaneOuterClass$OrderedListPane.Actions.newBuilder()
            com.plaid.internal.core.protos.link.workflow.nodes.panes.OrderedListPaneOuterClass$OrderedListPane$Actions$ExitAction r10 = com.plaid.internal.core.protos.link.workflow.nodes.panes.OrderedListPaneOuterClass.OrderedListPane.Actions.ExitAction.getDefaultInstance()
            com.plaid.internal.core.protos.link.workflow.nodes.panes.OrderedListPaneOuterClass$OrderedListPane$Actions$b r9 = r9.a((com.plaid.internal.core.protos.link.workflow.nodes.panes.OrderedListPaneOuterClass.OrderedListPane.Actions.ExitAction) r10)
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneOutput$a r4 = r4.a((com.plaid.internal.core.protos.link.workflow.nodes.panes.OrderedListPaneOuterClass.OrderedListPane.Actions.b) r9)
            goto L_0x0206
        L_0x0122:
            com.plaid.internal.core.protos.link.workflow.nodes.panes.OauthPane$OAuthPane$Actions$b r9 = com.plaid.internal.core.protos.link.workflow.nodes.panes.OauthPane$OAuthPane.Actions.newBuilder()
            com.plaid.internal.core.protos.link.workflow.nodes.panes.OauthPane$OAuthPane$Actions$ExitAction r10 = com.plaid.internal.core.protos.link.workflow.nodes.panes.OauthPane.OAuthPane.Actions.ExitAction.getDefaultInstance()
            com.plaid.internal.core.protos.link.workflow.nodes.panes.OauthPane$OAuthPane$Actions$b r9 = r9.a((com.plaid.internal.core.protos.link.workflow.nodes.panes.OauthPane.OAuthPane.Actions.ExitAction) r10)
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneOutput$a r4 = r4.a((com.plaid.internal.core.protos.link.workflow.nodes.panes.OauthPane.OAuthPane.Actions.b) r9)
            goto L_0x0206
        L_0x0134:
            com.plaid.internal.core.protos.link.workflow.nodes.panes.UserSelectionPaneOuterClass$UserSelectionPane$Actions$b r9 = com.plaid.internal.core.protos.link.workflow.nodes.panes.UserSelectionPaneOuterClass$UserSelectionPane.Actions.newBuilder()
            com.plaid.internal.core.protos.link.workflow.nodes.panes.UserSelectionPaneOuterClass$UserSelectionPane$Actions$ExitAction r10 = com.plaid.internal.core.protos.link.workflow.nodes.panes.UserSelectionPaneOuterClass.UserSelectionPane.Actions.ExitAction.getDefaultInstance()
            com.plaid.internal.core.protos.link.workflow.nodes.panes.UserSelectionPaneOuterClass$UserSelectionPane$Actions$b r9 = r9.a((com.plaid.internal.core.protos.link.workflow.nodes.panes.UserSelectionPaneOuterClass.UserSelectionPane.Actions.ExitAction) r10)
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneOutput$a r4 = r4.a((com.plaid.internal.core.protos.link.workflow.nodes.panes.UserSelectionPaneOuterClass.UserSelectionPane.Actions.b) r9)
            goto L_0x0206
        L_0x0146:
            com.plaid.internal.core.protos.link.workflow.nodes.panes.UserInputPaneOuterClass$UserInputPane$Actions$b r9 = com.plaid.internal.core.protos.link.workflow.nodes.panes.UserInputPaneOuterClass$UserInputPane.Actions.newBuilder()
            com.plaid.internal.core.protos.link.workflow.nodes.panes.UserInputPaneOuterClass$UserInputPane$Actions$ExitAction r10 = com.plaid.internal.core.protos.link.workflow.nodes.panes.UserInputPaneOuterClass.UserInputPane.Actions.ExitAction.getDefaultInstance()
            com.plaid.internal.core.protos.link.workflow.nodes.panes.UserInputPaneOuterClass$UserInputPane$Actions$b r9 = r9.a((com.plaid.internal.core.protos.link.workflow.nodes.panes.UserInputPaneOuterClass.UserInputPane.Actions.ExitAction) r10)
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneOutput$a r4 = r4.a((com.plaid.internal.core.protos.link.workflow.nodes.panes.UserInputPaneOuterClass.UserInputPane.Actions.b) r9)
            goto L_0x0206
        L_0x0158:
            com.plaid.internal.core.protos.link.workflow.nodes.panes.SearchAndSelectPaneOuterClass$SearchAndSelectPane$Actions$b r9 = com.plaid.internal.core.protos.link.workflow.nodes.panes.SearchAndSelectPaneOuterClass$SearchAndSelectPane.Actions.newBuilder()
            com.plaid.internal.core.protos.link.workflow.nodes.panes.SearchAndSelectPaneOuterClass$SearchAndSelectPane$Actions$ExitAction r10 = com.plaid.internal.core.protos.link.workflow.nodes.panes.SearchAndSelectPaneOuterClass.SearchAndSelectPane.Actions.ExitAction.getDefaultInstance()
            com.plaid.internal.core.protos.link.workflow.nodes.panes.SearchAndSelectPaneOuterClass$SearchAndSelectPane$Actions$b r9 = r9.a((com.plaid.internal.core.protos.link.workflow.nodes.panes.SearchAndSelectPaneOuterClass.SearchAndSelectPane.Actions.ExitAction) r10)
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneOutput$a r4 = r4.a((com.plaid.internal.core.protos.link.workflow.nodes.panes.SearchAndSelectPaneOuterClass.SearchAndSelectPane.Actions.b) r9)
            goto L_0x0206
        L_0x016a:
            com.plaid.internal.core.protos.link.workflow.nodes.panes.GridSelectionPaneOuterClass$GridSelectionPane$Actions$b r9 = com.plaid.internal.core.protos.link.workflow.nodes.panes.GridSelectionPaneOuterClass$GridSelectionPane.Actions.newBuilder()
            com.plaid.internal.core.protos.link.workflow.nodes.panes.GridSelectionPaneOuterClass$GridSelectionPane$Actions$ExitAction r10 = com.plaid.internal.core.protos.link.workflow.nodes.panes.GridSelectionPaneOuterClass.GridSelectionPane.Actions.ExitAction.getDefaultInstance()
            com.plaid.internal.core.protos.link.workflow.nodes.panes.GridSelectionPaneOuterClass$GridSelectionPane$Actions$b r9 = r9.a((com.plaid.internal.core.protos.link.workflow.nodes.panes.GridSelectionPaneOuterClass.GridSelectionPane.Actions.ExitAction) r10)
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneOutput$a r4 = r4.a((com.plaid.internal.core.protos.link.workflow.nodes.panes.GridSelectionPaneOuterClass.GridSelectionPane.Actions.b) r9)
            goto L_0x0206
        L_0x017c:
            com.plaid.internal.core.protos.link.workflow.nodes.panes.ButtonWithWebviewPaneOuterClass$ButtonWithWebviewPane$Actions$b r9 = com.plaid.internal.core.protos.link.workflow.nodes.panes.ButtonWithWebviewPaneOuterClass$ButtonWithWebviewPane.Actions.newBuilder()
            com.plaid.internal.core.protos.link.workflow.nodes.panes.ButtonWithWebviewPaneOuterClass$ButtonWithWebviewPane$Actions$ExitAction r10 = com.plaid.internal.core.protos.link.workflow.nodes.panes.ButtonWithWebviewPaneOuterClass.ButtonWithWebviewPane.Actions.ExitAction.getDefaultInstance()
            com.plaid.internal.core.protos.link.workflow.nodes.panes.ButtonWithWebviewPaneOuterClass$ButtonWithWebviewPane$Actions$b r9 = r9.a((com.plaid.internal.core.protos.link.workflow.nodes.panes.ButtonWithWebviewPaneOuterClass.ButtonWithWebviewPane.Actions.ExitAction) r10)
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneOutput$a r4 = r4.a((com.plaid.internal.core.protos.link.workflow.nodes.panes.ButtonWithWebviewPaneOuterClass.ButtonWithWebviewPane.Actions.b) r9)
            goto L_0x0206
        L_0x018e:
            com.plaid.internal.core.protos.link.workflow.nodes.panes.ButtonWithTablePaneOuterClass$ButtonWithTablePane$Actions$b r9 = com.plaid.internal.core.protos.link.workflow.nodes.panes.ButtonWithTablePaneOuterClass$ButtonWithTablePane.Actions.newBuilder()
            com.plaid.internal.core.protos.link.workflow.nodes.panes.ButtonWithTablePaneOuterClass$ButtonWithTablePane$Actions$ExitAction r10 = com.plaid.internal.core.protos.link.workflow.nodes.panes.ButtonWithTablePaneOuterClass.ButtonWithTablePane.Actions.ExitAction.getDefaultInstance()
            com.plaid.internal.core.protos.link.workflow.nodes.panes.ButtonWithTablePaneOuterClass$ButtonWithTablePane$Actions$b r9 = r9.a((com.plaid.internal.core.protos.link.workflow.nodes.panes.ButtonWithTablePaneOuterClass.ButtonWithTablePane.Actions.ExitAction) r10)
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneOutput$a r4 = r4.a((com.plaid.internal.core.protos.link.workflow.nodes.panes.ButtonWithTablePaneOuterClass.ButtonWithTablePane.Actions.b) r9)
            goto L_0x0206
        L_0x019f:
            com.plaid.internal.core.protos.link.workflow.nodes.panes.ButtonWithCardsPaneOuterClass$ButtonWithCardsPane$Actions$b r9 = com.plaid.internal.core.protos.link.workflow.nodes.panes.ButtonWithCardsPaneOuterClass$ButtonWithCardsPane.Actions.newBuilder()
            com.plaid.internal.core.protos.link.workflow.nodes.panes.ButtonWithCardsPaneOuterClass$ButtonWithCardsPane$Actions$ExitAction r10 = com.plaid.internal.core.protos.link.workflow.nodes.panes.ButtonWithCardsPaneOuterClass.ButtonWithCardsPane.Actions.ExitAction.getDefaultInstance()
            com.plaid.internal.core.protos.link.workflow.nodes.panes.ButtonWithCardsPaneOuterClass$ButtonWithCardsPane$Actions$b r9 = r9.a((com.plaid.internal.core.protos.link.workflow.nodes.panes.ButtonWithCardsPaneOuterClass.ButtonWithCardsPane.Actions.ExitAction) r10)
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneOutput$a r4 = r4.a((com.plaid.internal.core.protos.link.workflow.nodes.panes.ButtonWithCardsPaneOuterClass.ButtonWithCardsPane.Actions.b) r9)
            goto L_0x0206
        L_0x01b0:
            com.plaid.internal.core.protos.link.workflow.nodes.panes.ButtonWithAccordionPaneOuterClass$ButtonWithAccordionPane$Actions$b r9 = com.plaid.internal.core.protos.link.workflow.nodes.panes.ButtonWithAccordionPaneOuterClass$ButtonWithAccordionPane.Actions.newBuilder()
            com.plaid.internal.core.protos.link.workflow.nodes.panes.ButtonWithAccordionPaneOuterClass$ButtonWithAccordionPane$Actions$ExitAction r10 = com.plaid.internal.core.protos.link.workflow.nodes.panes.ButtonWithAccordionPaneOuterClass.ButtonWithAccordionPane.Actions.ExitAction.getDefaultInstance()
            com.plaid.internal.core.protos.link.workflow.nodes.panes.ButtonWithAccordionPaneOuterClass$ButtonWithAccordionPane$Actions$b r9 = r9.a((com.plaid.internal.core.protos.link.workflow.nodes.panes.ButtonWithAccordionPaneOuterClass.ButtonWithAccordionPane.Actions.ExitAction) r10)
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneOutput$a r4 = r4.a((com.plaid.internal.core.protos.link.workflow.nodes.panes.ButtonWithAccordionPaneOuterClass.ButtonWithAccordionPane.Actions.b) r9)
            goto L_0x0206
        L_0x01c1:
            com.plaid.internal.core.protos.link.workflow.nodes.panes.ButtonListPaneOuterClass$ButtonListPane$Actions$b r9 = com.plaid.internal.core.protos.link.workflow.nodes.panes.ButtonListPaneOuterClass$ButtonListPane.Actions.newBuilder()
            com.plaid.internal.core.protos.link.workflow.nodes.panes.ButtonListPaneOuterClass$ButtonListPane$Actions$ExitAction r10 = com.plaid.internal.core.protos.link.workflow.nodes.panes.ButtonListPaneOuterClass.ButtonListPane.Actions.ExitAction.getDefaultInstance()
            com.plaid.internal.core.protos.link.workflow.nodes.panes.ButtonListPaneOuterClass$ButtonListPane$Actions$b r9 = r9.a((com.plaid.internal.core.protos.link.workflow.nodes.panes.ButtonListPaneOuterClass.ButtonListPane.Actions.ExitAction) r10)
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneOutput$a r4 = r4.a((com.plaid.internal.core.protos.link.workflow.nodes.panes.ButtonListPaneOuterClass.ButtonListPane.Actions.b) r9)
            goto L_0x0206
        L_0x01d2:
            com.plaid.internal.core.protos.link.workflow.nodes.panes.ButtonPaneOuterClass$ButtonPane$Actions$b r9 = com.plaid.internal.core.protos.link.workflow.nodes.panes.ButtonPaneOuterClass$ButtonPane.Actions.newBuilder()
            com.plaid.internal.core.protos.link.workflow.nodes.panes.ButtonPaneOuterClass$ButtonPane$Actions$ExitAction r10 = com.plaid.internal.core.protos.link.workflow.nodes.panes.ButtonPaneOuterClass.ButtonPane.Actions.ExitAction.getDefaultInstance()
            com.plaid.internal.core.protos.link.workflow.nodes.panes.ButtonPaneOuterClass$ButtonPane$Actions$b r9 = r9.a((com.plaid.internal.core.protos.link.workflow.nodes.panes.ButtonPaneOuterClass.ButtonPane.Actions.ExitAction) r10)
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneOutput$a r4 = r4.a((com.plaid.internal.core.protos.link.workflow.nodes.panes.ButtonPaneOuterClass.ButtonPane.Actions.b) r9)
            goto L_0x0206
        L_0x01e3:
            com.plaid.internal.core.protos.link.workflow.nodes.panes.ConsentPaneOuterClass$ConsentPane$Actions$b r9 = com.plaid.internal.core.protos.link.workflow.nodes.panes.ConsentPaneOuterClass$ConsentPane.Actions.newBuilder()
            com.plaid.internal.core.protos.link.workflow.nodes.panes.ConsentPaneOuterClass$ConsentPane$Actions$ExitAction r10 = com.plaid.internal.core.protos.link.workflow.nodes.panes.ConsentPaneOuterClass.ConsentPane.Actions.ExitAction.getDefaultInstance()
            com.plaid.internal.core.protos.link.workflow.nodes.panes.ConsentPaneOuterClass$ConsentPane$Actions$b r9 = r9.a((com.plaid.internal.core.protos.link.workflow.nodes.panes.ConsentPaneOuterClass.ConsentPane.Actions.ExitAction) r10)
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneOutput$a r4 = r4.a((com.plaid.internal.core.protos.link.workflow.nodes.panes.ConsentPaneOuterClass.ConsentPane.Actions.b) r9)
            goto L_0x0206
        L_0x01f4:
            com.plaid.internal.core.protos.link.workflow.nodes.panes.CredentialsPaneOuterClass$CredentialsPane$Actions$b r9 = com.plaid.internal.core.protos.link.workflow.nodes.panes.CredentialsPaneOuterClass$CredentialsPane.Actions.newBuilder()
            com.plaid.internal.core.protos.link.workflow.nodes.panes.CredentialsPaneOuterClass$CredentialsPane$Actions$ExitAction r10 = com.plaid.internal.core.protos.link.workflow.nodes.panes.CredentialsPaneOuterClass.CredentialsPane.Actions.ExitAction.getDefaultInstance()
            com.plaid.internal.core.protos.link.workflow.nodes.panes.CredentialsPaneOuterClass$CredentialsPane$Actions$b r9 = r9.a((com.plaid.internal.core.protos.link.workflow.nodes.panes.CredentialsPaneOuterClass.CredentialsPane.Actions.ExitAction) r10)
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneOutput$a r4 = r4.a((com.plaid.internal.core.protos.link.workflow.nodes.panes.CredentialsPaneOuterClass.CredentialsPane.Actions.b) r9)
            goto L_0x0206
        L_0x0205:
            r4 = r8
        L_0x0206:
            if (r4 != 0) goto L_0x0232
            java.lang.String r2 = com.plaid.internal.k8.a(r13)
            java.lang.String r13 = r13.h()
            java.lang.Throwable r4 = new java.lang.Throwable
            java.lang.String r14 = r14.getRenderingPropertyKey()
            java.lang.String r9 = "Current pane could not be converted to an exit action: "
            java.lang.String r14 = kotlin.jvm.internal.Intrinsics.i(r9, r14)
            r4.<init>(r14)
            r7.f22698a = r8
            r7.f22699b = r8
            r7.f22700c = r8
            r7.f22701d = r8
            r7.f22704g = r3
            r3 = r13
            java.lang.Object r14 = r1.a(r2, r3, r4, r5, r6, r7)
            if (r14 != r0) goto L_0x0231
            return r0
        L_0x0231:
            return r14
        L_0x0232:
            com.google.protobuf.GeneratedMessageLite r14 = r4.build()
            java.util.List r14 = kotlin.collections.q.e(r14)
            r7.f22698a = r8
            r7.f22699b = r8
            r7.f22700c = r8
            r7.f22701d = r8
            r7.f22704g = r2
            java.lang.Object r14 = r1.a((com.plaid.internal.j8) r13, (java.util.List<com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneOutput>) r14, (kotlin.coroutines.d<? super com.plaid.internal.j8>) r7)
            if (r14 != r0) goto L_0x024b
            return r0
        L_0x024b:
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.plaid.internal.l8.a(com.plaid.internal.j8, kotlin.coroutines.d):java.lang.Object");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:38:0x00c1, code lost:
        if ((kotlin.text.r.R(r3, "link-", false, 2, (java.lang.Object) null)) == true) goto L_0x00c5;
     */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x005c  */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x017f  */
    /* JADX WARNING: Removed duplicated region for block: B:80:0x01a8 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0029  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object a(@org.jetbrains.annotations.NotNull com.plaid.internal.j8 r10, @org.jetbrains.annotations.NotNull com.plaid.internal.le r11, @org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super com.plaid.internal.j8> r12) {
        /*
            r9 = this;
            boolean r0 = r12 instanceof com.plaid.internal.l8.i
            if (r0 == 0) goto L_0x0013
            r0 = r12
            com.plaid.internal.l8$i r0 = (com.plaid.internal.l8.i) r0
            int r1 = r0.f22747e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f22747e = r1
            goto L_0x0018
        L_0x0013:
            com.plaid.internal.l8$i r0 = new com.plaid.internal.l8$i
            r0.<init>(r9, r12)
        L_0x0018:
            r7 = r0
            java.lang.Object r12 = r7.f22745c
            java.lang.Object r0 = vk.d.f()
            int r1 = r7.f22747e
            r2 = 5
            r3 = 4
            r4 = 3
            r5 = 2
            r6 = 0
            r8 = 1
            if (r1 == 0) goto L_0x005c
            if (r1 == r8) goto L_0x0058
            if (r1 == r5) goto L_0x0053
            if (r1 == r4) goto L_0x004e
            if (r1 == r3) goto L_0x0040
            if (r1 != r2) goto L_0x0038
            sk.u.b(r12)
            goto L_0x01a7
        L_0x0038:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L_0x0040:
            java.lang.Object r10 = r7.f22744b
            com.plaid.internal.j8 r10 = (com.plaid.internal.j8) r10
            java.lang.Object r11 = r7.f22743a
            com.plaid.internal.l8 r11 = (com.plaid.internal.l8) r11
            sk.u.b(r12)
            r1 = r11
            goto L_0x017b
        L_0x004e:
            sk.u.b(r12)
            goto L_0x016a
        L_0x0053:
            sk.u.b(r12)
            goto L_0x0127
        L_0x0058:
            sk.u.b(r12)
            goto L_0x007f
        L_0x005c:
            sk.u.b(r12)
            boolean r12 = r11 instanceof com.plaid.internal.le.d
            if (r12 == 0) goto L_0x0080
            java.lang.String r2 = com.plaid.internal.k8.a(r10)
            java.lang.String r3 = r10.h()
            com.plaid.internal.le$d r11 = (com.plaid.internal.le.d) r11
            java.lang.Exception r4 = r11.f22771a
            java.util.List r6 = kotlin.collections.r.j()
            r7.f22747e = r8
            java.lang.String r5 = ""
            r1 = r9
            java.lang.Object r12 = r1.a(r2, r3, r4, r5, r6, r7)
            if (r12 != r0) goto L_0x007f
            return r0
        L_0x007f:
            return r12
        L_0x0080:
            boolean r12 = r10 instanceof com.plaid.internal.j8.k
            if (r12 == 0) goto L_0x013d
            boolean r12 = r11 instanceof com.plaid.internal.le.b
            if (r12 != 0) goto L_0x0128
            boolean r12 = r11 instanceof com.plaid.internal.le.c
            if (r12 == 0) goto L_0x008e
            goto L_0x0128
        L_0x008e:
            com.plaid.internal.dh r12 = r9.f22687e
            r1 = r10
            com.plaid.internal.j8$k r1 = (com.plaid.internal.j8.k) r1
            com.plaid.internal.le$a r11 = (com.plaid.internal.le.a) r11
            r12.getClass()
            okhttp3.HttpUrl$Companion r2 = okhttp3.HttpUrl.Companion
            java.lang.String r3 = r1.f22561g
            okhttp3.HttpUrl r3 = r2.get((java.lang.String) r3)
            java.lang.String r4 = "token"
            java.lang.String r3 = r3.queryParameter(r4)
            java.lang.String r1 = r1.f22561g
            okhttp3.HttpUrl r1 = r2.get((java.lang.String) r1)
            java.lang.String r2 = "oauthNonce"
            java.lang.String r1 = r1.queryParameter(r2)
            r2 = 0
            if (r3 != 0) goto L_0x00b6
            goto L_0x00c4
        L_0x00b6:
            java.lang.String r4 = "link-"
            boolean r4 = kotlin.text.r.R(r3, r4, r2, r5, r6)
            if (r4 != r8) goto L_0x00c0
            r4 = 1
            goto L_0x00c1
        L_0x00c0:
            r4 = 0
        L_0x00c1:
            if (r4 != r8) goto L_0x00c4
            goto L_0x00c5
        L_0x00c4:
            r8 = 0
        L_0x00c5:
            java.lang.String r2 = ""
            if (r8 == 0) goto L_0x00ca
            goto L_0x00cb
        L_0x00ca:
            r3 = r2
        L_0x00cb:
            com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowStartRequest$a r12 = r12.a()
            com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowStartRequest$OAuthContinuation$a r4 = com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowStartRequest.OAuthContinuation.newBuilder()
            java.lang.String r8 = r11.f22769a
            com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowStartRequest$OAuthContinuation$a r4 = r4.b(r8)
            com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowStartRequest$OAuthContinuation$a r3 = r4.a((java.lang.String) r3)
            com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowStartRequest$OAuthContinuation$LegacyContinuation$a r4 = com.plaid.internal.core.protos.link.api.Workflow.LinkWorkflowStartRequest.OAuthContinuation.LegacyContinuation.newBuilder()
            java.lang.String r11 = r11.f22769a
            android.net.Uri r11 = android.net.Uri.parse(r11)     // Catch:{ Exception -> 0x00f1 }
            if (r11 != 0) goto L_0x00ea
            goto L_0x00f2
        L_0x00ea:
            java.lang.String r8 = "oauth_state_id"
            java.lang.String r6 = r11.getQueryParameter(r8)     // Catch:{ Exception -> 0x00f1 }
            goto L_0x00f2
        L_0x00f1:
        L_0x00f2:
            if (r6 != 0) goto L_0x00f5
            r6 = r2
        L_0x00f5:
            com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowStartRequest$OAuthContinuation$LegacyContinuation$a r11 = r4.b(r6)
            if (r1 != 0) goto L_0x00fc
            r1 = r2
        L_0x00fc:
            com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowStartRequest$OAuthContinuation$LegacyContinuation$a r11 = r11.a(r1)
            com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowStartRequest$OAuthContinuation$a r11 = r3.a((com.plaid.internal.core.protos.link.api.Workflow.LinkWorkflowStartRequest.OAuthContinuation.LegacyContinuation.a) r11)
            com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowStartRequest$a r11 = r12.a((com.plaid.internal.core.protos.link.api.Workflow.LinkWorkflowStartRequest.OAuthContinuation.a) r11)
            com.google.protobuf.GeneratedMessageLite r11 = r11.build()
            r2 = r11
            com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowStartRequest r2 = (com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowStartRequest) r2
            java.lang.String r3 = r10.h()
            java.lang.String r4 = r10.g()
            com.plaid.internal.j8$k r10 = (com.plaid.internal.j8.k) r10
            java.lang.String r10 = r10.f22560f
            r7.f22747e = r5
            r1 = r9
            r5 = r10
            r6 = r7
            java.lang.Object r12 = r1.a((com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowStartRequest) r2, (java.lang.String) r3, (java.lang.String) r4, (java.lang.String) r5, (kotlin.coroutines.d<? super com.plaid.internal.j8>) r6)
            if (r12 != r0) goto L_0x0127
            return r0
        L_0x0127:
            return r12
        L_0x0128:
            r12 = r10
            com.plaid.internal.j8$k r12 = (com.plaid.internal.j8.k) r12
            java.lang.String r12 = r12.f22559e
            java.lang.String r0 = r10.h()
            java.lang.String r10 = r10.g()
            boolean r11 = r11 instanceof com.plaid.internal.le.c
            com.plaid.internal.j8$d r1 = new com.plaid.internal.j8$d
            r1.<init>(r10, r0, r12, r11)
            return r1
        L_0x013d:
            boolean r11 = r10 instanceof com.plaid.internal.j8.l
            if (r11 == 0) goto L_0x0147
            r11 = r10
            com.plaid.internal.j8$l r11 = (com.plaid.internal.j8.l) r11
            com.plaid.internal.lh r11 = r11.f22571g
            goto L_0x0148
        L_0x0147:
            r11 = r6
        L_0x0148:
            if (r11 != 0) goto L_0x016b
            java.lang.String r2 = com.plaid.internal.k8.a(r10)
            java.lang.String r3 = r10.h()
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "Link does not have a current pane"
            r10.<init>(r11)
            java.util.List r6 = kotlin.collections.r.j()
            r7.f22747e = r4
            java.lang.String r5 = ""
            r1 = r9
            r4 = r10
            java.lang.Object r12 = r1.a(r2, r3, r4, r5, r6, r7)
            if (r12 != r0) goto L_0x016a
            return r0
        L_0x016a:
            return r12
        L_0x016b:
            com.plaid.internal.za r12 = r9.f22684b
            r7.f22743a = r9
            r7.f22744b = r10
            r7.f22747e = r3
            java.lang.Object r12 = r12.a(r11, r7)
            if (r12 != r0) goto L_0x017a
            return r0
        L_0x017a:
            r1 = r9
        L_0x017b:
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering r12 = (com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering) r12
            if (r12 != 0) goto L_0x01a8
            java.lang.String r11 = com.plaid.internal.k8.a(r10)
            java.lang.String r3 = r10.h()
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r12 = "OAuth pane not found: "
            java.lang.String r10 = kotlin.jvm.internal.Intrinsics.i(r12, r10)
            r4.<init>(r10)
            java.util.List r10 = kotlin.collections.r.j()
            r7.f22743a = r6
            r7.f22744b = r6
            r7.f22747e = r2
            java.lang.String r5 = ""
            r2 = r11
            r6 = r10
            java.lang.Object r12 = r1.a(r2, r3, r4, r5, r6, r7)
            if (r12 != r0) goto L_0x01a7
            return r0
        L_0x01a7:
            return r12
        L_0x01a8:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.plaid.internal.l8.a(com.plaid.internal.j8, com.plaid.internal.le, kotlin.coroutines.d):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x00a6  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x0108  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x0155 A[LOOP:1: B:34:0x014f->B:36:0x0155, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x002e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object a(java.lang.String r18, java.lang.String r19, java.lang.String r20, java.lang.String r21, com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering r22, java.util.List<com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering> r23, java.util.List<com.plaid.internal.lh> r24, java.lang.String r25, kotlin.coroutines.d<? super com.plaid.internal.j8> r26) {
        /*
            r17 = this;
            r7 = r17
            r2 = r19
            r0 = r22
            r1 = r26
            boolean r3 = r1 instanceof com.plaid.internal.l8.e
            if (r3 == 0) goto L_0x001b
            r3 = r1
            com.plaid.internal.l8$e r3 = (com.plaid.internal.l8.e) r3
            int r4 = r3.f22721m
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L_0x001b
            int r4 = r4 - r5
            r3.f22721m = r4
            goto L_0x0020
        L_0x001b:
            com.plaid.internal.l8$e r3 = new com.plaid.internal.l8$e
            r3.<init>(r7, r1)
        L_0x0020:
            r6 = r3
            java.lang.Object r1 = r6.f22719k
            java.lang.Object r8 = vk.d.f()
            int r3 = r6.f22721m
            r4 = 3
            r5 = 2
            r9 = 1
            if (r3 == 0) goto L_0x00a6
            if (r3 == r9) goto L_0x00a2
            if (r3 == r5) goto L_0x0074
            if (r3 != r4) goto L_0x006c
            java.lang.Object r0 = r6.f22718j
            java.util.Iterator r0 = (java.util.Iterator) r0
            java.lang.Object r2 = r6.f22717i
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r3 = r6.f22716h
            java.util.List r3 = (java.util.List) r3
            java.lang.Object r5 = r6.f22715g
            java.util.List r5 = (java.util.List) r5
            java.lang.Object r9 = r6.f22714f
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering r9 = (com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering) r9
            java.lang.Object r10 = r6.f22713e
            java.lang.String r10 = (java.lang.String) r10
            java.lang.Object r11 = r6.f22712d
            java.lang.String r11 = (java.lang.String) r11
            java.lang.Object r12 = r6.f22711c
            java.lang.String r12 = (java.lang.String) r12
            java.lang.Object r13 = r6.f22710b
            java.lang.String r13 = (java.lang.String) r13
            java.lang.Object r14 = r6.f22709a
            com.plaid.internal.l8 r14 = (com.plaid.internal.l8) r14
            sk.u.b(r1)
            r1 = r10
            r10 = r11
            r11 = r12
            r16 = r14
            r14 = r2
            r2 = r9
            r9 = r13
            r13 = r3
            r3 = r16
            goto L_0x0102
        L_0x006c:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x0074:
            java.lang.Object r0 = r6.f22717i
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r2 = r6.f22716h
            java.util.List r2 = (java.util.List) r2
            java.lang.Object r3 = r6.f22715g
            java.util.List r3 = (java.util.List) r3
            java.lang.Object r5 = r6.f22714f
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering r5 = (com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering) r5
            java.lang.Object r9 = r6.f22713e
            java.lang.String r9 = (java.lang.String) r9
            java.lang.Object r10 = r6.f22712d
            java.lang.String r10 = (java.lang.String) r10
            java.lang.Object r11 = r6.f22711c
            java.lang.String r11 = (java.lang.String) r11
            java.lang.Object r12 = r6.f22710b
            java.lang.String r12 = (java.lang.String) r12
            java.lang.Object r13 = r6.f22709a
            com.plaid.internal.l8 r13 = (com.plaid.internal.l8) r13
            sk.u.b(r1)
            r14 = r0
            r0 = r9
            r9 = r12
            r1 = r13
            r13 = r2
            r12 = r3
            goto L_0x00f9
        L_0x00a2:
            sk.u.b(r1)
            goto L_0x00c5
        L_0x00a6:
            sk.u.b(r1)
            if (r0 != 0) goto L_0x00c6
            java.lang.Throwable r3 = new java.lang.Throwable
            java.lang.String r0 = "Next pane was null in start request"
            r3.<init>(r0)
            r6.f22721m = r9
            r0 = r17
            r1 = r25
            r2 = r19
            r4 = r20
            r5 = r24
            java.lang.Object r1 = r0.a(r1, r2, r3, r4, r5, r6)
            if (r1 != r8) goto L_0x00c5
            return r8
        L_0x00c5:
            return r1
        L_0x00c6:
            com.plaid.internal.za r1 = r7.f22684b
            com.plaid.internal.lh$b r3 = com.plaid.internal.lh.CREATOR
            com.plaid.internal.lh r3 = r3.a(r0, r2)
            r6.f22709a = r7
            r9 = r18
            r6.f22710b = r9
            r6.f22711c = r2
            r10 = r20
            r6.f22712d = r10
            r11 = r21
            r6.f22713e = r11
            r6.f22714f = r0
            r12 = r23
            r6.f22715g = r12
            r13 = r24
            r6.f22716h = r13
            r14 = r25
            r6.f22717i = r14
            r6.f22721m = r5
            java.lang.Object r1 = r1.a(r3, r0, r6)
            if (r1 != r8) goto L_0x00f5
            return r8
        L_0x00f5:
            r5 = r0
            r1 = r7
            r0 = r11
            r11 = r2
        L_0x00f9:
            java.util.Iterator r2 = r12.iterator()
            r3 = r1
            r1 = r0
            r0 = r2
            r2 = r5
            r5 = r12
        L_0x0102:
            boolean r12 = r0.hasNext()
            if (r12 == 0) goto L_0x013a
            java.lang.Object r12 = r0.next()
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering r12 = (com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering) r12
            com.plaid.internal.za r15 = r3.f22684b
            com.plaid.internal.lh$b r4 = com.plaid.internal.lh.CREATOR
            com.plaid.internal.lh r4 = r4.a(r12, r11)
            r6.f22709a = r3
            r6.f22710b = r9
            r6.f22711c = r11
            r6.f22712d = r10
            r6.f22713e = r1
            r6.f22714f = r2
            r6.f22715g = r5
            r6.f22716h = r13
            r6.f22717i = r14
            r6.f22718j = r0
            r18 = r0
            r0 = 3
            r6.f22721m = r0
            java.lang.Object r4 = r15.a(r4, r12, r6)
            if (r4 != r8) goto L_0x0136
            return r8
        L_0x0136:
            r0 = r18
            r4 = 3
            goto L_0x0102
        L_0x013a:
            com.plaid.internal.lh$b r0 = com.plaid.internal.lh.CREATOR
            com.plaid.internal.lh r0 = r0.a(r2, r11)
            java.util.ArrayList r2 = new java.util.ArrayList
            r3 = 10
            int r3 = kotlin.collections.s.u(r5, r3)
            r2.<init>(r3)
            java.util.Iterator r3 = r5.iterator()
        L_0x014f:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x0165
            java.lang.Object r4 = r3.next()
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering r4 = (com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering) r4
            com.plaid.internal.lh$b r5 = com.plaid.internal.lh.CREATOR
            com.plaid.internal.lh r4 = r5.a(r4, r11)
            r2.add(r4)
            goto L_0x014f
        L_0x0165:
            com.plaid.internal.j8$l r3 = new com.plaid.internal.j8$l
            r18 = r3
            r19 = r9
            r20 = r11
            r21 = r10
            r22 = r1
            r23 = r0
            r24 = r2
            r25 = r13
            r26 = r14
            r18.<init>(r19, r20, r21, r22, r23, r24, r25, r26)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.plaid.internal.l8.a(java.lang.String, java.lang.String, java.lang.String, java.lang.String, com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering, java.util.List, java.util.List, java.lang.String, kotlin.coroutines.d):java.lang.Object");
    }

    public final <T> Object a(String str, m9<? extends T, ? extends Object> m9Var, String str2, List<lh> list, kotlin.coroutines.d<? super j8.i> dVar) {
        Pane$PaneRendering a10;
        t4 t4Var = this.f22686d;
        t4Var.getClass();
        if (!(m9Var instanceof m9.c)) {
            String str3 = "";
            if (m9Var instanceof m9.b) {
                a10 = t4Var.a(t4Var.f23297a.getString(R.string.plaid_error_no_network_connection_title), t4Var.f23297a.getString(R.string.plaid_error_no_network_connection_content), t4Var.f23297a.getString(R.string.plaid_error_no_network_connection_exit));
            } else if (m9Var instanceof m9.d) {
                if (((m9.d) m9Var).f22822a == null) {
                    new RuntimeException("Unknown error");
                }
                a10 = t4Var.a(t4Var.f23297a.getString(R.string.plaid_error_local_error_header), t4Var.f23297a.getString(R.string.plaid_error_local_error_content), t4Var.f23297a.getString(R.string.plaid_error_local_error_button_text));
            } else if (m9Var instanceof m9.a) {
                m9.a aVar = (m9.a) m9Var;
                U u10 = aVar.f22818a;
                if (u10 instanceof LinkedTreeMap) {
                    str3 = String.valueOf(((Map) u10).get("request_id"));
                }
                if (aVar.f22819b == 440) {
                    a10 = t4Var.a(t4Var.f23297a.getString(R.string.plaid_error_session_expired_title), t4Var.f23297a.getString(R.string.plaid_error_session_expired_content), t4Var.f23297a.getString(R.string.plaid_error_session_expired_exit));
                } else {
                    a10 = t4Var.a(t4Var.f23297a.getString(R.string.plaid_error_internal_server_error_something_went_wrong), t4Var.f23297a.getString(R.string.plaid_error_internal_server_error_try_again_later), t4Var.f23297a.getString(R.string.plaid_error_internal_error_exit));
                }
            } else {
                throw new r();
            }
            return a(str, t4Var.a(a10, str3, str, str2, list, LinkErrorCode.ApiError.INTERNAL_SERVER_ERROR.INSTANCE), dVar);
        }
        throw new u7("Can't convert success response to local error");
    }

    public final Object a(String str, String str2, Throwable th2, String str3, List<lh> list, kotlin.coroutines.d<? super j8.i> dVar) {
        Throwable th3 = th2;
        xd.a.a(xd.f23627a, th2, false, 2);
        t4 t4Var = this.f22686d;
        t4Var.getClass();
        String str4 = str2;
        return a(str2, t4Var.a(t4Var.a(t4Var.f23297a.getString(R.string.plaid_error_local_error_header), t4Var.f23297a.getString(R.string.plaid_error_local_error_content), t4Var.f23297a.getString(R.string.plaid_error_local_error_button_text)), str, str2, str3, list, LinkErrorCode.ApiError.INTERNAL_SERVER_ERROR.INSTANCE), dVar);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v5, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v3, resolved type: com.plaid.internal.s4} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0036  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object a(java.lang.String r6, com.plaid.internal.s4 r7, kotlin.coroutines.d<? super com.plaid.internal.j8.i> r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof com.plaid.internal.l8.d
            if (r0 == 0) goto L_0x0013
            r0 = r8
            com.plaid.internal.l8$d r0 = (com.plaid.internal.l8.d) r0
            int r1 = r0.f22708d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f22708d = r1
            goto L_0x0018
        L_0x0013:
            com.plaid.internal.l8$d r0 = new com.plaid.internal.l8$d
            r0.<init>(r5, r8)
        L_0x0018:
            java.lang.Object r8 = r0.f22706b
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f22708d
            r3 = 1
            if (r2 == 0) goto L_0x0036
            if (r2 != r3) goto L_0x002e
            java.lang.Object r6 = r0.f22705a
            r7 = r6
            com.plaid.internal.s4 r7 = (com.plaid.internal.s4) r7
            sk.u.b(r8)
            goto L_0x0050
        L_0x002e:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L_0x0036:
            sk.u.b(r8)
            com.plaid.internal.za r8 = r5.f22684b
            com.plaid.internal.lh$b r2 = com.plaid.internal.lh.CREATOR
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering r4 = r7.f23255b
            com.plaid.internal.lh r6 = r2.a(r4, r6)
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering r2 = r7.f23255b
            r0.f22705a = r7
            r0.f22708d = r3
            java.lang.Object r6 = r8.a(r6, r2, r0)
            if (r6 != r1) goto L_0x0050
            return r1
        L_0x0050:
            com.plaid.internal.j8$i r6 = r7.f23254a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.plaid.internal.l8.a(java.lang.String, com.plaid.internal.s4, kotlin.coroutines.d):java.lang.Object");
    }
}
