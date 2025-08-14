package com.plaid.internal;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.plaid.internal.core.ui_components.PlaidInstitutionHeaderItem;
import com.plaid.internal.core.ui_components.PlaidNavigationBar;
import j3.a;

public final class jb implements a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    public final LinearLayout f22586a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f22587b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final RecyclerView f22588c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f22589d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f22590e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final PlaidInstitutionHeaderItem f22591f;

    public jb(@NonNull LinearLayout linearLayout, @NonNull TextView textView, @NonNull RecyclerView recyclerView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull PlaidInstitutionHeaderItem plaidInstitutionHeaderItem, @NonNull PlaidNavigationBar plaidNavigationBar) {
        this.f22586a = linearLayout;
        this.f22587b = textView;
        this.f22588c = recyclerView;
        this.f22589d = textView2;
        this.f22590e = textView3;
        this.f22591f = plaidInstitutionHeaderItem;
    }

    @NonNull
    public View getRoot() {
        return this.f22586a;
    }
}
