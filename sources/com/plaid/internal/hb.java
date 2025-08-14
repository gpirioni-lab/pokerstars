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
import com.plaid.internal.core.ui_components.PlaidTertiaryButton;
import j3.a;

public final class hb implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    public final LinearLayout f22254a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f22255b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f22256c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f22257d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f22258e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final PlaidInstitutionHeaderItem f22259f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final PlaidPrimaryButton f22260g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final ImageView f22261h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final PlaidSecondaryButton f22262i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final PlaidTertiaryButton f22263j;

    public hb(@NonNull LinearLayout linearLayout, @NonNull LinearLayout linearLayout2, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull PlaidInstitutionHeaderItem plaidInstitutionHeaderItem, @NonNull PlaidNavigationBar plaidNavigationBar, @NonNull PlaidPrimaryButton plaidPrimaryButton, @NonNull ImageView imageView, @NonNull PlaidSecondaryButton plaidSecondaryButton, @NonNull PlaidTertiaryButton plaidTertiaryButton) {
        this.f22254a = linearLayout;
        this.f22255b = textView;
        this.f22256c = textView2;
        this.f22257d = textView3;
        this.f22258e = textView4;
        this.f22259f = plaidInstitutionHeaderItem;
        this.f22260g = plaidPrimaryButton;
        this.f22261h = imageView;
        this.f22262i = plaidSecondaryButton;
        this.f22263j = plaidTertiaryButton;
    }

    @NonNull
    public View getRoot() {
        return this.f22254a;
    }
}
