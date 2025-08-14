package com.pokerstars.mpbba.impl.components;

import android.content.Context;
import android.view.View;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.pokerstars.mpsrv.Error;

public interface WebComponentVisualInterface {

    public static class SetSizeData {
        public float maxHeight = 0.0f;
        public float maxWidth = 0.0f;
        public float minHeight = 0.0f;
        public float minWidth = 0.0f;
        public float requestedHeight = 0.0f;
        public float requestedWidth = 0.0f;
    }

    void attach(@NonNull WebView webView);

    void close();

    @Nullable
    Fragment getFragment();

    @Nullable
    View getView();

    @Nullable
    Context getVisualInterfaceContext();

    @NonNull
    BaseWebViewContainer getWebViewContainer();

    boolean handleBackPressed();

    boolean isLeftBackButtonVisible();

    void onError(@NonNull Error error);

    void onExpandRequest();

    void onLogout();

    void onPerformLogin(String str, String str2);

    void onSetSize(@NonNull SetSizeData setSizeData);

    void onUpdateMinHeight(float f10);

    void onWebViewTitleUpdated();

    boolean shouldClose();

    void showLoadingViewVisible(boolean z10);

    void updateNavigationElements();
}
