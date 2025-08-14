package com.google.android.material.search;

import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.h0;
import androidx.core.view.x2;

public final /* synthetic */ class l implements h0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ViewGroup.MarginLayoutParams f17497a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f17498b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f17499c;

    public /* synthetic */ l(ViewGroup.MarginLayoutParams marginLayoutParams, int i10, int i11) {
        this.f17497a = marginLayoutParams;
        this.f17498b = i10;
        this.f17499c = i11;
    }

    public final x2 onApplyWindowInsets(View view, x2 x2Var) {
        return SearchView.lambda$setUpDividerInsetListener$6(this.f17497a, this.f17498b, this.f17499c, view, x2Var);
    }
}
