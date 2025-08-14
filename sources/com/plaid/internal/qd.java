package com.plaid.internal;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.plaid.internal.core.ui_components.PlaidNavigationBar;
import com.plaid.internal.core.ui_components.PlaidSearchView;
import j3.a;

public final class qd implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    public final LinearLayout f23200a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final RecyclerView f23201b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final PlaidSearchView f23202c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f23203d;

    public qd(@NonNull LinearLayout linearLayout, @NonNull RecyclerView recyclerView, @NonNull PlaidSearchView plaidSearchView, @NonNull PlaidNavigationBar plaidNavigationBar, @NonNull TextView textView) {
        this.f23200a = linearLayout;
        this.f23201b = recyclerView;
        this.f23202c = plaidSearchView;
        this.f23203d = textView;
    }

    @NonNull
    public View getRoot() {
        return this.f23200a;
    }
}
