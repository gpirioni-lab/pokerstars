package com.pokerstars.mppoker.impl;

import android.view.View;
import com.pokerstars.mppoker.impl.AddStacksView;

public final /* synthetic */ class a implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AddStacksView f32102a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AddStacksView.OnAddStacksClicked f32103b;

    public /* synthetic */ a(AddStacksView addStacksView, AddStacksView.OnAddStacksClicked onAddStacksClicked) {
        this.f32102a = addStacksView;
        this.f32103b = onAddStacksClicked;
    }

    public final void onClick(View view) {
        this.f32102a.lambda$setup$0(this.f32103b, view);
    }
}
