package com.plaid.internal;

import androidx.lifecycle.v0;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.ButtonWithAccordionPaneOuterClass$ButtonWithAccordionPane;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$SDKEvent;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneOutput;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering;
import com.plaid.internal.j4;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.d;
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

public final class q0 extends nh {
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    public final w<ButtonWithAccordionPaneOuterClass$ButtonWithAccordionPane.Rendering> f23134h = d0.b(1, 0, (nn.a) null, 6, (Object) null);

    /* renamed from: i  reason: collision with root package name */
    public Pane$PaneRendering f23135i;

    /* renamed from: j  reason: collision with root package name */
    public ButtonWithAccordionPaneOuterClass$ButtonWithAccordionPane.Rendering.Events f23136j;

    @f(c = "com.plaid.internal.workflow.panes.buttonwithaccordion.ButtonWithAccordionViewModel$1", f = "ButtonWithAccordionViewModel.kt", l = {39, 47}, m = "invokeSuspend")
    public static final class a extends l implements Function2<m0, d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        public Object f23137a;

        /* renamed from: b  reason: collision with root package name */
        public int f23138b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ q0 f23139c;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ lh f23140d;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(q0 q0Var, lh lhVar, d<? super a> dVar) {
            super(2, dVar);
            this.f23139c = q0Var;
            this.f23140d = lhVar;
        }

