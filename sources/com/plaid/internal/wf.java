package com.plaid.internal;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.w;
import cl.n;
import com.plaid.internal.bg;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$ButtonContent;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$LocalAction;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$LocalizedString;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$SDKEvent;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.UserInputPaneOuterClass$UserInputPane;
import com.plaid.internal.core.ui_components.PlaidInput;
import com.plaid.internal.core.ui_components.PlaidInstitutionHeaderItem;
import com.plaid.internal.core.ui_components.PlaidNavigationBar;
import com.plaid.internal.core.ui_components.PlaidPrimaryButton;
import com.plaid.internal.core.ui_components.PlaidSecondaryButton;
import com.plaid.link.R;
import id.i0;
import id.j0;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.f;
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
import on.g;
import on.h;
import org.jetbrains.annotations.NotNull;
import sk.i;
import sk.u;

@Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/plaid/internal/wf;", "Lcom/plaid/internal/fh;", "Lcom/plaid/internal/bg;", "", "<init>", "()V", "link-sdk_release"}, k = 1, mv = {1, 6, 0})
public final class wf extends fh<bg> {

    /* renamed from: g  reason: collision with root package name */
    public static final /* synthetic */ int f23562g = 0;

    /* renamed from: e  reason: collision with root package name */
    public td f23563e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public final List<ag> f23564f = new ArrayList();

    public static final class a extends t implements Function1<Common$LocalAction, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ wf f23565a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(wf wfVar) {
            super(1);
            this.f23565a = wfVar;
        }

