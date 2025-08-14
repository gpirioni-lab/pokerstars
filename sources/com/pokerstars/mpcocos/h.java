package com.pokerstars.mpcocos;

import com.pokerstars.mpcocos.CocosDirector;

public final /* synthetic */ class h implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ long f32082a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f32083b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ CocosDirector.CocosView f32084c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Runnable f32085d;

    public /* synthetic */ h(long j10, boolean z10, CocosDirector.CocosView cocosView, Runnable runnable) {
        this.f32082a = j10;
        this.f32083b = z10;
        this.f32084c = cocosView;
        this.f32085d = runnable;
    }

    public final void run() {
        CocosDirector.lambda$setOrientation$4(this.f32082a, this.f32083b, this.f32084c, this.f32085d);
    }
}
