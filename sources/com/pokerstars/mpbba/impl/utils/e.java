package com.pokerstars.mpbba.impl.utils;

import com.android.billingclient.api.b;
import com.pokerstars.mpbba.impl.utils.BillingManager;
import z4.f;

public final /* synthetic */ class e implements BillingManager.BillingLibraryOperation {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ z4.e f32048a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ f f32049b;

    public /* synthetic */ e(z4.e eVar, f fVar) {
        this.f32048a = eVar;
        this.f32049b = fVar;
    }

    public final void perform(b bVar) {
        bVar.b(this.f32048a, this.f32049b);
    }
}
