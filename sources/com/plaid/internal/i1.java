package com.plaid.internal;

import androidx.lifecycle.v0;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.ButtonWithWebviewPaneOuterClass$ButtonWithWebviewPane;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$SDKEvent;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneOutput;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering;
import com.plaid.internal.j4;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.f;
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

public final class i1 extends nh {
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    public final m f22343h = o.a(e.f22357a);
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    public final m f22344i = o.a(d.f22356a);
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    public final m f22345j = o.a(c.f22355a);
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    public final m f22346k = o.a(b.f22354a);
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    public final w<ButtonWithWebviewPaneOuterClass$ButtonWithWebviewPane.Rendering> f22347l = d0.b(1, 0, (nn.a) null, 6, (Object) null);

    /* renamed from: m  reason: collision with root package name */
    public Pane$PaneRendering f22348m;

    /* renamed from: n  reason: collision with root package name */
    public ButtonWithWebviewPaneOuterClass$ButtonWithWebviewPane.Rendering.Events f22349n;

    @f(c = "com.plaid.internal.workflow.panes.buttonwithwebview.ButtonWithWebviewViewModel$1", f = "ButtonWithWebviewViewModel.kt", l = {60, 68}, m = "invokeSuspend")
    public static final class a extends l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        public Object f22350a;

        /* renamed from: b  reason: collision with root package name */
        public int f22351b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ i1 f22352c;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ lh f22353d;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(i1 i1Var, lh lhVar, kotlin.coroutines.d<? super a> dVar) {
            super(2, dVar);
            this.f22352c = i1Var;
            this.f22353d = lhVar;
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new a(this.f22352c, this.f22353d, dVar);
        }

