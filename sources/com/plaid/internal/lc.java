package com.plaid.internal;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.plaid.internal.core.ui_components.PlaidSecondaryButton;
import j3.a;

public final class lc implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    public final LinearLayout f22765a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final PlaidSecondaryButton f22766b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f22767c;

    public lc(@NonNull LinearLayout linearLayout, @NonNull PlaidSecondaryButton plaidSecondaryButton, @NonNull TextView textView) {
        this.f22765a = linearLayout;
        this.f22766b = plaidSecondaryButton;
        this.f22767c = textView;
    }

    @NonNull
    public LinearLayout a() {
        return this.f22765a;
    }

    @NonNull
    public View getRoot() {
        return this.f22765a;
    }
}
