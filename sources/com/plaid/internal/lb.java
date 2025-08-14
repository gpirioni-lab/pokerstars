package com.plaid.internal;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.plaid.internal.core.ui_components.PlaidInstitutionHeaderItem;
import com.plaid.internal.core.ui_components.PlaidNavigationBar;
import com.plaid.internal.core.ui_components.PlaidPrimaryButton;
import com.plaid.internal.core.ui_components.PlaidTertiaryButton;
import j3.a;

public final class lb implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    public final LinearLayout f22758a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f22759b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageView f22760c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final RecyclerView f22761d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final PlaidInstitutionHeaderItem f22762e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final PlaidPrimaryButton f22763f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final PlaidTertiaryButton f22764g;

    public lb(@NonNull LinearLayout linearLayout, @NonNull TextView textView, @NonNull ImageView imageView, @NonNull RecyclerView recyclerView, @NonNull PlaidInstitutionHeaderItem plaidInstitutionHeaderItem, @NonNull PlaidNavigationBar plaidNavigationBar, @NonNull PlaidPrimaryButton plaidPrimaryButton, @NonNull LinearLayout linearLayout2, @NonNull PlaidTertiaryButton plaidTertiaryButton) {
        this.f22758a = linearLayout;
        this.f22759b = textView;
        this.f22760c = imageView;
        this.f22761d = recyclerView;
        this.f22762e = plaidInstitutionHeaderItem;
        this.f22763f = plaidPrimaryButton;
        this.f22764g = plaidTertiaryButton;
    }

    @NonNull
    public View getRoot() {
        return this.f22758a;
    }
}
