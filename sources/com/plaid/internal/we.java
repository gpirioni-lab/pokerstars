package com.plaid.internal;

import androidx.lifecycle.v0;
import com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowSearchRequest;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$ListItem;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$SDKEvent;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneOutput;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.SearchAndSelectPaneOuterClass$SearchAndSelectPane;
import com.plaid.internal.j4;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import ln.m0;
import ln.o0;
import ln.y1;
import on.d0;
import on.w;
import org.jetbrains.annotations.NotNull;
import sk.u;

public final class we extends nh {

    /* renamed from: h  reason: collision with root package name */
    public ch f23538h;

    /* renamed from: i  reason: collision with root package name */
    public h f23539i;

    /* renamed from: j  reason: collision with root package name */
    public ce f23540j;
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    public final w<SearchAndSelectPaneOuterClass$SearchAndSelectPane.Rendering> f23541k = d0.b(1, 0, (nn.a) null, 6, (Object) null);

    /* renamed from: l  reason: collision with root package name */
    public y1 f23542l;

    /* renamed from: m  reason: collision with root package name */
    public String f23543m;

    /* renamed from: n  reason: collision with root package name */
    public y1 f23544n;
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    public final w<List<Common$ListItem>> f23545o = d0.b(1, 0, (nn.a) null, 6, (Object) null);

    /* renamed from: p  reason: collision with root package name */
    public Pane$PaneRendering f23546p;

    /* renamed from: q  reason: collision with root package name */
    public Workflow$LinkWorkflowSearchRequest.a f23547q;

    /* renamed from: r  reason: collision with root package name */
    public SearchAndSelectPaneOuterClass$SearchAndSelectPane.Rendering.Events f23548r;

    @f(c = "com.plaid.internal.workflow.panes.searchandselect.SearchAndSelectViewModel$1", f = "SearchAndSelectViewModel.kt", l = {97, 105, 113}, m = "invokeSuspend")
    public static final class a extends l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        public Object f23549a;

        /* renamed from: b  reason: collision with root package name */
        public Object f23550b;

        /* renamed from: c  reason: collision with root package name */
        public int f23551c;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ we f23552d;

        /* renamed from: e  reason: collision with root package name */
        public final /* synthetic */ lh f23553e;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(we weVar, lh lhVar, kotlin.coroutines.d<? super a> dVar) {
            super(2, dVar);
            this.f23552d = weVar;
            this.f23553e = lhVar;
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new a(this.f23552d, this.f23553e, dVar);
        }

