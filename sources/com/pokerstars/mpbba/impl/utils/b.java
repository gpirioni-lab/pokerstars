package com.pokerstars.mpbba.impl.utils;

import com.pokerstars.mpbba.impl.utils.BillingManager;

public final /* synthetic */ class b implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ BillingManager.BillingUpdatesListener f32044a;

    public /* synthetic */ b(BillingManager.BillingUpdatesListener billingUpdatesListener) {
        this.f32044a = billingUpdatesListener;
    }

    public final void run() {
        this.f32044a.onPurchaseFailed();
    }
}
