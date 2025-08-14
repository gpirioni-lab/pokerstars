package com.plaid.internal;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.plaid.internal.core.ui_components.PlaidInstitutionHeaderItem;
import com.plaid.internal.core.ui_components.PlaidNavigationBar;
import com.plaid.internal.core.ui_components.PlaidPrimaryButton;
import j3.a;

public final class id implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    public final LinearLayout f22380a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f22381b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f22382c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final LinearLayout f22383d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final PlaidInstitutionHeaderItem f22384e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final PlaidPrimaryButton f22385f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final ImageView f22386g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final LinearLayout f22387h;

    public id(@NonNull LinearLayout linearLayout, @NonNull TextView textView, @NonNull LinearLayout linearLayout2, @NonNull TextView textView2, @NonNull LinearLayout linearLayout3, @NonNull PlaidInstitutionHeaderItem plaidInstitutionHeaderItem, @NonNull PlaidNavigationBar plaidNavigationBar, @NonNull PlaidPrimaryButton plaidPrimaryButton, @NonNull ImageView imageView, @NonNull LinearLayout linearLayout4) {
        this.f22380a = linearLayout;
        this.f22381b = textView;
        this.f22382c = textView2;
        this.f22383d = linearLayout3;
        this.f22384e = plaidInstitutionHeaderItem;
        this.f22385f = plaidPrimaryButton;
        this.f22386g = imageView;
        this.f22387h = linearLayout4;
    }

    @NonNull
    public View getRoot() {
        return this.f22380a;
    }
}
