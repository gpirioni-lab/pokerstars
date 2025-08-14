package com.pokerstars.mpbba.impl.utils;

import com.pokerstars.mpbba.impl.utils.BillingManager;

public final /* synthetic */ class h implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ BillingManager f32054a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ BillingManager.BillingLibraryOperation f32055b;

    public /* synthetic */ h(BillingManager billingManager, BillingManager.BillingLibraryOperation billingLibraryOperation) {
        this.f32054a = billingManager;
        this.f32055b = billingLibraryOperation;
    }

    public final void run() {
        this.f32054a.lambda$executeServiceRequest$10(this.f32055b);
    }
}
