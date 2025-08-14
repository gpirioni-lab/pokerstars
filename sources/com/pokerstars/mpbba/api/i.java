package com.pokerstars.mpbba.api;

import com.pokerstars.mpbba.impl.StyleManagerImpl;

public final /* synthetic */ class i implements StyleManagerImpl.StyleManagerRunnableInterface {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f31965a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f31966b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ boolean f31967c;

    public /* synthetic */ i(String str, boolean z10, boolean z11) {
        this.f31965a = str;
        this.f31966b = z10;
        this.f31967c = z11;
    }

    public final void run(StyleManagerImpl styleManagerImpl) {
        styleManagerImpl.load(this.f31965a, this.f31966b, this.f31967c);
    }
}
