package com.google.android.material.snackbar;

import android.view.View;

public final /* synthetic */ class b implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Snackbar f17522a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ View.OnClickListener f17523b;

    public /* synthetic */ b(Snackbar snackbar, View.OnClickListener onClickListener) {
        this.f17522a = snackbar;
        this.f17523b = onClickListener;
    }

    public final void onClick(View view) {
        this.f17522a.lambda$setAction$0(this.f17523b, view);
    }
}
