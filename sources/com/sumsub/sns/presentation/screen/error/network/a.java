package com.sumsub.sns.presentation.screen.error.network;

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
import com.sumsub.sns.presentation.screen.error.network.b;
import com.urbanairship.util.PlatformUtils;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.e0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.t;
import kotlin.reflect.l;
import org.jetbrains.annotations.NotNull;
import sk.m;
import sk.y;

@Metadata(bv = {}, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00132\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b$\u0010%J\n\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0014J\u001a\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016J\u001a\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014J\b\u0010\u0011\u001a\u00020\u0010H\u0016R\u001b\u0010\u0015\u001a\u00020\u00038TX\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001d\u0010\u001a\u001a\u0004\u0018\u00010\u00168BX\u0002¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001d\u0010\u001e\u001a\u0004\u0018\u00010\u001b8BX\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0017\u001a\u0004\b\u001c\u0010\u001dR\u001d\u0010 \u001a\u0004\u0018\u00010\u001b8BX\u0002¢\u0006\f\n\u0004\b\u001f\u0010\u0017\u001a\u0004\b\u001f\u0010\u001dR\u001d\u0010#\u001a\u0004\u0018\u00010!8BX\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u000f\u0010\"¨\u0006&"}, d2 = {"Lcom/sumsub/sns/presentation/screen/error/network/a;", "Lcom/sumsub/sns/presentation/screen/error/a;", "Lcom/sumsub/sns/presentation/screen/error/network/b$a;", "Lcom/sumsub/sns/presentation/screen/error/network/b;", "Lcom/sumsub/sns/core/data/model/n$c;", "b", "", "getLayoutId", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "", "onViewCreated", "state", "a", "Lcom/sumsub/sns/core/data/model/SNSCompletionResult;", "onCancelResult", "Lsk/m;", "f", "()Lcom/sumsub/sns/presentation/screen/error/network/b;", "viewModel", "Lcom/sumsub/sns/core/widget/SNSImageView;", "Lcom/sumsub/sns/core/common/LifecycleAwareFindView;", "c", "()Lcom/sumsub/sns/core/widget/SNSImageView;", "ivIcon", "Landroid/widget/TextView;", "e", "()Landroid/widget/TextView;", "tvTitle", "d", "tvSubTitle", "Landroid/widget/Button;", "()Landroid/widget/Button;", "btnTryAgain", "<init>", "()V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
public final class a extends com.sumsub.sns.presentation.screen.error.a<b.a, b> {
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public static final C0603a f35255f = new C0603a((DefaultConstructorMarker) null);

    /* renamed from: g  reason: collision with root package name */
    static final /* synthetic */ l<Object>[] f35256g = {n0.j(new e0(a.class, "ivIcon", "getIvIcon()Lcom/sumsub/sns/core/widget/SNSImageView;", 0)), n0.j(new e0(a.class, "tvTitle", "getTvTitle()Landroid/widget/TextView;", 0)), n0.j(new e0(a.class, "tvSubTitle", "getTvSubTitle()Landroid/widget/TextView;", 0)), n0.j(new e0(a.class, "btnTryAgain", "getBtnTryAgain()Landroid/widget/Button;", 0))};
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final m f35257a = x0.c(this, n0.b(b.class), new c(new b(this)), new x0.a(this), new d(this));
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final LifecycleAwareFindView f35258b = w.a(this, R$id.sns_error_icon);
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final LifecycleAwareFindView f35259c = w.a(this, R$id.sns_error_title);
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final LifecycleAwareFindView f35260d = w.a(this, R$id.sns_error_subtitle);
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final LifecycleAwareFindView f35261e = w.a(this, R$id.sns_primary_button);

    @Metadata(bv = {}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\u0007\u001a\u00020\u00068\u0002XT¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00068\u0006XT¢\u0006\u0006\n\u0004\b\t\u0010\b¨\u0006\f"}, d2 = {"Lcom/sumsub/sns/presentation/screen/error/network/a$a;", "", "Lcom/sumsub/sns/core/data/model/n$c;", "error", "Landroidx/fragment/app/Fragment;", "a", "", "ARG_ERROR", "Ljava/lang/String;", "TAG", "<init>", "()V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    /* renamed from: com.sumsub.sns.presentation.screen.error.network.a$a  reason: collision with other inner class name */
    public static final class C0603a {
        private C0603a() {
        }

        public /* synthetic */ C0603a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Fragment a(@NotNull n.c cVar) {
            a aVar = new a();
            Bundle bundle = new Bundle();
            bundle.putSerializable("arg_error", cVar);
            aVar.setArguments(bundle);
            return aVar;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/u0;", "VM", "Landroidx/fragment/app/Fragment;", "a", "()Landroidx/fragment/app/Fragment;"}, k = 3, mv = {1, 7, 1})
    public static final class b extends t implements Function0<Fragment> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Fragment f35262a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(Fragment fragment) {
            super(0);
            this.f35262a = fragment;
        }

        @NotNull
        /* renamed from: a */
        public final Fragment invoke() {
            return this.f35262a;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/u0;", "VM", "Landroidx/lifecycle/a1;", "a", "()Landroidx/lifecycle/a1;"}, k = 3, mv = {1, 7, 1})
    public static final class c extends t implements Function0<a1> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Function0 f35263a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public c(Function0 function0) {
            super(0);
            this.f35263a = function0;
        }

        @NotNull
        /* renamed from: a */
        public final a1 invoke() {
            return ((b1) this.f35263a.invoke()).getViewModelStore();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/lifecycle/x0$b;", "a", "()Landroidx/lifecycle/x0$b;"}, k = 3, mv = {1, 7, 1})
    static final class d extends t implements Function0<x0.b> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a f35264a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(a aVar) {
            super(0);
            this.f35264a = aVar;
        }

        @NotNull
        /* renamed from: a */
        public final x0.b invoke() {
            a aVar = this.f35264a;
            return new c(aVar, aVar.getServiceLocator(), this.f35264a.getArguments());
        }
    }

    private final n.c b() {
        Bundle arguments = getArguments();
        Object serializable = arguments != null ? arguments.getSerializable("arg_error") : null;
        if (serializable instanceof n.c) {
            return (n.c) serializable;
        }
        return null;
    }

    private final SNSImageView c() {
        return (SNSImageView) this.f35258b.a(this, f35256g[0]);
    }

    private final TextView d() {
        return (TextView) this.f35260d.a(this, f35256g[2]);
    }

    private final TextView e() {
        return (TextView) this.f35259c.a(this, f35256g[1]);
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: f */
    public b getViewModel() {
        return (b) this.f35257a.getValue();
    }

    /* access modifiers changed from: protected */
    public int getLayoutId() {
        return R$layout.sns_fragment_network_error;
    }

    @NotNull
    public SNSCompletionResult onCancelResult() {
        n.c b10 = b();
        return new SNSCompletionResult.AbnormalTermination(b10 != null ? b10.a() : null);
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        String str;
        Throwable a10;
        super.onViewCreated(view, bundle);
        com.sumsub.sns.core.analytics.c analyticsDelegate = getAnalyticsDelegate();
        Screen screen = getScreen();
        n.c b10 = b();
        if (b10 == null || (a10 = b10.a()) == null || (str = a10.getMessage()) == null) {
            str = PlatformUtils.UNKNOWN;
        }
        analyticsDelegate.f(screen, m0.f(y.a(Constants.IPC_BUNDLE_KEY_SEND_ERROR, str)));
        SNSImageView c10 = c();
        if (c10 != null) {
            SNSStepStateKt.setSnsStepState(c10, SNSStepState.PENDING);
        }
        SNSImageView c11 = c();
        if (c11 != null) {
            c11.setImageDrawable(b0.f33428a.getIconHandler().onResolveIcon(requireContext(), SNSIconHandler.SNSResultIcons.WARNING.getImageName()));
        }
        Button a11 = a();
        if (a11 != null) {
            a11.setOnClickListener(new ai.a(this));
        }
    }

    private final Button a() {
        return (Button) this.f35261e.a(this, f35256g[3]);
    }

    /* access modifiers changed from: private */
    public static final void a(a aVar, View view) {
        com.sumsub.sns.core.analytics.c.a(aVar.getAnalyticsDelegate(), aVar.getScreen(), Control.RetryButton, (Map) null, 4, (Object) null);
        h0 appListener = aVar.getAppListener();
        if (appListener != null) {
            n b10 = aVar.b();
            if (b10 == null) {
                b10 = aVar.getViewModel().a();
            }
            appListener.a(b10);
        }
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