        public Object invoke(Object obj) {
            wf wfVar = this.f23565a;
            wfVar.a((Common$LocalAction) obj, (Function1<? super String, Unit>) new uf(wfVar), (Function0<Unit>) new vf(this.f23565a));
            return Unit.f39065a;
        }
    }

    public static final class b extends t implements Function1<Common$LocalAction, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ wf f23566a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(wf wfVar) {
            super(1);
            this.f23566a = wfVar;
        }

        public Object invoke(Object obj) {
            wf wfVar = this.f23566a;
            wfVar.a((Common$LocalAction) obj, (Function1<? super String, Unit>) new xf(wfVar), (Function0<Unit>) new yf(this.f23566a));
            return Unit.f39065a;
        }
    }

    @f(c = "com.plaid.internal.workflow.panes.userinput.UserInputFragment$onViewCreated$1", f = "UserInputFragment.kt", l = {53}, m = "invokeSuspend")
    public static final class c extends l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        public int f23567a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ wf f23568b;

        public /* synthetic */ class a implements g, m {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ wf f23569a;

            public a(wf wfVar) {
                this.f23569a = wfVar;
            }

            public Object emit(Object obj, kotlin.coroutines.d dVar) {
                wf wfVar = this.f23569a;
                int i10 = wf.f23562g;
                wfVar.a((UserInputPaneOuterClass$UserInputPane.Rendering) obj);
                Unit unit = Unit.f39065a;
                Object unused = d.f();
                return unit;
            }

            public final boolean equals(Object obj) {
                if (!(obj instanceof g) || !(obj instanceof m)) {
                    return false;
                }
                return Intrinsics.a(getFunctionDelegate(), ((m) obj).getFunctionDelegate());
            }

            @NotNull
            public final sk.g<?> getFunctionDelegate() {
                return new kotlin.jvm.internal.a(2, this.f23569a, wf.class, "bindView", "bindView(Lcom/plaid/internal/core/protos/link/workflow/nodes/panes/UserInputPaneOuterClass$UserInputPane$Rendering;)V", 4);
            }

            public final int hashCode() {
                return getFunctionDelegate().hashCode();
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public c(wf wfVar, kotlin.coroutines.d<? super c> dVar) {
            super(2, dVar);
            this.f23568b = wfVar;
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new c(this.f23568b, dVar);
        }

        public Object invoke(Object obj, Object obj2) {
            m0 m0Var = (m0) obj;
            return new c(this.f23568b, (kotlin.coroutines.d) obj2).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f23567a;
            if (i10 == 0) {
                u.b(obj);
                wf wfVar = this.f23568b;
                int i11 = wf.f23562g;
                b0<UserInputPaneOuterClass$UserInputPane.Rendering> a10 = h.a(((bg) wfVar.b()).f21544h);
                a aVar = new a(this.f23568b);
                this.f23567a = 1;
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

    @f(c = "com.plaid.internal.workflow.panes.userinput.UserInputFragment$onViewCreated$2", f = "UserInputFragment.kt", l = {62}, m = "invokeSuspend")
    public static final class d extends l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        public int f23570a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ on.f<bg.c> f23571b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ wf f23572c;

        public /* synthetic */ class a implements g, m {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ wf f23573a;

            public a(wf wfVar) {
                this.f23573a = wfVar;
            }

            public Object emit(Object obj, kotlin.coroutines.d dVar) {
                String str;
                String str2;
                bg.c cVar = (bg.c) obj;
                wf wfVar = this.f23573a;
                td tdVar = wfVar.f23563e;
                String str3 = null;
                if (tdVar == null) {
                    tdVar = null;
                }
                tdVar.f23327d.removeAllViews();
                if (cVar instanceof bg.c.a) {
                    for (UserInputPaneOuterClass$UserInputPane.Rendering.Prompt next : cVar.f21557a.getPromptsList()) {
                        td tdVar2 = wfVar.f23563e;
                        if (tdVar2 == null) {
                            tdVar2 = null;
                        }
                        LinearLayout linearLayout = tdVar2.f23327d;
                        ag agVar = new ag(wfVar.requireContext(), (AttributeSet) null, 0);
                        Common$LocalizedString text = next.getText();
                        if (text == null) {
                            str = null;
                        } else {
                            Resources resources = agVar.getResources();
                            Context context = agVar.getContext();
                            if (context == null) {
                                str2 = null;
                            } else {
                                str2 = context.getPackageName();
                            }
                            str = g9.a(text, resources, str2, 0, 4);
                        }
                        agVar.setPrompt(str);
                        agVar.setInputModel(next.getInput());
                        wfVar.f23564f.add(agVar);
                        linearLayout.addView(agVar);
                    }
                } else if (cVar instanceof bg.c.b) {
                    td tdVar3 = wfVar.f23563e;
                    if (tdVar3 == null) {
                        tdVar3 = null;
                    }
                    LinearLayout linearLayout2 = tdVar3.f23327d;
                    ag agVar2 = new ag(wfVar.requireContext(), (AttributeSet) null, 0);
                    Common$LocalizedString text2 = cVar.f21558b.f21499a.getText();
                    if (text2 != null) {
                        Resources resources2 = agVar2.getResources();
                        Context context2 = agVar2.getContext();
                        if (context2 != null) {
                            str3 = context2.getPackageName();
                        }
                        str3 = g9.a(text2, resources2, str3, 0, 4);
                    }
                    agVar2.setPrompt(str3);
                    agVar2.setInputModel(cVar.f21558b.f21499a.getInput());
                    String str4 = cVar.f21558b.f21500b;
                    if (str4 != null) {
                        agVar2.setValue(str4);
                    }
                    wfVar.f23564f.add(agVar2);
                    linearLayout2.addView(agVar2);
                }
                Unit unit = Unit.f39065a;
                Object unused = d.f();
                return unit;
            }

            public final boolean equals(Object obj) {
                if (!(obj instanceof g) || !(obj instanceof m)) {
                    return false;
                }
                return Intrinsics.a(getFunctionDelegate(), ((m) obj).getFunctionDelegate());
            }

            @NotNull
            public final sk.g<?> getFunctionDelegate() {
                return new kotlin.jvm.internal.a(2, this.f23573a, wf.class, "renderInputs", "renderInputs(Lcom/plaid/internal/workflow/panes/userinput/UserInputViewModel$UserInputUiState;)V", 4);
            }

            public final int hashCode() {
                return getFunctionDelegate().hashCode();
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public d(on.f<? extends bg.c> fVar, wf wfVar, kotlin.coroutines.d<? super d> dVar) {
            super(2, dVar);
            this.f23571b = fVar;
            this.f23572c = wfVar;
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new d(this.f23571b, this.f23572c, dVar);
        }

        public Object invoke(Object obj, Object obj2) {
            m0 m0Var = (m0) obj;
            return new d(this.f23571b, this.f23572c, (kotlin.coroutines.d) obj2).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f23570a;
            if (i10 == 0) {
                u.b(obj);
                on.f<bg.c> fVar = this.f23571b;
                a aVar = new a(this.f23572c);
                this.f23570a = 1;
                if (fVar.collect(aVar, this) == f10) {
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

    @f(c = "com.plaid.internal.workflow.panes.userinput.UserInputFragment$onViewCreated$combinedFlow$1", f = "UserInputFragment.kt", l = {}, m = "invokeSuspend")
    public static final class e extends l implements n<UserInputPaneOuterClass$UserInputPane.Rendering, ae, kotlin.coroutines.d<? super bg.c>, Object> {

        /* renamed from: a  reason: collision with root package name */
        public /* synthetic */ Object f23574a;

        /* renamed from: b  reason: collision with root package name */
        public /* synthetic */ Object f23575b;

        public e(kotlin.coroutines.d<? super e> dVar) {
            super(3, dVar);
        }

        public Object invoke(Object obj, Object obj2, Object obj3) {
            e eVar = new e((kotlin.coroutines.d) obj3);
            eVar.f23574a = (UserInputPaneOuterClass$UserInputPane.Rendering) obj;
            eVar.f23575b = (ae) obj2;
            return eVar.invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object unused = d.f();
            u.b(obj);
            UserInputPaneOuterClass$UserInputPane.Rendering rendering = (UserInputPaneOuterClass$UserInputPane.Rendering) this.f23574a;
            ae aeVar = (ae) this.f23575b;
            if (rendering.getDisplayMode() == v2.USER_INPUT_PROMPT_DISPLAY_MODE_FORM_LIST) {
                return new bg.c.a(rendering, aeVar);
            }
            return new bg.c.b(rendering, aeVar);
        }
    }

    public wf() {
        super(bg.class);
    }

    public static final void b(wf wfVar, View view) {
        Common$ButtonContent common$ButtonContent;
        bg bgVar = (bg) wfVar.b();
        Pane$PaneRendering pane$PaneRendering = bgVar.f21546j;
        Common$SDKEvent common$SDKEvent = null;
        if (pane$PaneRendering == null) {
            pane$PaneRendering = null;
        }
        UserInputPaneOuterClass$UserInputPane.Rendering userInput = pane$PaneRendering.getUserInput();
        if (userInput == null) {
            common$ButtonContent = null;
        } else {
            common$ButtonContent = userInput.getSecondaryButton();
        }
        if (bgVar.a(common$ButtonContent, (Function1<? super Common$LocalAction, Boolean>) null)) {
            UserInputPaneOuterClass$UserInputPane.Actions.b bVar = bg.b.f21555c;
            UserInputPaneOuterClass$UserInputPane.Rendering.Events events = bgVar.f21547k;
            if (events != null) {
                common$SDKEvent = events.getOnSecondaryButtonTap();
            }
            bgVar.a(bVar, r.n(common$SDKEvent));
        }
    }

    public nh a(lh lhVar, xa xaVar) {
        return new bg(lhVar, xaVar);
    }

    public final boolean c() {
        List<ag> list = this.f23564f;
        ArrayList arrayList = new ArrayList();
        for (ag input : list) {
            Pair<String, String> a10 = jc.a(input.getInput());
            if (a10 != null) {
                arrayList.add(a10);
            }
        }
        Map t10 = n0.t(arrayList);
        boolean z10 = true;
        List<ag> list2 = this.f23564f;
        ArrayList<PlaidInput> arrayList2 = new ArrayList<>(s.u(list2, 10));
        for (ag input2 : list2) {
            arrayList2.add(input2.getInput());
        }
        for (PlaidInput plaidInput : arrayList2) {
            Common$LocalizedString a11 = jc.a(plaidInput, (Map<String, String>) t10);
            if (a11 != null) {
                plaidInput.setError(g9.a(a11, getResources(), requireContext().getPackageName(), R.string.plaid_client_side_validation_error));
                z10 = false;
            }
        }
        return z10;
    }

    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.plaid_user_input_fragment, viewGroup, false);
        int i10 = R.id.buttonDisclaimer;
        TextView textView = (TextView) j3.b.a(inflate, i10);
        if (textView != null) {
            i10 = R.id.header;
            TextView textView2 = (TextView) j3.b.a(inflate, i10);
            if (textView2 != null) {
                i10 = R.id.inputs;
                LinearLayout linearLayout = (LinearLayout) j3.b.a(inflate, i10);
                if (linearLayout != null) {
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
                                        i10 = R.id.user_input_content;
                                        LinearLayout linearLayout2 = (LinearLayout) j3.b.a(inflate, i10);
                                        if (linearLayout2 != null) {
                                            i10 = R.id.user_input_inputs;
                                            LinearLayout linearLayout3 = (LinearLayout) j3.b.a(inflate, i10);
                                            if (linearLayout3 != null) {
                                                LinearLayout linearLayout4 = (LinearLayout) inflate;
                                                this.f23563e = new td(linearLayout4, textView, textView2, linearLayout, plaidInstitutionHeaderItem, plaidNavigationBar, imageView, plaidPrimaryButton, plaidSecondaryButton, linearLayout2, linearLayout3);
                                                return linearLayout4;
                                            }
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
        y1 unused = k.d(w.a(this), (CoroutineContext) null, (o0) null, new c(this, (kotlin.coroutines.d<? super c>) null), 3, (Object) null);
        b0<UserInputPaneOuterClass$UserInputPane.Rendering> a10 = h.a(((bg) b()).f21544h);
        r5<ae> r5Var = ((bg) b()).f21545i;
        y1 unused2 = k.d(w.a(this), (CoroutineContext) null, (o0) null, new d(h.A(a10, new q5(r5Var.f23212a, r5Var), new e((kotlin.coroutines.d<? super e>) null)), this, (kotlin.coroutines.d<? super d>) null), 3, (Object) null);
    }

    public final void a(UserInputPaneOuterClass$UserInputPane.Rendering rendering) {
        String str;
        Common$LocalizedString title;
        String str2;
        Common$LocalizedString title2;
        String str3;
        td tdVar = null;
        if (rendering.hasInstitution()) {
            td tdVar2 = this.f23563e;
            if (tdVar2 == null) {
                tdVar2 = null;
            }
            kc.a(tdVar2.f23328e, rendering.getInstitution());
        }
        if (rendering.hasHeaderAsset()) {
            td tdVar3 = this.f23563e;
            if (tdVar3 == null) {
                tdVar3 = null;
            }
            p5.a(tdVar3.f23329f, rendering.getHeaderAsset());
        }
        if (rendering.hasHeader()) {
            td tdVar4 = this.f23563e;
            if (tdVar4 == null) {
                tdVar4 = null;
            }
            TextView textView = tdVar4.f23326c;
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
        if (rendering.hasButtonDisclaimerText()) {
            td tdVar5 = this.f23563e;
            if (tdVar5 == null) {
                tdVar5 = null;
            }
            qf.a(tdVar5.f23325b, rendering.getButtonDisclaimerText(), (Function1<? super Common$LocalAction, Unit>) new a(this));
        } else if (rendering.hasButtonDisclaimer()) {
            td tdVar6 = this.f23563e;
            if (tdVar6 == null) {
                tdVar6 = null;
            }
            qf.a(tdVar6.f23325b, rendering.getButtonDisclaimer(), (Function1<? super Common$LocalAction, Unit>) new b(this));
        }
        if (rendering.hasButton()) {
            td tdVar7 = this.f23563e;
            if (tdVar7 == null) {
                tdVar7 = null;
            }
            PlaidPrimaryButton plaidPrimaryButton = tdVar7.f23330g;
            Common$ButtonContent button = rendering.getButton();
            if (button == null || (title2 = button.getTitle()) == null) {
                str2 = null;
            } else {
                Resources resources2 = getResources();
                Context context2 = getContext();
                str2 = g9.a(title2, resources2, context2 == null ? null : context2.getPackageName(), 0, 4);
            }
            rf.a(plaidPrimaryButton, str2);
            td tdVar8 = this.f23563e;
            if (tdVar8 == null) {
                tdVar8 = null;
            }
            tdVar8.f23330g.setOnClickListener(new i0(this));
        }
        if (rendering.hasSecondaryButton()) {
            td tdVar9 = this.f23563e;
            if (tdVar9 == null) {
                tdVar9 = null;
            }
            PlaidSecondaryButton plaidSecondaryButton = tdVar9.f23331h;
            Common$ButtonContent secondaryButton = rendering.getSecondaryButton();
            if (secondaryButton == null || (title = secondaryButton.getTitle()) == null) {
                str = null;
            } else {
                Resources resources3 = getResources();
                Context context3 = getContext();
                str = g9.a(title, resources3, context3 == null ? null : context3.getPackageName(), 0, 4);
            }
            rf.a(plaidSecondaryButton, str);
            td tdVar10 = this.f23563e;
            if (tdVar10 != null) {
                tdVar = tdVar10;
            }
            tdVar.f23331h.setOnClickListener(new j0(this));
        }
    }

    public static final void a(wf wfVar, View view) {
        ae aeVar;
        if (wfVar.c()) {
            bg bgVar = (bg) wfVar.b();
            List<ag> list = wfVar.f23564f;
            ArrayList arrayList = new ArrayList(s.u(list, 10));
            for (ag response : list) {
                String response2 = response.getResponse();
                if (response2 == null) {
                    response2 = "";
                }
                arrayList.add(response2);
            }
            bgVar.getClass();
            Pane$PaneRendering pane$PaneRendering = bgVar.f21546j;
            if (pane$PaneRendering == null) {
                pane$PaneRendering = null;
            }
            UserInputPaneOuterClass$UserInputPane.Rendering userInput = pane$PaneRendering.getUserInput();
            if (bgVar.a(userInput == null ? null : userInput.getButton(), (Function1<? super Common$LocalAction, Boolean>) null)) {
                Pane$PaneRendering pane$PaneRendering2 = bgVar.f21546j;
                if (pane$PaneRendering2 == null) {
                    pane$PaneRendering2 = null;
                }
                UserInputPaneOuterClass$UserInputPane.Rendering userInput2 = pane$PaneRendering2.getUserInput();
                if ((userInput2 == null ? null : userInput2.getDisplayMode()) == v2.USER_INPUT_PROMPT_DISPLAY_MODE_FORM_LIST) {
                    int i10 = 0;
                    for (Object next : arrayList) {
                        int i11 = i10 + 1;
                        if (i10 < 0) {
                            r.t();
                        }
                        String str = (String) next;
                        List<? extends T> list2 = bgVar.f21545i.f23214c;
                        if (list2 == null) {
                            aeVar = null;
                        } else {
                            aeVar = (ae) list2.get(i10);
                        }
                        if (aeVar != null) {
                            aeVar.f21500b = str;
                        }
                        i10 = i11;
                    }
                    bgVar.c();
                    return;
                }
                bgVar.f21545i.a().f21500b = (String) z.h0(arrayList);
                if (bgVar.f21545i.b()) {
                    bgVar.f21545i.c();
                } else {
                    bgVar.c();
                }
            }
        }
    }
}
