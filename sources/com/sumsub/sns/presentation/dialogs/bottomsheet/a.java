package com.sumsub.sns.presentation.dialogs.bottomsheet;

import android.os.Bundle;
import android.view.View;
import android.webkit.WebView;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.x0;
import androidx.lifecycle.a1;
import androidx.lifecycle.b1;
import androidx.lifecycle.u0;
import androidx.lifecycle.x0;
import androidx.lifecycle.y0;
import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import com.sumsub.internal.R$id;
import com.sumsub.internal.R$layout;
import com.sumsub.sns.core.common.ExtensionsKt;
import com.sumsub.sns.core.common.h;
import com.sumsub.sns.core.common.s;
import com.sumsub.sns.core.presentation.BaseFragment;
import com.sumsub.sns.core.presentation.base.SNSViewModel;
import com.sumsub.sns.core.presentation.helper.ThemeHelper;
import com.sumsub.sns.core.theme.SNSMetricElement;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;
import sk.m;

@Metadata(bv = {}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\u0018\u0000 \u00132\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0012\u0010\u0010J\b\u0010\u0005\u001a\u00020\u0004H\u0014J\u001a\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016R!\u0010\u0011\u001a\u00020\u00038TX\u0002¢\u0006\u0012\n\u0004\b\f\u0010\r\u0012\u0004\b\u000f\u0010\u0010\u001a\u0004\b\f\u0010\u000e¨\u0006\u0014"}, d2 = {"Lcom/sumsub/sns/presentation/dialogs/bottomsheet/a;", "Lcom/sumsub/sns/core/presentation/BaseFragment;", "Lcom/sumsub/sns/core/presentation/base/SNSViewModel$SNSViewModelState;", "Lcom/sumsub/sns/presentation/dialogs/bottomsheet/b;", "", "getLayoutId", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "", "onViewCreated", "a", "Lsk/m;", "()Lcom/sumsub/sns/presentation/dialogs/bottomsheet/b;", "getViewModel$annotations", "()V", "viewModel", "<init>", "b", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
public final class a extends BaseFragment<SNSViewModel.SNSViewModelState, b> {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final C0598a f35218b = new C0598a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final m f35219a = x0.c(this, n0.b(b.class), new d(new c(this)), new x0.a(this), new e(this));

    @Metadata(bv = {}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\u0006\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\b\u0010\u0007¨\u0006\u000b"}, d2 = {"Lcom/sumsub/sns/presentation/dialogs/bottomsheet/a$a;", "", "", "data", "Lcom/sumsub/sns/presentation/dialogs/bottomsheet/a;", "a", "ARGS_DATA", "Ljava/lang/String;", "TAG", "<init>", "()V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    /* renamed from: com.sumsub.sns.presentation.dialogs.bottomsheet.a$a  reason: collision with other inner class name */
    public static final class C0598a {
        private C0598a() {
        }

        public /* synthetic */ C0598a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final a a(@NotNull String str) {
            a aVar = new a();
            Bundle bundle = new Bundle();
            bundle.putString("ARGS_DATA", str);
            aVar.setArguments(bundle);
            return aVar;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "url", "", "a", "(Ljava/lang/String;)V"}, k = 3, mv = {1, 7, 1})
    static final class b extends t implements Function1<String, Unit> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a f35220a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(a aVar) {
            super(1);
            this.f35220a = aVar;
        }

        public final void a(@NotNull String str) {
            this.f35220a.getViewModel().onLinkClicked(str);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((String) obj);
            return Unit.f39065a;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/u0;", "VM", "Landroidx/fragment/app/Fragment;", "a", "()Landroidx/fragment/app/Fragment;"}, k = 3, mv = {1, 7, 1})
    public static final class c extends t implements Function0<Fragment> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Fragment f35221a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public c(Fragment fragment) {
            super(0);
            this.f35221a = fragment;
        }

        @NotNull
        /* renamed from: a */
        public final Fragment invoke() {
            return this.f35221a;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/u0;", "VM", "Landroidx/lifecycle/a1;", "a", "()Landroidx/lifecycle/a1;"}, k = 3, mv = {1, 7, 1})
    public static final class d extends t implements Function0<a1> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Function0 f35222a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public d(Function0 function0) {
            super(0);
            this.f35222a = function0;
        }

        @NotNull
        /* renamed from: a */
        public final a1 invoke() {
            return ((b1) this.f35222a.invoke()).getViewModelStore();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/lifecycle/x0$b;", "a", "()Landroidx/lifecycle/x0$b;"}, k = 3, mv = {1, 7, 1})
    static final class e extends t implements Function0<x0.b> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a f35223a;

        @Metadata(bv = {}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J'\u0010\u0006\u001a\u00028\u0000\"\b\b\u0000\u0010\u0003*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"com/sumsub/sns/presentation/dialogs/bottomsheet/a$e$a", "Landroidx/lifecycle/x0$b;", "Landroidx/lifecycle/u0;", "T", "Ljava/lang/Class;", "modelClass", "create", "(Ljava/lang/Class;)Landroidx/lifecycle/u0;", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
        /* renamed from: com.sumsub.sns.presentation.dialogs.bottomsheet.a$e$a  reason: collision with other inner class name */
        public static final class C0599a implements x0.b {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ a f35224a;

            C0599a(a aVar) {
                this.f35224a = aVar;
            }

            @NotNull
            public <T extends u0> T create(@NotNull Class<T> cls) {
                return new b(this.f35224a.getServiceLocator().k(), this.f35224a.getServiceLocator().m());
            }

            public /* synthetic */ u0 create(Class cls, o2.a aVar) {
                return y0.b(this, cls, aVar);
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        e(a aVar) {
            super(0);
            this.f35223a = aVar;
        }

        @NotNull
        /* renamed from: a */
        public final x0.b invoke() {
            return new C0599a(this.f35223a);
        }
    }

    /* access modifiers changed from: protected */
    public int getLayoutId() {
        return R$layout.sns_fragment_terms_and_conditions;
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        Float metricDimension;
        String string;
        super.onViewCreated(view, bundle);
        TextView textView = (TextView) view.findViewById(R$id.sns_text);
        WebView webView = (WebView) view.findViewById(R$id.sns_webview);
        NestedScrollView nestedScrollView = (NestedScrollView) view.findViewById(R$id.sns_content);
        NestedScrollView nestedScrollView2 = (NestedScrollView) view.findViewById(R$id.sns_web_content);
        Bundle arguments = getArguments();
        if (!(arguments == null || (string = arguments.getString("ARGS_DATA")) == null)) {
            if (s.a(string)) {
                nestedScrollView.setVisibility(8);
                webView.loadDataWithBaseURL((String) null, string, "text/html", WebComponentsConstants.UTF_8, (String) null);
            } else {
                nestedScrollView2.setVisibility(8);
                textView.setText(h.a((CharSequence) string, requireContext()));
                ExtensionsKt.handleUrlClicks(textView, new b(this));
            }
        }
        ThemeHelper themeHelper = ThemeHelper.INSTANCE;
        com.sumsub.sns.core.theme.d customTheme = themeHelper.getCustomTheme();
        if (customTheme != null && (metricDimension = themeHelper.getMetricDimension(customTheme, SNSMetricElement.SCREEN_HORIZONTAL_MARGIN)) != null) {
            int floatValue = (int) metricDimension.floatValue();
            nestedScrollView2.setPadding(floatValue, nestedScrollView2.getPaddingTop(), floatValue, nestedScrollView2.getPaddingBottom());
        }
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: a */
    public b getViewModel() {
        return (b) this.f35219a.getValue();
    }
}
