package com.plaid.internal;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.plaid.internal.core.ui_components.PlaidInput;
import com.plaid.internal.core.ui_components.PlaidInstitutionHeaderItem;
import com.plaid.internal.core.ui_components.PlaidNavigationBar;
import com.plaid.internal.core.ui_components.PlaidPrimaryButton;
import com.plaid.internal.core.ui_components.PlaidTertiaryButton;
import j3.a;

public final class cc implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    public final LinearLayout f21619a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f21620b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f21621c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f21622d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final PlaidInput f21623e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final PlaidInput f21624f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final PlaidInput f21625g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final LinearLayout f21626h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final PlaidInstitutionHeaderItem f21627i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final PlaidPrimaryButton f21628j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final LinearLayout f21629k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final PlaidTertiaryButton f21630l;

    public cc(@NonNull LinearLayout linearLayout, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull PlaidInput plaidInput, @NonNull PlaidInput plaidInput2, @NonNull PlaidInput plaidInput3, @NonNull LinearLayout linearLayout2, @NonNull PlaidInstitutionHeaderItem plaidInstitutionHeaderItem, @NonNull PlaidNavigationBar plaidNavigationBar, @NonNull PlaidPrimaryButton plaidPrimaryButton, @NonNull LinearLayout linearLayout3, @NonNull PlaidTertiaryButton plaidTertiaryButton) {
        this.f21619a = linearLayout;
        this.f21620b = textView;
        this.f21621c = textView2;
        this.f21622d = textView3;
        this.f21623e = plaidInput;
        this.f21624f = plaidInput2;
        this.f21625g = plaidInput3;
        this.f21626h = linearLayout2;
        this.f21627i = plaidInstitutionHeaderItem;
        this.f21628j = plaidPrimaryButton;
        this.f21629k = linearLayout3;
        this.f21630l = plaidTertiaryButton;
    }

    @NonNull
    public View getRoot() {
        return this.f21619a;
    }
}
