package com.android.billingclient.api;

import com.google.android.gms.internal.play_billing.zzu;
import java.util.concurrent.Callable;
import z4.c0;
import z4.i;

final class j0 implements Callable {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ String f8711a;

    /* renamed from: b  reason: collision with root package name */
    final /* synthetic */ i f8712b;

    /* renamed from: c  reason: collision with root package name */
    final /* synthetic */ c f8713c;

    j0(c cVar, String str, i iVar) {
        this.f8713c = cVar;
        this.f8711a = str;
        this.f8712b = iVar;
    }

    public final /* bridge */ /* synthetic */ Object call() throws Exception {
        c0 v10 = c.v(this.f8713c, this.f8711a, 9);
        if (v10.b() != null) {
            this.f8712b.onQueryPurchasesResponse(v10.a(), v10.b());
            return null;
        }
        this.f8712b.onQueryPurchasesResponse(v10.a(), zzu.zzk());
        return null;
    }
}
