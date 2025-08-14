package com.plaid.internal;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.Html;
import android.text.SpannableStringBuilder;
import android.text.method.LinkMovementMethod;
import android.text.style.URLSpan;
import android.view.View;
import android.view.animation.AnimationUtils;
import android.widget.TextView;
import androidx.lifecycle.w;
import androidx.recyclerview.widget.RecyclerView;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$AttributedLocalizedString;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$ButtonContent;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$LocalAction;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$LocalizedString;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$RenderedAssetAppearance;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$SDKEvent;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.ConsentPaneOuterClass$ConsentPane;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering;
import com.plaid.internal.core.ui_components.PlaidNavigationBar;
import com.plaid.internal.core.ui_components.PlaidPrimaryButton;
import com.plaid.internal.core.ui_components.PlaidSecondaryButton;
import com.plaid.internal.xd;
import com.plaid.link.R;
import id.j;
import id.k;
import java.util.List;
import kotlin.Metadata;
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

@Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/plaid/internal/f3;", "Lcom/plaid/internal/fh;", "Lcom/plaid/internal/j3;", "<init>", "()V", "link-sdk_release"}, k = 1, mv = {1, 6, 0})
public final class f3 extends fh<j3> {

    /* renamed from: g  reason: collision with root package name */
    public static final /* synthetic */ int f22120g = 0;

    /* renamed from: e  reason: collision with root package name */
    public xb f22121e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public final cf f22122f = new cf();

    public static final class a extends t implements Function1<Object, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ f3 f22123a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(f3 f3Var) {
            super(1);
            this.f22123a = f3Var;
        }

        public Object invoke(Object obj) {
            Common$SDKEvent common$SDKEvent;
            f3 f3Var = this.f22123a;
            int i10 = f3.f22120g;
            j3 j3Var = (j3) f3Var.b();
            if (obj != null) {
                ConsentPaneOuterClass$ConsentPane.Actions actions = (ConsentPaneOuterClass$ConsentPane.Actions) obj;
                j3Var.getClass();
                ConsentPaneOuterClass$ConsentPane.Rendering.Events events = j3Var.f22416n;
                if (events == null) {
                    common$SDKEvent = null;
                } else {
                    common$SDKEvent = events.getOnSecondaryDisclaimerButtonTap();
                }
                j3Var.a(actions, common$SDKEvent);
                return Unit.f39065a;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.plaid.internal.core.protos.link.workflow.nodes.panes.ConsentPaneOuterClass.ConsentPane.Actions");
        }
    }

    public static final class b extends t implements Function1<Common$LocalAction, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ f3 f22124a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(f3 f3Var) {
            super(1);
            this.f22124a = f3Var;
        }

