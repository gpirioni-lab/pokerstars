package com.pokerstars.mpbba.impl.utils;

import com.pokerstars.mpbba.impl.utils.BillingManager;
import z4.a;
import z4.b;

public final /* synthetic */ class g implements BillingManager.BillingLibraryOperation {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ a f32052a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ b f32053b;

    public /* synthetic */ g(a aVar, b bVar) {
        this.f32052a = aVar;
        this.f32053b = bVar;
    }

    public final void perform(com.android.billingclient.api.b bVar) {
        bVar.a(this.f32052a, this.f32053b);
    }
}