        @NotNull
        public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
            return new a(this.f23139c, this.f23140d, dVar);
        }

        public Object invoke(Object obj, Object obj2) {
            m0 m0Var = (m0) obj;
            return new a(this.f23139c, this.f23140d, (d) obj2).invokeSuspend(Unit.f39065a);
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
                int r1 = r5.f23138b
                r2 = 2
                r3 = 1
                r4 = 0
                if (r1 == 0) goto L_0x0028
                if (r1 == r3) goto L_0x0020
                if (r1 != r2) goto L_0x0018
                java.lang.Object r0 = r5.f23137a
                com.plaid.internal.core.protos.link.workflow.nodes.panes.ButtonWithAccordionPaneOuterClass$ButtonWithAccordionPane$Rendering r0 = (com.plaid.internal.core.protos.link.workflow.nodes.panes.ButtonWithAccordionPaneOuterClass$ButtonWithAccordionPane.Rendering) r0
                sk.u.b(r6)
                goto L_0x0089
            L_0x0018:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L_0x0020:
                java.lang.Object r1 = r5.f23137a
                com.plaid.internal.q0 r1 = (com.plaid.internal.q0) r1
                sk.u.b(r6)
                goto L_0x003a
            L_0x0028:
                sk.u.b(r6)
                com.plaid.internal.q0 r1 = r5.f23139c
                com.plaid.internal.lh r6 = r5.f23140d
                r5.f23137a = r1
                r5.f23138b = r3
                java.lang.Object r6 = r1.a((com.plaid.internal.lh) r6, (kotlin.coroutines.d<? super com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering>) r5)
                if (r6 != r0) goto L_0x003a
                return r0
            L_0x003a:
                com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering r6 = (com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering) r6
                r1.f23135i = r6
                com.plaid.internal.q0 r6 = r5.f23139c
                com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering r6 = r6.f23135i
                if (r6 != 0) goto L_0x0045
                r6 = r4
            L_0x0045:
                com.plaid.internal.core.protos.link.workflow.nodes.panes.ButtonWithAccordionPaneOuterClass$ButtonWithAccordionPane$Rendering r6 = r6.getButtonWithAccordion()
                if (r6 != 0) goto L_0x0079
                com.plaid.internal.w7 r6 = new com.plaid.internal.w7
                com.plaid.internal.q0 r0 = r5.f23139c
                com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering r0 = r0.f23135i
                if (r0 != 0) goto L_0x0054
                r0 = r4
            L_0x0054:
                com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering$b r0 = r0.getRenderingCase()
                java.lang.String r1 = "Pane rendering must be ButtonWithAccordion. was "
                java.lang.String r0 = kotlin.jvm.internal.Intrinsics.i(r1, r0)
                com.plaid.internal.q0 r1 = r5.f23139c
                com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering r1 = r1.f23135i
                if (r1 != 0) goto L_0x0065
                r1 = r4
            L_0x0065:
                java.lang.String r1 = r1.getId()
                com.plaid.internal.q0 r2 = r5.f23139c
                com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering r2 = r2.f23135i
                if (r2 != 0) goto L_0x0070
                goto L_0x0071
            L_0x0070:
                r4 = r2
            L_0x0071:
                java.lang.String r2 = r4.getPaneNodeId()
                r6.<init>(r0, r1, r2)
                throw r6
            L_0x0079:
                com.plaid.internal.q0 r1 = r5.f23139c
                on.w<com.plaid.internal.core.protos.link.workflow.nodes.panes.ButtonWithAccordionPaneOuterClass$ButtonWithAccordionPane$Rendering> r1 = r1.f23134h
                r5.f23137a = r6
                r5.f23138b = r2
                java.lang.Object r1 = r1.emit(r6, r5)
                if (r1 != r0) goto L_0x0088
                return r0
            L_0x0088:
                r0 = r6
            L_0x0089:
                com.plaid.internal.q0 r6 = r5.f23139c
                com.plaid.internal.core.protos.link.workflow.nodes.panes.ButtonWithAccordionPaneOuterClass$ButtonWithAccordionPane$Rendering$Events r0 = r0.getEvents()
                r6.f23136j = r0
                com.plaid.internal.q0 r6 = r5.f23139c
                com.plaid.internal.core.protos.link.workflow.nodes.panes.ButtonWithAccordionPaneOuterClass$ButtonWithAccordionPane$Rendering$Events r0 = r6.f23136j
                if (r0 != 0) goto L_0x0098
                goto L_0x009c
            L_0x0098:
                java.util.List r4 = r0.getOnAppearList()
            L_0x009c:
                r6.a((java.util.Collection<com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$SDKEvent>) r4)
                kotlin.Unit r6 = kotlin.Unit.f39065a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.plaid.internal.q0.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public static final class b {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public static final b f23141a = new b();
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        public static final m f23142b = o.a(a.f23146a);
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        public static final m f23143c = o.a(d.f23149a);
        @NotNull

        /* renamed from: d  reason: collision with root package name */
        public static final m f23144d = o.a(C0336b.f23147a);
        @NotNull

        /* renamed from: e  reason: collision with root package name */
        public static final m f23145e = o.a(c.f23148a);

        public static final class a extends t implements Function0<ButtonWithAccordionPaneOuterClass$ButtonWithAccordionPane.Actions.b> {

            /* renamed from: a  reason: collision with root package name */
            public static final a f23146a = new a();

            public a() {
                super(0);
            }

            public Object invoke() {
                return ButtonWithAccordionPaneOuterClass$ButtonWithAccordionPane.Actions.newBuilder().a(ButtonWithAccordionPaneOuterClass$ButtonWithAccordionPane.Actions.ButtonTapAction.getDefaultInstance());
            }
        }

        /* renamed from: com.plaid.internal.q0$b$b  reason: collision with other inner class name */
        public static final class C0336b extends t implements Function0<ButtonWithAccordionPaneOuterClass$ButtonWithAccordionPane.Actions.b> {

            /* renamed from: a  reason: collision with root package name */
            public static final C0336b f23147a = new C0336b();

            public C0336b() {
                super(0);
            }

            public Object invoke() {
                return ButtonWithAccordionPaneOuterClass$ButtonWithAccordionPane.Actions.newBuilder().a(ButtonWithAccordionPaneOuterClass$ButtonWithAccordionPane.Actions.ButtonDisclaimerTapAction.getDefaultInstance());
            }
        }

        public static final class c extends t implements Function0<ButtonWithAccordionPaneOuterClass$ButtonWithAccordionPane.Actions.b> {

            /* renamed from: a  reason: collision with root package name */
            public static final c f23148a = new c();

            public c() {
                super(0);
            }

            public Object invoke() {
                return ButtonWithAccordionPaneOuterClass$ButtonWithAccordionPane.Actions.newBuilder().a(ButtonWithAccordionPaneOuterClass$ButtonWithAccordionPane.Actions.ExitAction.getDefaultInstance());
            }
        }

        public static final class d extends t implements Function0<ButtonWithAccordionPaneOuterClass$ButtonWithAccordionPane.Actions.b> {

            /* renamed from: a  reason: collision with root package name */
            public static final d f23149a = new d();

            public d() {
                super(0);
            }

            public Object invoke() {
                return ButtonWithAccordionPaneOuterClass$ButtonWithAccordionPane.Actions.newBuilder().a(ButtonWithAccordionPaneOuterClass$ButtonWithAccordionPane.Actions.SecondaryButtonTapAction.getDefaultInstance());
            }
        }
    }

    public q0(@NotNull lh lhVar, @NotNull xa xaVar) {
        super(lhVar, xaVar);
        ((l0) ((j4.f) xaVar.a()).a()).a(this);
        y1 unused = k.d(v0.a(this), (CoroutineContext) null, (o0) null, new a(this, lhVar, (d<? super a>) null), 3, (Object) null);
    }

    public final void a(ButtonWithAccordionPaneOuterClass$ButtonWithAccordionPane.Actions.b bVar, Common$SDKEvent common$SDKEvent) {
        Pane$PaneRendering pane$PaneRendering = this.f23135i;
        if (pane$PaneRendering == null) {
            pane$PaneRendering = null;
        }
        a(pane$PaneRendering.getPaneNodeId(), Pane$PaneOutput.newBuilder().a(bVar), r.n(common$SDKEvent));
    }

    public void a() {
        a((ButtonWithAccordionPaneOuterClass$ButtonWithAccordionPane.Actions.b) b.f23145e.getValue(), (Common$SDKEvent) null);
    }
}
