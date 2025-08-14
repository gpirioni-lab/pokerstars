package com.plaid.internal;

import androidx.lifecycle.v0;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.ChallengePaneOuterClass$ChallengePane;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$SDKEvent;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneOutput;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering;
import com.plaid.internal.j4;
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
import sk.u;

public final class s1 extends nh {

    /* renamed from: h  reason: collision with root package name */
    public zn.a f23237h;

    /* renamed from: i  reason: collision with root package name */
    public gc f23238i;

    /* renamed from: j  reason: collision with root package name */
    public ch f23239j;
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    public final w<ChallengePaneOuterClass$ChallengePane.Rendering> f23240k = d0.b(1, 0, (nn.a) null, 6, (Object) null);

    /* renamed from: l  reason: collision with root package name */
    public Pane$PaneRendering f23241l;

    /* renamed from: m  reason: collision with root package name */
    public ChallengePaneOuterClass$ChallengePane.Rendering.Events f23242m;

    @f(c = "com.plaid.internal.workflow.panes.challenge.ChallengeViewModel$1", f = "ChallengeViewModel.kt", l = {50, 54}, m = "invokeSuspend")
    public static final class a extends l implements Function2<m0, d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        public Object f23243a;

        /* renamed from: b  reason: collision with root package name */
        public int f23244b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ s1 f23245c;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ lh f23246d;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(s1 s1Var, lh lhVar, d<? super a> dVar) {
            super(2, dVar);
            this.f23245c = s1Var;
            this.f23246d = lhVar;
        }

