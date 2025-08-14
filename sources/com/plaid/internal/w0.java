package com.plaid.internal;

import androidx.lifecycle.v0;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.ButtonWithCardsPaneOuterClass$ButtonWithCardsPane;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$SDKEvent;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneOutput;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering;
import com.plaid.internal.j4;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import ln.m0;
import ln.o0;
import ln.y1;
import on.d0;
import on.w;
import org.jetbrains.annotations.NotNull;

public final class w0 extends nh {
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    public final w<ButtonWithCardsPaneOuterClass$ButtonWithCardsPane.Rendering> f23499h = d0.b(1, 0, (nn.a) null, 6, (Object) null);

    /* renamed from: i  reason: collision with root package name */
    public Pane$PaneRendering f23500i;

    /* renamed from: j  reason: collision with root package name */
    public ButtonWithCardsPaneOuterClass$ButtonWithCardsPane.Rendering.Events f23501j;

    @f(c = "com.plaid.internal.workflow.panes.buttonwithcards.ButtonWithCardsViewModel$1", f = "ButtonWithCardsViewModel.kt", l = {34, 42}, m = "invokeSuspend")
    public static final class a extends l implements Function2<m0, d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        public Object f23502a;

        /* renamed from: b  reason: collision with root package name */
        public int f23503b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ w0 f23504c;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ lh f23505d;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(w0 w0Var, lh lhVar, d<? super a> dVar) {
            super(2, dVar);
            this.f23504c = w0Var;
            this.f23505d = lhVar;
        }

