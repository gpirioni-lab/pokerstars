package com.sumsub.sns.presentation.screen.intro;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.x0;
import androidx.lifecycle.a1;
import androidx.lifecycle.b1;
import androidx.lifecycle.x0;
import com.sumsub.internal.R$id;
import com.sumsub.internal.R$layout;
import com.sumsub.sns.core.common.LifecycleAwareFindView;
import com.sumsub.sns.core.common.o;
import com.sumsub.sns.core.common.w;
import com.sumsub.sns.core.data.model.SNSCompletionResult;
import com.sumsub.sns.core.data.model.SNSLivenessReason;
import com.sumsub.sns.core.presentation.BaseFragment;
import com.sumsub.sns.core.presentation.base.SNSViewModel;
import com.sumsub.sns.core.presentation.intro.SNSIntro;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.e0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.t;
import kotlin.reflect.l;
import org.jetbrains.annotations.NotNull;
import sk.m;

@Metadata(bv = {}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u0000 !2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\u001f\u0010 J\b\u0010\u0005\u001a\u00020\u0004H\u0014J\u001a\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014J\u0010\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016R\u001d\u0010\u0013\u001a\u0004\u0018\u00010\u000f8BX\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012R\u001b\u0010\u0018\u001a\u00020\u00038TX\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\u00198BX\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u001aR\u0014\u0010\u001e\u001a\u00020\r8BX\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d¨\u0006\""}, d2 = {"Lcom/sumsub/sns/presentation/screen/intro/a;", "Lcom/sumsub/sns/core/presentation/BaseFragment;", "Lcom/sumsub/sns/core/presentation/base/SNSViewModel$SNSViewModelState;", "Lcom/sumsub/sns/presentation/screen/intro/b;", "", "getLayoutId", "state", "Landroid/os/Bundle;", "savedInstanceState", "", "handleState", "Lcom/sumsub/sns/core/common/o;", "finishReason", "", "onFinishCalled", "Landroid/view/ViewGroup;", "a", "Lcom/sumsub/sns/core/common/LifecycleAwareFindView;", "()Landroid/view/ViewGroup;", "content", "b", "Lsk/m;", "e", "()Lcom/sumsub/sns/presentation/screen/intro/b;", "viewModel", "", "()Ljava/lang/String;", "countryCode", "f", "()Z", "isCancelOnBackPressed", "<init>", "()V", "c", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
public final class a extends BaseFragment<SNSViewModel.SNSViewModelState, b> {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final C0605a f35274c = new C0605a((DefaultConstructorMarker) null);

    /* renamed from: d  reason: collision with root package name */
    static final /* synthetic */ l<Object>[] f35275d = {n0.j(new e0(a.class, "content", "getContent()Landroid/view/ViewGroup;", 0))};
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final LifecycleAwareFindView f35276a = w.a(this, R$id.sns_content);
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final m f35277b = x0.c(this, n0.b(b.class), new c(new b(this)), new x0.a(this), new d(this));

    @Metadata(bv = {}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ&\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007R\u0014\u0010\n\u001a\u00020\u00068\u0002XT¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00068\u0002XT¢\u0006\u0006\n\u0004\b\f\u0010\u000bR\u0014\u0010\r\u001a\u00020\u00068\u0006XT¢\u0006\u0006\n\u0004\b\r\u0010\u000b¨\u0006\u0010"}, d2 = {"Lcom/sumsub/sns/presentation/screen/intro/a$a;", "", "Lcom/sumsub/sns/core/presentation/intro/SNSIntro;", "intro", "", "cancelOnBackPressed", "", "countryCode", "Lcom/sumsub/sns/presentation/screen/intro/a;", "a", "ARG_PARAM_CANCELONBACK", "Ljava/lang/String;", "ARG_PARAM_COUNTRY_CODE", "TAG", "<init>", "()V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    /* renamed from: com.sumsub.sns.presentation.screen.intro.a$a  reason: collision with other inner class name */
    public static final class C0605a {
        private C0605a() {
        }

        public /* synthetic */ C0605a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final a a(@NotNull SNSIntro sNSIntro, boolean z10, String str) {
            a aVar = new a();
            Bundle bundle = new Bundle();
            bundle.putParcelable("arg_param_intro", sNSIntro);
            bundle.putString("sns_param_country_code", str);
            bundle.putBoolean("sns_param_cancel_on_back", z10);
            aVar.setArguments(bundle);
            return aVar;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/u0;", "VM", "Landroidx/fragment/app/Fragment;", "a", "()Landroidx/fragment/app/Fragment;"}, k = 3, mv = {1, 7, 1})
    public static final class b extends t implements Function0<Fragment> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Fragment f35278a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(Fragment fragment) {
            super(0);
            this.f35278a = fragment;
        }

        @NotNull
        /* renamed from: a */
        public final Fragment invoke() {
            return this.f35278a;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/u0;", "VM", "Landroidx/lifecycle/a1;", "a", "()Landroidx/lifecycle/a1;"}, k = 3, mv = {1, 7, 1})
    public static final class c extends t implements Function0<a1> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Function0 f35279a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public c(Function0 function0) {
            super(0);
            this.f35279a = function0;
        }

        @NotNull
        /* renamed from: a */
        public final a1 invoke() {
            return ((b1) this.f35279a.invoke()).getViewModelStore();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/lifecycle/x0$b;", "a", "()Landroidx/lifecycle/x0$b;"}, k = 3, mv = {1, 7, 1})
    static final class d extends t implements Function0<x0.b> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a f35280a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(a aVar) {
            super(0);
            this.f35280a = aVar;
        }

        @NotNull
        /* renamed from: a */
        public final x0.b invoke() {
            a aVar = this.f35280a;
            return new c(aVar, aVar.getServiceLocator(), this.f35280a.getArguments());
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0006, code lost:
        r0 = r0.getString("sns_param_country_code");
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final java.lang.String b() {
        /*
            r2 = this;
            android.os.Bundle r0 = r2.getArguments()
            if (r0 == 0) goto L_0x000e
            java.lang.String r1 = "sns_param_country_code"
            java.lang.String r0 = r0.getString(r1)
            if (r0 != 0) goto L_0x0010
        L_0x000e:
            java.lang.String r0 = ""
        L_0x0010:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.presentation.screen.intro.a.b():java.lang.String");
    }

    private final boolean f() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            return arguments.getBoolean("sns_param_cancel_on_back");
        }
        return false;
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: e */
    public b getViewModel() {
        return (b) this.f35277b.getValue();
    }

    /* access modifiers changed from: protected */
    public int getLayoutId() {
        return R$layout.sns_fragment_intro;
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0072  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x00c4  */
    /* JADX WARNING: Removed duplicated region for block: B:37:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void handleState(@org.jetbrains.annotations.NotNull com.sumsub.sns.core.presentation.base.SNSViewModel.SNSViewModelState r11, android.os.Bundle r12) {
        /*
            r10 = this;
            boolean r12 = r11 instanceof com.sumsub.sns.presentation.screen.intro.b.a
            if (r12 == 0) goto L_0x00d3
            com.sumsub.sns.presentation.screen.intro.b$a r11 = (com.sumsub.sns.presentation.screen.intro.b.a) r11
            com.sumsub.sns.core.presentation.intro.SNSIntro r12 = r11.c()
            if (r12 != 0) goto L_0x000e
            goto L_0x00d3
        L_0x000e:
            com.sumsub.sns.core.presentation.intro.SNSIntro r12 = r11.c()
            com.sumsub.sns.core.presentation.intro.SNSIntroHelper r0 = new com.sumsub.sns.core.presentation.intro.SNSIntroHelper
            com.sumsub.sns.core.a r1 = r10.getServiceLocator()
            com.sumsub.sns.core.data.source.extensions.a r1 = r1.n()
            r0.<init>(r1, r12)
            com.sumsub.sns.core.common.b0 r1 = com.sumsub.sns.core.common.b0.f33428a
            com.sumsub.sns.core.data.listener.SNSInstructionsViewHandler r2 = r1.getInstructionsViewHandler()
            r1 = -2
            r9 = -1
            if (r2 == 0) goto L_0x006f
            android.content.Context r3 = r10.requireContext()
            com.sumsub.sns.core.presentation.intro.SNSStepInfo r4 = r12.getStepInfo()
            java.lang.String r4 = r4.getStep()
            com.sumsub.sns.core.presentation.intro.SNSStepInfo r5 = r12.getStepInfo()
            java.lang.String r5 = r5.getDocumentType()
            com.sumsub.sns.core.presentation.intro.SNSStepInfo r12 = r12.getStepInfo()
            java.lang.String r6 = r12.getScene()
            com.sumsub.sns.core.data.listener.SNSInstructionsViewHandler$Position r12 = com.sumsub.sns.core.data.listener.SNSInstructionsViewHandler.Position.FULLSCREEN
            java.lang.String r7 = r12.getValue()
            java.lang.String r8 = r10.b()
            android.view.View r12 = r2.onVerificationStep(r3, r4, r5, r6, r7, r8)
            if (r12 == 0) goto L_0x006f
            android.view.ViewGroup r2 = r10.a()
            if (r2 == 0) goto L_0x005e
            r2.removeAllViews()
        L_0x005e:
            android.view.ViewGroup r2 = r10.a()
            if (r2 == 0) goto L_0x006f
            android.view.ViewGroup$MarginLayoutParams r3 = new android.view.ViewGroup$MarginLayoutParams
            r3.<init>(r9, r1)
            r2.addView(r12, r3)
            kotlin.Unit r12 = kotlin.Unit.f39065a
            goto L_0x0070
        L_0x006f:
            r12 = 0
        L_0x0070:
            if (r12 != 0) goto L_0x00b4
            android.view.ViewGroup r12 = r10.a()
            if (r12 == 0) goto L_0x007b
            r12.removeAllViews()
        L_0x007b:
            android.content.Context r12 = r10.requireContext()
            java.util.List r11 = r11.d()
            java.util.List r11 = r0.getContent(r12, r11)
            java.util.Iterator r11 = r11.iterator()
        L_0x008b:
            boolean r12 = r11.hasNext()
            if (r12 == 0) goto L_0x00b4
            java.lang.Object r12 = r11.next()
            android.view.View r12 = (android.view.View) r12
            android.view.ViewGroup r2 = r10.a()
            if (r2 == 0) goto L_0x008b
            android.view.ViewGroup$MarginLayoutParams r3 = new android.view.ViewGroup$MarginLayoutParams
            r3.<init>(r9, r1)
            android.content.res.Resources r4 = r10.getResources()
            int r5 = com.sumsub.internal.R$dimen.sns_margin_medium
            int r4 = r4.getDimensionPixelSize(r5)
            r3.bottomMargin = r4
            kotlin.Unit r4 = kotlin.Unit.f39065a
            r2.addView(r12, r3)
            goto L_0x008b
        L_0x00b4:
            android.view.View r11 = r10.getView()
            if (r11 == 0) goto L_0x00d3
            int r12 = com.sumsub.internal.R$id.sns_primary_button
            android.view.View r11 = r11.findViewById(r12)
            android.widget.Button r11 = (android.widget.Button) r11
            if (r11 == 0) goto L_0x00d3
            android.text.Spanned r12 = r0.getButtonText()
            r11.setText(r12)
            bi.a r12 = new bi.a
            r12.<init>(r10)
            r11.setOnClickListener(r12)
        L_0x00d3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.presentation.screen.intro.a.handleState(com.sumsub.sns.core.presentation.base.SNSViewModel$SNSViewModelState, android.os.Bundle):void");
    }

    public boolean onFinishCalled(@NotNull o oVar) {
        if (!(oVar instanceof o.c) || !f()) {
            return super.onFinishCalled(oVar);
        }
        BaseFragment.finish$default(this, new o.d(new SNSCompletionResult.SuccessTermination((SNSLivenessReason) null, 1, (DefaultConstructorMarker) null)), (Object) null, (Long) null, 6, (Object) null);
        return false;
    }

    private final ViewGroup a() {
        return (ViewGroup) this.f35276a.a(this, f35275d[0]);
    }

    /* access modifiers changed from: private */
    public static final void a(a aVar, View view) {
        Bundle bundle = new Bundle();
        Bundle arguments = aVar.getArguments();
        bundle.putParcelable("arg_param_intro", arguments != null ? (SNSIntro) arguments.getParcelable("arg_param_intro") : null);
        Unit unit = Unit.f39065a;
        BaseFragment.setResult$default(aVar, 0, bundle, 1, (Object) null);
    }
}
