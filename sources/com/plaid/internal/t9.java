package com.plaid.internal;

import androidx.lifecycle.v0;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$SDKEvent;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.OauthPane$OAuthPane;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneOutput;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering;
import com.plaid.internal.j4;
import java.util.Collection;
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

public final class t9 extends nh {

    /* renamed from: n  reason: collision with root package name */
    public static final /* synthetic */ int f23304n = 0;
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    public final w<c> f23305h = d0.b(1, 0, nn.a.DROP_OLDEST, 2, (Object) null);
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    public final w<OauthPane$OAuthPane.Rendering> f23306i = d0.b(1, 0, (nn.a) null, 6, (Object) null);

    /* renamed from: j  reason: collision with root package name */
    public Pane$PaneRendering f23307j;

    /* renamed from: k  reason: collision with root package name */
    public OauthPane$OAuthPane.Rendering.Events f23308k;

    /* renamed from: l  reason: collision with root package name */
    public de f23309l;

    /* renamed from: m  reason: collision with root package name */
    public d9 f23310m;

    @f(c = "com.plaid.internal.workflow.panes.oauth.OAuthViewModel$1", f = "OAuthViewModel.kt", l = {47, 56, 58, 65, 68}, m = "invokeSuspend")
    public static final class a extends l implements Function2<m0, d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        public Object f23311a;

        /* renamed from: b  reason: collision with root package name */
        public int f23312b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ t9 f23313c;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ lh f23314d;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(t9 t9Var, lh lhVar, d<? super a> dVar) {
            super(2, dVar);
            this.f23313c = t9Var;
            this.f23314d = lhVar;
        }

