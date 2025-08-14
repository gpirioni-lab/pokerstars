package com.plaid.internal;

import androidx.lifecycle.v0;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$SDKEvent;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneOutput;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.UserSelectionPaneOuterClass$UserSelectionPane;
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

public final class hg extends nh {
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    public final w<UserSelectionPaneOuterClass$UserSelectionPane.Rendering> f22302h = d0.b(1, 0, (nn.a) null, 6, (Object) null);
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    public final r5<af> f22303i = new r5<>((List) null, 1);

    /* renamed from: j  reason: collision with root package name */
    public Pane$PaneRendering f22304j;

    /* renamed from: k  reason: collision with root package name */
    public UserSelectionPaneOuterClass$UserSelectionPane.Rendering.Events f22305k;

    @f(c = "com.plaid.internal.workflow.panes.userselection.UserSelectionViewModel$1", f = "UserSelectionViewModel.kt", l = {36, 44}, m = "invokeSuspend")
    public static final class a extends l implements Function2<m0, d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        public Object f22306a;

        /* renamed from: b  reason: collision with root package name */
        public int f22307b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ hg f22308c;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ lh f22309d;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(hg hgVar, lh lhVar, d<? super a> dVar) {
            super(2, dVar);
            this.f22308c = hgVar;
            this.f22309d = lhVar;
        }