        public Object invoke(Object obj, Object obj2) {
            m0 m0Var = (m0) obj;
            return new a(this.f22352c, this.f22353d, (kotlin.coroutines.d) obj2).invokeSuspend(Unit.f39065a);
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
                int r1 = r5.f22351b
                r2 = 2
                r3 = 1
                r4 = 0
                if (r1 == 0) goto L_0x0028
                if (r1 == r3) goto L_0x0020
                if (r1 != r2) goto L_0x0018
                java.lang.Object r0 = r5.f22350a
                com.plaid.internal.core.protos.link.workflow.nodes.panes.ButtonWithWebviewPaneOuterClass$ButtonWithWebviewPane$Rendering r0 = (com.plaid.internal.core.protos.link.workflow.nodes.panes.ButtonWithWebviewPaneOuterClass$ButtonWithWebviewPane.Rendering) r0
                sk.u.b(r6)
                goto L_0x0089
            L_0x0018:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L_0x0020:
                java.lang.Object r1 = r5.f22350a
                com.plaid.internal.i1 r1 = (com.plaid.internal.i1) r1
                sk.u.b(r6)
                goto L_0x003a
            L_0x0028:
                sk.u.b(r6)
                com.plaid.internal.i1 r1 = r5.f22352c
                com.plaid.internal.lh r6 = r5.f22353d
                r5.f22350a = r1
                r5.f22351b = r3
                java.lang.Object r6 = r1.a((com.plaid.internal.lh) r6, (kotlin.coroutines.d<? super com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering>) r5)
                if (r6 != r0) goto L_0x003a
                return r0
            L_0x003a:
                com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering r6 = (com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering) r6
                r1.f22348m = r6
                com.plaid.internal.i1 r6 = r5.f22352c
                com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering r6 = r6.f22348m
                if (r6 != 0) goto L_0x0045
                r6 = r4
            L_0x0045:
                com.plaid.internal.core.protos.link.workflow.nodes.panes.ButtonWithWebviewPaneOuterClass$ButtonWithWebviewPane$Rendering r6 = r6.getButtonWithWebview()
                if (r6 != 0) goto L_0x0079
                com.plaid.internal.w7 r6 = new com.plaid.internal.w7
                com.plaid.internal.i1 r0 = r5.f22352c
                com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering r0 = r0.f22348m
                if (r0 != 0) goto L_0x0054
                r0 = r4
            L_0x0054:
                com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering$b r0 = r0.getRenderingCase()
                java.lang.String r1 = "Pane rendering must be ButtonWithWebview. was "
                java.lang.String r0 = kotlin.jvm.internal.Intrinsics.i(r1, r0)
                com.plaid.internal.i1 r1 = r5.f22352c
                com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering r1 = r1.f22348m
                if (r1 != 0) goto L_0x0065
                r1 = r4
            L_0x0065:
                java.lang.String r1 = r1.getId()
                com.plaid.internal.i1 r2 = r5.f22352c
                com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering r2 = r2.f22348m
                if (r2 != 0) goto L_0x0070
                goto L_0x0071
            L_0x0070:
                r4 = r2
            L_0x0071:
                java.lang.String r2 = r4.getPaneNodeId()
                r6.<init>(r0, r1, r2)
                throw r6
            L_0x0079:
                com.plaid.internal.i1 r1 = r5.f22352c
                on.w<com.plaid.internal.core.protos.link.workflow.nodes.panes.ButtonWithWebviewPaneOuterClass$ButtonWithWebviewPane$Rendering> r1 = r1.f22347l
                r5.f22350a = r6
                r5.f22351b = r2
                java.lang.Object r1 = r1.emit(r6, r5)
                if (r1 != r0) goto L_0x0088
                return r0
            L_0x0088:
                r0 = r6
            L_0x0089:
                com.plaid.internal.i1 r6 = r5.f22352c
                com.plaid.internal.core.protos.link.workflow.nodes.panes.ButtonWithWebviewPaneOuterClass$ButtonWithWebviewPane$Rendering$Events r0 = r0.getEvents()
                r6.f22349n = r0
                com.plaid.internal.i1 r6 = r5.f22352c
                com.plaid.internal.core.protos.link.workflow.nodes.panes.ButtonWithWebviewPaneOuterClass$ButtonWithWebviewPane$Rendering$Events r0 = r6.f22349n
                if (r0 != 0) goto L_0x0098
                goto L_0x009c
            L_0x0098:
                java.util.List r4 = r0.getOnAppearList()
            L_0x009c:
                r6.a((java.util.Collection<com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$SDKEvent>) r4)
                kotlin.Unit r6 = kotlin.Unit.f39065a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.plaid.internal.i1.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public static final class b extends t implements Function0<ButtonWithWebviewPaneOuterClass$ButtonWithWebviewPane.Actions.b> {

        /* renamed from: a  reason: collision with root package name */
        public static final b f22354a = new b();

        public b() {
            super(0);
        }

        public Object invoke() {
            return ButtonWithWebviewPaneOuterClass$ButtonWithWebviewPane.Actions.newBuilder().a(ButtonWithWebviewPaneOuterClass$ButtonWithWebviewPane.Actions.ButtonDisclaimerTapAction.getDefaultInstance());
        }
    }

    public static final class c extends t implements Function0<ButtonWithWebviewPaneOuterClass$ButtonWithWebviewPane.Actions.b> {

        /* renamed from: a  reason: collision with root package name */
        public static final c f22355a = new c();

        public c() {
            super(0);
        }

        public Object invoke() {
            return ButtonWithWebviewPaneOuterClass$ButtonWithWebviewPane.Actions.newBuilder().a(ButtonWithWebviewPaneOuterClass$ButtonWithWebviewPane.Actions.ExitAction.getDefaultInstance());
        }
    }

    public static final class d extends t implements Function0<ButtonWithWebviewPaneOuterClass$ButtonWithWebviewPane.Actions.b> {

        /* renamed from: a  reason: collision with root package name */
        public static final d f22356a = new d();

        public d() {
            super(0);
        }

        public Object invoke() {
            return ButtonWithWebviewPaneOuterClass$ButtonWithWebviewPane.Actions.newBuilder().a(ButtonWithWebviewPaneOuterClass$ButtonWithWebviewPane.Actions.SecondaryButtonTapAction.getDefaultInstance());
        }
    }

    public static final class e extends t implements Function0<ButtonWithWebviewPaneOuterClass$ButtonWithWebviewPane.Actions.b> {

        /* renamed from: a  reason: collision with root package name */
        public static final e f22357a = new e();

        public e() {
            super(0);
        }

        public Object invoke() {
            return ButtonWithWebviewPaneOuterClass$ButtonWithWebviewPane.Actions.newBuilder().a(ButtonWithWebviewPaneOuterClass$ButtonWithWebviewPane.Actions.ButtonTapAction.getDefaultInstance());
        }
    }

    public i1(@NotNull lh lhVar, @NotNull xa xaVar) {
        super(lhVar, xaVar);
        ((c1) ((j4.l) xaVar.b()).a()).a(this);
        y1 unused = k.d(v0.a(this), (CoroutineContext) null, (o0) null, new a(this, lhVar, (kotlin.coroutines.d<? super a>) null), 3, (Object) null);
    }

    public void a() {
        a((ButtonWithWebviewPaneOuterClass$ButtonWithWebviewPane.Actions.b) this.f22345j.getValue(), (Common$SDKEvent) null);
    }

    public final void a(ButtonWithWebviewPaneOuterClass$ButtonWithWebviewPane.Actions.b bVar, Common$SDKEvent common$SDKEvent) {
        Pane$PaneRendering pane$PaneRendering = this.f22348m;
        if (pane$PaneRendering == null) {
            pane$PaneRendering = null;
        }
        a(pane$PaneRendering.getPaneNodeId(), Pane$PaneOutput.newBuilder().a(bVar), r.n(common$SDKEvent));
    }
}
