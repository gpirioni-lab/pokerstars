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

public final class kb implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    public final LinearLayout f22635a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f22636b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f22637c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final PlaidInstitutionHeaderItem f22638d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final LinearLayout f22639e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f22640f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final PlaidPrimaryButton f22641g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final PlaidSecondaryButton f22642h;

    public kb(@NonNull LinearLayout linearLayout, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull PlaidInstitutionHeaderItem plaidInstitutionHeaderItem, @NonNull LinearLayout linearLayout2, @NonNull PlaidNavigationBar plaidNavigationBar, @NonNull TextView textView2, @NonNull PlaidPrimaryButton plaidPrimaryButton, @NonNull LinearLayout linearLayout3, @NonNull PlaidSecondaryButton plaidSecondaryButton) {
        this.f22635a = linearLayout;
        this.f22636b = imageView;
        this.f22637c = textView;
        this.f22638d = plaidInstitutionHeaderItem;
        this.f22639e = linearLayout2;
        this.f22640f = textView2;
        this.f22641g = plaidPrimaryButton;
        this.f22642h = plaidSecondaryButton;
    }

    @NonNull
    public View getRoot() {
        return this.f22635a;
    }
}