        @NotNull
        public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
            return new a(this.f22308c, this.f22309d, dVar);
        }

        public Object invoke(Object obj, Object obj2) {
            m0 m0Var = (m0) obj;
            return new a(this.f22308c, this.f22309d, (d) obj2).invokeSuspend(Unit.f39065a);
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v3, resolved type: com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering} */
        /* JADX WARNING: type inference failed for: r4v0 */
        /* JADX WARNING: type inference failed for: r4v1, types: [java.util.Collection] */
        /* JADX WARNING: type inference failed for: r4v4 */
        /* JADX WARNING: type inference failed for: r4v5 */
        /* JADX WARNING: Multi-variable type inference failed */
        /* JADX WARNING: Removed duplicated region for block: B:34:0x00a6 A[LOOP:0: B:32:0x00a0->B:34:0x00a6, LOOP_END] */
        /* JADX WARNING: Removed duplicated region for block: B:37:0x00c7  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = vk.d.f()
                int r1 = r6.f22307b
                r2 = 2
                r3 = 1
                r4 = 0
                if (r1 == 0) goto L_0x0028
                if (r1 == r3) goto L_0x0020
                if (r1 != r2) goto L_0x0018
                java.lang.Object r0 = r6.f22306a
                com.plaid.internal.core.protos.link.workflow.nodes.panes.UserSelectionPaneOuterClass$UserSelectionPane$Rendering r0 = (com.plaid.internal.core.protos.link.workflow.nodes.panes.UserSelectionPaneOuterClass$UserSelectionPane.Rendering) r0
                sk.u.b(r7)
                goto L_0x0089
            L_0x0018:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L_0x0020:
                java.lang.Object r1 = r6.f22306a
                com.plaid.internal.hg r1 = (com.plaid.internal.hg) r1
                sk.u.b(r7)
                goto L_0x003a
            L_0x0028:
                sk.u.b(r7)
                com.plaid.internal.hg r1 = r6.f22308c
                com.plaid.internal.lh r7 = r6.f22309d
                r6.f22306a = r1
                r6.f22307b = r3
                java.lang.Object r7 = r1.a((com.plaid.internal.lh) r7, (kotlin.coroutines.d<? super com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering>) r6)
                if (r7 != r0) goto L_0x003a
                return r0
            L_0x003a:
                com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering r7 = (com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering) r7
                r1.f22304j = r7
                com.plaid.internal.hg r7 = r6.f22308c
                com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering r7 = r7.f22304j
                if (r7 != 0) goto L_0x0045
                r7 = r4
            L_0x0045:
                com.plaid.internal.core.protos.link.workflow.nodes.panes.UserSelectionPaneOuterClass$UserSelectionPane$Rendering r7 = r7.getUserSelection()
                if (r7 != 0) goto L_0x0079
                com.plaid.internal.w7 r7 = new com.plaid.internal.w7
                com.plaid.internal.hg r0 = r6.f22308c
                com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering r0 = r0.f22304j
                if (r0 != 0) goto L_0x0054
                r0 = r4
            L_0x0054:
                com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering$b r0 = r0.getRenderingCase()
                java.lang.String r1 = "Pane rendering must be UserSelection. was "
                java.lang.String r0 = kotlin.jvm.internal.Intrinsics.i(r1, r0)
                com.plaid.internal.hg r1 = r6.f22308c
                com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering r1 = r1.f22304j
                if (r1 != 0) goto L_0x0065
                r1 = r4
            L_0x0065:
                java.lang.String r1 = r1.getId()
                com.plaid.internal.hg r2 = r6.f22308c
                com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering r2 = r2.f22304j
                if (r2 != 0) goto L_0x0070
                goto L_0x0071
            L_0x0070:
                r4 = r2
            L_0x0071:
                java.lang.String r2 = r4.getPaneNodeId()
                r7.<init>(r0, r1, r2)
                throw r7
            L_0x0079:
                com.plaid.internal.hg r1 = r6.f22308c
                on.w<com.plaid.internal.core.protos.link.workflow.nodes.panes.UserSelectionPaneOuterClass$UserSelectionPane$Rendering> r1 = r1.f22302h
                r6.f22306a = r7
                r6.f22307b = r2
                java.lang.Object r1 = r1.emit(r7, r6)
                if (r1 != r0) goto L_0x0088
                return r0
            L_0x0088:
                r0 = r7
            L_0x0089:
                com.plaid.internal.hg r7 = r6.f22308c
                com.plaid.internal.r5<com.plaid.internal.af> r7 = r7.f22303i
                java.util.List r1 = r0.getSelectionsList()
                java.util.ArrayList r2 = new java.util.ArrayList
                r3 = 10
                int r3 = kotlin.collections.s.u(r1, r3)
                r2.<init>(r3)
                java.util.Iterator r1 = r1.iterator()
            L_0x00a0:
                boolean r3 = r1.hasNext()
                if (r3 == 0) goto L_0x00b5
                java.lang.Object r3 = r1.next()
                com.plaid.internal.core.protos.link.workflow.nodes.panes.UserSelectionPaneOuterClass$UserSelectionPane$Rendering$Selection r3 = (com.plaid.internal.core.protos.link.workflow.nodes.panes.UserSelectionPaneOuterClass.UserSelectionPane.Rendering.Selection) r3
                com.plaid.internal.af r5 = new com.plaid.internal.af
                r5.<init>(r3, r4)
                r2.add(r5)
                goto L_0x00a0
            L_0x00b5:
                r7.a(r2)
                com.plaid.internal.hg r7 = r6.f22308c
                com.plaid.internal.core.protos.link.workflow.nodes.panes.UserSelectionPaneOuterClass$UserSelectionPane$Rendering$Events r0 = r0.getEvents()
                r7.f22305k = r0
                com.plaid.internal.hg r7 = r6.f22308c
                com.plaid.internal.core.protos.link.workflow.nodes.panes.UserSelectionPaneOuterClass$UserSelectionPane$Rendering$Events r0 = r7.f22305k
                if (r0 != 0) goto L_0x00c7
                goto L_0x00cb
            L_0x00c7:
                java.util.List r4 = r0.getOnAppearList()
            L_0x00cb:
                r7.a((java.util.Collection<com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$SDKEvent>) r4)
                kotlin.Unit r7 = kotlin.Unit.f39065a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.plaid.internal.hg.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public static final class b {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public static final b f22310a = new b();
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        public static final UserSelectionPaneOuterClass$UserSelectionPane.Actions.b f22311b = UserSelectionPaneOuterClass$UserSelectionPane.Actions.newBuilder().a(UserSelectionPaneOuterClass$UserSelectionPane.Actions.ExitAction.getDefaultInstance());
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        public static final UserSelectionPaneOuterClass$UserSelectionPane.Actions.b f22312c = UserSelectionPaneOuterClass$UserSelectionPane.Actions.newBuilder().a(UserSelectionPaneOuterClass$UserSelectionPane.Actions.SecondaryButtonTapAction.getDefaultInstance());
    }

    public hg(@NotNull lh lhVar, @NotNull xa xaVar) {
        super(lhVar, xaVar);
        ((cg) ((j4.f0) xaVar.c()).a()).a(this);
        y1 unused = k.d(v0.a(this), (CoroutineContext) null, (o0) null, new a(this, lhVar, (d<? super a>) null), 3, (Object) null);
    }

    public void a() {
        a(b.f22311b, (List<Common$SDKEvent>) null);
    }

    /* JADX WARNING: Failed to insert additional move for type inference */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void c() {
        /*
            r5 = this;
            com.plaid.internal.r5<com.plaid.internal.af> r0 = r5.f22303i
            java.util.List<? extends T> r0 = r0.f23214c
            r1 = 0
            if (r0 != 0) goto L_0x0009
            r2 = r1
            goto L_0x0044
        L_0x0009:
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r0 = r0.iterator()
        L_0x0012:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L_0x0044
            java.lang.Object r3 = r0.next()
            com.plaid.internal.af r3 = (com.plaid.internal.af) r3
            com.plaid.internal.core.protos.link.workflow.nodes.panes.UserSelectionPaneOuterClass$UserSelectionPane$Actions$SubmitAction$Response r4 = r3.f21502b
            if (r4 != 0) goto L_0x0023
            goto L_0x002b
        L_0x0023:
            com.google.protobuf.GeneratedMessageLite$Builder r4 = r4.toBuilder()
            com.plaid.internal.core.protos.link.workflow.nodes.panes.UserSelectionPaneOuterClass$UserSelectionPane$Actions$SubmitAction$Response$a r4 = (com.plaid.internal.core.protos.link.workflow.nodes.panes.UserSelectionPaneOuterClass.UserSelectionPane.Actions.SubmitAction.Response.a) r4
            if (r4 != 0) goto L_0x002d
        L_0x002b:
            r3 = r1
            goto L_0x003d
        L_0x002d:
            com.plaid.internal.core.protos.link.workflow.nodes.panes.UserSelectionPaneOuterClass$UserSelectionPane$Rendering$Selection r3 = r3.f21501a
            java.lang.String r3 = r3.getId()
            com.plaid.internal.core.protos.link.workflow.nodes.panes.UserSelectionPaneOuterClass$UserSelectionPane$Actions$SubmitAction$Response$a r3 = r4.a((java.lang.String) r3)
            com.google.protobuf.GeneratedMessageLite r3 = r3.build()
            com.plaid.internal.core.protos.link.workflow.nodes.panes.UserSelectionPaneOuterClass$UserSelectionPane$Actions$SubmitAction$Response r3 = (com.plaid.internal.core.protos.link.workflow.nodes.panes.UserSelectionPaneOuterClass.UserSelectionPane.Actions.SubmitAction.Response) r3
        L_0x003d:
            if (r3 != 0) goto L_0x0040
            goto L_0x0012
        L_0x0040:
            r2.add(r3)
            goto L_0x0012
        L_0x0044:
            if (r2 != 0) goto L_0x004a
            java.util.List r2 = kotlin.collections.r.j()
        L_0x004a:
            com.plaid.internal.hg$b r0 = com.plaid.internal.hg.b.f22310a
            com.plaid.internal.core.protos.link.workflow.nodes.panes.UserSelectionPaneOuterClass$UserSelectionPane$Actions$b r0 = com.plaid.internal.core.protos.link.workflow.nodes.panes.UserSelectionPaneOuterClass$UserSelectionPane.Actions.newBuilder()
            com.plaid.internal.core.protos.link.workflow.nodes.panes.UserSelectionPaneOuterClass$UserSelectionPane$Actions$SubmitAction$a r3 = com.plaid.internal.core.protos.link.workflow.nodes.panes.UserSelectionPaneOuterClass.UserSelectionPane.Actions.SubmitAction.newBuilder()
            com.plaid.internal.core.protos.link.workflow.nodes.panes.UserSelectionPaneOuterClass$UserSelectionPane$Actions$SubmitAction$a r2 = r3.a(r2)
            com.plaid.internal.core.protos.link.workflow.nodes.panes.UserSelectionPaneOuterClass$UserSelectionPane$Actions$b r0 = r0.a((com.plaid.internal.core.protos.link.workflow.nodes.panes.UserSelectionPaneOuterClass.UserSelectionPane.Actions.SubmitAction.a) r2)
            com.plaid.internal.core.protos.link.workflow.nodes.panes.UserSelectionPaneOuterClass$UserSelectionPane$Rendering$Events r2 = r5.f22305k
            if (r2 != 0) goto L_0x0061
            goto L_0x0065
        L_0x0061:
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$SDKEvent r1 = r2.getOnSubmitTap()
        L_0x0065:
            java.util.List r1 = kotlin.collections.r.n(r1)
            r5.a(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.plaid.internal.hg.c():void");
    }

    public final void a(UserSelectionPaneOuterClass$UserSelectionPane.Actions.b bVar, List<Common$SDKEvent> list) {
        Pane$PaneRendering pane$PaneRendering = this.f22304j;
        if (pane$PaneRendering == null) {
            pane$PaneRendering = null;
        }
        a(pane$PaneRendering.getPaneNodeId(), Pane$PaneOutput.newBuilder().a(bVar), list);
    }
}
