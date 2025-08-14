package com.pokerstars.mpbba.impl.utils;

import java.util.List;
import z4.h;

public final /* synthetic */ class i implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ BillingManager f32056a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ List f32057b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ h f32058c;

    public /* synthetic */ i(BillingManager billingManager, List list, h hVar) {
        this.f32056a = billingManager;
        this.f32057b = list;
        this.f32058c = hVar;
    }

    public final void run() {
        this.f32056a.lambda$queryProductDetailsAsync$4(this.f32057b, this.f32058c);
    }
}
