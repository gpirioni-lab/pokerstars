package com.pokerstars.casinog.fragments;

import android.content.Context;
import android.graphics.Point;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.s;
import com.pokerstars.mf.g3;
import com.pokerstars.mpbba.R;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpbba.api.components.BaseWebScreenInterface;
import com.pokerstars.mpbba.api.utils.MessageBoxUtils;
import com.pokerstars.mpbba.impl.activities.BaseActivityImpl;
import com.pokerstars.mpbba.impl.components.BaseWebViewContainer;
import com.pokerstars.mpbba.impl.components.WebComponentVisualInterface;
import com.pokerstars.mpbba.impl.components.h0;
import com.pokerstars.mpbba.impl.utils.DisplayUtils;
import com.pokerstars.mpsrv.Error;

public abstract class j5 extends q implements BaseWebScreenInterface, WebComponentVisualInterface {
    private float O = 0.0f;
    private float P = 0.0f;
    protected BaseWebViewContainer Q;
    protected View R;
    protected ViewGroup S;

    /* access modifiers changed from: protected */
    public float E0() {
        return 0.0f;
    }

    /* access modifiers changed from: protected */
    public void F0() {
        if (this.Q == null) {
            this.Q = (BaseWebViewContainer) g3.q(this);
        }
        if (this.Q == null) {
            this.Q = getWebViewContainer();
        }
        this.Q.connectScreen(this);
        this.Q.loadUrl();
    }

    public void attach(@NonNull WebView webView) {
        ViewGroup viewGroup = this.S;
        if (viewGroup != null) {
            viewGroup.addView(webView);
        }
    }

    public void close() {
        g3.f(this, Navigator.AnimationType.SYMMETRIC, (Navigator.OnCompletedListener) null);
    }

    public Fragment getFragment() {
        return this;
    }

    public float getRequestedMinimumHeightPercent() {
        return this.O;
    }

    public float getRequestedMinimumWidthPercent() {
        return this.P;
    }

    @Nullable
    public Context getVisualInterfaceContext() {
        return getActivity();
    }

    public /* synthetic */ boolean handleBackPressed() {
        return h0.c(this);
    }

    public /* synthetic */ boolean isLeftBackButtonVisible() {
        return h0.d(this);
    }

    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        ViewGroup viewGroup2 = (ViewGroup) layoutInflater.inflate(R.layout.webview_screen, viewGroup, false);
        this.R = viewGroup2.findViewById(R.id.webview_screen_loading_container);
        this.S = (ViewGroup) viewGroup2.findViewById(R.id.webview_screen_web_view_parent);
        return viewGroup2;
    }

    public void onDestroy() {
        BaseWebViewContainer baseWebViewContainer = this.Q;
        if (baseWebViewContainer != null) {
            baseWebViewContainer.disconnectWebView(this);
            if (isRemoving() || getActivity() == null || getActivity().isFinishing()) {
                this.Q.recycleContainer();
            }
            this.Q = null;
        }
        super.onDestroy();
    }

    public void onDestroyView() {
        super.onDestroyView();
        this.R = null;
        this.S = null;
    }

    public void onError(@NonNull Error error) {
        MessageBoxUtils.showErrorMessage(error, false, this);
    }

    public /* synthetic */ void onExpandRequest() {
        h0.f(this);
    }

    public void onLogout() {
        g3.f(this, Navigator.AnimationType.SYMMETRIC, (Navigator.OnCompletedListener) null);
    }

    public void onPause() {
        super.onPause();
        BaseWebViewContainer baseWebViewContainer = this.Q;
        if (baseWebViewContainer != null) {
            baseWebViewContainer.onPause();
        }
    }

    public /* synthetic */ void onPerformLogin(String str, String str2) {
        h0.g(this, str, str2);
    }

    public void onResume() {
        super.onResume();
        BaseWebViewContainer baseWebViewContainer = this.Q;
        if (baseWebViewContainer != null) {
            baseWebViewContainer.onResume();
        }
    }

    public void onSetSize(WebComponentVisualInterface.SetSizeData setSizeData) {
        Toolbar toolbarView;
        if (setSizeData.requestedHeight > 0.0f || setSizeData.requestedWidth > 0.0f) {
            Point screenSize = DisplayUtils.getScreenSize(getContext());
            if (screenSize.y > 0 && screenSize.x > 0) {
                int i10 = 0;
                s activity = getActivity();
                if ((activity instanceof BaseActivityImpl) && (toolbarView = ((BaseActivityImpl) activity).getToolbarView()) != null) {
                    i10 = toolbarView.getMeasuredHeight();
                }
                this.O = Math.min(1.0f, (((float) (((int) DisplayUtils.webPointsToDp(getContext(), setSizeData.requestedHeight)) + i10)) / ((float) screenSize.y)) + E0());
                this.P = Math.min(1.0f, ((float) ((int) DisplayUtils.webPointsToDp(getContext(), setSizeData.requestedWidth))) / ((float) screenSize.x));
            }
            g3.X(this, (Navigator.OnCompletedListener) null);
        }
    }

    public void onStart() {
        super.onStart();
        F0();
    }

    public void onStop() {
        super.onStop();
        BaseWebViewContainer baseWebViewContainer = this.Q;
        if (baseWebViewContainer != null) {
            g3.T(this, baseWebViewContainer);
        }
    }

    public /* synthetic */ void onUpdateMinHeight(float f10) {
        h0.i(this, f10);
    }

    public /* synthetic */ void onWebViewTitleUpdated() {
        h0.j(this);
    }

    public boolean shouldClose() {
        BaseWebViewContainer baseWebViewContainer = this.Q;
        return baseWebViewContainer == null || baseWebViewContainer.shouldClose();
    }

    public void showLoadingViewVisible(boolean z10) {
        int i10;
        View view = this.R;
        if (view != null) {
            if (z10) {
                i10 = 0;
            } else {
                i10 = 8;
            }
            view.setVisibility(i10);
        }
    }

    public /* synthetic */ void updateNavigationElements() {
        h0.m(this);
    }
}
