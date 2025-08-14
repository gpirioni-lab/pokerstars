package com.plaid.internal;

import androidx.lifecycle.v0;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$SDKEncryptionMetadata;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$SDKEvent;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$TextInput;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneOutput;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.UserInputPaneOuterClass$UserInputPane;
import com.plaid.internal.j4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import ln.m0;
import ln.o0;
import ln.y1;
import on.d0;
import on.w;
import org.jetbrains.annotations.NotNull;
import sk.y;

public final class bg extends nh {
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    public final w<UserInputPaneOuterClass$UserInputPane.Rendering> f21544h = d0.b(1, 0, (nn.a) null, 6, (Object) null);
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    public final r5<ae> f21545i = new r5<>((List) null, 1);

    /* renamed from: j  reason: collision with root package name */
    public Pane$PaneRendering f21546j;

    /* renamed from: k  reason: collision with root package name */
    public UserInputPaneOuterClass$UserInputPane.Rendering.Events f21547k;

    /* renamed from: l  reason: collision with root package name */
    public t5 f21548l;

    @f(c = "com.plaid.internal.workflow.panes.userinput.UserInputViewModel$1", f = "UserInputViewModel.kt", l = {41, 52}, m = "invokeSuspend")
    public static final class a extends l implements Function2<m0, d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        public Object f21549a;

        /* renamed from: b  reason: collision with root package name */
        public int f21550b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ bg f21551c;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ lh f21552d;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(bg bgVar, lh lhVar, d<? super a> dVar) {
            super(2, dVar);
            this.f21551c = bgVar;
            this.f21552d = lhVar;
        }

