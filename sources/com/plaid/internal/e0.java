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
import androidx.lifecycle.w;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.ButtonPaneOuterClass$ButtonPane;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$ButtonContent;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$HyperlinkContent;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$LocalAction;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$LocalizedString;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$SDKEvent;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering;
import com.plaid.internal.core.ui_components.PlaidInstitutionHeaderItem;
import com.plaid.internal.core.ui_components.PlaidNavigationBar;
import com.plaid.internal.core.ui_components.PlaidPrimaryButton;
import com.plaid.internal.core.ui_components.PlaidSecondaryButton;
import com.plaid.internal.core.ui_components.PlaidTertiaryButton;
import com.plaid.link.R;
import id.e;
import j3.b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.m;
import ln.m0;
import ln.o0;
import ln.y1;
import on.b0;
import on.g;
import on.h;
import org.jetbrains.annotations.NotNull;
import sk.i;
import sk.u;

@Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/plaid/internal/e0;", "Lcom/plaid/internal/fh;", "Lcom/plaid/internal/k0;", "<init>", "()V", "link-sdk_release"}, k = 1, mv = {1, 6, 0})
public final class e0 extends fh<k0> {

    /* renamed from: f  reason: collision with root package name */
    public static final /* synthetic */ int f22064f = 0;

    /* renamed from: e  reason: collision with root package name */
    public hb f22065e;

    @f(c = "com.plaid.internal.workflow.panes.button.ButtonFragment$onViewCreated$1", f = "ButtonFragment.kt", l = {41}, m = "invokeSuspend")
    public static final class a extends l implements Function2<m0, d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        public int f22066a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ e0 f22067b;

