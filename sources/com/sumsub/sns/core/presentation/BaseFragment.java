package com.sumsub.sns.core.presentation;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import androidx.constraintlayout.widget.Guideline;
import androidx.core.view.g3;
import androidx.core.view.t2;
import androidx.core.view.x2;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.s;
import androidx.fragment.app.z;
import androidx.lifecycle.v;
import androidx.lifecycle.w;
import com.sumsub.log.c;
import com.sumsub.sns.core.R$id;
import com.sumsub.sns.core.analytics.Screen;
import com.sumsub.sns.core.common.b0;
import com.sumsub.sns.core.common.h;
import com.sumsub.sns.core.common.h0;
import com.sumsub.sns.core.common.i0;
import com.sumsub.sns.core.common.o;
import com.sumsub.sns.core.common.x;
import com.sumsub.sns.core.data.listener.SNSIconHandler;
import com.sumsub.sns.core.data.model.SNSCompletionResult;
import com.sumsub.sns.core.data.model.SNSLivenessReason;
import com.sumsub.sns.core.data.model.n;
import com.sumsub.sns.core.presentation.base.SNSViewModel;
import com.sumsub.sns.core.presentation.base.SNSViewModel.SNSViewModelState;
import com.sumsub.sns.core.presentation.helper.ThemeHelper;
import com.sumsub.sns.core.presentation.support.SNSSupportFragment;
import com.sumsub.sns.core.presentation.util.FragmentUniqueIdHolder;
import com.sumsub.sns.core.theme.SNSColorElement;
import com.sumsub.sns.core.theme.SNSMetricElement;
import com.sumsub.sns.core.widget.SNSToolbarView;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.jvm.internal.DefaultConstructorMarker;
import lh.a;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000Ä\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b&\u0018\u0000 \u0001*\b\b\u0000\u0010\u0002*\u00020\u0001*\u000e\b\u0001\u0010\u0004*\b\u0012\u0004\u0012\u00028\u00000\u00032\u00020\u0005:\u0002\u0001B\t¢\u0006\u0006\b\u0001\u0010\u0001J\b\u0010\u0007\u001a\u00020\u0006H\u0002J\b\u0010\b\u001a\u00020\u0006H\u0002J\b\u0010\t\u001a\u00020\u0006H\u0002J\b\u0010\n\u001a\u00020\u0006H\u0002J\b\u0010\u000b\u001a\u00020\u0006H\u0016J\u0012\u0010\u000e\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016J\u0010\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\fH\u0016J&\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016J\u001a\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00152\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016J\b\u0010\u0019\u001a\u00020\u0006H\u0016J\b\u0010\u001a\u001a\u00020\u0006H\u0016J\b\u0010\u001b\u001a\u00020\u0006H\u0016J\u001c\u0010\u001f\u001a\u00020\u00062\b\b\u0002\u0010\u001d\u001a\u00020\u001c2\b\b\u0002\u0010\u001e\u001a\u00020\fH\u0004J\u001c\u0010 \u001a\u00020\u00062\b\b\u0002\u0010\u001d\u001a\u00020\u001c2\b\b\u0002\u0010\u001e\u001a\u00020\fH\u0004J1\u0010'\u001a\u00020\u00062\b\b\u0002\u0010\"\u001a\u00020!2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010#2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010%H\u0014¢\u0006\u0004\b'\u0010(J\u0010\u0010+\u001a\u00020\u00062\u0006\u0010*\u001a\u00020)H\u0016J\u0010\u0010-\u001a\u00020\u00062\u0006\u0010,\u001a\u00020)H\u0014J\u0010\u0010/\u001a\u00020\u00062\u0006\u0010.\u001a\u00020)H\u0014J\u0012\u00100\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0015J\u0010\u00103\u001a\u00020\u00062\u0006\u00102\u001a\u000201H\u0015J!\u00105\u001a\u00020\u00062\u0006\u00104\u001a\u00028\u00002\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0014¢\u0006\u0004\b5\u00106J+\u00105\u001a\u00020\u00062\u0006\u00104\u001a\u00028\u00002\b\u00107\u001a\u0004\u0018\u00018\u00002\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0014¢\u0006\u0004\b5\u00108J\b\u00109\u001a\u00020)H\u0004J\b\u0010;\u001a\u00020:H\u0004J\u001c\u0010>\u001a\u00020\u00062\u0006\u0010<\u001a\u00020\u00052\n\b\u0002\u0010=\u001a\u0004\u0018\u00010:H\u0004J\u000e\u0010A\u001a\u00020\u00062\u0006\u0010@\u001a\u00020?J\u0010\u0010C\u001a\u00020)2\u0006\u0010B\u001a\u00020!H\u0017J\b\u0010E\u001a\u00020DH\u0016J\b\u0010F\u001a\u00020\u0006H\u0016J\u001c\u0010H\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\b\u0010G\u001a\u0004\u0018\u00010:J\b\u0010I\u001a\u00020\u001cH%R\u001a\u0010K\u001a\u00020J8\u0016X\u0004¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\bM\u0010NR&\u0010P\u001a\u000e\u0012\u0004\u0012\u00020:\u0012\u0004\u0012\u00020#0O8\u0016X\u0004¢\u0006\f\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010SR&\u0010T\u001a\u000e\u0012\u0004\u0012\u00020:\u0012\u0004\u0012\u00020#0O8\u0016X\u0004¢\u0006\f\n\u0004\bT\u0010Q\u001a\u0004\bU\u0010SR&\u0010V\u001a\u000e\u0012\u0004\u0012\u00020:\u0012\u0004\u0012\u00020#0O8\u0016X\u0004¢\u0006\f\n\u0004\bV\u0010Q\u001a\u0004\bW\u0010SR&\u0010X\u001a\u000e\u0012\u0004\u0012\u00020:\u0012\u0004\u0012\u00020#0O8\u0016X\u0004¢\u0006\f\n\u0004\bX\u0010Q\u001a\u0004\bY\u0010SR\u001a\u0010Z\u001a\u00020)8\u0016XD¢\u0006\f\n\u0004\bZ\u0010[\u001a\u0004\bZ\u0010\\R\u001a\u0010]\u001a\u00020:8\u0016X\u0004¢\u0006\f\n\u0004\b]\u0010^\u001a\u0004\b_\u0010`R\u0016\u0010a\u001a\u00020\u001c8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\ba\u0010bR\u0016\u0010c\u001a\u00020\u001c8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bc\u0010bR\u0016\u0010d\u001a\u00020\u001c8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bd\u0010bR\u0016\u0010e\u001a\u00020\u001c8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\be\u0010bR\u0018\u0010f\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bf\u0010gR$\u0010i\u001a\u00020)2\u0006\u0010h\u001a\u00020)8\u0004@BX\u000e¢\u0006\f\n\u0004\bi\u0010[\u001a\u0004\bi\u0010\\R\u0016\u0010j\u001a\u00020)8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bj\u0010[R\u0014\u0010l\u001a\u00020k8\u0002X\u0004¢\u0006\u0006\n\u0004\bl\u0010mR\u0016\u0010q\u001a\u0004\u0018\u00010n8BX\u0004¢\u0006\u0006\u001a\u0004\bo\u0010pR\u0014\u0010t\u001a\u00028\u00018$X¤\u0004¢\u0006\u0006\u001a\u0004\br\u0010sR\u0016\u0010x\u001a\u0004\u0018\u00010u8TX\u0004¢\u0006\u0006\u001a\u0004\bv\u0010wR\u0011\u0010|\u001a\u00020y8F¢\u0006\u0006\u001a\u0004\bz\u0010{R\u001d\u0010\u0001\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030}8DX\u0004¢\u0006\u0006\u001a\u0004\b~\u0010R\u0018\u0010\u0001\u001a\u00030\u00018DX\u0004¢\u0006\b\u001a\u0006\b\u0001\u0010\u0001R\u001a\u0010\u0001\u001a\u0005\u0018\u00010\u00018DX\u0004¢\u0006\b\u001a\u0006\b\u0001\u0010\u0001¨\u0006\u0001"}, d2 = {"Lcom/sumsub/sns/core/presentation/BaseFragment;", "Lcom/sumsub/sns/core/presentation/base/SNSViewModel$SNSViewModelState;", "S", "Lcom/sumsub/sns/core/presentation/base/SNSViewModel;", "VM", "Landroidx/fragment/app/Fragment;", "", "hideSystemUI", "showSystemUI", "setDefaultFragmentResult", "initToolbar", "onResume", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "outState", "onSaveInstanceState", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "view", "onViewCreated", "onStart", "onStop", "onDestroyView", "", "result", "data", "setResult", "finishWithResult", "Lcom/sumsub/sns/core/common/o;", "reason", "", "payload", "", "delay", "finish", "(Lcom/sumsub/sns/core/common/o;Ljava/lang/Object;Ljava/lang/Long;)V", "", "hidden", "onHiddenChanged", "showProgress", "updateShowProgress", "hideLogo", "updatePoweredByVisibility", "onViewReady", "Lcom/sumsub/sns/core/presentation/base/SNSViewModel$SNSViewModelEvent;", "event", "handleEvent", "state", "handleState", "(Lcom/sumsub/sns/core/presentation/base/SNSViewModel$SNSViewModelState;Landroid/os/Bundle;)V", "prevState", "(Lcom/sumsub/sns/core/presentation/base/SNSViewModel$SNSViewModelState;Lcom/sumsub/sns/core/presentation/base/SNSViewModel$SNSViewModelState;Landroid/os/Bundle;)V", "isForResult", "", "getFragmentRequestKey", "fragment", "tag", "navigateTo", "Lcom/sumsub/sns/core/data/model/n;", "error", "onHandleError", "finishReason", "onFinishCalled", "Lcom/sumsub/sns/core/data/model/SNSCompletionResult;", "onCancelResult", "onCloseButtonClick", "requestKey", "forResult", "getLayoutId", "Lcom/sumsub/sns/core/analytics/Screen;", "screen", "Lcom/sumsub/sns/core/analytics/Screen;", "getScreen", "()Lcom/sumsub/sns/core/analytics/Screen;", "", "openPayload", "Ljava/util/Map;", "getOpenPayload", "()Ljava/util/Map;", "appearPayload", "getAppearPayload", "cancelPayload", "getCancelPayload", "closePayload", "getClosePayload", "isTransparentStatusBar", "Z", "()Z", "logTag", "Ljava/lang/String;", "getLogTag", "()Ljava/lang/String;", "statusBarColor", "I", "navigationBarColor", "sysUiVisibility", "windowFlags", "lastViewState", "Lcom/sumsub/sns/core/presentation/base/SNSViewModel$SNSViewModelState;", "<set-?>", "isPrepared", "isResultSet", "Lcom/sumsub/sns/core/presentation/util/FragmentUniqueIdHolder;", "uniqueIdHolder", "Lcom/sumsub/sns/core/presentation/util/FragmentUniqueIdHolder;", "Lcom/sumsub/sns/core/common/i0;", "getNavigation", "()Lcom/sumsub/sns/core/common/i0;", "navigation", "getViewModel", "()Lcom/sumsub/sns/core/presentation/base/SNSViewModel;", "viewModel", "Landroid/widget/TextView;", "getPoweredByText", "()Landroid/widget/TextView;", "poweredByText", "Lcom/sumsub/sns/core/analytics/c;", "getAnalyticsDelegate", "()Lcom/sumsub/sns/core/analytics/c;", "analyticsDelegate", "Lcom/sumsub/sns/core/presentation/BaseActivity;", "getBaseActivity", "()Lcom/sumsub/sns/core/presentation/BaseActivity;", "baseActivity", "Lcom/sumsub/sns/core/a;", "getServiceLocator", "()Lcom/sumsub/sns/core/a;", "serviceLocator", "Lcom/sumsub/sns/core/common/h0;", "getAppListener", "()Lcom/sumsub/sns/core/common/h0;", "appListener", "<init>", "()V", "Companion", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1})
public abstract class BaseFragment<S extends SNSViewModel.SNSViewModelState, VM extends SNSViewModel<S>> extends Fragment {
    @NotNull
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    @NotNull
    private final Map<String, Object> appearPayload = n0.i();
    @NotNull
    private final Map<String, Object> cancelPayload = n0.i();
    @NotNull
    private final Map<String, Object> closePayload = n0.i();
    /* access modifiers changed from: private */
    public boolean isPrepared;
    private boolean isResultSet;
    private final boolean isTransparentStatusBar;
    /* access modifiers changed from: private */
    public S lastViewState;
    @NotNull
    private final String logTag = c.a(this);
    private int navigationBarColor;
    @NotNull
    private final Map<String, Object> openPayload = n0.i();
    @NotNull
    private final Screen screen = SNSAnalyticsScreenMapper.INSTANCE.getScreenByFragment(this);
    private int statusBarColor;
    private int sysUiVisibility;
    @NotNull
    private final FragmentUniqueIdHolder uniqueIdHolder = new FragmentUniqueIdHolder();
    private int windowFlags;

