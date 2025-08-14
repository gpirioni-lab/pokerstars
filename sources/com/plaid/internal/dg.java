package com.plaid.internal;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$ButtonContent;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$LocalAction;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$LocalizedString;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$Modal;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$SDKEvent;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.UserSelectionPaneOuterClass$UserSelectionPane;
import com.plaid.internal.core.ui_components.PlaidInstitutionHeaderItem;
import com.plaid.internal.core.ui_components.PlaidNavigationBar;
import com.plaid.internal.core.ui_components.PlaidPrimaryButton;
import com.plaid.internal.core.ui_components.PlaidSecondaryButton;
import com.plaid.internal.hg;
import com.plaid.internal.q5;
import com.plaid.internal.workflow.panes.userselection.SelectionView;
import com.plaid.link.R;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.m;
import kotlin.jvm.internal.t;
import ln.m0;
import ln.o0;
import ln.y1;
import on.b0;
import on.h;
import on.w;
import org.jetbrains.annotations.NotNull;
import sk.i;
import sk.u;

@Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/plaid/internal/dg;", "Lcom/plaid/internal/fh;", "Lcom/plaid/internal/hg;", "Lcom/plaid/internal/jf;", "<init>", "()V", "link-sdk_release"}, k = 1, mv = {1, 6, 0})
public final class dg extends fh<hg> implements jf {

    /* renamed from: h  reason: collision with root package name */
    public static final /* synthetic */ int f22035h = 0;

    /* renamed from: e  reason: collision with root package name */
    public ud f22036e;

    /* renamed from: f  reason: collision with root package name */
    public Common$Modal f22037f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    public final Function1<Common$LocalAction, Unit> f22038g = new c(this);

    public static final class a extends t implements Function1<List<? extends String>, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ dg f22039a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(dg dgVar) {
            super(1);
            this.f22039a = dgVar;
        }