        public Object invoke(Object obj) {
            f3 f3Var = this.f22124a;
            f3Var.a((Common$LocalAction) obj, (Function1<? super String, Unit>) null, (Function0<Unit>) new g3(f3Var));
            return Unit.f39065a;
        }
    }

    public static final class c extends t implements Function1<Common$LocalAction, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ f3 f22125a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public c(f3 f3Var) {
            super(1);
            this.f22125a = f3Var;
        }

        public Object invoke(Object obj) {
            f3 f3Var = this.f22125a;
            f3Var.a((Common$LocalAction) obj, (Function1<? super String, Unit>) null, (Function0<Unit>) new h3(f3Var));
            return Unit.f39065a;
        }
    }

    @f(c = "com.plaid.internal.workflow.panes.consent.ConsentFragment$onViewCreated$1", f = "ConsentFragment.kt", l = {48}, m = "invokeSuspend")
    public static final class d extends l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        public int f22126a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ f3 f22127b;

        public /* synthetic */ class a implements g, m {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ f3 f22128a;

            public a(f3 f3Var) {
                this.f22128a = f3Var;
            }

            public Object emit(Object obj, kotlin.coroutines.d dVar) {
                f3 f3Var = this.f22128a;
                int i10 = f3.f22120g;
                f3Var.a((ConsentPaneOuterClass$ConsentPane.Rendering) obj);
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
                return new kotlin.jvm.internal.a(2, this.f22128a, f3.class, "bindView", "bindView(Lcom/plaid/internal/core/protos/link/workflow/nodes/panes/ConsentPaneOuterClass$ConsentPane$Rendering;)V", 4);
            }

            public final int hashCode() {
                return getFunctionDelegate().hashCode();
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public d(f3 f3Var, kotlin.coroutines.d<? super d> dVar) {
            super(2, dVar);
            this.f22127b = f3Var;
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new d(this.f22127b, dVar);
        }

        public Object invoke(Object obj, Object obj2) {
            m0 m0Var = (m0) obj;
            return new d(this.f22127b, (kotlin.coroutines.d) obj2).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f22126a;
            if (i10 == 0) {
                u.b(obj);
                f3 f3Var = this.f22127b;
                int i11 = f3.f22120g;
                b0<ConsentPaneOuterClass$ConsentPane.Rendering> a10 = h.a(((j3) f3Var.b()).f22410h);
                a aVar = new a(this.f22127b);
                this.f22126a = 1;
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

    public f3() {
        super(j3.class);
    }

    public static final void b(f3 f3Var, View view) {
        Common$ButtonContent common$ButtonContent;
        j3 j3Var = (j3) f3Var.b();
        Pane$PaneRendering pane$PaneRendering = j3Var.f22415m;
        Common$SDKEvent common$SDKEvent = null;
        if (pane$PaneRendering == null) {
            pane$PaneRendering = null;
        }
        ConsentPaneOuterClass$ConsentPane.Rendering consent = pane$PaneRendering.getConsent();
        if (consent == null) {
            common$ButtonContent = null;
        } else {
            common$ButtonContent = consent.getSecondaryButton();
        }
        if (j3Var.a(common$ButtonContent, (Function1<? super Common$LocalAction, Boolean>) null)) {
            ConsentPaneOuterClass$ConsentPane.Actions.b bVar = (ConsentPaneOuterClass$ConsentPane.Actions.b) j3Var.f22413k.getValue();
            ConsentPaneOuterClass$ConsentPane.Rendering.Events events = j3Var.f22416n;
            if (events != null) {
                common$SDKEvent = events.getOnSecondaryButtonTap();
            }
            j3Var.a(bVar, common$SDKEvent);
        }
    }

    public nh a(lh lhVar, xa xaVar) {
        return new j3(lhVar, xaVar);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0028, code lost:
        r12 = com.plaid.link.R.id.plaid_divider;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public android.view.View onCreateView(@org.jetbrains.annotations.NotNull android.view.LayoutInflater r11, android.view.ViewGroup r12, android.os.Bundle r13) {
        /*
            r10 = this;
            int r13 = com.plaid.link.R.layout.plaid_consent_fragment
            r0 = 0
            android.view.View r11 = r11.inflate(r13, r12, r0)
            int r12 = com.plaid.link.R.id.continueDisclaimer
            android.view.View r13 = j3.b.a(r11, r12)
            r2 = r13
            android.widget.TextView r2 = (android.widget.TextView) r2
            if (r2 == 0) goto L_0x0068
            int r12 = com.plaid.link.R.id.header
            android.view.View r13 = j3.b.a(r11, r12)
            r3 = r13
            android.widget.TextView r3 = (android.widget.TextView) r3
            if (r3 == 0) goto L_0x0068
            int r12 = com.plaid.link.R.id.logo
            android.view.View r13 = j3.b.a(r11, r12)
            r4 = r13
            android.widget.ImageView r4 = (android.widget.ImageView) r4
            if (r4 == 0) goto L_0x0068
            int r12 = com.plaid.link.R.id.plaid_divider
            android.view.View r5 = j3.b.a(r11, r12)
            if (r5 == 0) goto L_0x0068
            int r12 = com.plaid.link.R.id.plaid_navigation
            android.view.View r13 = j3.b.a(r11, r12)
            r6 = r13
            com.plaid.internal.core.ui_components.PlaidNavigationBar r6 = (com.plaid.internal.core.ui_components.PlaidNavigationBar) r6
            if (r6 == 0) goto L_0x0068
            int r12 = com.plaid.link.R.id.primaryButton
            android.view.View r13 = j3.b.a(r11, r12)
            r7 = r13
            com.plaid.internal.core.ui_components.PlaidPrimaryButton r7 = (com.plaid.internal.core.ui_components.PlaidPrimaryButton) r7
            if (r7 == 0) goto L_0x0068
            int r12 = com.plaid.link.R.id.secondaryButton
            android.view.View r13 = j3.b.a(r11, r12)
            r8 = r13
            com.plaid.internal.core.ui_components.PlaidSecondaryButton r8 = (com.plaid.internal.core.ui_components.PlaidSecondaryButton) r8
            if (r8 == 0) goto L_0x0068
            int r12 = com.plaid.link.R.id.sellingPointsSection
            android.view.View r13 = j3.b.a(r11, r12)
            r9 = r13
            androidx.recyclerview.widget.RecyclerView r9 = (androidx.recyclerview.widget.RecyclerView) r9
            if (r9 == 0) goto L_0x0068
            com.plaid.internal.xb r12 = new com.plaid.internal.xb
            android.widget.LinearLayout r11 = (android.widget.LinearLayout) r11
            r0 = r12
            r1 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            r10.f22121e = r12
            return r11
        L_0x0068:
            android.content.res.Resources r11 = r11.getResources()
            java.lang.String r11 = r11.getResourceName(r12)
            java.lang.NullPointerException r12 = new java.lang.NullPointerException
            java.lang.String r13 = "Missing required view with ID: "
            java.lang.String r11 = r13.concat(r11)
            r12.<init>(r11)
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.plaid.internal.f3.onCreateView(android.view.LayoutInflater, android.view.ViewGroup, android.os.Bundle):android.view.View");
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        xb xbVar = null;
        y1 unused = k.d(w.a(this), (CoroutineContext) null, (o0) null, new d(this, (kotlin.coroutines.d<? super d>) null), 3, (Object) null);
        xb xbVar2 = this.f22121e;
        if (xbVar2 != null) {
            xbVar = xbVar2;
        }
        RecyclerView recyclerView = xbVar.f23622h;
        recyclerView.setLayoutAnimation(AnimationUtils.loadLayoutAnimation(recyclerView.getContext(), R.anim.plaid_layout_animation_cascade_down));
        recyclerView.addItemDecoration(new rd((int) recyclerView.getResources().getDimension(R.dimen.plaid_space_2x)));
        recyclerView.setAdapter(this.f22122f);
    }

    public final void a(ConsentPaneOuterClass$ConsentPane.Rendering rendering) {
        String str;
        Common$RenderedAssetAppearance common$RenderedAssetAppearance;
        String str2;
        Common$LocalizedString title;
        String str3;
        Common$LocalizedString title2;
        Common$AttributedLocalizedString common$AttributedLocalizedString;
        String str4;
        Common$LocalizedString localizedString;
        View view = getView();
        PlaidNavigationBar plaidNavigationBar = view == null ? null : (PlaidNavigationBar) view.findViewById(R.id.plaid_navigation);
        if (plaidNavigationBar != null) {
            plaidNavigationBar.f21989c.setVisibility(0);
            plaidNavigationBar.f21988b.setVisibility(8);
        }
        xb xbVar = this.f22121e;
        if (xbVar == null) {
            xbVar = null;
        }
        TextView textView = xbVar.f23617c;
        Common$LocalizedString header = rendering.getHeader();
        if (header == null) {
            str = null;
        } else {
            Resources resources = getResources();
            Context context = getContext();
            str = g9.a(header, resources, context == null ? null : context.getPackageName(), 0, 4);
        }
        rf.a(textView, str);
        if (rendering.hasPlaidBrandedAsset()) {
            common$RenderedAssetAppearance = rendering.getPlaidBrandedAsset();
        } else {
            common$RenderedAssetAppearance = rendering.hasHeaderAsset() ? rendering.getHeaderAsset() : null;
        }
        if (common$RenderedAssetAppearance != null) {
            xb xbVar2 = this.f22121e;
            if (xbVar2 == null) {
                xbVar2 = null;
            }
            p5.a(xbVar2.f23618d, common$RenderedAssetAppearance);
        }
        if (common$RenderedAssetAppearance == null && rendering.hasCoBrandedAsset()) {
            xd.a.b(xd.f23627a, "was only sent cobranded asset but SDK can not render this", false, 2);
        }
        cf cfVar = this.f22122f;
        List<ConsentPaneOuterClass$ConsentPane.Rendering.Section> sectionsList = rendering.getSectionsList();
        cfVar.getClass();
        cfVar.f21633a.clear();
        cfVar.f21633a.addAll(sectionsList);
        cfVar.notifyDataSetChanged();
        xb xbVar3 = this.f22121e;
        if (xbVar3 == null) {
            xbVar3 = null;
        }
        xbVar3.f23622h.scheduleLayoutAnimation();
        xb xbVar4 = this.f22121e;
        if (xbVar4 == null) {
            xbVar4 = null;
        }
        xbVar4.f23619e.setVisibility(rendering.getShowActionDividerLine() ? 0 : 8);
        if (rendering.hasButtonDisclaimerText()) {
            xb xbVar5 = this.f22121e;
            if (xbVar5 == null) {
                xbVar5 = null;
            }
            TextView textView2 = xbVar5.f23616b;
            ConsentPaneOuterClass$ConsentPane.DisclaimerText buttonDisclaimerText = rendering.getButtonDisclaimerText();
            a aVar = new a(this);
            b bVar = new b(this);
            if (buttonDisclaimerText == null) {
                common$AttributedLocalizedString = null;
            } else {
                common$AttributedLocalizedString = buttonDisclaimerText.getAttributedText();
            }
            if (common$AttributedLocalizedString == null || (localizedString = common$AttributedLocalizedString.getLocalizedString()) == null) {
                str4 = null;
            } else {
                Resources resources2 = textView2.getResources();
                Context context2 = textView2.getContext();
                str4 = g9.a(localizedString, resources2, context2 == null ? null : context2.getPackageName(), 0, 4);
            }
            if (str4 == null || str4.length() == 0) {
                textView2.setText((CharSequence) null);
                textView2.setVisibility(8);
            } else {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(Html.fromHtml(str4));
                Object[] spans = spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), URLSpan.class);
                int length = spans.length;
                int i10 = 0;
                while (i10 < length) {
                    Object obj = spans[i10];
                    i10++;
                    URLSpan uRLSpan = (URLSpan) obj;
                    ConsentPaneOuterClass$ConsentPane.Actions actions = buttonDisclaimerText.getAdditionalActions().get(uRLSpan.getURL());
                    if (actions != null) {
                        spannableStringBuilder.setSpan(new w1(aVar, actions), spannableStringBuilder.getSpanStart(uRLSpan), spannableStringBuilder.getSpanEnd(uRLSpan), 18);
                        spannableStringBuilder.removeSpan(uRLSpan);
                    }
                    Common$LocalAction common$LocalAction = common$AttributedLocalizedString.getActions().get(uRLSpan.getURL());
                    if (common$LocalAction != null) {
                        spannableStringBuilder.setSpan(new y8(bVar, common$LocalAction), spannableStringBuilder.getSpanStart(uRLSpan), spannableStringBuilder.getSpanEnd(uRLSpan), 18);
                        spannableStringBuilder.removeSpan(uRLSpan);
                    }
                }
                textView2.setVisibility(0);
                textView2.setText(spannableStringBuilder);
                textView2.setMovementMethod(LinkMovementMethod.getInstance());
            }
        } else if (rendering.hasButtonDisclaimer()) {
            xb xbVar6 = this.f22121e;
            if (xbVar6 == null) {
                xbVar6 = null;
            }
            qf.a(xbVar6.f23616b, rendering.getButtonDisclaimer(), (Function1<? super Common$LocalAction, Unit>) new c(this));
        }
        if (rendering.hasButton()) {
            xb xbVar7 = this.f22121e;
            if (xbVar7 == null) {
                xbVar7 = null;
            }
            PlaidPrimaryButton plaidPrimaryButton = xbVar7.f23620f;
            Common$ButtonContent button = rendering.getButton();
            if (button == null || (title2 = button.getTitle()) == null) {
                str3 = null;
            } else {
                Resources resources3 = getResources();
                Context context3 = getContext();
                str3 = g9.a(title2, resources3, context3 == null ? null : context3.getPackageName(), 0, 4);
            }
            rf.a(plaidPrimaryButton, str3);
            xb xbVar8 = this.f22121e;
            if (xbVar8 == null) {
                xbVar8 = null;
            }
            xbVar8.f23620f.setOnClickListener(new j(this));
        }
        if (rendering.hasSecondaryButton()) {
            xb xbVar9 = this.f22121e;
            if (xbVar9 == null) {
                xbVar9 = null;
            }
            PlaidSecondaryButton plaidSecondaryButton = xbVar9.f23621g;
            Common$ButtonContent secondaryButton = rendering.getSecondaryButton();
            if (secondaryButton == null || (title = secondaryButton.getTitle()) == null) {
                str2 = null;
            } else {
                Resources resources4 = getResources();
                Context context4 = getContext();
                str2 = g9.a(title, resources4, context4 == null ? null : context4.getPackageName(), 0, 4);
            }
            rf.a(plaidSecondaryButton, str2);
            xb xbVar10 = this.f22121e;
            (xbVar10 == null ? null : xbVar10).f23621g.setOnClickListener(new k(this));
        }
    }

    public static final void a(f3 f3Var, View view) {
        j3 j3Var = (j3) f3Var.b();
        ConsentPaneOuterClass$ConsentPane.Actions.b bVar = (ConsentPaneOuterClass$ConsentPane.Actions.b) j3Var.f22411i.getValue();
        ConsentPaneOuterClass$ConsentPane.Rendering.Events events = j3Var.f22416n;
        j3Var.a(bVar, events == null ? null : events.getOnButtonTap());
    }
}
