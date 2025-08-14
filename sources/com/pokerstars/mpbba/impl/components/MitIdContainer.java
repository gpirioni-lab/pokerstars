package com.pokerstars.mpbba.impl.components;

import android.webkit.WebSettings;
import com.pokerstars.mpsrv.UrlResolver;
import org.jetbrains.annotations.NotNull;

public final class MitIdContainer extends StarsWebViewContainer {
    /* access modifiers changed from: protected */
    @NotNull
    public String getWebTag() {
        return "";
    }

    /* access modifiers changed from: protected */
    public void initWebSettings(@NotNull WebSettings webSettings) {
        super.initWebSettings(webSettings);
        webSettings.setSupportMultipleWindows(true);
    }

    /* access modifiers changed from: protected */
    public void onMitIdUpdated(@NotNull String str) {
        super.onMitIdUpdated(str);
        closeWebScreen();
    }

    /* access modifiers changed from: protected */
    public long resolveUrl() {
        return UrlResolver.resolveMitIdURL();
    }
}
