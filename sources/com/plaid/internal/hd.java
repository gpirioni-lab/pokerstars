package com.plaid.internal;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatImageView;
import com.plaid.internal.core.ui_components.PlaidNavigationBar;
import com.plaid.internal.core.ui_components.PlaidPrimaryButton;
import j3.a;

public final class hd implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    public final LinearLayout f22271a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f22272b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final LinearLayout f22273c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f22274d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final AppCompatImageView f22275e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final AppCompatImageView f22276f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final PlaidPrimaryButton f22277g;

    public hd(@NonNull LinearLayout linearLayout, @NonNull LinearLayout linearLayout2, @NonNull TextView textView, @NonNull LinearLayout linearLayout3, @NonNull TextView textView2, @NonNull AppCompatImageView appCompatImageView, @NonNull AppCompatImageView appCompatImageView2, @NonNull PlaidNavigationBar plaidNavigationBar, @NonNull PlaidPrimaryButton plaidPrimaryButton) {
        this.f22271a = linearLayout;
        this.f22272b = textView;
        this.f22273c = linearLayout3;
        this.f22274d = textView2;
        this.f22275e = appCompatImageView;
        this.f22276f = appCompatImageView2;
        this.f22277g = plaidPrimaryButton;
    }

    @NonNull
    public View getRoot() {
        return this.f22271a;
    }
}