        public Object invoke(Object obj) {
            boolean z10;
            dg dgVar = this.f22039a;
            int i10 = dg.f22035h;
            hg hgVar = (hg) dgVar.b();
            hgVar.getClass();
            hgVar.f22303i.a().f21502b = (UserSelectionPaneOuterClass$UserSelectionPane.Actions.SubmitAction.Response) UserSelectionPaneOuterClass$UserSelectionPane.Actions.SubmitAction.Response.newBuilder().a((Iterable<String>) (List) obj).build();
            if (hgVar.f22303i.b()) {
                hgVar.f22303i.c();
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                ((hg) this.f22039a.b()).c();
            }
            return Unit.f39065a;
        }
    }

    public static final class b extends t implements Function1<Common$LocalAction, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ dg f22040a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(dg dgVar) {
            super(1);
            this.f22040a = dgVar;
        }

        public Object invoke(Object obj) {
            dg dgVar = this.f22040a;
            dgVar.a((Common$LocalAction) obj, (Function1<? super String, Unit>) null, (Function0<Unit>) new eg(dgVar));
            return Unit.f39065a;
        }
    }

    public static final class c extends t implements Function1<Common$LocalAction, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ dg f22041a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public c(dg dgVar) {
            super(1);
            this.f22041a = dgVar;
        }

        public Object invoke(Object obj) {
            dg dgVar = this.f22041a;
            dgVar.a((Common$LocalAction) obj, (Function1<? super String, Unit>) null, (Function0<Unit>) new fg(dgVar));
            return Unit.f39065a;
        }
    }

    @kotlin.coroutines.jvm.internal.f(c = "com.plaid.internal.workflow.panes.userselection.UserSelectionFragment$onViewCreated$1", f = "UserSelectionFragment.kt", l = {54}, m = "invokeSuspend")
    public static final class d extends l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        public int f22042a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ dg f22043b;

        public /* synthetic */ class a implements on.g, m {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ dg f22044a;

            public a(dg dgVar) {
                this.f22044a = dgVar;
            }

            public Object emit(Object obj, kotlin.coroutines.d dVar) {
                dg dgVar = this.f22044a;
                int i10 = dg.f22035h;
                dgVar.a((UserSelectionPaneOuterClass$UserSelectionPane.Rendering) obj);
                Unit unit = Unit.f39065a;
                Object unused = d.f();
                return unit;
            }

            public final boolean equals(Object obj) {
                if (!(obj instanceof on.g) || !(obj instanceof m)) {
                    return false;
                }
                return Intrinsics.a(getFunctionDelegate(), ((m) obj).getFunctionDelegate());
            }

            @NotNull
            public final sk.g<?> getFunctionDelegate() {
                return new kotlin.jvm.internal.a(2, this.f22044a, dg.class, "bindView", "bindView(Lcom/plaid/internal/core/protos/link/workflow/nodes/panes/UserSelectionPaneOuterClass$UserSelectionPane$Rendering;)V", 4);
            }

            public final int hashCode() {
                return getFunctionDelegate().hashCode();
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public d(dg dgVar, kotlin.coroutines.d<? super d> dVar) {
            super(2, dVar);
            this.f22043b = dgVar;
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new d(this.f22043b, dVar);
        }

        public Object invoke(Object obj, Object obj2) {
            m0 m0Var = (m0) obj;
            return new d(this.f22043b, (kotlin.coroutines.d) obj2).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f22042a;
            if (i10 == 0) {
                u.b(obj);
                dg dgVar = this.f22043b;
                int i11 = dg.f22035h;
                b0<UserSelectionPaneOuterClass$UserSelectionPane.Rendering> a10 = h.a(((hg) dgVar.b()).f22302h);
                a aVar = new a(this.f22043b);
                this.f22042a = 1;
                if (a10.collect(aVar, this) == f10) {
                    return f10;
                }
            } else if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            } else {
                u.b(obj);
            }
            throw new i();
        }
    }

    @kotlin.coroutines.jvm.internal.f(c = "com.plaid.internal.workflow.panes.userselection.UserSelectionFragment$onViewCreated$2", f = "UserSelectionFragment.kt", l = {57}, m = "invokeSuspend")
    public static final class e extends l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        public int f22045a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ dg f22046b;

        public /* synthetic */ class a implements on.g, m {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ dg f22047a;

            public a(dg dgVar) {
                this.f22047a = dgVar;
            }

            public Object emit(Object obj, kotlin.coroutines.d dVar) {
                boolean z10;
                af afVar = (af) obj;
                dg dgVar = this.f22047a;
                ud udVar = dgVar.f22036e;
                List<String> list = null;
                if (udVar == null) {
                    udVar = null;
                }
                PlaidPrimaryButton plaidPrimaryButton = udVar.f23391f;
                int i10 = 0;
                if (afVar.f21501a.getBehavior() != n2.SELECTION_LIST_BEHAVIOR_SINGLE_SELECT_IMMEDIATE) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (!z10) {
                    i10 = 8;
                }
                plaidPrimaryButton.setVisibility(i10);
                ud udVar2 = dgVar.f22036e;
                if (udVar2 == null) {
                    udVar2 = null;
                }
                SelectionView selectionView = udVar2.f23393h;
                UserSelectionPaneOuterClass$UserSelectionPane.Rendering.Selection selection = afVar.f21501a;
                UserSelectionPaneOuterClass$UserSelectionPane.Actions.SubmitAction.Response response = afVar.f21502b;
                if (response != null) {
                    list = response.getResponseIdsList();
                }
                selectionView.a(selection, (jf) dgVar, list, (Function1<? super Common$LocalAction, Unit>) dgVar.f22038g);
                Unit unit = Unit.f39065a;
                Object unused = d.f();
                return unit;
            }

            public final boolean equals(Object obj) {
                if (!(obj instanceof on.g) || !(obj instanceof m)) {
                    return false;
                }
                return Intrinsics.a(getFunctionDelegate(), ((m) obj).getFunctionDelegate());
            }

            @NotNull
            public final sk.g<?> getFunctionDelegate() {
                return new kotlin.jvm.internal.a(2, this.f22047a, dg.class, "bindPrompt", "bindPrompt(Lcom/plaid/internal/workflow/panes/userselection/SelectionWithResponses;)V", 4);
            }

            public final int hashCode() {
                return getFunctionDelegate().hashCode();
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public e(dg dgVar, kotlin.coroutines.d<? super e> dVar) {
            super(2, dVar);
            this.f22046b = dgVar;
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new e(this.f22046b, dVar);
        }

        public Object invoke(Object obj, Object obj2) {
            m0 m0Var = (m0) obj;
            return new e(this.f22046b, (kotlin.coroutines.d) obj2).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f22045a;
            if (i10 == 0) {
                u.b(obj);
                dg dgVar = this.f22046b;
                int i11 = dg.f22035h;
                r5<af> r5Var = ((hg) dgVar.b()).f22303i;
                w<Integer> wVar = r5Var.f23212a;
                a aVar = new a(this.f22046b);
                this.f22045a = 1;
                Object collect = wVar.collect(new q5.a(aVar, r5Var), this);
                if (collect != d.f()) {
                    collect = Unit.f39065a;
                }
                if (collect == f10) {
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

    public static final class f extends t implements Function1<vc, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function0<Unit> f22048a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public f(Function0<Unit> function0) {
            super(1);
            this.f22048a = function0;
        }

        public Object invoke(Object obj) {
            this.f22048a.invoke();
            ((vc) obj).dismiss();
            return Unit.f39065a;
        }
    }

    public static final class g extends t implements Function1<vc, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function0<Unit> f22049a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public g(Function0<Unit> function0) {
            super(1);
            this.f22049a = function0;
        }

        public Object invoke(Object obj) {
            this.f22049a.invoke();
            ((vc) obj).dismiss();
            return Unit.f39065a;
        }
    }

    public dg() {
        super(hg.class);
    }

    public static final void b(dg dgVar, View view) {
        Common$ButtonContent common$ButtonContent;
        hg hgVar = (hg) dgVar.b();
        Pane$PaneRendering pane$PaneRendering = hgVar.f22304j;
        Common$SDKEvent common$SDKEvent = null;
        if (pane$PaneRendering == null) {
            pane$PaneRendering = null;
        }
        UserSelectionPaneOuterClass$UserSelectionPane.Rendering userSelection = pane$PaneRendering.getUserSelection();
        if (userSelection == null) {
            common$ButtonContent = null;
        } else {
            common$ButtonContent = userSelection.getSecondaryButton();
        }
        if (hgVar.a(common$ButtonContent, (Function1<? super Common$LocalAction, Boolean>) null)) {
            UserSelectionPaneOuterClass$UserSelectionPane.Actions.b bVar = hg.b.f22312c;
            UserSelectionPaneOuterClass$UserSelectionPane.Rendering.Events events = hgVar.f22305k;
            if (events != null) {
                common$SDKEvent = events.getOnSecondaryButtonTap();
            }
            hgVar.a(bVar, r.n(common$SDKEvent));
        }
    }

    public nh a(lh lhVar, xa xaVar) {
        return new hg(lhVar, xaVar);
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.plaid_user_selection_fragment, viewGroup, false);
        int i10 = R.id.buttonDisclaimer;
        TextView textView = (TextView) j3.b.a(inflate, i10);
        if (textView != null) {
            i10 = R.id.header;
            TextView textView2 = (TextView) j3.b.a(inflate, i10);
            if (textView2 != null) {
                i10 = R.id.plaid_institution;
                PlaidInstitutionHeaderItem plaidInstitutionHeaderItem = (PlaidInstitutionHeaderItem) j3.b.a(inflate, i10);
                if (plaidInstitutionHeaderItem != null) {
                    i10 = R.id.plaid_navigation;
                    PlaidNavigationBar plaidNavigationBar = (PlaidNavigationBar) j3.b.a(inflate, i10);
                    if (plaidNavigationBar != null) {
                        i10 = R.id.plaid_rendered_asset;
                        ImageView imageView = (ImageView) j3.b.a(inflate, i10);
                        if (imageView != null) {
                            i10 = R.id.primaryButton;
                            PlaidPrimaryButton plaidPrimaryButton = (PlaidPrimaryButton) j3.b.a(inflate, i10);
                            if (plaidPrimaryButton != null) {
                                i10 = R.id.secondaryButton;
                                PlaidSecondaryButton plaidSecondaryButton = (PlaidSecondaryButton) j3.b.a(inflate, i10);
                                if (plaidSecondaryButton != null) {
                                    i10 = R.id.selection;
                                    SelectionView selectionView = (SelectionView) j3.b.a(inflate, i10);
                                    if (selectionView != null) {
                                        i10 = R.id.user_selection_content;
                                        LinearLayout linearLayout = (LinearLayout) j3.b.a(inflate, i10);
                                        if (linearLayout != null) {
                                            LinearLayout linearLayout2 = (LinearLayout) inflate;
                                            this.f22036e = new ud(linearLayout2, textView, textView2, plaidInstitutionHeaderItem, plaidNavigationBar, imageView, plaidPrimaryButton, plaidSecondaryButton, selectionView, linearLayout);
                                            return linearLayout2;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i10)));
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        y1 unused = k.d(androidx.lifecycle.w.a(this), (CoroutineContext) null, (o0) null, new d(this, (kotlin.coroutines.d<? super d>) null), 3, (Object) null);
        y1 unused2 = k.d(androidx.lifecycle.w.a(this), (CoroutineContext) null, (o0) null, new e(this, (kotlin.coroutines.d<? super e>) null), 3, (Object) null);
    }

    public final void a(UserSelectionPaneOuterClass$UserSelectionPane.Rendering rendering) {
        String str;
        Common$LocalizedString title;
        String str2;
        Common$LocalizedString title2;
        String str3;
        ud udVar = null;
        if (rendering.hasInstitution()) {
            ud udVar2 = this.f22036e;
            if (udVar2 == null) {
                udVar2 = null;
            }
            kc.a(udVar2.f23389d, rendering.getInstitution());
        }
        if (rendering.hasHeaderAsset()) {
            ud udVar3 = this.f22036e;
            if (udVar3 == null) {
                udVar3 = null;
            }
            udVar3.f23390e.setVisibility(rendering.hasHeaderAsset() ? 0 : 8);
            ud udVar4 = this.f22036e;
            if (udVar4 == null) {
                udVar4 = null;
            }
            p5.a(udVar4.f23390e, rendering.getHeaderAsset());
        }
        if (rendering.hasHeader()) {
            ud udVar5 = this.f22036e;
            if (udVar5 == null) {
                udVar5 = null;
            }
            TextView textView = udVar5.f23388c;
            Common$LocalizedString header = rendering.getHeader();
            if (header == null) {
                str3 = null;
            } else {
                Resources resources = getResources();
                Context context = getContext();
                str3 = g9.a(header, resources, context == null ? null : context.getPackageName(), 0, 4);
            }
            rf.a(textView, str3);
        }
        this.f22037f = rendering.hasUnselectConfirmationModal() ? rendering.getUnselectConfirmationModal() : null;
        ud udVar6 = this.f22036e;
        if (udVar6 == null) {
            udVar6 = null;
        }
        udVar6.f23393h.setOnSubmitListener$link_sdk_release(new a(this));
        if (rendering.hasButtonDisclaimerText()) {
            ud udVar7 = this.f22036e;
            if (udVar7 == null) {
                udVar7 = null;
            }
            qf.a(udVar7.f23387b, rendering.getButtonDisclaimerText(), (Function1<? super Common$LocalAction, Unit>) new b(this));
        }
        if (rendering.hasButton()) {
            ud udVar8 = this.f22036e;
            if (udVar8 == null) {
                udVar8 = null;
            }
            PlaidPrimaryButton plaidPrimaryButton = udVar8.f23391f;
            Common$ButtonContent button = rendering.getButton();
            if (button == null || (title2 = button.getTitle()) == null) {
                str2 = null;
            } else {
                Resources resources2 = getResources();
                Context context2 = getContext();
                str2 = g9.a(title2, resources2, context2 == null ? null : context2.getPackageName(), 0, 4);
            }
            rf.a(plaidPrimaryButton, str2);
            ud udVar9 = this.f22036e;
            if (udVar9 == null) {
                udVar9 = null;
            }
            udVar9.f23391f.setOnClickListener(new id.b(this));
        }
        if (rendering.hasSecondaryButton()) {
            ud udVar10 = this.f22036e;
            if (udVar10 == null) {
                udVar10 = null;
            }
            PlaidSecondaryButton plaidSecondaryButton = udVar10.f23392g;
            Common$ButtonContent secondaryButton = rendering.getSecondaryButton();
            if (secondaryButton == null || (title = secondaryButton.getTitle()) == null) {
                str = null;
            } else {
                Resources resources3 = getResources();
                Context context3 = getContext();
                str = g9.a(title, resources3, context3 == null ? null : context3.getPackageName(), 0, 4);
            }
            rf.a(plaidSecondaryButton, str);
            ud udVar11 = this.f22036e;
            if (udVar11 != null) {
                udVar = udVar11;
            }
            udVar.f23392g.setOnClickListener(new id.c(this));
        }
    }

    public static final void a(dg dgVar, View view) {
        ud udVar = dgVar.f22036e;
        ud udVar2 = null;
        if (udVar == null) {
            udVar = null;
        }
        Function1<List<String>, Unit> onSubmitListener$link_sdk_release = udVar.f23393h.getOnSubmitListener$link_sdk_release();
        ud udVar3 = dgVar.f22036e;
        if (udVar3 != null) {
            udVar2 = udVar3;
        }
        onSubmitListener$link_sdk_release.invoke(udVar2.f23393h.getResponses$link_sdk_release());
    }

    /* JADX WARNING: type inference failed for: r1v4, types: [kotlin.Unit] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void a(@org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function0<kotlin.Unit> r14, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function0<kotlin.Unit> r15) {
        /*
            r13 = this;
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$Modal r0 = r13.f22037f
            r1 = 0
            if (r0 != 0) goto L_0x0007
            goto L_0x00af
        L_0x0007:
            com.plaid.internal.dg$f r7 = new com.plaid.internal.dg$f
            r7.<init>(r14)
            com.plaid.internal.dg$g r9 = new com.plaid.internal.dg$g
            r9.<init>(r15)
            com.plaid.internal.vc r15 = new com.plaid.internal.vc
            com.plaid.internal.vc$a r11 = new com.plaid.internal.vc$a
            r3 = 0
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$LocalizedString r2 = r0.getTitle()
            r4 = 4
            r5 = 0
            if (r2 != 0) goto L_0x0020
            r6 = r1
            goto L_0x0035
        L_0x0020:
            android.content.res.Resources r6 = r13.getResources()
            android.content.Context r8 = r13.getContext()
            if (r8 != 0) goto L_0x002c
            r8 = r1
            goto L_0x0030
        L_0x002c:
            java.lang.String r8 = r8.getPackageName()
        L_0x0030:
            java.lang.String r2 = com.plaid.internal.g9.a(r2, r6, r8, r5, r4)
            r6 = r2
        L_0x0035:
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$LocalizedString r2 = r0.getContent()
            if (r2 != 0) goto L_0x003d
            r8 = r1
            goto L_0x0052
        L_0x003d:
            android.content.res.Resources r8 = r13.getResources()
            android.content.Context r10 = r13.getContext()
            if (r10 != 0) goto L_0x0049
            r10 = r1
            goto L_0x004d
        L_0x0049:
            java.lang.String r10 = r10.getPackageName()
        L_0x004d:
            java.lang.String r2 = com.plaid.internal.g9.a(r2, r8, r10, r5, r4)
            r8 = r2
        L_0x0052:
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$ButtonContent r2 = r0.getButton()
            if (r2 != 0) goto L_0x0059
            goto L_0x005f
        L_0x0059:
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$LocalizedString r2 = r2.getTitle()
            if (r2 != 0) goto L_0x0061
        L_0x005f:
            r10 = r1
            goto L_0x0076
        L_0x0061:
            android.content.res.Resources r10 = r13.getResources()
            android.content.Context r12 = r13.getContext()
            if (r12 != 0) goto L_0x006d
            r12 = r1
            goto L_0x0071
        L_0x006d:
            java.lang.String r12 = r12.getPackageName()
        L_0x0071:
            java.lang.String r2 = com.plaid.internal.g9.a(r2, r10, r12, r5, r4)
            r10 = r2
        L_0x0076:
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$ButtonContent r0 = r0.getSecondaryButton()
            if (r0 != 0) goto L_0x007d
            goto L_0x0097
        L_0x007d:
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$LocalizedString r0 = r0.getTitle()
            if (r0 != 0) goto L_0x0084
            goto L_0x0097
        L_0x0084:
            android.content.res.Resources r2 = r13.getResources()
            android.content.Context r12 = r13.getContext()
            if (r12 != 0) goto L_0x008f
            goto L_0x0093
        L_0x008f:
            java.lang.String r1 = r12.getPackageName()
        L_0x0093:
            java.lang.String r1 = com.plaid.internal.g9.a(r0, r2, r1, r5, r4)
        L_0x0097:
            r0 = 1
            r2 = r11
            r4 = r6
            r5 = r8
            r6 = r10
            r8 = r1
            r10 = r0
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10)
            r15.<init>(r11)
            androidx.fragment.app.FragmentManager r0 = r13.getChildFragmentManager()
            java.lang.String r1 = "PlaidModal"
            r15.show((androidx.fragment.app.FragmentManager) r0, (java.lang.String) r1)
            kotlin.Unit r1 = kotlin.Unit.f39065a
        L_0x00af:
            if (r1 != 0) goto L_0x00b6
            com.plaid.internal.workflow.panes.userselection.SelectionView$b r14 = (com.plaid.internal.workflow.panes.userselection.SelectionView.b) r14
            r14.invoke()
        L_0x00b6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.plaid.internal.dg.a(kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0):void");
    }
}
