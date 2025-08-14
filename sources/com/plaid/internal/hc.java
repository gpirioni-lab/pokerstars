package com.plaid.internal;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.plaid.internal.core.ui_components.PlaidInstitutionHeaderItem;
import com.plaid.internal.core.ui_components.PlaidNavigationBar;
import com.plaid.internal.core.ui_components.PlaidPrimaryButton;
import j3.a;

public final class hc implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    public final LinearLayout f22264a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final RecyclerView f22265b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f22266c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final PlaidInstitutionHeaderItem f22267d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f22268e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final PlaidPrimaryButton f22269f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final LinearLayout f22270g;

    public hc(@NonNull LinearLayout linearLayout, @NonNull RecyclerView recyclerView, @NonNull TextView textView, @NonNull PlaidInstitutionHeaderItem plaidInstitutionHeaderItem, @NonNull PlaidNavigationBar plaidNavigationBar, @NonNull TextView textView2, @NonNull LinearLayout linearLayout2, @NonNull PlaidPrimaryButton plaidPrimaryButton, @NonNull LinearLayout linearLayout3) {
        this.f22264a = linearLayout;
        this.f22265b = recyclerView;
        this.f22266c = textView;
        this.f22267d = plaidInstitutionHeaderItem;
        this.f22268e = textView2;
        this.f22269f = plaidPrimaryButton;
        this.f22270g = linearLayout3;
    }

    @NonNull
    public View getRoot() {
        return this.f22264a;
    }
}
