package com.android.billingclient.api;

import android.content.Context;
import android.content.IntentFilter;
import androidx.annotation.Nullable;
import z4.c;
import z4.j;
import z4.k0;

final class y {

    /* renamed from: a  reason: collision with root package name */
    private final Context f8757a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final x f8758b;

    y(Context context, z4.y yVar, l lVar) {
        this.f8757a = context;
        this.f8758b = new x(this, (z4.y) null, lVar, (k0) null);
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public final z4.y b() {
        z4.y unused = this.f8758b.f8752b;
        return null;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public final j c() {
        return this.f8758b.f8751a;
    }

    /* access modifiers changed from: package-private */
    public final void d() {
        this.f8758b.d(this.f8757a);
    }

    /* access modifiers changed from: package-private */
    public final void e() {
        IntentFilter intentFilter = new IntentFilter("com.android.vending.billing.PURCHASES_UPDATED");
        intentFilter.addAction("com.android.vending.billing.ALTERNATIVE_BILLING");
        this.f8758b.c(this.f8757a, intentFilter);
    }

    y(Context context, j jVar, c cVar, l lVar) {
        this.f8757a = context;
        this.f8758b = new x(this, jVar, cVar, lVar, (k0) null);
    }
}
