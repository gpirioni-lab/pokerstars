package com.google.android.material.search;

import android.view.View;
import androidx.core.view.x2;
import com.google.android.material.internal.ViewUtils;

public final /* synthetic */ class q implements ViewUtils.OnApplyWindowInsetsListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SearchView f17504a;

    public /* synthetic */ q(SearchView searchView) {
        this.f17504a = searchView;
    }

    public final x2 onApplyWindowInsets(View view, x2 x2Var, ViewUtils.RelativePadding relativePadding) {
        return this.f17504a.lambda$setUpToolbarInsetListener$4(view, x2Var, relativePadding);
    }
}
