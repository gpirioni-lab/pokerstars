package com.plaid.internal;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.lifecycle.w;
import com.plaid.core.webview.PlaidWebview;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.ButtonWithWebviewPaneOuterClass$ButtonWithWebviewPane;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$ButtonContent;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$LocalAction;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$LocalizedString;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$SDKEvent;
import com.plaid.internal.core.ui_components.PlaidNavigationBar;
import com.plaid.internal.core.ui_components.PlaidPrimaryButton;
import com.plaid.internal.core.ui_components.PlaidSecondaryButton;
import com.plaid.internal.xd;
import com.plaid.link.R;
import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.d;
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

@Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/plaid/internal/e1;", "Lcom/plaid/internal/fh;", "Lcom/plaid/internal/i1;", "Lcom/plaid/core/webview/PlaidWebview$a;", "<init>", "()V", "link-sdk_release"}, k = 1, mv = {1, 6, 0})
public final class e1 extends fh<i1> implements PlaidWebview.a {

    /* renamed from: f  reason: collision with root package name */
    public static final /* synthetic */ int f22069f = 0;

    /* renamed from: e  reason: collision with root package name */
    public nb f22070e;

    public static final class a extends t implements Function1<Common$LocalAction, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ e1 f22071a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(e1 e1Var) {
            super(1);
            this.f22071a = e1Var;
        }

