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

public final class td implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    public final LinearLayout f23324a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f23325b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f23326c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final LinearLayout f23327d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final PlaidInstitutionHeaderItem f23328e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ImageView f23329f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final PlaidPrimaryButton f23330g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final PlaidSecondaryButton f23331h;

    public td(@NonNull LinearLayout linearLayout, @NonNull TextView textView, @NonNull TextView textView2, @NonNull LinearLayout linearLayout2, @NonNull PlaidInstitutionHeaderItem plaidInstitutionHeaderItem, @NonNull PlaidNavigationBar plaidNavigationBar, @NonNull ImageView imageView, @NonNull PlaidPrimaryButton plaidPrimaryButton, @NonNull PlaidSecondaryButton plaidSecondaryButton, @NonNull LinearLayout linearLayout3, @NonNull LinearLayout linearLayout4) {
        this.f23324a = linearLayout;
        this.f23325b = textView;
        this.f23326c = textView2;
        this.f23327d = linearLayout2;
        this.f23328e = plaidInstitutionHeaderItem;
        this.f23329f = imageView;
        this.f23330g = plaidPrimaryButton;
        this.f23331h = plaidSecondaryButton;
    }

    @NonNull
    public View getRoot() {
        return this.f23324a;
    }
}
