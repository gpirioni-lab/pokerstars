package com.pokerstars.mpbba.impl.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.pokerstars.mpbba.api.FragmentDelegate;
import com.pokerstars.mpbba.impl.components.BaseWebViewContainer;
import com.pokerstars.mpbba.impl.components.WebComponentVisualInterface;
import com.pokerstars.mpbba.impl.components.h0;
import com.pokerstars.mpsrv.Error;
import java.lang.ref.WeakReference;

public abstract class BaseWebViewHolderView extends FrameLayout implements WebComponentVisualInterface {
    @NonNull
    protected WeakReference<Delegate> delegate;
    @NonNull
    protected WeakReference<Fragment> fragment;
    @Nullable
    protected BaseWebViewContainer webViewContainer;

    public interface Delegate {
        void onCloseRequested();

        void onWebViewTitleUpdated();

        void showLoadingViewVisible(boolean z10);

        void updateNavigationElements();
    }

    public BaseWebViewHolderView(@NonNull Context context) {
        this(context, (AttributeSet) null);
    }

    public void attach(@NonNull WebView webView) {
        addView(webView);
    }

    public boolean canInitWebViewContainer() {
        return true;
    }

    public void close() {
        Delegate delegate2 = this.delegate.get();
        if (delegate2 != null) {
            delegate2.onCloseRequested();
        }
    }

    @Nullable
    public Fragment getFragment() {
        return this.fragment.get();
    }

    public String getStyleName() {
        Fragment fragment2 = this.fragment.get();
        if (fragment2 instanceof FragmentDelegate) {
            return ((FragmentDelegate) fragment2).getStyleName();
        }
        return null;
    }

    @Nullable
    public View getView() {
        return this;
    }

    public boolean handleBackPressed() {
        BaseWebViewContainer baseWebViewContainer = this.webViewContainer;
        if (baseWebViewContainer != null) {
            return baseWebViewContainer.onBackPressed();
        }
        return false;
    }

    public void initWebViewContainer() {
        if (this.webViewContainer == null && canInitWebViewContainer()) {
            this.webViewContainer = getWebViewContainer();
        }
    }

    public boolean isLeftBackButtonVisible() {
        BaseWebViewContainer baseWebViewContainer = this.webViewContainer;
        if (baseWebViewContainer != null) {
            return baseWebViewContainer.isBackButtonVisible();
        }
        return false;
    }

    /* access modifiers changed from: protected */
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        BaseWebViewContainer baseWebViewContainer = this.webViewContainer;
        if (baseWebViewContainer != null) {
            baseWebViewContainer.connectScreen(this);
            this.webViewContainer.loadUrl();
        }
    }

    /* access modifiers changed from: protected */
    public void onDetachedFromWindow() {
        BaseWebViewContainer baseWebViewContainer = this.webViewContainer;
        if (baseWebViewContainer != null) {
            baseWebViewContainer.disconnectWebView(this);
        }
        super.onDetachedFromWindow();
    }

    public /* synthetic */ void onError(Error error) {
        h0.e(this, error);
    }

    public void onExpandRequest() {
    }

    public void onLogout() {
        removeAllViews();
    }

    public /* synthetic */ void onPerformLogin(String str, String str2) {
        h0.g(this, str, str2);
    }

    public /* synthetic */ void onSetSize(WebComponentVisualInterface.SetSizeData setSizeData) {
        h0.h(this, setSizeData);
    }

    public void onUpdateMinHeight(float f10) {
    }

    public void onWebViewTitleUpdated() {
        Delegate delegate2 = this.delegate.get();
        if (delegate2 != null) {
            delegate2.onWebViewTitleUpdated();
        }
    }

    public void setDelegate(@Nullable Delegate delegate2) {
        this.delegate = new WeakReference<>(delegate2);
    }

    public void setFragment(@Nullable Fragment fragment2) {
        this.fragment = new WeakReference<>(fragment2);
    }

    public boolean shouldClose() {
        BaseWebViewContainer baseWebViewContainer = this.webViewContainer;
        if (baseWebViewContainer != null) {
            return baseWebViewContainer.shouldClose();
        }
        return true;
    }

    public boolean showLeftBackButton() {
        BaseWebViewContainer baseWebViewContainer = this.webViewContainer;
        if (baseWebViewContainer != null) {
            return baseWebViewContainer.showLeftBackButton();
        }
        return false;
    }

    public void showLoadingViewVisible(boolean z10) {
        Delegate delegate2 = this.delegate.get();
        if (delegate2 != null) {
            delegate2.showLoadingViewVisible(z10);
        }
    }

    public void updateNavigationElements() {
        Delegate delegate2 = this.delegate.get();
        if (delegate2 != null) {
            delegate2.updateNavigationElements();
        }
    }

    public BaseWebViewHolderView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BaseWebViewHolderView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.webViewContainer = null;
        this.delegate = new WeakReference<>((Object) null);
        this.fragment = new WeakReference<>((Object) null);
        initWebViewContainer();
    }
}