        public Object invoke(Object obj) {
            e1 e1Var = this.f22071a;
            e1Var.a((Common$LocalAction) obj, (Function1<? super String, Unit>) null, (Function0<Unit>) new d1(e1Var));
            return Unit.f39065a;
        }
    }

    public static final class b extends t implements Function1<Common$LocalAction, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ e1 f22072a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(e1 e1Var) {
            super(1);
            this.f22072a = e1Var;
        }

        public Object invoke(Object obj) {
            e1 e1Var = this.f22072a;
            e1Var.a((Common$LocalAction) obj, (Function1<? super String, Unit>) null, (Function0<Unit>) new f1(e1Var));
            return Unit.f39065a;
        }
    }

    @f(c = "com.plaid.internal.workflow.panes.buttonwithwebview.ButtonWithWebviewFragment$onViewCreated$1", f = "ButtonWithWebviewFragment.kt", l = {50}, m = "invokeSuspend")
    public static final class c extends l implements Function2<m0, d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        public int f22073a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ e1 f22074b;

        public /* synthetic */ class a implements g, m {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ e1 f22075a;

            public a(e1 e1Var) {
                this.f22075a = e1Var;
            }

            public Object emit(Object obj, d dVar) {
                e1 e1Var = this.f22075a;
                int i10 = e1.f22069f;
                e1Var.a((ButtonWithWebviewPaneOuterClass$ButtonWithWebviewPane.Rendering) obj);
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
                return new kotlin.jvm.internal.a(2, this.f22075a, e1.class, "bindView", "bindView(Lcom/plaid/internal/core/protos/link/workflow/nodes/panes/ButtonWithWebviewPaneOuterClass$ButtonWithWebviewPane$Rendering;)V", 4);
            }

            public final int hashCode() {
                return getFunctionDelegate().hashCode();
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public c(e1 e1Var, d<? super c> dVar) {
            super(2, dVar);
            this.f22074b = e1Var;
        }

        @NotNull
        public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
            return new c(this.f22074b, dVar);
        }

        public Object invoke(Object obj, Object obj2) {
            m0 m0Var = (m0) obj;
            return new c(this.f22074b, (d) obj2).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f22073a;
            if (i10 == 0) {
                u.b(obj);
                e1 e1Var = this.f22074b;
                int i11 = e1.f22069f;
                b0<ButtonWithWebviewPaneOuterClass$ButtonWithWebviewPane.Rendering> a10 = h.a(((i1) e1Var.b()).f22347l);
                a aVar = new a(this.f22074b);
                this.f22073a = 1;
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

    public e1() {
        super(i1.class);
    }

    public static final void b(e1 e1Var, View view) {
        Common$ButtonContent common$ButtonContent;
        i1 i1Var = (i1) e1Var.b();
        i1Var.getClass();
        Common$SDKEvent common$SDKEvent = null;
        ButtonWithWebviewPaneOuterClass$ButtonWithWebviewPane.Rendering rendering = (ButtonWithWebviewPaneOuterClass$ButtonWithWebviewPane.Rendering) j.b((CoroutineContext) null, new j1(i1Var, (d<? super j1>) null), 1, (Object) null);
        if (rendering == null) {
            common$ButtonContent = null;
        } else {
            common$ButtonContent = rendering.getSecondaryButton();
        }
        if (i1Var.a(common$ButtonContent, (Function1<? super Common$LocalAction, Boolean>) null)) {
            ButtonWithWebviewPaneOuterClass$ButtonWithWebviewPane.Actions.b bVar = (ButtonWithWebviewPaneOuterClass$ButtonWithWebviewPane.Actions.b) i1Var.f22344i.getValue();
            ButtonWithWebviewPaneOuterClass$ButtonWithWebviewPane.Rendering.Events events = i1Var.f22349n;
            if (events != null) {
                common$SDKEvent = events.getOnSecondaryButtonTap();
            }
            i1Var.a(bVar, common$SDKEvent);
        }
    }

    public nh a(lh lhVar, xa xaVar) {
        return new i1(lhVar, xaVar);
    }

    public void a() {
    }

    public void a(ValueCallback<Uri[]> valueCallback) {
    }

    public boolean b(@NotNull String str) {
        return false;
    }

    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.plaid_button_with_webview_fragment, viewGroup, false);
        int i10 = R.id.buttonDisclaimer;
        TextView textView = (TextView) j3.b.a(inflate, i10);
        if (textView != null) {
            i10 = R.id.button_with_webview_content;
            LinearLayout linearLayout = (LinearLayout) j3.b.a(inflate, i10);
            if (linearLayout != null) {
                i10 = R.id.header;
                TextView textView2 = (TextView) j3.b.a(inflate, i10);
                if (textView2 != null) {
                    i10 = R.id.loadingProgress;
                    ProgressBar progressBar = (ProgressBar) j3.b.a(inflate, i10);
                    if (progressBar != null) {
                        i10 = R.id.plaid_header_image;
                        ImageView imageView = (ImageView) j3.b.a(inflate, i10);
                        if (imageView != null) {
                            i10 = R.id.plaid_navigation;
                            PlaidNavigationBar plaidNavigationBar = (PlaidNavigationBar) j3.b.a(inflate, i10);
                            if (plaidNavigationBar != null) {
                                i10 = R.id.plaid_webview;
                                WebView webView = (WebView) j3.b.a(inflate, i10);
                                if (webView != null) {
                                    i10 = R.id.primaryButton;
                                    PlaidPrimaryButton plaidPrimaryButton = (PlaidPrimaryButton) j3.b.a(inflate, i10);
                                    if (plaidPrimaryButton != null) {
                                        i10 = R.id.secondaryButton;
                                        PlaidSecondaryButton plaidSecondaryButton = (PlaidSecondaryButton) j3.b.a(inflate, i10);
                                        if (plaidSecondaryButton != null) {
                                            LinearLayout linearLayout2 = (LinearLayout) inflate;
                                            this.f22070e = new nb(linearLayout2, textView, linearLayout, textView2, progressBar, imageView, plaidNavigationBar, webView, plaidPrimaryButton, plaidSecondaryButton);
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
        nb nbVar = this.f22070e;
        if (nbVar == null) {
            nbVar = null;
        }
        nbVar.f22929f.setWebViewClient(new g1(this));
        y1 unused = k.d(w.a(this), (CoroutineContext) null, (o0) null, new c(this, (d<? super c>) null), 3, (Object) null);
    }

    public final void a(ButtonWithWebviewPaneOuterClass$ButtonWithWebviewPane.Rendering rendering) {
        String str;
        Common$LocalizedString title;
        String str2;
        Common$LocalizedString title2;
        String inlineHtml;
        String url;
        String str3;
        nb nbVar = null;
        if (rendering.hasHeaderAsset()) {
            nb nbVar2 = this.f22070e;
            if (nbVar2 == null) {
                nbVar2 = null;
            }
            p5.a(nbVar2.f22928e, rendering.getHeaderAsset());
        }
        if (rendering.hasHeader()) {
            nb nbVar3 = this.f22070e;
            if (nbVar3 == null) {
                nbVar3 = null;
            }
            TextView textView = nbVar3.f22926c;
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
        if (rendering.hasUrl() && rendering.hasInlineHtml()) {
            xd.a.b(xd.f23627a, "url and inline html should not both be sent down", false, 2);
        }
        if (rendering.hasUrl() && (url = rendering.getUrl()) != null) {
            nb nbVar4 = this.f22070e;
            if (nbVar4 == null) {
                nbVar4 = null;
            }
            nbVar4.f22929f.setVisibility(8);
            nb nbVar5 = this.f22070e;
            if (nbVar5 == null) {
                nbVar5 = null;
            }
            nbVar5.f22927d.setVisibility(0);
            nb nbVar6 = this.f22070e;
            if (nbVar6 == null) {
                nbVar6 = null;
            }
            nbVar6.f22929f.loadUrl(url);
        }
        if (rendering.hasInlineHtml() && (inlineHtml = rendering.getInlineHtml()) != null) {
            nb nbVar7 = this.f22070e;
            if (nbVar7 == null) {
                nbVar7 = null;
            }
            nbVar7.f22929f.loadData(inlineHtml, "text/html", WebComponentsConstants.UTF_8);
        }
        if (rendering.hasButtonDisclaimerText()) {
            nb nbVar8 = this.f22070e;
            if (nbVar8 == null) {
                nbVar8 = null;
            }
            qf.a(nbVar8.f22925b, rendering.getButtonDisclaimerText(), (Function1<? super Common$LocalAction, Unit>) new a(this));
        } else if (rendering.hasButtonDisclaimer()) {
            nb nbVar9 = this.f22070e;
            if (nbVar9 == null) {
                nbVar9 = null;
            }
            qf.a(nbVar9.f22925b, rendering.getButtonDisclaimer(), (Function1<? super Common$LocalAction, Unit>) new b(this));
        }
        if (rendering.hasButton()) {
            nb nbVar10 = this.f22070e;
            if (nbVar10 == null) {
                nbVar10 = null;
            }
            PlaidPrimaryButton plaidPrimaryButton = nbVar10.f22930g;
            Common$ButtonContent button = rendering.getButton();
            if (button == null || (title2 = button.getTitle()) == null) {
                str2 = null;
            } else {
                Resources resources2 = getResources();
                Context context2 = getContext();
                str2 = g9.a(title2, resources2, context2 == null ? null : context2.getPackageName(), 0, 4);
            }
            rf.a(plaidPrimaryButton, str2);
            nb nbVar11 = this.f22070e;
            if (nbVar11 == null) {
                nbVar11 = null;
            }
            nbVar11.f22930g.setOnClickListener(new id.g(this));
        }
        if (rendering.hasSecondaryButton()) {
            nb nbVar12 = this.f22070e;
            if (nbVar12 == null) {
                nbVar12 = null;
            }
            PlaidSecondaryButton plaidSecondaryButton = nbVar12.f22931h;
            Common$ButtonContent secondaryButton = rendering.getSecondaryButton();
            if (secondaryButton == null || (title = secondaryButton.getTitle()) == null) {
                str = null;
            } else {
                Resources resources3 = getResources();
                Context context3 = getContext();
                str = g9.a(title, resources3, context3 == null ? null : context3.getPackageName(), 0, 4);
            }
            rf.a(plaidSecondaryButton, str);
            nb nbVar13 = this.f22070e;
            if (nbVar13 != null) {
                nbVar = nbVar13;
            }
            nbVar.f22931h.setOnClickListener(new id.h(this));
        }
    }

    public static final void a(e1 e1Var, View view) {
        Common$ButtonContent common$ButtonContent;
        i1 i1Var = (i1) e1Var.b();
        i1Var.getClass();
        Common$SDKEvent common$SDKEvent = null;
        ButtonWithWebviewPaneOuterClass$ButtonWithWebviewPane.Rendering rendering = (ButtonWithWebviewPaneOuterClass$ButtonWithWebviewPane.Rendering) j.b((CoroutineContext) null, new j1(i1Var, (d<? super j1>) null), 1, (Object) null);
        if (rendering == null) {
            common$ButtonContent = null;
        } else {
            common$ButtonContent = rendering.getButton();
        }
        if (i1Var.a(common$ButtonContent, (Function1<? super Common$LocalAction, Boolean>) null)) {
            ButtonWithWebviewPaneOuterClass$ButtonWithWebviewPane.Actions.b bVar = (ButtonWithWebviewPaneOuterClass$ButtonWithWebviewPane.Actions.b) i1Var.f22343h.getValue();
            ButtonWithWebviewPaneOuterClass$ButtonWithWebviewPane.Rendering.Events events = i1Var.f22349n;
            if (events != null) {
                common$SDKEvent = events.getOnButtonTap();
            }
            i1Var.a(bVar, common$SDKEvent);
        }
    }
}