        @NotNull
        public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
            return new a(this.f21551c, this.f21552d, dVar);
        }

        public Object invoke(Object obj, Object obj2) {
            m0 m0Var = (m0) obj;
            return new a(this.f21551c, this.f21552d, (d) obj2).invokeSuspend(Unit.f39065a);
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v3, resolved type: com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering} */
        /* JADX WARNING: type inference failed for: r4v0 */
        /* JADX WARNING: type inference failed for: r4v1, types: [java.util.Collection] */
        /* JADX WARNING: type inference failed for: r4v4 */
        /* JADX WARNING: type inference failed for: r4v5 */
        /* JADX WARNING: Multi-variable type inference failed */
        /* JADX WARNING: Removed duplicated region for block: B:37:0x00c7  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r9) {
            /*
                r8 = this;
                java.lang.Object r0 = vk.d.f()
                int r1 = r8.f21550b
                r2 = 2
                r3 = 1
                r4 = 0
                if (r1 == 0) goto L_0x0028
                if (r1 == r3) goto L_0x0020
                if (r1 != r2) goto L_0x0018
                java.lang.Object r0 = r8.f21549a
                com.plaid.internal.core.protos.link.workflow.nodes.panes.UserInputPaneOuterClass$UserInputPane$Rendering r0 = (com.plaid.internal.core.protos.link.workflow.nodes.panes.UserInputPaneOuterClass$UserInputPane.Rendering) r0
                sk.u.b(r9)
                goto L_0x00b8
            L_0x0018:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r0)
                throw r9
            L_0x0020:
                java.lang.Object r1 = r8.f21549a
                com.plaid.internal.bg r1 = (com.plaid.internal.bg) r1
                sk.u.b(r9)
                goto L_0x003a
            L_0x0028:
                sk.u.b(r9)
                com.plaid.internal.bg r1 = r8.f21551c
                com.plaid.internal.lh r9 = r8.f21552d
                r8.f21549a = r1
                r8.f21550b = r3
                java.lang.Object r9 = r1.a((com.plaid.internal.lh) r9, (kotlin.coroutines.d<? super com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering>) r8)
                if (r9 != r0) goto L_0x003a
                return r0
            L_0x003a:
                com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering r9 = (com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering) r9
                r1.f21546j = r9
                com.plaid.internal.bg r9 = r8.f21551c
                com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering r9 = r9.f21546j
                if (r9 != 0) goto L_0x0045
                r9 = r4
            L_0x0045:
                com.plaid.internal.core.protos.link.workflow.nodes.panes.UserInputPaneOuterClass$UserInputPane$Rendering r9 = r9.getUserInput()
                if (r9 != 0) goto L_0x0079
                com.plaid.internal.w7 r9 = new com.plaid.internal.w7
                com.plaid.internal.bg r0 = r8.f21551c
                com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering r0 = r0.f21546j
                if (r0 != 0) goto L_0x0054
                r0 = r4
            L_0x0054:
                com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering$b r0 = r0.getRenderingCase()
                java.lang.String r1 = "Pane rendering must be UserInput. was "
                java.lang.String r0 = kotlin.jvm.internal.Intrinsics.i(r1, r0)
                com.plaid.internal.bg r1 = r8.f21551c
                com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering r1 = r1.f21546j
                if (r1 != 0) goto L_0x0065
                r1 = r4
            L_0x0065:
                java.lang.String r1 = r1.getId()
                com.plaid.internal.bg r2 = r8.f21551c
                com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering r2 = r2.f21546j
                if (r2 != 0) goto L_0x0070
                goto L_0x0071
            L_0x0070:
                r4 = r2
            L_0x0071:
                java.lang.String r2 = r4.getPaneNodeId()
                r9.<init>(r0, r1, r2)
                throw r9
            L_0x0079:
                com.plaid.internal.bg r1 = r8.f21551c
                com.plaid.internal.r5<com.plaid.internal.ae> r1 = r1.f21545i
                java.util.List r3 = r9.getPromptsList()
                java.util.ArrayList r5 = new java.util.ArrayList
                r6 = 10
                int r6 = kotlin.collections.s.u(r3, r6)
                r5.<init>(r6)
                java.util.Iterator r3 = r3.iterator()
            L_0x0090:
                boolean r6 = r3.hasNext()
                if (r6 == 0) goto L_0x00a5
                java.lang.Object r6 = r3.next()
                com.plaid.internal.core.protos.link.workflow.nodes.panes.UserInputPaneOuterClass$UserInputPane$Rendering$Prompt r6 = (com.plaid.internal.core.protos.link.workflow.nodes.panes.UserInputPaneOuterClass.UserInputPane.Rendering.Prompt) r6
                com.plaid.internal.ae r7 = new com.plaid.internal.ae
                r7.<init>(r6, r4)
                r5.add(r7)
                goto L_0x0090
            L_0x00a5:
                r1.a(r5)
                com.plaid.internal.bg r1 = r8.f21551c
                on.w<com.plaid.internal.core.protos.link.workflow.nodes.panes.UserInputPaneOuterClass$UserInputPane$Rendering> r1 = r1.f21544h
                r8.f21549a = r9
                r8.f21550b = r2
                java.lang.Object r1 = r1.emit(r9, r8)
                if (r1 != r0) goto L_0x00b7
                return r0
            L_0x00b7:
                r0 = r9
            L_0x00b8:
                com.plaid.internal.bg r9 = r8.f21551c
                com.plaid.internal.core.protos.link.workflow.nodes.panes.UserInputPaneOuterClass$UserInputPane$Rendering$Events r0 = r0.getEvents()
                r9.f21547k = r0
                com.plaid.internal.bg r9 = r8.f21551c
                com.plaid.internal.core.protos.link.workflow.nodes.panes.UserInputPaneOuterClass$UserInputPane$Rendering$Events r0 = r9.f21547k
                if (r0 != 0) goto L_0x00c7
                goto L_0x00cb
            L_0x00c7:
                java.util.List r4 = r0.getOnAppearList()
            L_0x00cb:
                r9.a((java.util.Collection<com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$SDKEvent>) r4)
                kotlin.Unit r9 = kotlin.Unit.f39065a
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.plaid.internal.bg.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public static final class b {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public static final b f21553a = new b();
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        public static final UserInputPaneOuterClass$UserInputPane.Actions.b f21554b = UserInputPaneOuterClass$UserInputPane.Actions.newBuilder().a(UserInputPaneOuterClass$UserInputPane.Actions.ExitAction.getDefaultInstance());
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        public static final UserInputPaneOuterClass$UserInputPane.Actions.b f21555c = UserInputPaneOuterClass$UserInputPane.Actions.newBuilder().a(UserInputPaneOuterClass$UserInputPane.Actions.SecondaryButtonTapAction.getDefaultInstance());
        @NotNull

        /* renamed from: d  reason: collision with root package name */
        public static final UserInputPaneOuterClass$UserInputPane.Actions.b f21556d = UserInputPaneOuterClass$UserInputPane.Actions.newBuilder().a(UserInputPaneOuterClass$UserInputPane.Actions.ButtonDisclaimerTapAction.getDefaultInstance());
    }

    public static abstract class c {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public final UserInputPaneOuterClass$UserInputPane.Rendering f21557a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        public final ae f21558b;

        public static final class a extends c {
            public a(@NotNull UserInputPaneOuterClass$UserInputPane.Rendering rendering, @NotNull ae aeVar) {
                super(rendering, aeVar, (DefaultConstructorMarker) null);
            }
        }

        public static final class b extends c {
            public b(@NotNull UserInputPaneOuterClass$UserInputPane.Rendering rendering, @NotNull ae aeVar) {
                super(rendering, aeVar, (DefaultConstructorMarker) null);
            }
        }

        public c(UserInputPaneOuterClass$UserInputPane.Rendering rendering, ae aeVar) {
            this.f21557a = rendering;
            this.f21558b = aeVar;
        }

        public /* synthetic */ c(UserInputPaneOuterClass$UserInputPane.Rendering rendering, ae aeVar, DefaultConstructorMarker defaultConstructorMarker) {
            this(rendering, aeVar);
        }
    }

    public bg(@NotNull lh lhVar, @NotNull xa xaVar) {
        super(lhVar, xaVar);
        ((tf) ((j4.d0) xaVar.f()).a()).a(this);
        y1 unused = k.d(v0.a(this), (CoroutineContext) null, (o0) null, new a(this, lhVar, (d<? super a>) null), 3, (Object) null);
    }

    public void a() {
        a(b.f21554b, (List<Common$SDKEvent>) null);
    }

    public final boolean c() {
        String str;
        Object obj;
        Common$SDKEncryptionMetadata common$SDKEncryptionMetadata;
        List<? extends T> list = this.f21545i.f23214c;
        if (list == null) {
            list = r.j();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(m.d(m0.e(s.u(list, 10)), 16));
        Iterator<T> it = list.iterator();
        while (true) {
            str = "";
            obj = null;
            if (!it.hasNext()) {
                break;
            }
            ae aeVar = (ae) it.next();
            t5 t5Var = this.f21548l;
            if (t5Var == null) {
                t5Var = null;
            }
            String str2 = aeVar.f21500b;
            if (str2 != null) {
                str = str2;
            }
            Common$TextInput input = aeVar.f21499a.getInput();
            if (input == null) {
                common$SDKEncryptionMetadata = null;
            } else {
                common$SDKEncryptionMetadata = input.getEncryption();
            }
            String a10 = t5Var.a(str, common$SDKEncryptionMetadata);
            if (a10 == null) {
                a10 = aeVar.f21500b;
            }
            Common$TextInput input2 = aeVar.f21499a.getInput();
            if (input2 != null) {
                obj = input2.getId();
            }
            Pair a11 = y.a(obj, a10);
            linkedHashMap.put(a11.c(), a11.d());
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        Iterator it2 = linkedHashMap.entrySet().iterator();
        while (true) {
            boolean z10 = true;
            if (!it2.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it2.next();
            if (entry.getKey() == null) {
                z10 = false;
            }
            if (z10) {
                linkedHashMap2.put(entry.getKey(), entry.getValue());
            }
        }
        b bVar = b.f21553a;
        UserInputPaneOuterClass$UserInputPane.Actions.b newBuilder = UserInputPaneOuterClass$UserInputPane.Actions.newBuilder();
        UserInputPaneOuterClass$UserInputPane.Actions.SubmitAction.a newBuilder2 = UserInputPaneOuterClass$UserInputPane.Actions.SubmitAction.newBuilder();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
            UserInputPaneOuterClass$UserInputPane.Actions.SubmitAction.Response.a newBuilder3 = UserInputPaneOuterClass$UserInputPane.Actions.SubmitAction.Response.newBuilder();
            String str3 = (String) entry2.getValue();
            if (str3 == null) {
                str3 = str;
            }
            newBuilder3.b(str3);
            newBuilder3.a((String) entry2.getKey());
            UserInputPaneOuterClass$UserInputPane.Actions.SubmitAction.Response response = (UserInputPaneOuterClass$UserInputPane.Actions.SubmitAction.Response) newBuilder3.build();
            if (response != null) {
                arrayList.add(response);
            }
        }
        UserInputPaneOuterClass$UserInputPane.Actions.b a12 = newBuilder.a(newBuilder2.a(arrayList));
        UserInputPaneOuterClass$UserInputPane.Rendering.Events events = this.f21547k;
        if (events != null) {
            obj = events.getOnSubmitTap();
        }
        a(a12, r.n(obj));
        return true;
    }

    public final void a(UserInputPaneOuterClass$UserInputPane.Actions.b bVar, List<Common$SDKEvent> list) {
        Pane$PaneRendering pane$PaneRendering = this.f21546j;
        if (pane$PaneRendering == null) {
            pane$PaneRendering = null;
        }
        a(pane$PaneRendering.getPaneNodeId(), Pane$PaneOutput.newBuilder().a(bVar), list);
    }
}
