package com.pokerstars.mpbba.impl.components;

import android.webkit.WebSettings;
import androidx.annotation.NonNull;

public class MessageBoxWebContainer extends SimpleHtmlWebViewContainer {
    /* access modifiers changed from: protected */
    public void initWebSettings(@NonNull WebSettings webSettings) {
        super.initWebSettings(webSettings);
        webSettings.setSupportZoom(false);
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Code restructure failed: missing block: B:2:0x000c, code lost:
        r0 = (com.pokerstars.mpbba.impl.components.MessageBoxFragmentImpl) r0;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean processURL(com.pokerstars.mpbba.impl.components.WebViewScreenUtils.UriDetails r3) {
        /*
            r2 = this;
            boolean r3 = super.processURL(r3)
            androidx.fragment.app.Fragment r0 = r2.getFragment()
            boolean r1 = r0 instanceof com.pokerstars.mpbba.impl.components.MessageBoxFragmentImpl
            if (r1 == 0) goto L_0x001d
            com.pokerstars.mpbba.impl.components.MessageBoxFragmentImpl r0 = (com.pokerstars.mpbba.impl.components.MessageBoxFragmentImpl) r0
            com.pokerstars.mpbba.api.MessageBoxFragmentData r1 = r0.getFragmentData()
            if (r1 == 0) goto L_0x001d
            boolean r1 = r1.isAutoDismissOnHrefClick()
            if (r1 == 0) goto L_0x001d
            r0.dismissAllowingStateLoss()
        L_0x001d:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.mpbba.impl.components.MessageBoxWebContainer.processURL(com.pokerstars.mpbba.impl.components.WebViewScreenUtils$UriDetails):boolean");
    }
}
