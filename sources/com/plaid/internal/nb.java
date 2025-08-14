package com.plaid.internal;

import android.view.View;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.plaid.internal.core.ui_components.PlaidNavigationBar;
import com.plaid.internal.core.ui_components.PlaidPrimaryButton;
import com.plaid.internal.core.ui_components.PlaidSecondaryButton;
import j3.a;

public final class nb implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    public final LinearLayout f22924a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f22925b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f22926c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ProgressBar f22927d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ImageView f22928e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final WebView f22929f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final PlaidPrimaryButton f22930g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final PlaidSecondaryButton f22931h;

    public nb(@NonNull LinearLayout linearLayout, @NonNull TextView textView, @NonNull LinearLayout linearLayout2, @NonNull TextView textView2, @NonNull ProgressBar progressBar, @NonNull ImageView imageView, @NonNull PlaidNavigationBar plaidNavigationBar, @NonNull WebView webView, @NonNull PlaidPrimaryButton plaidPrimaryButton, @NonNull PlaidSecondaryButton plaidSecondaryButton) {
        this.f22924a = linearLayout;
        this.f22925b = textView;
        this.f22926c = textView2;
        this.f22927d = progressBar;
        this.f22928e = imageView;
        this.f22929f = webView;
        this.f22930g = plaidPrimaryButton;
        this.f22931h = plaidSecondaryButton;
    }

    @NonNull
    public View getRoot() {
        return this.f22924a;
    }
}
