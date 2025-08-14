package com.plaid.internal;

import android.view.View;
import androidx.annotation.NonNull;
import com.plaid.core.webview.PlaidWebview;
import j3.a;

public final class wd implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    public final PlaidWebview f23536a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final PlaidWebview f23537b;

    public wd(@NonNull PlaidWebview plaidWebview, @NonNull PlaidWebview plaidWebview2) {
        this.f23536a = plaidWebview;
        this.f23537b = plaidWebview2;
    }

    @NonNull
    public View getRoot() {
        return this.f23536a;
    }
}
