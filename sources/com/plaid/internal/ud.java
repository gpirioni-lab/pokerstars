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
import com.plaid.internal.workflow.panes.userselection.SelectionView;
import j3.a;

public final class ud implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    public final LinearLayout f23386a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f23387b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f23388c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final PlaidInstitutionHeaderItem f23389d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ImageView f23390e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final PlaidPrimaryButton f23391f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final PlaidSecondaryButton f23392g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final SelectionView f23393h;

    public ud(@NonNull LinearLayout linearLayout, @NonNull TextView textView, @NonNull TextView textView2, @NonNull PlaidInstitutionHeaderItem plaidInstitutionHeaderItem, @NonNull PlaidNavigationBar plaidNavigationBar, @NonNull ImageView imageView, @NonNull PlaidPrimaryButton plaidPrimaryButton, @NonNull PlaidSecondaryButton plaidSecondaryButton, @NonNull SelectionView selectionView, @NonNull LinearLayout linearLayout2) {
        this.f23386a = linearLayout;
        this.f23387b = textView;
        this.f23388c = textView2;
        this.f23389d = plaidInstitutionHeaderItem;
        this.f23390e = imageView;
        this.f23391f = plaidPrimaryButton;
        this.f23392g = plaidSecondaryButton;
        this.f23393h = selectionView;
    }

    @NonNull
    public View getRoot() {
        return this.f23386a;
    }
}
