package com.pokerstars.mppoker.impl;

import android.view.View;

public final /* synthetic */ class x0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ HorizontalMenuSelectorView f32166a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ View f32167b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ boolean f32168c;

    public /* synthetic */ x0(HorizontalMenuSelectorView horizontalMenuSelectorView, View view, boolean z10) {
        this.f32166a = horizontalMenuSelectorView;
        this.f32167b = view;
        this.f32168c = z10;
    }

    public final void run() {
        this.f32166a.lambda$setSelectedItem$1(this.f32167b, this.f32168c);
    }
}
