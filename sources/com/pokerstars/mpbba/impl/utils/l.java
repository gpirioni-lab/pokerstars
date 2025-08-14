package com.pokerstars.mpbba.impl.utils;

import java.util.List;

public final /* synthetic */ class l implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ BillingManager f32061a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ List f32062b;

    public /* synthetic */ l(BillingManager billingManager, List list) {
        this.f32061a = billingManager;
        this.f32062b = list;
    }

    public final void run() {
        this.f32061a.lambda$onPurchasesUpdated$1(this.f32062b);
    }
}
