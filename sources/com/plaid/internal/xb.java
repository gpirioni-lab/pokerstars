package com.plaid.internal;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.plaid.internal.core.ui_components.PlaidNavigationBar;
import com.plaid.internal.core.ui_components.PlaidPrimaryButton;
import com.plaid.internal.core.ui_components.PlaidSecondaryButton;
import j3.a;

public final class xb implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    public final LinearLayout f23615a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f23616b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f23617c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ImageView f23618d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final View f23619e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final PlaidPrimaryButton f23620f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final PlaidSecondaryButton f23621g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final RecyclerView f23622h;

    public xb(@NonNull LinearLayout linearLayout, @NonNull TextView textView, @NonNull TextView textView2, @NonNull ImageView imageView, @NonNull View view, @NonNull PlaidNavigationBar plaidNavigationBar, @NonNull PlaidPrimaryButton plaidPrimaryButton, @NonNull PlaidSecondaryButton plaidSecondaryButton, @NonNull RecyclerView recyclerView) {
        this.f23615a = linearLayout;
        this.f23616b = textView;
        this.f23617c = textView2;
        this.f23618d = imageView;
        this.f23619e = view;
        this.f23620f = plaidPrimaryButton;
        this.f23621g = plaidSecondaryButton;
        this.f23622h = recyclerView;
    }

    @NonNull
    public View getRoot() {
        return this.f23615a;
    }
}