        @NotNull
        public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
            return new a(this.f23245c, this.f23246d, dVar);
        }

        public Object invoke(Object obj, Object obj2) {
            m0 m0Var = (m0) obj;
            return new a(this.f23245c, this.f23246d, (d) obj2).invokeSuspend(Unit.f39065a);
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
                int r1 = r5.f23244b
                r2 = 2
                r3 = 1
                r4 = 0
                if (r1 == 0) goto L_0x0028
                if (r1 == r3) goto L_0x0020
                if (r1 != r2) goto L_0x0018
                java.lang.Object r0 = r5.f23243a
                com.plaid.internal.core.protos.link.workflow.nodes.panes.ChallengePaneOuterClass$ChallengePane$Rendering r0 = (com.plaid.internal.core.protos.link.workflow.nodes.panes.ChallengePaneOuterClass$ChallengePane.Rendering) r0
                sk.u.b(r6)
                goto L_0x0089
            L_0x0018:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L_0x0020:
                java.lang.Object r1 = r5.f23243a
                com.plaid.internal.s1 r1 = (com.plaid.internal.s1) r1
                sk.u.b(r6)
                goto L_0x003a
            L_0x0028:
                sk.u.b(r6)
                com.plaid.internal.s1 r1 = r5.f23245c
                com.plaid.internal.lh r6 = r5.f23246d
                r5.f23243a = r1
                r5.f23244b = r3
                java.lang.Object r6 = r1.a((com.plaid.internal.lh) r6, (kotlin.coroutines.d<? super com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering>) r5)
                if (r6 != r0) goto L_0x003a
                return r0
            L_0x003a:
                com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering r6 = (com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering) r6
                r1.f23241l = r6
                com.plaid.internal.s1 r6 = r5.f23245c
                com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering r6 = r6.f23241l
                if (r6 != 0) goto L_0x0045
                r6 = r4
            L_0x0045:
                com.plaid.internal.core.protos.link.workflow.nodes.panes.ChallengePaneOuterClass$ChallengePane$Rendering r6 = r6.getChallenge()
                if (r6 != 0) goto L_0x0079
                com.plaid.internal.w7 r6 = new com.plaid.internal.w7
                com.plaid.internal.s1 r0 = r5.f23245c
                com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering r0 = r0.f23241l
                if (r0 != 0) goto L_0x0054
                r0 = r4
            L_0x0054:
                com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering$b r0 = r0.getRenderingCase()
                java.lang.String r1 = "Pane rendering must be ButtonWithWebview. was "
                java.lang.String r0 = kotlin.jvm.internal.Intrinsics.i(r1, r0)
                com.plaid.internal.s1 r1 = r5.f23245c
                com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering r1 = r1.f23241l
                if (r1 != 0) goto L_0x0065
                r1 = r4
            L_0x0065:
                java.lang.String r1 = r1.getId()
                com.plaid.internal.s1 r2 = r5.f23245c
                com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering r2 = r2.f23241l
                if (r2 != 0) goto L_0x0070
                goto L_0x0071
            L_0x0070:
                r4 = r2
            L_0x0071:
                java.lang.String r2 = r4.getPaneNodeId()
                r6.<init>(r0, r1, r2)
                throw r6
            L_0x0079:
                com.plaid.internal.s1 r1 = r5.f23245c
                on.w<com.plaid.internal.core.protos.link.workflow.nodes.panes.ChallengePaneOuterClass$ChallengePane$Rendering> r1 = r1.f23240k
                r5.f23243a = r6
                r5.f23244b = r2
                java.lang.Object r1 = r1.emit(r6, r5)
                if (r1 != r0) goto L_0x0088
                return r0
            L_0x0088:
                r0 = r6
            L_0x0089:
                com.plaid.internal.s1 r6 = r5.f23245c
                com.plaid.internal.core.protos.link.workflow.nodes.panes.ChallengePaneOuterClass$ChallengePane$Rendering$Events r0 = r0.getEvents()
                r6.f23242m = r0
                com.plaid.internal.s1 r6 = r5.f23245c
                com.plaid.internal.core.protos.link.workflow.nodes.panes.ChallengePaneOuterClass$ChallengePane$Rendering$Events r0 = r6.f23242m
                if (r0 != 0) goto L_0x0098
                goto L_0x009c
            L_0x0098:
                java.util.List r4 = r0.getOnAppearList()
            L_0x009c:
                r6.a((java.util.Collection<com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$SDKEvent>) r4)
                kotlin.Unit r6 = kotlin.Unit.f39065a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.plaid.internal.s1.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public static final class b {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public static final b f23247a = new b();
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        public static final ChallengePaneOuterClass$ChallengePane.Actions.b f23248b = ChallengePaneOuterClass$ChallengePane.Actions.newBuilder().a(ChallengePaneOuterClass$ChallengePane.Actions.ExitAction.getDefaultInstance());
    }

    @f(c = "com.plaid.internal.workflow.panes.challenge.ChallengeViewModel$exit$1", f = "ChallengeViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class c extends l implements Function2<m0, d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ s1 f23249a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public c(s1 s1Var, d<? super c> dVar) {
            super(2, dVar);
            this.f23249a = s1Var;
        }

        @NotNull
        public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
            return new c(this.f23249a, dVar);
        }

        public Object invoke(Object obj, Object obj2) {
            m0 m0Var = (m0) obj;
            return new c(this.f23249a, (d) obj2).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object unused = d.f();
            u.b(obj);
            s1.a(this.f23249a, b.f23248b, (Common$SDKEvent) null, 2);
            return Unit.f39065a;
        }
    }

    public s1(@NotNull lh lhVar, @NotNull xa xaVar) {
        super(lhVar, xaVar);
        ((o1) ((j4.n) xaVar.k()).a()).a(this);
        y1 unused = k.d(v0.a(this), (CoroutineContext) null, (o0) null, new a(this, lhVar, (d<? super a>) null), 3, (Object) null);
    }

    public void a() {
        y1 unused = k.d(v0.a(this), (CoroutineContext) null, (o0) null, new c(this, (d<? super c>) null), 3, (Object) null);
    }

    public static void a(s1 s1Var, ChallengePaneOuterClass$ChallengePane.Actions.b bVar, Common$SDKEvent common$SDKEvent, int i10) {
        Pane$PaneRendering pane$PaneRendering = s1Var.f23241l;
        if (pane$PaneRendering == null) {
            pane$PaneRendering = null;
        }
        s1Var.a(pane$PaneRendering.getPaneNodeId(), Pane$PaneOutput.newBuilder().a(bVar), r.n(null));
    }
}
