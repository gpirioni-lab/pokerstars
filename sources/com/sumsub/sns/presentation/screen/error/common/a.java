package com.sumsub.sns.presentation.screen.error.common;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.x0;
import androidx.lifecycle.a1;
import androidx.lifecycle.b1;
import androidx.lifecycle.x0;
import com.google.firebase.messaging.Constants;
import com.sumsub.internal.R$id;
import com.sumsub.internal.R$layout;
import com.sumsub.sns.core.analytics.Control;
import com.sumsub.sns.core.analytics.Screen;
import com.sumsub.sns.core.common.ExtensionsKt;
import com.sumsub.sns.core.common.LifecycleAwareFindView;
import com.sumsub.sns.core.common.b0;
import com.sumsub.sns.core.common.h0;
import com.sumsub.sns.core.common.o;
import com.sumsub.sns.core.common.w;
import com.sumsub.sns.core.data.listener.SNSIconHandler;
import com.sumsub.sns.core.data.model.SNSCompletionResult;
import com.sumsub.sns.core.data.model.n;
import com.sumsub.sns.core.presentation.BaseFragment;
import com.sumsub.sns.core.widget.SNSImageView;
import com.sumsub.sns.core.widget.SNSStepState;
import com.sumsub.sns.core.widget.SNSStepStateKt;
import com.sumsub.sns.presentation.screen.error.common.b;
import com.urbanairship.util.PlatformUtils;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.e0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.t;
import kotlin.reflect.l;
import org.jetbrains.annotations.NotNull;
import sk.m;
import sk.y;