    @Metadata(bv = {}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\r\u0010\u000eJ\n\u0010\u0004\u001a\u00020\u0003*\u00020\u0002R\u0014\u0010\u0006\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\b\u0010\u0007R\u0014\u0010\t\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\n\u0010\u0007R\u0014\u0010\u000b\u001a\u00020\u00058\u0006XT¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u0014\u0010\f\u001a\u00020\u00058\u0006XT¢\u0006\u0006\n\u0004\b\f\u0010\u0007¨\u0006\u000f"}, d2 = {"Lcom/sumsub/sns/core/presentation/BaseFragment$Companion;", "", "Landroid/os/Bundle;", "", "isSuccessResult", "", "ARG_NAV_BAR_COLOR", "Ljava/lang/String;", "ARG_STATUS_BAR_COLOR", "ARG_UI_VISIBILITY", "ARG_WINDOW_FLAGS", "FRAGMENT_REQUEST_KEY", "FRAGMENT_RESULT_KEY", "<init>", "()V", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean isSuccessResult(@NotNull Bundle bundle) {
            return bundle.getInt("fragment_result_key") == -1;
        }
    }

    public static /* synthetic */ void finish$default(BaseFragment baseFragment, o oVar, Object obj, Long l10, int i10, Object obj2) {
        if (obj2 == null) {
            if ((i10 & 1) != 0) {
                oVar = o.c.f33521a;
            }
            if ((i10 & 2) != 0) {
                obj = null;
            }
            if ((i10 & 4) != 0) {
                l10 = null;
            }
            baseFragment.finish(oVar, obj, l10);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: finish");
    }

    public static /* synthetic */ void finishWithResult$default(BaseFragment baseFragment, int i10, Bundle bundle, int i11, Object obj) {
        if (obj == null) {
            if ((i11 & 1) != 0) {
                i10 = -1;
            }
            if ((i11 & 2) != 0) {
                bundle = new Bundle();
            }
            baseFragment.finishWithResult(i10, bundle);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: finishWithResult");
    }

    /* access modifiers changed from: private */
    public final i0 getNavigation() {
        s activity = getActivity();
        if (activity instanceof i0) {
            return (i0) activity;
        }
        return null;
    }

    private final void hideSystemUI() {
        Window window = requireActivity().getWindow();
        t2.b(window, false);
        g3 g3Var = new g3(window, requireView());
        g3Var.a(x2.m.e());
        g3Var.e(2);
    }

    private final void initToolbar() {
        SNSToolbarView sNSToolbarView;
        View view = getView();
        if (view != null) {
            sNSToolbarView = (SNSToolbarView) view.findViewById(R$id.sns_toolbar);
        } else {
            sNSToolbarView = null;
        }
        if (sNSToolbarView != null) {
            sNSToolbarView.setOnCloseButtonClickListener(new a(this));
        }
        if (sNSToolbarView != null) {
            sNSToolbarView.setCloseButtonDrawable(b0.f33428a.getIconHandler().onResolveIcon(requireContext(), SNSIconHandler.SNSCommonIcons.CLOSE.getImageName()));
        }
    }

    /* access modifiers changed from: private */
    /* renamed from: initToolbar$lambda-10  reason: not valid java name */
    public static final void m17initToolbar$lambda10(BaseFragment baseFragment, View view) {
        wg.a.d(com.sumsub.log.a.f32454a, c.a(baseFragment), "close click", (Throwable) null, 4, (Object) null);
        baseFragment.onCloseButtonClick();
        baseFragment.getAnalyticsDelegate().a(false);
        finish$default(baseFragment, (o) null, (Object) null, (Long) null, 7, (Object) null);
    }

    public static /* synthetic */ void navigateTo$default(BaseFragment baseFragment, Fragment fragment, String str, int i10, Object obj) {
        if (obj == null) {
            if ((i10 & 2) != 0) {
                str = null;
            }
            baseFragment.navigateTo(fragment, str);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: navigateTo");
    }

    private final void setDefaultFragmentResult() {
        if (!this.isResultSet && isForResult()) {
            String fragmentRequestKey = getFragmentRequestKey();
            Bundle bundle = new Bundle();
            bundle.putInt("fragment_result_key", 0);
            Unit unit = Unit.f39065a;
            z.c(this, fragmentRequestKey, bundle);
        }
    }

    public static /* synthetic */ void setResult$default(BaseFragment baseFragment, int i10, Bundle bundle, int i11, Object obj) {
        if (obj == null) {
            if ((i11 & 1) != 0) {
                i10 = -1;
            }
            if ((i11 & 2) != 0) {
                bundle = new Bundle();
            }
            baseFragment.setResult(i10, bundle);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setResult");
    }

    private final void showSystemUI() {
        Window window = requireActivity().getWindow();
        t2.b(window, true);
        new g3(window, requireView()).f(x2.m.e());
    }

    /* access modifiers changed from: protected */
    public void finish(@NotNull o oVar, Object obj, Long l10) {
        if (onFinishCalled(oVar)) {
            setDefaultFragmentResult();
            i0 navigation = getNavigation();
            if (navigation != null) {
                navigation.a(oVar, l10);
            }
        }
    }

    /* access modifiers changed from: protected */
    public final void finishWithResult(int i10, @NotNull Bundle bundle) {
        setResult(i10, bundle);
        finish$default(this, (o) null, (Object) null, (Long) null, 7, (Object) null);
    }

    @NotNull
    public final BaseFragment<S, VM> forResult(String str) {
        Bundle arguments;
        if (!(str == null || (arguments = getArguments()) == null)) {
            arguments.putString("fragment_request_key", str);
        }
        return this;
    }

    @NotNull
    public final com.sumsub.sns.core.analytics.c getAnalyticsDelegate() {
        return new com.sumsub.sns.core.analytics.c(getScreen(), getOpenPayload(), getAppearPayload(), getClosePayload(), getCancelPayload());
    }

    /* access modifiers changed from: protected */
    public final h0 getAppListener() {
        s activity = getActivity();
        if (activity instanceof h0) {
            return (h0) activity;
        }
        return null;
    }

    @NotNull
    public Map<String, Object> getAppearPayload() {
        return this.appearPayload;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final BaseActivity<?, ?> getBaseActivity() {
        return (BaseActivity) getActivity();
    }

    @NotNull
    public Map<String, Object> getCancelPayload() {
        return this.cancelPayload;
    }

    @NotNull
    public Map<String, Object> getClosePayload() {
        return this.closePayload;
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0008, code lost:
        r0 = r0.getString("fragment_request_key");
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String getFragmentRequestKey() {
        /*
            r2 = this;
            android.os.Bundle r0 = r2.getArguments()
            java.lang.String r1 = "fragment_request_key"
            if (r0 == 0) goto L_0x0010
            java.lang.String r0 = r0.getString(r1)
            if (r0 != 0) goto L_0x000f
            goto L_0x0010
        L_0x000f:
            r1 = r0
        L_0x0010:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.presentation.BaseFragment.getFragmentRequestKey():java.lang.String");
    }

    /* access modifiers changed from: protected */
    public abstract int getLayoutId();

    @NotNull
    public String getLogTag() {
        return this.logTag;
    }

    @NotNull
    public Map<String, Object> getOpenPayload() {
        return this.openPayload;
    }

    /* access modifiers changed from: protected */
    public TextView getPoweredByText() {
        View view = getView();
        if (view != null) {
            return (TextView) view.findViewById(R$id.sns_powered);
        }
        return null;
    }

    @NotNull
    public Screen getScreen() {
        return this.screen;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final com.sumsub.sns.core.a getServiceLocator() {
        return getBaseActivity().getServiceLocator();
    }

    /* access modifiers changed from: protected */
    @NotNull
    public abstract VM getViewModel();

    /* access modifiers changed from: protected */
    public void handleEvent(@NotNull SNSViewModel.SNSViewModelEvent sNSViewModelEvent) {
        if (sNSViewModelEvent instanceof SNSViewModel.OpenAppSettings) {
            h.a((Activity) requireActivity());
        } else if (sNSViewModelEvent instanceof SNSViewModel.OpenLocationSourceSettings) {
            startActivity(new Intent("android.settings.LOCATION_SOURCE_SETTINGS"));
        } else if (sNSViewModelEvent instanceof SNSViewModel.ErrorEvent) {
            SNSViewModel.ErrorEvent errorEvent = (SNSViewModel.ErrorEvent) sNSViewModelEvent;
            getBaseActivity().onError(errorEvent.getError(), errorEvent.getButtonText());
        } else if (sNSViewModelEvent instanceof SNSViewModel.OpenUrlEvent) {
            h0 appListener = getAppListener();
            if (appListener != null) {
                appListener.a(((SNSViewModel.OpenUrlEvent) sNSViewModelEvent).getUri());
            }
        } else if (sNSViewModelEvent instanceof SNSViewModel.ShowSupportEvent) {
            i0 navigation = getNavigation();
            if (navigation != null) {
                navigation.a(SNSSupportFragment.Companion.newInstance(), "SNSSupportFragment");
            }
        } else if (sNSViewModelEvent instanceof SNSViewModel.ShowDocumentEvent) {
            h0 appListener2 = getAppListener();
            if (appListener2 != null) {
                appListener2.b(((SNSViewModel.ShowDocumentEvent) sNSViewModelEvent).getDocument());
            }
        } else if (sNSViewModelEvent instanceof SNSViewModel.FinishEvent) {
            SNSViewModel.FinishEvent finishEvent = (SNSViewModel.FinishEvent) sNSViewModelEvent;
            finish(finishEvent.getReason(), finishEvent.getPayload(), finishEvent.getDelay());
        } else if (sNSViewModelEvent instanceof SNSViewModel.ShowProgressEvent) {
            updateShowProgress(((SNSViewModel.ShowProgressEvent) sNSViewModelEvent).getShow());
        }
    }

    /* access modifiers changed from: protected */
    public void handleState(@NotNull S s10, Bundle bundle) {
    }

    /* access modifiers changed from: protected */
    public void handleState(@NotNull S s10, S s11, Bundle bundle) {
        handleState(s10, bundle);
    }

    /* access modifiers changed from: protected */
    public final boolean isForResult() {
        Bundle arguments = getArguments();
        return (arguments != null ? arguments.getString("fragment_request_key") : null) != null;
    }

    /* access modifiers changed from: protected */
    public final boolean isPrepared() {
        return this.isPrepared;
    }

    public boolean isTransparentStatusBar() {
        return this.isTransparentStatusBar;
    }

    /* access modifiers changed from: protected */
    public final void navigateTo(@NotNull Fragment fragment, String str) {
        w.a(this).c(new BaseFragment$navigateTo$1(this, fragment, str, (d<? super BaseFragment$navigateTo$1>) null));
    }

    @NotNull
    public SNSCompletionResult onCancelResult() {
        return new SNSCompletionResult.SuccessTermination((SNSLivenessReason) null, 1, (DefaultConstructorMarker) null);
    }

    public void onCloseButtonClick() {
    }

    public void onCreate(Bundle bundle) {
        Window window;
        this.uniqueIdHolder.onCreate(bundle);
        if (b0.f33428a.isDebug()) {
            com.sumsub.log.a aVar = com.sumsub.log.a.f32454a;
            String logTag2 = getLogTag();
            wg.a.d(aVar, logTag2, "Lifecycle " + this + ".onCreate", (Throwable) null, 4, (Object) null);
        }
        if (bundle != null) {
            this.statusBarColor = bundle.getInt("status_bar_color");
            this.navigationBarColor = bundle.getInt("nav_bar_color");
            this.sysUiVisibility = bundle.getInt("system_ui_visibility");
            this.windowFlags = bundle.getInt("window_flags");
        } else {
            s activity = getActivity();
            if (!(activity == null || (window = activity.getWindow()) == null)) {
                this.statusBarColor = window.getStatusBarColor();
                this.navigationBarColor = window.getNavigationBarColor();
                this.sysUiVisibility = window.getDecorView().getSystemUiVisibility();
                this.windowFlags = window.getAttributes().flags;
            }
        }
        super.onCreate(bundle);
    }

    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(getLayoutId(), viewGroup, false);
    }

    public void onDestroyView() {
        getAnalyticsDelegate().c();
        if (b0.f33428a.isDebug()) {
            com.sumsub.log.a aVar = com.sumsub.log.a.f32454a;
            String a10 = c.a(this);
            wg.a.d(aVar, a10, "Lifecycle " + this + ".onDestroyView", (Throwable) null, 4, (Object) null);
        }
        super.onDestroyView();
    }

    public boolean onFinishCalled(@NotNull o oVar) {
        setDefaultFragmentResult();
        return true;
    }

    public final void onHandleError(@NotNull n nVar) {
        getViewModel().onHandleError(nVar);
    }

    public void onHiddenChanged(boolean z10) {
        super.onHiddenChanged(z10);
        if (b0.f33428a.isDebug()) {
            com.sumsub.log.a aVar = com.sumsub.log.a.f32454a;
            String a10 = c.a(this);
            wg.a.d(aVar, a10, "Lifecycle " + this + ".onHiddenChanged, hidden=" + z10, (Throwable) null, 4, (Object) null);
        }
    }

    public void onResume() {
        super.onResume();
        if (b0.f33428a.isDebug()) {
            com.sumsub.log.a aVar = com.sumsub.log.a.f32454a;
            String logTag2 = getLogTag();
            wg.a.d(aVar, logTag2, "Lifecycle " + this + ".onResume", (Throwable) null, 4, (Object) null);
        }
        getAnalyticsDelegate().b();
    }

    public void onSaveInstanceState(@NotNull Bundle bundle) {
        super.onSaveInstanceState(bundle);
        this.uniqueIdHolder.onSaveInstanceState(bundle);
        bundle.putInt("status_bar_color", this.statusBarColor);
        bundle.putInt("nav_bar_color", this.navigationBarColor);
        bundle.putInt("system_ui_visibility", this.sysUiVisibility);
        bundle.putInt("window_flags", this.windowFlags);
    }

    public void onStart() {
        super.onStart();
        if (b0.f33428a.isDebug()) {
            com.sumsub.log.a aVar = com.sumsub.log.a.f32454a;
            String logTag2 = getLogTag();
            wg.a.d(aVar, logTag2, "Lifecycle " + this + ".onStart", (Throwable) null, 4, (Object) null);
        }
        s activity = getActivity();
        if (activity != null && activity.getWindow() != null && isTransparentStatusBar()) {
            hideSystemUI();
        }
    }

    public void onStop() {
        super.onStop();
        if (b0.f33428a.isDebug()) {
            com.sumsub.log.a aVar = com.sumsub.log.a.f32454a;
            String logTag2 = getLogTag();
            wg.a.d(aVar, logTag2, "Lifecycle " + this + ".onStop", (Throwable) null, 4, (Object) null);
        }
        s activity = getActivity();
        if (activity != null && activity.getWindow() != null && isTransparentStatusBar()) {
            showSystemUI();
        }
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        boolean z10;
        super.onViewCreated(view, bundle);
        if (b0.f33428a.isDebug()) {
            com.sumsub.log.a aVar = com.sumsub.log.a.f32454a;
            String a10 = c.a(this);
            wg.a.d(aVar, a10, "Lifecycle " + this + ".onViewCreated", (Throwable) null, 4, (Object) null);
        }
        getAnalyticsDelegate().d();
        initToolbar();
        x.a(getViewModel().getEvents(), getViewLifecycleOwner(), new BaseFragment$onViewCreated$1(this));
        x.b(getViewModel().getViewModelInternalState(), getViewLifecycleOwner(), new BaseFragment$onViewCreated$2(this, (TextView) view.findViewById(R$id.sns_progress_text), bundle, (d<? super BaseFragment$onViewCreated$2>) null));
        ThemeHelper themeHelper = ThemeHelper.INSTANCE;
        com.sumsub.sns.core.theme.d customTheme = themeHelper.getCustomTheme();
        if (customTheme != null) {
            String metricStyle = themeHelper.getMetricStyle(customTheme, SNSMetricElement.SCREEN_HEADER_ALIGNMENT);
            if (metricStyle != null) {
                TextView textView = (TextView) view.findViewById(R$id.sns_title);
                if (textView != null) {
                    themeHelper.applyThemeGravity(textView, metricStyle);
                }
                TextView textView2 = (TextView) view.findViewById(R$id.sns_subtitle);
                if (textView2 != null) {
                    themeHelper.applyThemeGravity(textView2, metricStyle);
                }
            }
            Float metricDimension = themeHelper.getMetricDimension(customTheme, SNSMetricElement.SCREEN_HORIZONTAL_MARGIN);
            if (metricDimension != null) {
                float floatValue = metricDimension.floatValue();
                ViewGroup viewGroup = (ViewGroup) view.findViewById(R$id.sns_fragment_content);
                if (viewGroup != null) {
                    int i10 = (int) floatValue;
                    viewGroup.setPadding(i10, viewGroup.getPaddingTop(), i10, viewGroup.getPaddingBottom());
                }
                Guideline guideline = (Guideline) view.findViewById(R$id.sns_guideline_start);
                if (guideline != null) {
                    guideline.setGuidelineBegin((int) floatValue);
                }
                Guideline guideline2 = (Guideline) view.findViewById(R$id.sns_guideline_end);
                if (guideline2 != null) {
                    guideline2.setGuidelineEnd((int) floatValue);
                }
            }
            SNSColorElement sNSColorElement = SNSColorElement.CONTENT_WEAK;
            TextView poweredByText = getPoweredByText();
            if (poweredByText != null) {
                z10 = themeHelper.isDarkTheme(poweredByText);
            } else {
                z10 = false;
            }
            Integer color = themeHelper.getColor(customTheme, sNSColorElement, z10);
            if (color != null) {
                int intValue = color.intValue();
                TextView poweredByText2 = getPoweredByText();
                if (poweredByText2 != null) {
                    poweredByText2.setTextColor(intValue);
                }
            }
        }
    }

    /* access modifiers changed from: protected */
    public void onViewReady(Bundle bundle) {
        x.b(on.h.w(getViewModel().getViewState()), (v) this, new BaseFragment$onViewReady$1(this, bundle, (d<? super BaseFragment$onViewReady$1>) null));
    }

    /* access modifiers changed from: protected */
    public final void setResult(int i10, @NotNull Bundle bundle) {
        if (isForResult()) {
            this.isResultSet = true;
            String fragmentRequestKey = getFragmentRequestKey();
            bundle.putInt("fragment_result_key", i10);
            Unit unit = Unit.f39065a;
            z.c(this, fragmentRequestKey, bundle);
        }
    }

    /* access modifiers changed from: protected */
    public void updatePoweredByVisibility(boolean z10) {
        TextView poweredByText = getPoweredByText();
        if (poweredByText != null) {
            h.a((View) poweredByText, z10);
        }
    }

    /* access modifiers changed from: protected */
    public void updateShowProgress(boolean z10) {
        h0 appListener = getAppListener();
        if (appListener != null) {
            appListener.a(z10);
        }
    }
}
