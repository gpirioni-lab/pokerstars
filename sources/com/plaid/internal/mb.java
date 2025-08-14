package com.plaid.internal;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.plaid.internal.core.ui_components.PlaidInstitutionHeaderItem;
import com.plaid.internal.core.ui_components.PlaidNavigationBar;
import com.plaid.internal.core.ui_components.PlaidPrimaryButton;
import com.plaid.internal.core.ui_components.PlaidSecondaryButton;
import j3.a;

public final class mb implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    public final LinearLayout f22848a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f22849b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageView f22850c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final PlaidInstitutionHeaderItem f22851d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final PlaidPrimaryButton f22852e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final PlaidSecondaryButton f22853f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final LinearLayout f22854g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f22855h;

    public mb(@NonNull LinearLayout linearLayout, @NonNull TextView textView, @NonNull ImageView imageView, @NonNull PlaidInstitutionHeaderItem plaidInstitutionHeaderItem, @NonNull PlaidNavigationBar plaidNavigationBar, @NonNull PlaidPrimaryButton plaidPrimaryButton, @NonNull LinearLayout linearLayout2, @NonNull PlaidSecondaryButton plaidSecondaryButton, @NonNull LinearLayout linearLayout3, @NonNull TextView textView2) {
        this.f22848a = linearLayout;
        this.f22849b = textView;
        this.f22850c = imageView;
        this.f22851d = plaidInstitutionHeaderItem;
        this.f22852e = plaidPrimaryButton;
        this.f22853f = plaidSecondaryButton;
        this.f22854g = linearLayout3;
        this.f22855h = textView2;
    }

    @NonNull
    public View getRoot() {
        return this.f22848a;
    }
}
