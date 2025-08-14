package com.plaid.internal;

import android.view.View;
import android.webkit.WebView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.plaid.internal.core.ui_components.PlaidInstitutionHeaderItem;
import com.plaid.internal.core.ui_components.PlaidNavigationBar;
import j3.a;

public final class pb implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    public final LinearLayout f23106a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final WebView f23107b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f23108c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final PlaidInstitutionHeaderItem f23109d;

    public pb(@NonNull LinearLayout linearLayout, @NonNull WebView webView, @NonNull TextView textView, @NonNull PlaidInstitutionHeaderItem plaidInstitutionHeaderItem, @NonNull PlaidNavigationBar plaidNavigationBar) {
        this.f23106a = linearLayout;
        this.f23107b = webView;
        this.f23108c = textView;
        this.f23109d = plaidInstitutionHeaderItem;
    }

    @NonNull
    public View getRoot() {
        return this.f23106a;
    }
}
