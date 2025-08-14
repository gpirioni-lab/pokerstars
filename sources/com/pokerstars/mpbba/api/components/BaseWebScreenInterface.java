package com.pokerstars.mpbba.api.components;

import android.webkit.WebView;
import androidx.annotation.NonNull;
import com.pokerstars.mpbba.api.FragmentDelegate;
import com.pokerstars.mpsrv.Error;

public interface BaseWebScreenInterface extends FragmentDelegate {
    void attach(WebView webView);

    void close();

    void onError(@NonNull Error error);

    void onLogout();

    void showLoadingViewVisible(boolean z10);
}
