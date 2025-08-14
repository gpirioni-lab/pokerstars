package com.plaid.internal;

import androidx.lifecycle.v0;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$SDKEvent;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.ConsentPaneOuterClass$ConsentPane;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneOutput;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering;
import com.plaid.internal.j4;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.t;
import ln.m0;
import ln.o0;
import ln.y1;
import on.d0;
import on.w;
import org.jetbrains.annotations.NotNull;
import sk.m;

public final class j3 extends nh {
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    public final w<ConsentPaneOuterClass$ConsentPane.Rendering> f22410h = d0.b(1, 0, (nn.a) null, 6, (Object) null);
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    public final m f22411i = o.a(b.f22421a);
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    public final m f22412j = o.a(c.f22422a);
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    public final m f22413k = o.a(e.f22424a);
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    public final m f22414l;

    /* renamed from: m  reason: collision with root package name */
    public Pane$PaneRendering f22415m;

    /* renamed from: n  reason: collision with root package name */
    public ConsentPaneOuterClass$ConsentPane.Rendering.Events f22416n;

    @kotlin.coroutines.jvm.internal.f(c = "com.plaid.internal.workflow.panes.consent.ConsentViewModel$1", f = "ConsentViewModel.kt", l = {50, 58}, m = "invokeSuspend")
    public static final class a extends l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        public Object f22417a;

        /* renamed from: b  reason: collision with root package name */
        public int f22418b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ j3 f22419c;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ lh f22420d;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(j3 j3Var, lh lhVar, kotlin.coroutines.d<? super a> dVar) {
            super(2, dVar);
            this.f22419c = j3Var;
            this.f22420d = lhVar;
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new a(this.f22419c, this.f22420d, dVar);
        }

        public Object invoke(Object obj, Object obj2) {
            m0 m0Var = (m0) obj;
            return new a(this.f22419c, this.f22420d, (kotlin.coroutines.d) obj2).invokeSuspend(Unit.f39065a);
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v3, resolved type: com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering} */
        /* JADX WARNING: type inference failed for: r4v0 */
        /* JADX WARNING: type inference failed for: r4v1, types: [java.util.Collection] */
        /* JADX WARNING: type inference failed for: r4v4 */
        /* JADX WARNING: type inference failed for: r4v5 */
        /* JADX WARNING: Multi-variable type inference failed */
        /* JADX WARNING: Removed duplicated region for block: B:33:0x0098  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = vk.d.f()
                int r1 = r5.f22418b
                r2 = 2
                r3 = 1
                r4 = 0
                if (r1 == 0) goto L_0x0028
                if (r1 == r3) goto L_0x0020
                if (r1 != r2) goto L_0x0018
                java.lang.Object r0 = r5.f22417a
                com.plaid.internal.core.protos.link.workflow.nodes.panes.ConsentPaneOuterClass$ConsentPane$Rendering r0 = (com.plaid.internal.core.protos.link.workflow.nodes.panes.ConsentPaneOuterClass$ConsentPane.Rendering) r0
                sk.u.b(r6)
                goto L_0x0089
            L_0x0018:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L_0x0020:
                java.lang.Object r1 = r5.f22417a
                com.plaid.internal.j3 r1 = (com.plaid.internal.j3) r1
                sk.u.b(r6)
                goto L_0x003a
            L_0x0028:
                sk.u.b(r6)
                com.plaid.internal.j3 r1 = r5.f22419c
                com.plaid.internal.lh r6 = r5.f22420d
                r5.f22417a = r1
                r5.f22418b = r3
                java.lang.Object r6 = r1.a((com.plaid.internal.lh) r6, (kotlin.coroutines.d<? super com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering>) r5)
                if (r6 != r0) goto L_0x003a
                return r0
            L_0x003a:
                com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering r6 = (com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering) r6
                r1.f22415m = r6
                com.plaid.internal.j3 r6 = r5.f22419c
                com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering r6 = r6.f22415m
                if (r6 != 0) goto L_0x0045
                r6 = r4
            L_0x0045:
                com.plaid.internal.core.protos.link.workflow.nodes.panes.ConsentPaneOuterClass$ConsentPane$Rendering r6 = r6.getConsent()
                if (r6 != 0) goto L_0x0079
                com.plaid.internal.w7 r6 = new com.plaid.internal.w7
                com.plaid.internal.j3 r0 = r5.f22419c
                com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering r0 = r0.f22415m
                if (r0 != 0) goto L_0x0054
                r0 = r4
            L_0x0054:
                com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering$b r0 = r0.getRenderingCase()
                java.lang.String r1 = "Pane rendering must be consent. was "
                java.lang.String r0 = kotlin.jvm.internal.Intrinsics.i(r1, r0)
                com.plaid.internal.j3 r1 = r5.f22419c
                com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering r1 = r1.f22415m
                if (r1 != 0) goto L_0x0065
                r1 = r4
            L_0x0065:
                java.lang.String r1 = r1.getId()
                com.plaid.internal.j3 r2 = r5.f22419c
                com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering r2 = r2.f22415m
                if (r2 != 0) goto L_0x0070
                goto L_0x0071
            L_0x0070:
                r4 = r2
            L_0x0071:
                java.lang.String r2 = r4.getPaneNodeId()
                r6.<init>(r0, r1, r2)
                throw r6
            L_0x0079:
                com.plaid.internal.j3 r1 = r5.f22419c
                on.w<com.plaid.internal.core.protos.link.workflow.nodes.panes.ConsentPaneOuterClass$ConsentPane$Rendering> r1 = r1.f22410h
                r5.f22417a = r6
                r5.f22418b = r2
                java.lang.Object r1 = r1.emit(r6, r5)
                if (r1 != r0) goto L_0x0088
                return r0
            L_0x0088:
                r0 = r6
            L_0x0089:
                com.plaid.internal.j3 r6 = r5.f22419c
                com.plaid.internal.core.protos.link.workflow.nodes.panes.ConsentPaneOuterClass$ConsentPane$Rendering$Events r0 = r0.getEvents()
                r6.f22416n = r0
                com.plaid.internal.j3 r6 = r5.f22419c
                com.plaid.internal.core.protos.link.workflow.nodes.panes.ConsentPaneOuterClass$ConsentPane$Rendering$Events r0 = r6.f22416n
                if (r0 != 0) goto L_0x0098
                goto L_0x009c
            L_0x0098:
                java.util.List r4 = r0.getOnAppearList()
            L_0x009c:
                r6.a((java.util.Collection<com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$SDKEvent>) r4)
                kotlin.Unit r6 = kotlin.Unit.f39065a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.plaid.internal.j3.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public static final class b extends t implements Function0<ConsentPaneOuterClass$ConsentPane.Actions.b> {

        /* renamed from: a  reason: collision with root package name */
        public static final b f22421a = new b();