@Metadata(bv = {}, d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00172\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0013B\u0007¢\u0006\u0004\b(\u0010)J\n\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0014J\u0010\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016J\u001a\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016J\u001a\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0014J\b\u0010\u0015\u001a\u00020\u0014H\u0016R\u001b\u0010\u0019\u001a\u00020\u00038TX\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001d\u0010\u001e\u001a\u0004\u0018\u00010\u001a8BX\u0002¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001d\u0010\"\u001a\u0004\u0018\u00010\u001f8BX\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001b\u001a\u0004\b \u0010!R\u001d\u0010$\u001a\u0004\u0018\u00010\u001f8BX\u0002¢\u0006\f\n\u0004\b#\u0010\u001b\u001a\u0004\b#\u0010!R\u001d\u0010'\u001a\u0004\u0018\u00010%8BX\u0002¢\u0006\f\n\u0004\b \u0010\u001b\u001a\u0004\b\u0013\u0010&¨\u0006*"}, d2 = {"Lcom/sumsub/sns/presentation/screen/error/common/a;", "Lcom/sumsub/sns/presentation/screen/error/a;", "Lcom/sumsub/sns/presentation/screen/error/common/b$a;", "Lcom/sumsub/sns/presentation/screen/error/common/b;", "Lcom/sumsub/sns/core/data/model/n$a;", "b", "", "getLayoutId", "Lcom/sumsub/sns/core/common/o;", "finishReason", "", "onFinishCalled", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "", "onViewCreated", "state", "a", "Lcom/sumsub/sns/core/data/model/SNSCompletionResult;", "onCancelResult", "Lsk/m;", "f", "()Lcom/sumsub/sns/presentation/screen/error/common/b;", "viewModel", "Lcom/sumsub/sns/core/widget/SNSImageView;", "Lcom/sumsub/sns/core/common/LifecycleAwareFindView;", "c", "()Lcom/sumsub/sns/core/widget/SNSImageView;", "ivIcon", "Landroid/widget/TextView;", "e", "()Landroid/widget/TextView;", "tvTitle", "d", "tvSubTitle", "Landroid/widget/Button;", "()Landroid/widget/Button;", "btnGoBack", "<init>", "()V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
public final class a extends com.sumsub.sns.presentation.screen.error.a<b.a, b> {
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public static final C0600a f35225f = new C0600a((DefaultConstructorMarker) null);

    /* renamed from: g  reason: collision with root package name */
    static final /* synthetic */ l<Object>[] f35226g = {n0.j(new e0(a.class, "ivIcon", "getIvIcon()Lcom/sumsub/sns/core/widget/SNSImageView;", 0)), n0.j(new e0(a.class, "tvTitle", "getTvTitle()Landroid/widget/TextView;", 0)), n0.j(new e0(a.class, "tvSubTitle", "getTvSubTitle()Landroid/widget/TextView;", 0)), n0.j(new e0(a.class, "btnGoBack", "getBtnGoBack()Landroid/widget/Button;", 0))};
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final m f35227a = x0.c(this, n0.b(b.class), new d(new c(this)), new x0.a(this), new e(this));
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final LifecycleAwareFindView f35228b = w.a(this, R$id.sns_error_icon);
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final LifecycleAwareFindView f35229c = w.a(this, R$id.sns_error_title);
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final LifecycleAwareFindView f35230d = w.a(this, R$id.sns_error_subtitle);
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final LifecycleAwareFindView f35231e = w.a(this, R$id.sns_primary_button);

    @Metadata(bv = {}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\u0007\u001a\u00020\u00068\u0002XT¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00068\u0006XT¢\u0006\u0006\n\u0004\b\t\u0010\b¨\u0006\f"}, d2 = {"Lcom/sumsub/sns/presentation/screen/error/common/a$a;", "", "Lcom/sumsub/sns/core/data/model/n$a;", "error", "Landroidx/fragment/app/Fragment;", "a", "", "ARG_ERROR", "Ljava/lang/String;", "TAG", "<init>", "()V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    /* renamed from: com.sumsub.sns.presentation.screen.error.common.a$a  reason: collision with other inner class name */
    public static final class C0600a {
        private C0600a() {
        }

        public /* synthetic */ C0600a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Fragment a(@NotNull n.a aVar) {
            a aVar2 = new a();
            Bundle bundle = new Bundle();
            bundle.putSerializable("arg_error", aVar);
            aVar2.setArguments(bundle);
            return aVar2;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "url", "", "a", "(Ljava/lang/String;)V"}, k = 3, mv = {1, 7, 1})
    static final class b extends t implements Function1<String, Unit> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a f35232a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(a aVar) {
            super(1);
            this.f35232a = aVar;
        }

        public final void a(@NotNull String str) {
            this.f35232a.getViewModel().onLinkClicked(str);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((String) obj);
            return Unit.f39065a;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/u0;", "VM", "Landroidx/fragment/app/Fragment;", "a", "()Landroidx/fragment/app/Fragment;"}, k = 3, mv = {1, 7, 1})
    public static final class c extends t implements Function0<Fragment> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Fragment f35233a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public c(Fragment fragment) {
            super(0);
            this.f35233a = fragment;
        }

        @NotNull
        /* renamed from: a */
        public final Fragment invoke() {
            return this.f35233a;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/u0;", "VM", "Landroidx/lifecycle/a1;", "a", "()Landroidx/lifecycle/a1;"}, k = 3, mv = {1, 7, 1})
    public static final class d extends t implements Function0<a1> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Function0 f35234a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public d(Function0 function0) {
            super(0);
            this.f35234a = function0;
        }

        @NotNull
        /* renamed from: a */
        public final a1 invoke() {
            return ((b1) this.f35234a.invoke()).getViewModelStore();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/lifecycle/x0$b;", "a", "()Landroidx/lifecycle/x0$b;"}, k = 3, mv = {1, 7, 1})
    static final class e extends t implements Function0<x0.b> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a f35235a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        e(a aVar) {
            super(0);
            this.f35235a = aVar;
        }

        @NotNull
        /* renamed from: a */
        public final x0.b invoke() {
            a aVar = this.f35235a;
            return new c(aVar, aVar.getServiceLocator(), this.f35235a.getArguments());
        }
    }

    private final n.a b() {
        Bundle arguments = getArguments();
        Object serializable = arguments != null ? arguments.getSerializable("arg_error") : null;
        if (serializable instanceof n.a) {
            return (n.a) serializable;
        }
        return null;
    }

    private final SNSImageView c() {
        return (SNSImageView) this.f35228b.a(this, f35226g[0]);
    }

    private final TextView d() {
        return (TextView) this.f35230d.a(this, f35226g[2]);
    }

    private final TextView e() {
        return (TextView) this.f35229c.a(this, f35226g[1]);
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: f */
    public b getViewModel() {
        return (b) this.f35227a.getValue();
    }

    /* access modifiers changed from: protected */
    public int getLayoutId() {
        return R$layout.sns_fragment_common_error;
    }

    @NotNull
    public SNSCompletionResult onCancelResult() {
        n.a b10 = b();
        return new SNSCompletionResult.AbnormalTermination(b10 != null ? b10.a() : null);
    }

    public boolean onFinishCalled(@NotNull o oVar) {
        if (!Intrinsics.a(oVar, o.c.f33521a)) {
            return super.onFinishCalled(oVar);
        }
        h0 appListener = getAppListener();
        if (appListener == null) {
            return false;
        }
        appListener.a(getViewModel().a());
        return false;
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        String str;
        Throwable a10;
        super.onViewCreated(view, bundle);
        com.sumsub.sns.core.analytics.c analyticsDelegate = getAnalyticsDelegate();
        Screen screen = getScreen();
        n.a b10 = b();
        if (b10 == null || (a10 = b10.a()) == null || (str = a10.getMessage()) == null) {
            str = PlatformUtils.UNKNOWN;
        }
        analyticsDelegate.f(screen, m0.f(y.a(Constants.IPC_BUNDLE_KEY_SEND_ERROR, str)));
        SNSImageView c10 = c();
        if (c10 != null) {
            SNSStepStateKt.setSnsStepState(c10, SNSStepState.REJECTED);
        }
        SNSImageView c11 = c();
        if (c11 != null) {
            c11.setImageDrawable(b0.f33428a.getIconHandler().onResolveIcon(requireContext(), SNSIconHandler.SNSResultIcons.FAILURE.getImageName()));
        }
        TextView d10 = d();
        if (d10 != null) {
            ExtensionsKt.handleUrlClicks(d10, new b(this));
        }
        Button a11 = a();
        if (a11 != null) {
            a11.setOnClickListener(new yh.a(this));
        }
    }

    private final Button a() {
        return (Button) this.f35231e.a(this, f35226g[3]);
    }

    /* access modifiers changed from: private */
    public static final void a(a aVar, View view) {
        com.sumsub.sns.core.analytics.c.a(aVar.getAnalyticsDelegate(), aVar.getScreen(), Control.GoBackButton, (Map) null, 4, (Object) null);
        BaseFragment.finish$default(aVar, (o) null, (Object) null, (Long) null, 7, (Object) null);
    }

    /* access modifiers changed from: protected */
    /* renamed from: a */
    public void handleState(@NotNull b.a aVar, Bundle bundle) {
        TextView e10 = e();
        if (e10 != null) {
            e10.setText(aVar.f());
        }
        TextView d10 = d();
        if (d10 != null) {
            d10.setText(aVar.e());
        }
        Button a10 = a();
        if (a10 != null) {
            a10.setText(aVar.d());
        }
    }
}