        @NotNull
        public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
            return new a(this.f23504c, this.f23505d, dVar);
        }

        public Object invoke(Object obj, Object obj2) {
            m0 m0Var = (m0) obj;
            return new a(this.f23504c, this.f23505d, (d) obj2).invokeSuspend(Unit.f39065a);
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
                int r1 = r5.f23503b
                r2 = 2
                r3 = 1
                r4 = 0
                if (r1 == 0) goto L_0x0028
                if (r1 == r3) goto L_0x0020
                if (r1 != r2) goto L_0x0018
                java.lang.Object r0 = r5.f23502a
                com.plaid.internal.core.protos.link.workflow.nodes.panes.ButtonWithCardsPaneOuterClass$ButtonWithCardsPane$Rendering r0 = (com.plaid.internal.core.protos.link.workflow.nodes.panes.ButtonWithCardsPaneOuterClass$ButtonWithCardsPane.Rendering) r0
                sk.u.b(r6)
                goto L_0x0089
            L_0x0018:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L_0x0020:
                java.lang.Object r1 = r5.f23502a
                com.plaid.internal.w0 r1 = (com.plaid.internal.w0) r1
                sk.u.b(r6)
                goto L_0x003a
            L_0x0028:
                sk.u.b(r6)
                com.plaid.internal.w0 r1 = r5.f23504c
                com.plaid.internal.lh r6 = r5.f23505d
                r5.f23502a = r1
                r5.f23503b = r3
                java.lang.Object r6 = r1.a((com.plaid.internal.lh) r6, (kotlin.coroutines.d<? super com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering>) r5)
                if (r6 != r0) goto L_0x003a
                return r0
            L_0x003a:
                com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering r6 = (com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering) r6
                r1.f23500i = r6
                com.plaid.internal.w0 r6 = r5.f23504c
                com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering r6 = r6.f23500i
                if (r6 != 0) goto L_0x0045
                r6 = r4
            L_0x0045:
                com.plaid.internal.core.protos.link.workflow.nodes.panes.ButtonWithCardsPaneOuterClass$ButtonWithCardsPane$Rendering r6 = r6.getButtonWithCards()
                if (r6 != 0) goto L_0x0079
                com.plaid.internal.w7 r6 = new com.plaid.internal.w7
                com.plaid.internal.w0 r0 = r5.f23504c
                com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering r0 = r0.f23500i
                if (r0 != 0) goto L_0x0054
                r0 = r4
            L_0x0054:
                com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering$b r0 = r0.getRenderingCase()
                java.lang.String r1 = "Pane rendering must be ButtonWithCards. was "
                java.lang.String r0 = kotlin.jvm.internal.Intrinsics.i(r1, r0)
                com.plaid.internal.w0 r1 = r5.f23504c
                com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering r1 = r1.f23500i
                if (r1 != 0) goto L_0x0065
                r1 = r4
            L_0x0065:
                java.lang.String r1 = r1.getId()
                com.plaid.internal.w0 r2 = r5.f23504c
                com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering r2 = r2.f23500i
                if (r2 != 0) goto L_0x0070
                goto L_0x0071
            L_0x0070:
                r4 = r2
            L_0x0071:
                java.lang.String r2 = r4.getPaneNodeId()
                r6.<init>(r0, r1, r2)
                throw r6
            L_0x0079:
                com.plaid.internal.w0 r1 = r5.f23504c
                on.w<com.plaid.internal.core.protos.link.workflow.nodes.panes.ButtonWithCardsPaneOuterClass$ButtonWithCardsPane$Rendering> r1 = r1.f23499h
                r5.f23502a = r6
                r5.f23503b = r2
                java.lang.Object r1 = r1.emit(r6, r5)
                if (r1 != r0) goto L_0x0088
                return r0
            L_0x0088:
                r0 = r6
            L_0x0089:
                com.plaid.internal.w0 r6 = r5.f23504c
                com.plaid.internal.core.protos.link.workflow.nodes.panes.ButtonWithCardsPaneOuterClass$ButtonWithCardsPane$Rendering$Events r0 = r0.getEvents()
                r6.f23501j = r0
                com.plaid.internal.w0 r6 = r5.f23504c
                com.plaid.internal.core.protos.link.workflow.nodes.panes.ButtonWithCardsPaneOuterClass$ButtonWithCardsPane$Rendering$Events r0 = r6.f23501j
                if (r0 != 0) goto L_0x0098
                goto L_0x009c
            L_0x0098:
                java.util.List r4 = r0.getOnAppearList()
            L_0x009c:
                r6.a((java.util.Collection<com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$SDKEvent>) r4)
                kotlin.Unit r6 = kotlin.Unit.f39065a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.plaid.internal.w0.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public static final class b {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public static final b f23506a = new b();
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        public static final ButtonWithCardsPaneOuterClass$ButtonWithCardsPane.Actions.b f23507b = ButtonWithCardsPaneOuterClass$ButtonWithCardsPane.Actions.newBuilder().a(ButtonWithCardsPaneOuterClass$ButtonWithCardsPane.Actions.ButtonTapAction.getDefaultInstance());
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        public static final ButtonWithCardsPaneOuterClass$ButtonWithCardsPane.Actions.b f23508c = ButtonWithCardsPaneOuterClass$ButtonWithCardsPane.Actions.newBuilder().a(ButtonWithCardsPaneOuterClass$ButtonWithCardsPane.Actions.SecondaryButtonTapAction.getDefaultInstance());
        @NotNull

        /* renamed from: d  reason: collision with root package name */
        public static final ButtonWithCardsPaneOuterClass$ButtonWithCardsPane.Actions.b f23509d = ButtonWithCardsPaneOuterClass$ButtonWithCardsPane.Actions.newBuilder().a(ButtonWithCardsPaneOuterClass$ButtonWithCardsPane.Actions.ExitAction.getDefaultInstance());
    }

    public w0(@NotNull lh lhVar, @NotNull xa xaVar) {
        super(lhVar, xaVar);
        ((s0) ((j4.h) xaVar.e()).a()).a(this);
        y1 unused = k.d(v0.a(this), (CoroutineContext) null, (o0) null, new a(this, lhVar, (d<? super a>) null), 3, (Object) null);
    }

    public void a() {
        a(b.f23509d, (List<Common$SDKEvent>) null);
    }

    public final void a(ButtonWithCardsPaneOuterClass$ButtonWithCardsPane.Actions.b bVar, List<Common$SDKEvent> list) {
        Pane$PaneRendering pane$PaneRendering = this.f23500i;
        if (pane$PaneRendering == null) {
            pane$PaneRendering = null;
        }
        a(pane$PaneRendering.getPaneNodeId(), Pane$PaneOutput.newBuilder().a(bVar), list);
    }
}
