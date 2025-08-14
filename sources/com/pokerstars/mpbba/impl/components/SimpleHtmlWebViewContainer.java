package com.pokerstars.mpbba.impl.components;

import android.text.TextUtils;
import android.util.Base64;
import com.pokerstars.mpbba.impl.components.BaseWebViewContainer;
import java.nio.charset.StandardCharsets;

public class SimpleHtmlWebViewContainer extends BaseWebViewContainer {
    private String htmlText;

    /* access modifiers changed from: protected */
    public void load() {
        if (this.webView != null && !TextUtils.isEmpty(this.htmlText)) {
            this.webView.loadData(Base64.encodeToString(this.htmlText.getBytes(StandardCharsets.UTF_8), 0), "text/html; charset=utf-8", "base64");
            setState(BaseWebViewContainer.State.LOADED);
        }
    }

    public void setHtmlText(String str) {
        this.htmlText = str;
        load();
    }
}
