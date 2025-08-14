package com.pokerstars.mpbba.impl.utils;

import com.android.billingclient.api.b;
import com.pokerstars.mpbba.impl.utils.BillingManager;

public final /* synthetic */ class c implements BillingManager.BillingLibraryOperation {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ BillingManager f32045a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Runnable f32046b;

    public /* synthetic */ c(BillingManager billingManager, Runnable runnable) {
        this.f32045a = billingManager;
        this.f32046b = runnable;
    }

    public final void perform(b bVar) {
        this.f32045a.lambda$startServiceConnection$8(this.f32046b, bVar);
    }
}