        public Object invoke(Object obj, Object obj2) {
            m0 m0Var = (m0) obj;
            return new a(this.f23552d, this.f23553e, (kotlin.coroutines.d) obj2).invokeSuspend(Unit.f39065a);
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v3, resolved type: com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering} */
        /* JADX WARNING: type inference failed for: r5v0 */
        /* JADX WARNING: type inference failed for: r5v1, types: [com.plaid.internal.ce] */
        /* JADX WARNING: type inference failed for: r5v2 */
        /* JADX WARNING: type inference failed for: r5v4 */
        /* JADX WARNING: Multi-variable type inference failed */
        /* JADX WARNING: Removed duplicated region for block: B:34:0x00a5  */
        /* JADX WARNING: Removed duplicated region for block: B:35:0x00a7  */
        /* JADX WARNING: Removed duplicated region for block: B:38:0x00d2  */
        /* JADX WARNING: Removed duplicated region for block: B:41:0x00df A[RETURN] */
        /* JADX WARNING: Removed duplicated region for block: B:42:0x00e0  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = vk.d.f()
                int r1 = r6.f23551c
                r2 = 3
                r3 = 2
                r4 = 1
                r5 = 0
                if (r1 == 0) goto L_0x0037
                if (r1 == r4) goto L_0x002f
                if (r1 == r3) goto L_0x0027
                if (r1 != r2) goto L_0x001f
                java.lang.Object r0 = r6.f23550b
                com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowSearchRequest$a r0 = (com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowSearchRequest.a) r0
                java.lang.Object r1 = r6.f23549a
                com.plaid.internal.we r1 = (com.plaid.internal.we) r1
                sk.u.b(r7)
                goto L_0x00e2
            L_0x001f:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L_0x0027:
                java.lang.Object r1 = r6.f23549a
                com.plaid.internal.core.protos.link.workflow.nodes.panes.SearchAndSelectPaneOuterClass$SearchAndSelectPane$Rendering r1 = (com.plaid.internal.core.protos.link.workflow.nodes.panes.SearchAndSelectPaneOuterClass$SearchAndSelectPane.Rendering) r1
                sk.u.b(r7)
                goto L_0x0097
            L_0x002f:
                java.lang.Object r1 = r6.f23549a
                com.plaid.internal.we r1 = (com.plaid.internal.we) r1
                sk.u.b(r7)
                goto L_0x0049
            L_0x0037:
                sk.u.b(r7)
                com.plaid.internal.we r1 = r6.f23552d
                com.plaid.internal.lh r7 = r6.f23553e
                r6.f23549a = r1
                r6.f23551c = r4
                java.lang.Object r7 = r1.a((com.plaid.internal.lh) r7, (kotlin.coroutines.d<? super com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering>) r6)
                if (r7 != r0) goto L_0x0049
                return r0
            L_0x0049:
                com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering r7 = (com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering) r7
                r1.f23546p = r7
                com.plaid.internal.we r7 = r6.f23552d
                com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering r7 = r7.f23546p
                if (r7 != 0) goto L_0x0054
                r7 = r5
            L_0x0054:
                com.plaid.internal.core.protos.link.workflow.nodes.panes.SearchAndSelectPaneOuterClass$SearchAndSelectPane$Rendering r1 = r7.getSearchAndSelect()
                if (r1 != 0) goto L_0x0088
                com.plaid.internal.w7 r7 = new com.plaid.internal.w7
                com.plaid.internal.we r0 = r6.f23552d
                com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering r0 = r0.f23546p
                if (r0 != 0) goto L_0x0063
                r0 = r5
            L_0x0063:
                com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering$b r0 = r0.getRenderingCase()
                java.lang.String r1 = "Pane rendering must be Search And Select. was "
                java.lang.String r0 = kotlin.jvm.internal.Intrinsics.i(r1, r0)
                com.plaid.internal.we r1 = r6.f23552d
                com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering r1 = r1.f23546p
                if (r1 != 0) goto L_0x0074
                r1 = r5
            L_0x0074:
                java.lang.String r1 = r1.getId()
                com.plaid.internal.we r2 = r6.f23552d
                com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering r2 = r2.f23546p
                if (r2 != 0) goto L_0x007f
                goto L_0x0080
            L_0x007f:
                r5 = r2
            L_0x0080:
                java.lang.String r2 = r5.getPaneNodeId()
                r7.<init>(r0, r1, r2)
                throw r7
            L_0x0088:
                com.plaid.internal.we r7 = r6.f23552d
                on.w<com.plaid.internal.core.protos.link.workflow.nodes.panes.SearchAndSelectPaneOuterClass$SearchAndSelectPane$Rendering> r7 = r7.f23541k
                r6.f23549a = r1
                r6.f23551c = r3
                java.lang.Object r7 = r7.emit(r1, r6)
                if (r7 != r0) goto L_0x0097
                return r0
            L_0x0097:
                com.plaid.internal.we r7 = r6.f23552d
                com.plaid.internal.core.protos.link.workflow.nodes.panes.SearchAndSelectPaneOuterClass$SearchAndSelectPane$Rendering$Events r1 = r1.getEvents()
                r7.f23548r = r1
                com.plaid.internal.we r7 = r6.f23552d
                com.plaid.internal.core.protos.link.workflow.nodes.panes.SearchAndSelectPaneOuterClass$SearchAndSelectPane$Rendering$Events r1 = r7.f23548r
                if (r1 != 0) goto L_0x00a7
                r1 = r5
                goto L_0x00ab
            L_0x00a7:
                java.util.List r1 = r1.getOnAppearList()
            L_0x00ab:
                r7.a((java.util.Collection<com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$SDKEvent>) r1)
                com.plaid.internal.we r1 = r6.f23552d
                com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowSearchRequest$a r7 = com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowSearchRequest.newBuilder()
                com.plaid.internal.lh r3 = r6.f23553e
                java.lang.String r3 = r3.f22776c
                com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowSearchRequest$a r7 = r7.b(r3)
                com.plaid.internal.lh r3 = r6.f23553e
                java.lang.String r3 = r3.f22775b
                com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowSearchRequest$a r7 = r7.c(r3)
                com.plaid.internal.lh r3 = r6.f23553e
                java.lang.String r3 = r3.f22774a
                com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowSearchRequest$a r7 = r7.e(r3)
                com.plaid.internal.we r3 = r6.f23552d
                com.plaid.internal.ce r3 = r3.f23540j
                if (r3 == 0) goto L_0x00d3
                r5 = r3
            L_0x00d3:
                r6.f23549a = r1
                r6.f23550b = r7
                r6.f23551c = r2
                java.lang.Object r2 = r5.a(r6)
                if (r2 != r0) goto L_0x00e0
                return r0
            L_0x00e0:
                r0 = r7
                r7 = r2
            L_0x00e2:
                com.plaid.internal.j8$l r7 = (com.plaid.internal.j8.l) r7
                java.lang.String r7 = r7.f22569e
                com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowSearchRequest$a r7 = r0.a(r7)
                r1.f23547q = r7
                kotlin.Unit r7 = kotlin.Unit.f39065a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.plaid.internal.we.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public static final class b {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public static final b f23554a = new b();
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        public static final SearchAndSelectPaneOuterClass$SearchAndSelectPane.Actions.b f23555b = SearchAndSelectPaneOuterClass$SearchAndSelectPane.Actions.newBuilder().a(SearchAndSelectPaneOuterClass$SearchAndSelectPane.Actions.TapNoResultsAction.getDefaultInstance());
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        public static final SearchAndSelectPaneOuterClass$SearchAndSelectPane.Actions.b f23556c = SearchAndSelectPaneOuterClass$SearchAndSelectPane.Actions.newBuilder().a(SearchAndSelectPaneOuterClass$SearchAndSelectPane.Actions.ExitAction.getDefaultInstance());
        @NotNull

        /* renamed from: d  reason: collision with root package name */
        public static final SearchAndSelectPaneOuterClass$SearchAndSelectPane.Actions.b f23557d = SearchAndSelectPaneOuterClass$SearchAndSelectPane.Actions.newBuilder().a(SearchAndSelectPaneOuterClass$SearchAndSelectPane.Actions.TapEndOfResultsAction.getDefaultInstance());
    }

    public /* synthetic */ class c {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f23558a;

        static {
            int[] iArr = new int[m2.values().length];
            iArr[m2.SEARCH_BEHAVIOR_FILTER_INITIAL_ITEMS.ordinal()] = 1;
            iArr[m2.SEARCH_BEHAVIOR_WORKFLOW_SEARCH_ENDPOINT.ordinal()] = 2;
            f23558a = iArr;
        }
    }

    @f(c = "com.plaid.internal.workflow.panes.searchandselect.SearchAndSelectViewModel$locallyFilterInitialItems$1", f = "SearchAndSelectViewModel.kt", l = {170}, m = "invokeSuspend")
    public static final class d extends l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        public int f23559a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ we f23560b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ List<Common$ListItem> f23561c;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public d(we weVar, List<Common$ListItem> list, kotlin.coroutines.d<? super d> dVar) {
            super(2, dVar);
            this.f23560b = weVar;
            this.f23561c = list;
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new d(this.f23560b, this.f23561c, dVar);
        }

        public Object invoke(Object obj, Object obj2) {
            m0 m0Var = (m0) obj;
            return new d(this.f23560b, this.f23561c, (kotlin.coroutines.d) obj2).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f23559a;
            if (i10 == 0) {
                u.b(obj);
                w<List<Common$ListItem>> wVar = this.f23560b.f23545o;
                List<Common$ListItem> list = this.f23561c;
                this.f23559a = 1;
                if (wVar.emit(list, this) == f10) {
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

    public we(@NotNull lh lhVar, @NotNull xa xaVar) {
        super(lhVar, xaVar);
        ((se) ((j4.b0) xaVar.d()).a()).a(this);
        y1 unused = k.d(v0.a(this), (CoroutineContext) null, (o0) null, new a(this, lhVar, (kotlin.coroutines.d<? super a>) null), 3, (Object) null);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x002a, code lost:
        r5 = r5.getTranslation();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(java.lang.String r13, boolean r14) {
        /*
            r12 = this;
            com.plaid.internal.ye r0 = new com.plaid.internal.ye
            r1 = 0
            r0.<init>(r12, r1)
            r2 = 1
            java.lang.Object r0 = ln.j.b(r1, r0, r2, r1)
            java.util.List r0 = (java.util.List) r0
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r0 = r0.iterator()
        L_0x0016:
            boolean r4 = r0.hasNext()
            if (r4 == 0) goto L_0x0040
            java.lang.Object r4 = r0.next()
            r5 = r4
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$ListItem r5 = (com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$ListItem) r5
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$LocalizedString r5 = r5.getTitle()
            if (r5 != 0) goto L_0x002a
            goto L_0x0039
        L_0x002a:
            java.lang.String r5 = r5.getTranslation()
            if (r5 != 0) goto L_0x0031
            goto L_0x0039
        L_0x0031:
            boolean r5 = kotlin.text.s.U(r5, r13, r14)
            if (r5 != r2) goto L_0x0039
            r5 = 1
            goto L_0x003a
        L_0x0039:
            r5 = 0
        L_0x003a:
            if (r5 == 0) goto L_0x0016
            r3.add(r4)
            goto L_0x0016
        L_0x0040:
            ln.m0 r6 = androidx.lifecycle.v0.a(r12)
            com.plaid.internal.we$d r9 = new com.plaid.internal.we$d
            r9.<init>(r12, r3, r1)
            r7 = 0
            r8 = 0
            r10 = 3
            r11 = 0
            ln.y1 unused = ln.k.d(r6, r7, r8, r9, r10, r11)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.plaid.internal.we.a(java.lang.String, boolean):void");
    }

    public final void a(@NotNull String str) {
        if (!Intrinsics.a(this.f23543m, str)) {
            this.f23543m = str;
            y1 y1Var = this.f23544n;
            Common$SDKEvent common$SDKEvent = null;
            if (y1Var != null) {
                y1.a.a(y1Var, (CancellationException) null, 1, (Object) null);
            }
            b bVar = b.f23554a;
            SearchAndSelectPaneOuterClass$SearchAndSelectPane.Actions.b a10 = SearchAndSelectPaneOuterClass$SearchAndSelectPane.Actions.newBuilder().a(SearchAndSelectPaneOuterClass$SearchAndSelectPane.Actions.SubmitAction.newBuilder().a(str));
            SearchAndSelectPaneOuterClass$SearchAndSelectPane.Rendering.Events events = this.f23548r;
            if (events != null) {
                common$SDKEvent = events.getOnSubmit();
            }
            this.f23544n = a(a10, common$SDKEvent);
        }
    }

    public final y1 a(@NotNull SearchAndSelectPaneOuterClass$SearchAndSelectPane.Actions.b bVar, Common$SDKEvent common$SDKEvent) {
        Pane$PaneRendering pane$PaneRendering = this.f23546p;
        if (pane$PaneRendering == null) {
            pane$PaneRendering = null;
        }
        return a(pane$PaneRendering.getPaneNodeId(), Pane$PaneOutput.newBuilder().a(bVar), r.n(common$SDKEvent));
    }

    public void a() {
        a(b.f23556c, (Common$SDKEvent) null);
    }
}
