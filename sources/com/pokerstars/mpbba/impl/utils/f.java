package com.pokerstars.mpbba.impl.utils;

import com.android.billingclient.api.b;
import com.android.billingclient.api.g;
import com.pokerstars.mpbba.impl.utils.BillingManager;
import z4.h;

public final /* synthetic */ class f implements BillingManager.BillingLibraryOperation {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ g.a f32050a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ h f32051b;

    public /* synthetic */ f(g.a aVar, h hVar) {
        this.f32050a = aVar;
        this.f32051b = hVar;
    }

    public final void perform(b bVar) {
        bVar.g(this.f32050a.a(), this.f32051b);
    }
}
