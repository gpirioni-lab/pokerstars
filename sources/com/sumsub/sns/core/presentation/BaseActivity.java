package com.sumsub.sns.core.presentation;

import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.d;
import androidx.lifecycle.v;
import com.sumsub.sns.core.R$id;
import com.sumsub.sns.core.R$style;
import com.sumsub.sns.core.a;
import com.sumsub.sns.core.analytics.Screen;
import com.sumsub.sns.core.analytics.c;
import com.sumsub.sns.core.common.SNSSession;
import com.sumsub.sns.core.common.b0;
import com.sumsub.sns.core.common.h;
import com.sumsub.sns.core.common.x;
import com.sumsub.sns.core.data.model.n;
import com.sumsub.sns.core.presentation.base.SNSViewModel;
import com.sumsub.sns.core.presentation.base.SNSViewModel.SNSViewModelState;
import com.sumsub.sns.core.presentation.helper.ThemeHelper;
import com.sumsub.sns.core.theme.SNSColorElement;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import sk.m;

@Metadata(bv = {}, d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001=\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\u000e\b\u0001\u0010\u0004*\b\u0012\u0004\u0012\u00028\u00000\u00032\u00020\u0005B\u0007¢\u0006\u0004\bO\u0010PJ\u0012\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014J\u0012\u0010\n\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0015J\b\u0010\u000b\u001a\u00020\bH\u0014J\u0010\u0010\u000e\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\fH\u0014J\u0010\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0006H\u0014J\b\u0010\u0011\u001a\u00020\bH$J\b\u0010\u0012\u001a\u00020\bH\u0014J\b\u0010\u0013\u001a\u00020\bH\u0014J\b\u0010\u0014\u001a\u00020\bH\u0016J\b\u0010\u0016\u001a\u00020\u0015H$J\u0010\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u0017H\u0015J\u0017\u0010\u001b\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ\u001c\u0010!\u001a\u00020\b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016R\u001b\u0010'\u001a\u00020\"8FX\u0002¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R&\u0010*\u001a\u000e\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020)0(8\u0016X\u0004¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R&\u0010.\u001a\u000e\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020)0(8\u0016X\u0004¢\u0006\f\n\u0004\b.\u0010+\u001a\u0004\b/\u0010-R&\u00100\u001a\u000e\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020)0(8\u0016X\u0004¢\u0006\f\n\u0004\b0\u0010+\u001a\u0004\b1\u0010-R&\u00102\u001a\u000e\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020)0(8\u0016X\u0004¢\u0006\f\n\u0004\b2\u0010+\u001a\u0004\b3\u0010-R$\u00105\u001a\u00020\f2\u0006\u00104\u001a\u00020\f8\u0004@BX\u000e¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b5\u00107R\u001b\u0010<\u001a\u0002088FX\u0002¢\u0006\f\n\u0004\b9\u0010$\u001a\u0004\b:\u0010;R \u0010>\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010=8\u0002X\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0014\u0010B\u001a\u00028\u00018$X¤\u0004¢\u0006\u0006\u001a\u0004\b@\u0010AR\u0014\u0010F\u001a\u00020C8DX\u0004¢\u0006\u0006\u001a\u0004\bD\u0010ER\u0016\u0010J\u001a\u0004\u0018\u00010G8TX\u0004¢\u0006\u0006\u001a\u0004\bH\u0010IR\u0014\u0010N\u001a\u00020K8&X¦\u0004¢\u0006\u0006\u001a\u0004\bL\u0010M¨\u0006Q"}, d2 = {"Lcom/sumsub/sns/core/presentation/BaseActivity;", "Lcom/sumsub/sns/core/presentation/base/SNSViewModel$SNSViewModelState;", "S", "Lcom/sumsub/sns/core/presentation/base/SNSViewModel;", "VM", "Landroidx/appcompat/app/d;", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "onViewReady", "onDestroy", "", "hideLogo", "updatePoweredByVisibility", "outState", "onSaveInstanceState", "onCancelByHost", "onResume", "onPause", "onBackPressed", "", "getLayoutId", "Lcom/sumsub/sns/core/presentation/base/SNSViewModel$SNSViewModelEvent;", "event", "handleEvent", "state", "handleState", "(Lcom/sumsub/sns/core/presentation/base/SNSViewModel$SNSViewModelState;)V", "Lcom/sumsub/sns/core/data/model/n;", "error", "", "buttonText", "onError", "Lcom/sumsub/sns/core/a;", "serviceLocator$delegate", "Lsk/m;", "getServiceLocator", "()Lcom/sumsub/sns/core/a;", "serviceLocator", "", "", "openPayload", "Ljava/util/Map;", "getOpenPayload", "()Ljava/util/Map;", "appearPayload", "getAppearPayload", "cancelPayload", "getCancelPayload", "closePayload", "getClosePayload", "<set-?>", "isPrepared", "Z", "()Z", "Lcom/sumsub/sns/core/analytics/c;", "analyticsDelegate$delegate", "getAnalyticsDelegate", "()Lcom/sumsub/sns/core/analytics/c;", "analyticsDelegate", "com/sumsub/sns/core/presentation/BaseActivity$broadcastReceiver$1", "broadcastReceiver", "Lcom/sumsub/sns/core/presentation/BaseActivity$broadcastReceiver$1;", "getViewModel", "()Lcom/sumsub/sns/core/presentation/base/SNSViewModel;", "viewModel", "Lcom/sumsub/sns/core/common/SNSSession;", "getSession", "()Lcom/sumsub/sns/core/common/SNSSession;", "session", "Landroid/widget/TextView;", "getPoweredByText", "()Landroid/widget/TextView;", "poweredByText", "Lcom/sumsub/sns/core/analytics/Screen;", "getScreen", "()Lcom/sumsub/sns/core/analytics/Screen;", "screen", "<init>", "()V", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1})
public abstract class BaseActivity<S extends SNSViewModel.SNSViewModelState, VM extends SNSViewModel<S>> extends d {
    @NotNull
    private final m analyticsDelegate$delegate = o.a(new BaseActivity$analyticsDelegate$2(this));
    @NotNull
    private final Map<String, String> appearPayload = n0.i();
    @NotNull
    private final BaseActivity$broadcastReceiver$1 broadcastReceiver = new BaseActivity$broadcastReceiver$1(this);
    @NotNull
    private final Map<String, String> cancelPayload = n0.i();
    @NotNull
    private final Map<String, String> closePayload = n0.i();
    /* access modifiers changed from: private */
    public boolean isPrepared;
    @NotNull
    private final Map<String, String> openPayload = n0.i();
    @NotNull
    private final m serviceLocator$delegate = o.a(new BaseActivity$serviceLocator$2(this));

    @NotNull
    public final c getAnalyticsDelegate() {
        return (c) this.analyticsDelegate$delegate.getValue();
    }

    @NotNull
    public Map<String, String> getAppearPayload() {
        return this.appearPayload;
    }

    @NotNull
    public Map<String, String> getCancelPayload() {
        return this.cancelPayload;
    }

    @NotNull
    public Map<String, String> getClosePayload() {
        return this.closePayload;
    }

    /* access modifiers changed from: protected */
    public abstract int getLayoutId();

    @NotNull
    public Map<String, String> getOpenPayload() {
        return this.openPayload;
    }

    /* access modifiers changed from: protected */
    public TextView getPoweredByText() {
        return (TextView) findViewById(R$id.sns_powered);
    }

    @NotNull
    public abstract Screen getScreen();

    @NotNull
    public final a getServiceLocator() {
        return (a) this.serviceLocator$delegate.getValue();
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final SNSSession getSession() {
        return (SNSSession) getIntent().getParcelableExtra("sns_extra_session");
    }

    /* access modifiers changed from: protected */
    @NotNull
    public abstract VM getViewModel();

    /* access modifiers changed from: protected */
    public void handleEvent(@NotNull SNSViewModel.SNSViewModelEvent sNSViewModelEvent) {
        if (sNSViewModelEvent instanceof SNSViewModel.ErrorEvent) {
            SNSViewModel.ErrorEvent errorEvent = (SNSViewModel.ErrorEvent) sNSViewModelEvent;
            onError(errorEvent.getError(), errorEvent.getButtonText());
        }
    }

    /* access modifiers changed from: protected */
    public void handleState(@NotNull S s10) {
    }

    /* access modifiers changed from: protected */
    public final boolean isPrepared() {
        return this.isPrepared;
    }

    public void onBackPressed() {
        super.onBackPressed();
        getAnalyticsDelegate().a(true);
    }

    /* access modifiers changed from: protected */
    public abstract void onCancelByHost();

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        int i10;
        Integer color;
        SNSSession sNSSession;
        getAnalyticsDelegate().d();
        if (b0.f33428a.isDebug()) {
            wg.a.d(com.sumsub.log.a.f32454a, com.sumsub.log.c.a(this), getClass().getSimpleName() + ".onCreate", (Throwable) null, 4, (Object) null);
        }
        if (bundle != null && bundle.containsKey("sns_extra_session")) {
            Parcelable parcelable = bundle.getParcelable("sns_extra_session");
            if (parcelable instanceof SNSSession) {
                sNSSession = (SNSSession) parcelable;
            } else {
                sNSSession = null;
            }
            if (sNSSession != null) {
                getIntent().putExtra("sns_extra_session", sNSSession);
            }
        }
        getServiceLocator().w().a(getSession().getSessionId());
        Integer theme = getServiceLocator().v().getTheme();
        if (theme != null) {
            i10 = theme.intValue();
        } else {
            i10 = R$style.Theme_SNSCore;
        }
        setTheme(i10);
        super.onCreate(bundle);
        setContentView(getLayoutId());
        ThemeHelper themeHelper = ThemeHelper.INSTANCE;
        com.sumsub.sns.core.theme.d customTheme = themeHelper.getCustomTheme();
        if (!(customTheme == null || (color = themeHelper.getColor(customTheme, SNSColorElement.STATUS_BAR_COLOR, h.a(getResources().getConfiguration()))) == null)) {
            int intValue = color.intValue();
            getWindow().addFlags(Integer.MIN_VALUE);
            getWindow().setStatusBarColor(intValue);
        }
        x.a(getViewModel().getEvents(), (v) this, new BaseActivity$onCreate$3(this));
        x.b(getViewModel().getViewModelInternalState(), (v) this, new BaseActivity$onCreate$4(this, (TextView) findViewById(R$id.sns_progress_text), bundle, (kotlin.coroutines.d<? super BaseActivity$onCreate$4>) null));
        x.b(on.h.w(getViewModel().getViewState()), (v) this, new BaseActivity$onCreate$5(this));
    }

    /* access modifiers changed from: protected */
    public void onDestroy() {
        if (b0.f33428a.isDebug()) {
            com.sumsub.log.a aVar = com.sumsub.log.a.f32454a;
            String a10 = com.sumsub.log.c.a(this);
            wg.a.d(aVar, a10, getClass().getSimpleName() + ".onDestroy", (Throwable) null, 4, (Object) null);
        }
        getAnalyticsDelegate().c();
        super.onDestroy();
    }

    public void onError(n nVar, CharSequence charSequence) {
    }

    /* access modifiers changed from: protected */
    public void onPause() {
        unregisterReceiver(this.broadcastReceiver);
        super.onPause();
    }

    /* access modifiers changed from: protected */
    public void onResume() {
        super.onResume();
        getAnalyticsDelegate().b();
        registerReceiver(this.broadcastReceiver, new IntentFilter("com.sumsub.sns.intent.ACTION_CLOSE"));
    }

    /* access modifiers changed from: protected */
    public void onSaveInstanceState(@NotNull Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putParcelable("sns_extra_session", getServiceLocator().v());
    }

    /* access modifiers changed from: protected */
    public void onViewReady(Bundle bundle) {
    }

    /* access modifiers changed from: protected */
    public void updatePoweredByVisibility(boolean z10) {
        TextView textView = (TextView) findViewById(R$id.sns_powered);
        if (textView != null) {
            h.a((View) textView, z10);
        }
    }
}
