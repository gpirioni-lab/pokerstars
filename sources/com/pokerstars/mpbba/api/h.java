package com.pokerstars.mpbba.api;

import com.pokerstars.mpbba.impl.StyleManagerImpl;

public final /* synthetic */ class h implements StyleManagerImpl.StyleManagerRunnableInterface {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f31962a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f31963b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ boolean f31964c;

    public /* synthetic */ h(String str, boolean z10, boolean z11) {
        this.f31962a = str;
        this.f31963b = z10;
        this.f31964c = z11;
    }

    public final void run(StyleManagerImpl styleManagerImpl) {
        styleManagerImpl.loadFromJsonString(this.f31962a, this.f31963b, this.f31964c);
    }
}
