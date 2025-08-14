package com.plaid.internal;

import android.webkit.WebView;
import android.webkit.WebViewClient;

public final class g1 extends WebViewClient {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ e1 f22202a;

    public g1(e1 e1Var) {
        this.f22202a = e1Var;
    }

    public void onPageFinished(WebView webView, String str) {
        super.onPageFinished(webView, str);
        nb nbVar = this.f22202a.f22070e;
        nb nbVar2 = null;
        if (nbVar == null) {
            nbVar = null;
        }
        nbVar.f22927d.setVisibility(8);
        nb nbVar3 = this.f22202a.f22070e;
        if (nbVar3 != null) {
            nbVar2 = nbVar3;
        }
        nbVar2.f22929f.setVisibility(0);
    }
}