        public b() {
            super(0);
        }

        public Object invoke() {
            return ConsentPaneOuterClass$ConsentPane.Actions.newBuilder().a(ConsentPaneOuterClass$ConsentPane.Actions.ButtonTapAction.getDefaultInstance());
        }
    }

    public static final class c extends t implements Function0<ConsentPaneOuterClass$ConsentPane.Actions.b> {

        /* renamed from: a  reason: collision with root package name */
        public static final c f22422a = new c();

        public c() {
            super(0);
        }

        public Object invoke() {
            return ConsentPaneOuterClass$ConsentPane.Actions.newBuilder().a(ConsentPaneOuterClass$ConsentPane.Actions.ButtonDisclaimerTapAction.getDefaultInstance());
        }
    }

    public static final class d extends t implements Function0<ConsentPaneOuterClass$ConsentPane.Actions.b> {

        /* renamed from: a  reason: collision with root package name */
        public static final d f22423a = new d();

        public d() {
            super(0);
        }

        public Object invoke() {
            return ConsentPaneOuterClass$ConsentPane.Actions.newBuilder().a(ConsentPaneOuterClass$ConsentPane.Actions.ExitAction.getDefaultInstance());
        }
    }

    public static final class e extends t implements Function0<ConsentPaneOuterClass$ConsentPane.Actions.b> {

        /* renamed from: a  reason: collision with root package name */
        public static final e f22424a = new e();

        public e() {
            super(0);
        }

        public Object invoke() {
            return ConsentPaneOuterClass$ConsentPane.Actions.newBuilder().a(ConsentPaneOuterClass$ConsentPane.Actions.SecondaryButtonTapAction.getDefaultInstance());
        }
    }

    public static final class f extends t implements Function0<ConsentPaneOuterClass$ConsentPane.Actions.b> {

        /* renamed from: a  reason: collision with root package name */
        public static final f f22425a = new f();

        public f() {
            super(0);
        }

        public Object invoke() {
            return ConsentPaneOuterClass$ConsentPane.Actions.newBuilder().a(ConsentPaneOuterClass$ConsentPane.Actions.SecondaryButtonDisclaimerTapAction.getDefaultInstance());
        }
    }

    public j3(@NotNull lh lhVar, @NotNull xa xaVar) {
        super(lhVar, xaVar);
        m unused = o.a(f.f22425a);
        this.f22414l = o.a(d.f22423a);
        ((e3) ((j4.p) xaVar.i()).a()).a(this);
        y1 unused2 = k.d(v0.a(this), (CoroutineContext) null, (o0) null, new a(this, lhVar, (kotlin.coroutines.d<? super a>) null), 3, (Object) null);
    }

    public void a() {
        a((ConsentPaneOuterClass$ConsentPane.Actions.b) this.f22414l.getValue(), (Common$SDKEvent) null);
    }

    public final void c() {
        Common$SDKEvent common$SDKEvent;
        ConsentPaneOuterClass$ConsentPane.Actions.b bVar = (ConsentPaneOuterClass$ConsentPane.Actions.b) this.f22412j.getValue();
        ConsentPaneOuterClass$ConsentPane.Rendering.Events events = this.f22416n;
        if (events == null) {
            common$SDKEvent = null;
        } else {
            common$SDKEvent = events.getOnButtonDisclaimerTap();
        }
        a(bVar, common$SDKEvent);
    }

    public final void a(@NotNull ConsentPaneOuterClass$ConsentPane.Actions.b bVar, Common$SDKEvent common$SDKEvent) {
        a((ConsentPaneOuterClass$ConsentPane.Actions) bVar.build(), common$SDKEvent);
    }

    public final void a(@NotNull ConsentPaneOuterClass$ConsentPane.Actions actions, Common$SDKEvent common$SDKEvent) {
        Pane$PaneRendering pane$PaneRendering = this.f22415m;
        if (pane$PaneRendering == null) {
            pane$PaneRendering = null;
        }
        a(pane$PaneRendering.getPaneNodeId(), Pane$PaneOutput.newBuilder().a(actions), r.n(common$SDKEvent));
    }
}