        /* renamed from: com.plaid.internal.e0$a$a  reason: collision with other inner class name */
        public /* synthetic */ class C0326a implements g, m {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ e0 f22068a;

            public C0326a(e0 e0Var) {
                this.f22068a = e0Var;
            }

            public Object emit(Object obj, d dVar) {
                e0 e0Var = this.f22068a;
                int i10 = e0.f22064f;
                e0Var.a((ButtonPaneOuterClass$ButtonPane.Rendering) obj);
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
                return new kotlin.jvm.internal.a(2, this.f22068a, e0.class, "bindView", "bindView(Lcom/plaid/internal/core/protos/link/workflow/nodes/panes/ButtonPaneOuterClass$ButtonPane$Rendering;)V", 4);
            }

            public final int hashCode() {
                return getFunctionDelegate().hashCode();
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(e0 e0Var, d<? super a> dVar) {
            super(2, dVar);
            this.f22067b = e0Var;
        }

        @NotNull
        public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
            return new a(this.f22067b, dVar);
        }

        public Object invoke(Object obj, Object obj2) {
            m0 m0Var = (m0) obj;
            return new a(this.f22067b, (d) obj2).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f22066a;
            if (i10 == 0) {
                u.b(obj);
                e0 e0Var = this.f22067b;
                int i11 = e0.f22064f;
                b0<ButtonPaneOuterClass$ButtonPane.Rendering> a10 = h.a(((k0) e0Var.b()).f22603h);
                C0326a aVar = new C0326a(this.f22067b);
                this.f22066a = 1;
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

    public e0() {
        super(k0.class);
    }

    public static final void b(e0 e0Var, View view) {
        Common$ButtonContent common$ButtonContent;
        k0 k0Var = (k0) e0Var.b();
        Pane$PaneRendering pane$PaneRendering = k0Var.f22608m;
        Common$SDKEvent common$SDKEvent = null;
        if (pane$PaneRendering == null) {
            pane$PaneRendering = null;
        }
        ButtonPaneOuterClass$ButtonPane.Rendering button = pane$PaneRendering.getButton();
        if (button == null) {
            common$ButtonContent = null;
        } else {
            common$ButtonContent = button.getSecondaryButton();
        }
        if (k0Var.a(common$ButtonContent, (Function1<? super Common$LocalAction, Boolean>) null)) {
            ButtonPaneOuterClass$ButtonPane.Actions.b bVar = (ButtonPaneOuterClass$ButtonPane.Actions.b) k0Var.f22605j.getValue();
            ButtonPaneOuterClass$ButtonPane.Rendering.Events events = k0Var.f22609n;
            if (events != null) {
                common$SDKEvent = events.getOnSecondaryButtonTap();
            }
            k0Var.a(bVar, common$SDKEvent);
        }
    }

    public static final void c(e0 e0Var, View view) {
        Common$ButtonContent common$ButtonContent;
        k0 k0Var = (k0) e0Var.b();
        Pane$PaneRendering pane$PaneRendering = k0Var.f22608m;
        Common$SDKEvent common$SDKEvent = null;
        if (pane$PaneRendering == null) {
            pane$PaneRendering = null;
        }
        ButtonPaneOuterClass$ButtonPane.Rendering button = pane$PaneRendering.getButton();
        if (button == null) {
            common$ButtonContent = null;
        } else {
            common$ButtonContent = button.getTertiaryButton();
        }
        if (k0Var.a(common$ButtonContent, (Function1<? super Common$LocalAction, Boolean>) null)) {
            ButtonPaneOuterClass$ButtonPane.Actions.b bVar = (ButtonPaneOuterClass$ButtonPane.Actions.b) k0Var.f22606k.getValue();
            ButtonPaneOuterClass$ButtonPane.Rendering.Events events = k0Var.f22609n;
            if (events != null) {
                common$SDKEvent = events.getOnTertiaryButtonTap();
            }
            k0Var.a(bVar, common$SDKEvent);
        }
    }

    public nh a(lh lhVar, xa xaVar) {
        return new k0(lhVar, xaVar);
    }

    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.plaid_button_fragment, viewGroup, false);
        int i10 = R.id.button_content;
        LinearLayout linearLayout = (LinearLayout) b.a(inflate, i10);
        if (linearLayout != null) {
            i10 = R.id.buttonDisclaimer;
            TextView textView = (TextView) b.a(inflate, i10);
            if (textView != null) {
                i10 = R.id.content;
                TextView textView2 = (TextView) b.a(inflate, i10);
                if (textView2 != null) {
                    i10 = R.id.header;
                    TextView textView3 = (TextView) b.a(inflate, i10);
                    if (textView3 != null) {
                        i10 = R.id.headerAssetCaption;
                        TextView textView4 = (TextView) b.a(inflate, i10);
                        if (textView4 != null) {
                            i10 = R.id.plaid_institution;
                            PlaidInstitutionHeaderItem plaidInstitutionHeaderItem = (PlaidInstitutionHeaderItem) b.a(inflate, i10);
                            if (plaidInstitutionHeaderItem != null) {
                                i10 = R.id.plaid_navigation;
                                PlaidNavigationBar plaidNavigationBar = (PlaidNavigationBar) b.a(inflate, i10);
                                if (plaidNavigationBar != null) {
                                    i10 = R.id.primaryButton;
                                    PlaidPrimaryButton plaidPrimaryButton = (PlaidPrimaryButton) b.a(inflate, i10);
                                    if (plaidPrimaryButton != null) {
                                        i10 = R.id.rendered_asset;
                                        ImageView imageView = (ImageView) b.a(inflate, i10);
                                        if (imageView != null) {
                                            i10 = R.id.secondaryButton;
                                            PlaidSecondaryButton plaidSecondaryButton = (PlaidSecondaryButton) b.a(inflate, i10);
                                            if (plaidSecondaryButton != null) {
                                                i10 = R.id.tertiaryButton;
                                                PlaidTertiaryButton plaidTertiaryButton = (PlaidTertiaryButton) b.a(inflate, i10);
                                                if (plaidTertiaryButton != null) {
                                                    LinearLayout linearLayout2 = (LinearLayout) inflate;
                                                    this.f22065e = new hb(linearLayout2, linearLayout, textView, textView2, textView3, textView4, plaidInstitutionHeaderItem, plaidNavigationBar, plaidPrimaryButton, imageView, plaidSecondaryButton, plaidTertiaryButton);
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
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i10)));
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        y1 unused = k.d(w.a(this), (CoroutineContext) null, (o0) null, new a(this, (d<? super a>) null), 3, (Object) null);
    }

    public final void a(ButtonPaneOuterClass$ButtonPane.Rendering rendering) {
        String str;
        String str2;
        Common$LocalizedString title;
        String str3;
        Common$LocalizedString title2;
        Common$LocalizedString title3;
        String str4;
        Common$LocalizedString text;
        String str5;
        String str6;
        String str7;
        hb hbVar = null;
        if (rendering.hasInstitution()) {
            hb hbVar2 = this.f22065e;
            if (hbVar2 == null) {
                hbVar2 = null;
            }
            kc.a(hbVar2.f22259f, rendering.getInstitution());
        }
        if (rendering.hasHeaderAsset()) {
            hb hbVar3 = this.f22065e;
            if (hbVar3 == null) {
                hbVar3 = null;
            }
            p5.a(hbVar3.f22261h, rendering.getHeaderAsset());
        }
        if (rendering.hasHeaderAssetCaption()) {
            hb hbVar4 = this.f22065e;
            if (hbVar4 == null) {
                hbVar4 = null;
            }
            TextView textView = hbVar4.f22258e;
            Common$LocalizedString headerAssetCaption = rendering.getHeaderAssetCaption();
            if (headerAssetCaption == null) {
                str7 = null;
            } else {
                Resources resources = getResources();
                Context context = getContext();
                str7 = g9.a(headerAssetCaption, resources, context == null ? null : context.getPackageName(), 0, 4);
            }
            rf.a(textView, str7);
        }
        if (rendering.hasHeader()) {
            hb hbVar5 = this.f22065e;
            if (hbVar5 == null) {
                hbVar5 = null;
            }
            TextView textView2 = hbVar5.f22257d;
            Common$LocalizedString header = rendering.getHeader();
            if (header == null) {
                str6 = null;
            } else {
                Resources resources2 = getResources();
                Context context2 = getContext();
                str6 = g9.a(header, resources2, context2 == null ? null : context2.getPackageName(), 0, 4);
            }
            rf.a(textView2, str6);
        }
        if (rendering.hasContent()) {
            hb hbVar6 = this.f22065e;
            if (hbVar6 == null) {
                hbVar6 = null;
            }
            TextView textView3 = hbVar6.f22256c;
            Common$LocalizedString content = rendering.getContent();
            if (content == null) {
                str5 = null;
            } else {
                Resources resources3 = getResources();
                Context context3 = getContext();
                str5 = g9.a(content, resources3, context3 == null ? null : context3.getPackageName(), 0, 4);
            }
            rf.a(textView3, str5);
        }
        if (rendering.hasButtonDisclaimer()) {
            hb hbVar7 = this.f22065e;
            if (hbVar7 == null) {
                hbVar7 = null;
            }
            TextView textView4 = hbVar7.f22255b;
            Common$HyperlinkContent buttonDisclaimer = rendering.getButtonDisclaimer();
            if (buttonDisclaimer == null || (text = buttonDisclaimer.getText()) == null) {
                str4 = null;
            } else {
                Resources resources4 = getResources();
                Context context4 = getContext();
                str4 = g9.a(text, resources4, context4 == null ? null : context4.getPackageName(), 0, 4);
            }
            rf.a(textView4, str4);
        } else if (rendering.hasButtonDisclaimerText()) {
            hb hbVar8 = this.f22065e;
            if (hbVar8 == null) {
                hbVar8 = null;
            }
            TextView textView5 = hbVar8.f22255b;
            Common$LocalizedString localizedString = rendering.getButtonDisclaimerText().getLocalizedString();
            Resources resources5 = getResources();
            Context context5 = getContext();
            rf.a(textView5, g9.a(localizedString, resources5, context5 == null ? null : context5.getPackageName(), 0, 4));
        }
        hb hbVar9 = this.f22065e;
        if (hbVar9 == null) {
            hbVar9 = null;
        }
        PlaidPrimaryButton plaidPrimaryButton = hbVar9.f22260g;
        Common$ButtonContent button = rendering.getButton();
        if (button == null || (title3 = button.getTitle()) == null) {
            str = null;
        } else {
            Resources resources6 = getResources();
            Context context6 = getContext();
            str = g9.a(title3, resources6, context6 == null ? null : context6.getPackageName(), 0, 4);
        }
        rf.a(plaidPrimaryButton, str);
        hb hbVar10 = this.f22065e;
        if (hbVar10 == null) {
            hbVar10 = null;
        }
        hbVar10.f22260g.setOnClickListener(new id.d(this));
        if (rendering.hasSecondaryButton()) {
            hb hbVar11 = this.f22065e;
            if (hbVar11 == null) {
                hbVar11 = null;
            }
            PlaidSecondaryButton plaidSecondaryButton = hbVar11.f22262i;
            Common$ButtonContent secondaryButton = rendering.getSecondaryButton();
            if (secondaryButton == null || (title2 = secondaryButton.getTitle()) == null) {
                str3 = null;
            } else {
                Resources resources7 = getResources();
                Context context7 = getContext();
                str3 = g9.a(title2, resources7, context7 == null ? null : context7.getPackageName(), 0, 4);
            }
            rf.a(plaidSecondaryButton, str3);
            hb hbVar12 = this.f22065e;
            if (hbVar12 == null) {
                hbVar12 = null;
            }
            hbVar12.f22262i.setOnClickListener(new e(this));
        }
        if (rendering.hasTertiaryButton()) {
            hb hbVar13 = this.f22065e;
            if (hbVar13 == null) {
                hbVar13 = null;
            }
            PlaidTertiaryButton plaidTertiaryButton = hbVar13.f22263j;
            Common$ButtonContent tertiaryButton = rendering.getTertiaryButton();
            if (tertiaryButton == null || (title = tertiaryButton.getTitle()) == null) {
                str2 = null;
            } else {
                Resources resources8 = getResources();
                Context context8 = getContext();
                str2 = g9.a(title, resources8, context8 == null ? null : context8.getPackageName(), 0, 4);
            }
            rf.a(plaidTertiaryButton, str2);
            hb hbVar14 = this.f22065e;
            if (hbVar14 != null) {
                hbVar = hbVar14;
            }
            hbVar.f22263j.setOnClickListener(new id.f(this));
        }
    }

    public static final void a(e0 e0Var, View view) {
        k0 k0Var = (k0) e0Var.b();
        Pane$PaneRendering pane$PaneRendering = k0Var.f22608m;
        Common$SDKEvent common$SDKEvent = null;
        if (pane$PaneRendering == null) {
            pane$PaneRendering = null;
        }
        ButtonPaneOuterClass$ButtonPane.Rendering button = pane$PaneRendering.getButton();
        if (k0Var.a(button == null ? null : button.getButton(), (Function1<? super Common$LocalAction, Boolean>) null)) {
            ButtonPaneOuterClass$ButtonPane.Actions.b bVar = (ButtonPaneOuterClass$ButtonPane.Actions.b) k0Var.f22604i.getValue();
            ButtonPaneOuterClass$ButtonPane.Rendering.Events events = k0Var.f22609n;
            if (events != null) {
                common$SDKEvent = events.getOnButtonTap();
            }
            k0Var.a(bVar, common$SDKEvent);
        }
    }
}