        @NotNull
        public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
            return new a(this.f23313c, this.f23314d, dVar);
        }

        public Object invoke(Object obj, Object obj2) {
            m0 m0Var = (m0) obj;
            return new a(this.f23313c, this.f23314d, (d) obj2).invokeSuspend(Unit.f39065a);
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v3, resolved type: com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v5, resolved type: com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v7, resolved type: com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering} */
        /* JADX WARNING: type inference failed for: r8v0 */
        /* JADX WARNING: type inference failed for: r8v1, types: [java.util.Collection] */
        /* JADX WARNING: type inference failed for: r8v4 */
        /* JADX WARNING: type inference failed for: r8v6 */
        /* JADX WARNING: type inference failed for: r8v8 */
        /* JADX WARNING: type inference failed for: r8v9 */
        /* JADX WARNING: Multi-variable type inference failed */
        /* JADX WARNING: Removed duplicated region for block: B:38:0x00b8  */
        /* JADX WARNING: Removed duplicated region for block: B:41:0x00c3 A[RETURN] */
        /* JADX WARNING: Removed duplicated region for block: B:46:0x00cf  */
        /* JADX WARNING: Removed duplicated region for block: B:47:0x00d1  */
        /* JADX WARNING: Removed duplicated region for block: B:49:0x00d4  */
        /* JADX WARNING: Removed duplicated region for block: B:72:0x012e  */
        /* JADX WARNING: Removed duplicated region for block: B:75:0x013e  */
        /* JADX WARNING: Removed duplicated region for block: B:84:0x0162  */
        /* JADX WARNING: Removed duplicated region for block: B:89:0x017f  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r11) {
            /*
                r10 = this;
                java.lang.Object r0 = vk.d.f()
                int r1 = r10.f23312b
                r2 = 0
                r3 = 5
                r4 = 4
                r5 = 3
                r6 = 2
                r7 = 1
                r8 = 0
                if (r1 == 0) goto L_0x0049
                if (r1 == r7) goto L_0x0041
                if (r1 == r6) goto L_0x0038
                if (r1 == r5) goto L_0x002f
                if (r1 == r4) goto L_0x0026
                if (r1 != r3) goto L_0x001e
                sk.u.b(r11)
                goto L_0x017c
            L_0x001e:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r0)
                throw r11
            L_0x0026:
                java.lang.Object r1 = r10.f23311a
                com.plaid.internal.core.protos.link.workflow.nodes.panes.OauthPane$OAuthPane$Rendering r1 = (com.plaid.internal.core.protos.link.workflow.nodes.panes.OauthPane$OAuthPane.Rendering) r1
                sk.u.b(r11)
                goto L_0x0155
            L_0x002f:
                java.lang.Object r1 = r10.f23311a
                com.plaid.internal.core.protos.link.workflow.nodes.panes.OauthPane$OAuthPane$Rendering r1 = (com.plaid.internal.core.protos.link.workflow.nodes.panes.OauthPane$OAuthPane.Rendering) r1
                sk.u.b(r11)
                goto L_0x00c4
            L_0x0038:
                java.lang.Object r1 = r10.f23311a
                com.plaid.internal.core.protos.link.workflow.nodes.panes.OauthPane$OAuthPane$Rendering r1 = (com.plaid.internal.core.protos.link.workflow.nodes.panes.OauthPane$OAuthPane.Rendering) r1
                sk.u.b(r11)
                goto L_0x00b1
            L_0x0041:
                java.lang.Object r1 = r10.f23311a
                com.plaid.internal.t9 r1 = (com.plaid.internal.t9) r1
                sk.u.b(r11)
                goto L_0x005b
            L_0x0049:
                sk.u.b(r11)
                com.plaid.internal.t9 r1 = r10.f23313c
                com.plaid.internal.lh r11 = r10.f23314d
                r10.f23311a = r1
                r10.f23312b = r7
                java.lang.Object r11 = r1.a((com.plaid.internal.lh) r11, (kotlin.coroutines.d<? super com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering>) r10)
                if (r11 != r0) goto L_0x005b
                return r0
            L_0x005b:
                com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering r11 = (com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering) r11
                r1.f23307j = r11
                com.plaid.internal.t9 r11 = r10.f23313c
                com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering r11 = r11.f23307j
                if (r11 != 0) goto L_0x0066
                r11 = r8
            L_0x0066:
                com.plaid.internal.core.protos.link.workflow.nodes.panes.OauthPane$OAuthPane$Rendering r1 = r11.getOauth()
                if (r1 != 0) goto L_0x009a
                com.plaid.internal.w7 r11 = new com.plaid.internal.w7
                com.plaid.internal.t9 r0 = r10.f23313c
                com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering r0 = r0.f23307j
                if (r0 != 0) goto L_0x0075
                r0 = r8
            L_0x0075:
                com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering$b r0 = r0.getRenderingCase()
                java.lang.String r1 = "Pane rendering must be oauth. was "
                java.lang.String r0 = kotlin.jvm.internal.Intrinsics.i(r1, r0)
                com.plaid.internal.t9 r1 = r10.f23313c
                com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering r1 = r1.f23307j
                if (r1 != 0) goto L_0x0086
                r1 = r8
            L_0x0086:
                java.lang.String r1 = r1.getId()
                com.plaid.internal.t9 r2 = r10.f23313c
                com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering r2 = r2.f23307j
                if (r2 != 0) goto L_0x0091
                goto L_0x0092
            L_0x0091:
                r8 = r2
            L_0x0092:
                java.lang.String r2 = r8.getPaneNodeId()
                r11.<init>(r0, r1, r2)
                throw r11
            L_0x009a:
                com.plaid.internal.t9 r11 = r10.f23313c
                com.plaid.internal.core.protos.link.workflow.nodes.panes.OauthPane$OAuthPane$Rendering$Events r9 = r1.getEvents()
                r11.f23308k = r9
                com.plaid.internal.t9 r11 = r10.f23313c
                on.w<com.plaid.internal.core.protos.link.workflow.nodes.panes.OauthPane$OAuthPane$Rendering> r11 = r11.f23306i
                r10.f23311a = r1
                r10.f23312b = r6
                java.lang.Object r11 = r11.emit(r1, r10)
                if (r11 != r0) goto L_0x00b1
                return r0
            L_0x00b1:
                com.plaid.internal.t9 r11 = r10.f23313c
                com.plaid.internal.de r11 = r11.f23309l
                if (r11 == 0) goto L_0x00b8
                goto L_0x00b9
            L_0x00b8:
                r11 = r8
            L_0x00b9:
                r10.f23311a = r1
                r10.f23312b = r5
                java.lang.Object r11 = r11.a(r10)
                if (r11 != r0) goto L_0x00c4
                return r0
            L_0x00c4:
                java.lang.String r11 = (java.lang.String) r11
                if (r11 == 0) goto L_0x00d1
                int r5 = r11.length()
                if (r5 != 0) goto L_0x00cf
                goto L_0x00d1
            L_0x00cf:
                r5 = 0
                goto L_0x00d2
            L_0x00d1:
                r5 = 1
            L_0x00d2:
                if (r5 != 0) goto L_0x013e
                com.plaid.internal.t9 r0 = r10.f23313c
                r0.getClass()
                boolean r1 = r1.hasAfter()
                if (r1 != 0) goto L_0x00fa
                com.plaid.internal.w7 r11 = new com.plaid.internal.w7
                com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering r1 = r0.f23307j
                if (r1 != 0) goto L_0x00e6
                r1 = r8
            L_0x00e6:
                java.lang.String r1 = r1.getId()
                com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering r0 = r0.f23307j
                if (r0 != 0) goto L_0x00ef
                goto L_0x00f0
            L_0x00ef:
                r8 = r0
            L_0x00f0:
                java.lang.String r0 = r8.getPaneNodeId()
                java.lang.String r2 = "oAuth pane rendering misses success content"
                r11.<init>(r2, r1, r0)
                throw r11
            L_0x00fa:
                on.w<com.plaid.internal.t9$c> r1 = r0.f23305h
                com.plaid.internal.t9$c r2 = com.plaid.internal.t9.c.AFTER
                r1.a(r2)
                com.plaid.internal.core.protos.link.workflow.nodes.panes.OauthPane$OAuthPane$Rendering$Events r1 = r0.f23308k
                if (r1 != 0) goto L_0x0107
                r1 = r8
                goto L_0x010b
            L_0x0107:
                java.util.List r1 = r1.getOnRedirectList()
            L_0x010b:
                r0.a((java.util.Collection<com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$SDKEvent>) r1)
                com.plaid.internal.t9$b r1 = com.plaid.internal.t9.b.f23315a
                com.plaid.internal.core.protos.link.workflow.nodes.panes.OauthPane$OAuthPane$Actions$b r1 = com.plaid.internal.core.protos.link.workflow.nodes.panes.OauthPane$OAuthPane.Actions.newBuilder()
                com.plaid.internal.core.protos.link.workflow.nodes.panes.OauthPane$OAuthPane$Actions$SubmitAction$a r2 = com.plaid.internal.core.protos.link.workflow.nodes.panes.OauthPane.OAuthPane.Actions.SubmitAction.newBuilder()
                com.plaid.internal.core.protos.link.workflow.nodes.panes.OauthPane$OAuthPane$Actions$SubmitAction$a r2 = r2.b(r11)
                android.net.Uri r11 = android.net.Uri.parse(r11)     // Catch:{ Exception -> 0x012a }
                if (r11 != 0) goto L_0x0123
                goto L_0x012b
            L_0x0123:
                java.lang.String r3 = "oauth_state_id"
                java.lang.String r11 = r11.getQueryParameter(r3)     // Catch:{ Exception -> 0x012a }
                goto L_0x012c
            L_0x012a:
            L_0x012b:
                r11 = r8
            L_0x012c:
                if (r11 != 0) goto L_0x0130
                java.lang.String r11 = ""
            L_0x0130:
                com.plaid.internal.core.protos.link.workflow.nodes.panes.OauthPane$OAuthPane$Actions$SubmitAction$a r11 = r2.a(r11)
                com.plaid.internal.core.protos.link.workflow.nodes.panes.OauthPane$OAuthPane$Actions$b r11 = r1.a((com.plaid.internal.core.protos.link.workflow.nodes.panes.OauthPane.OAuthPane.Actions.SubmitAction.a) r11)
                com.plaid.internal.t9.a(r0, r11, r8, r6)
                kotlin.Unit r11 = kotlin.Unit.f39065a
                return r11
            L_0x013e:
                com.plaid.internal.t9 r11 = r10.f23313c
                com.plaid.internal.d9 r11 = r11.c()
                com.plaid.internal.lh r5 = r10.f23314d
                java.lang.String r5 = r5.f22775b
                r10.f23311a = r1
                r10.f23312b = r4
                java.lang.String r4 = "login_url"
                java.lang.Object r11 = r11.a(r5, r4, r10)
                if (r11 != r0) goto L_0x0155
                return r0
            L_0x0155:
                java.lang.String r11 = (java.lang.String) r11
                if (r11 == 0) goto L_0x015f
                int r11 = r11.length()
                if (r11 != 0) goto L_0x0160
            L_0x015f:
                r2 = 1
            L_0x0160:
                if (r2 != 0) goto L_0x017f
                com.plaid.internal.t9 r11 = r10.f23313c
                r11.a(r1)
                com.plaid.internal.t9 r11 = r10.f23313c
                com.plaid.internal.d9 r11 = r11.c()
                com.plaid.internal.lh r1 = r10.f23314d
                java.lang.String r1 = r1.f22775b
                r10.f23311a = r8
                r10.f23312b = r3
                java.lang.Object r11 = r11.a(r1, r10)
                if (r11 != r0) goto L_0x017c
                return r0
            L_0x017c:
                kotlin.Unit r11 = kotlin.Unit.f39065a
                return r11
            L_0x017f:
                com.plaid.internal.t9 r11 = r10.f23313c
                r11.getClass()
                boolean r0 = r1.hasBefore()
                if (r0 != 0) goto L_0x01a5
                com.plaid.internal.w7 r0 = new com.plaid.internal.w7
                com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering r1 = r11.f23307j
                if (r1 != 0) goto L_0x0191
                r1 = r8
            L_0x0191:
                java.lang.String r1 = r1.getId()
                com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering r11 = r11.f23307j
                if (r11 != 0) goto L_0x019a
                goto L_0x019b
            L_0x019a:
                r8 = r11
            L_0x019b:
                java.lang.String r11 = r8.getPaneNodeId()
                java.lang.String r2 = "oAuth pane rendering misses before content"
                r0.<init>(r2, r1, r11)
                throw r0
            L_0x01a5:
                on.w<com.plaid.internal.t9$c> r0 = r11.f23305h
                com.plaid.internal.t9$c r1 = com.plaid.internal.t9.c.BEFORE
                r0.a(r1)
                com.plaid.internal.core.protos.link.workflow.nodes.panes.OauthPane$OAuthPane$Rendering$Events r0 = r11.f23308k
                if (r0 != 0) goto L_0x01b1
                goto L_0x01b5
            L_0x01b1:
                java.util.List r8 = r0.getOnAppearList()
            L_0x01b5:
                r11.a((java.util.Collection<com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$SDKEvent>) r8)
                kotlin.Unit r11 = kotlin.Unit.f39065a
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: com.plaid.internal.t9.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public static final class b {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public static final b f23315a = new b();
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        public static final OauthPane$OAuthPane.Actions.b f23316b = OauthPane$OAuthPane.Actions.newBuilder().a(OauthPane$OAuthPane.Actions.ExitAction.getDefaultInstance());
    }

    public enum c {
        BEFORE,
        DURING,
        AFTER
    }

    public t9(@NotNull lh lhVar, @NotNull xa xaVar) {
        super(lhVar, xaVar);
        ((o9) ((j4.x) xaVar.l()).a()).a(this);
        y1 unused = k.d(v0.a(this), (CoroutineContext) null, (o0) null, new a(this, lhVar, (d<? super a>) null), 3, (Object) null);
    }

    public final void a(OauthPane$OAuthPane.Rendering rendering) {
        if (!rendering.hasDuring()) {
            Pane$PaneRendering pane$PaneRendering = this.f23307j;
            Pane$PaneRendering pane$PaneRendering2 = null;
            if (pane$PaneRendering == null) {
                pane$PaneRendering = null;
            }
            String id2 = pane$PaneRendering.getId();
            Pane$PaneRendering pane$PaneRendering3 = this.f23307j;
            if (pane$PaneRendering3 != null) {
                pane$PaneRendering2 = pane$PaneRendering3;
            }
            throw new w7("oAuth pane rendering misses during content", id2, pane$PaneRendering2.getPaneNodeId());
        }
        this.f23305h.a(c.DURING);
    }

    @NotNull
    public final d9 c() {
        d9 d9Var = this.f23310m;
        if (d9Var != null) {
            return d9Var;
        }
        return null;
    }

    public void a() {
        a(this, b.f23316b, (List) null, 2);
    }

    public static void a(t9 t9Var, OauthPane$OAuthPane.Actions.b bVar, List list, int i10) {
        Pane$PaneRendering pane$PaneRendering = t9Var.f23307j;
        if (pane$PaneRendering == null) {
            pane$PaneRendering = null;
        }
        t9Var.a(pane$PaneRendering.getPaneNodeId(), Pane$PaneOutput.newBuilder().a(bVar), (Collection<Common$SDKEvent>) null);
    }
}
