package com.android.billingclient.api;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import com.google.android.gms.internal.play_billing.zzb;
import com.google.android.gms.internal.play_billing.zzbn;
import com.google.android.gms.internal.play_billing.zzfb;
import com.google.android.gms.internal.play_billing.zzu;
import java.util.List;
import org.json.JSONException;
import z4.c;
import z4.j;
import z4.k0;
import z4.t;
import z4.y;

final class x extends BroadcastReceiver {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public final j f8751a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final y f8752b;

    /* renamed from: c  reason: collision with root package name */
    private final c f8753c;

    /* renamed from: d  reason: collision with root package name */
    private final l f8754d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f8755e;

    /* renamed from: f  reason: collision with root package name */
    final /* synthetic */ y f8756f;

    /* synthetic */ x(y yVar, y yVar2, l lVar, k0 k0Var) {
        this.f8756f = yVar;
        this.f8751a = null;
        this.f8753c = null;
        this.f8752b = null;
        this.f8754d = lVar;
    }

    private final void e(Bundle bundle, e eVar, int i10) {
        if (bundle.getByteArray("FAILURE_LOGGING_PAYLOAD") != null) {
            try {
                this.f8754d.b(zzfb.zzx(bundle.getByteArray("FAILURE_LOGGING_PAYLOAD"), zzbn.zza()));
            } catch (Throwable unused) {
                zzb.zzj("BillingBroadcastManager", "Failed parsing Api failure.");
            }
        } else {
            this.f8754d.b(t.a(23, i10, eVar));
        }
    }

    @SuppressLint({"UnprotectedReceiver"})
    public final void c(Context context, IntentFilter intentFilter) {
        if (!this.f8755e) {
            if (Build.VERSION.SDK_INT >= 33) {
                Intent unused = context.registerReceiver(this.f8756f.f8758b, intentFilter, 2);
            } else {
                context.registerReceiver(this.f8756f.f8758b, intentFilter);
            }
            this.f8755e = true;
        }
    }

    public final void d(Context context) {
        if (this.f8755e) {
            context.unregisterReceiver(this.f8756f.f8758b);
            this.f8755e = false;
            return;
        }
        zzb.zzj("BillingBroadcastManager", "Receiver is not registered.");
    }

    public final void onReceive(Context context, Intent intent) {
        Bundle extras = intent.getExtras();
        if (extras == null) {
            zzb.zzj("BillingBroadcastManager", "Bundle is null.");
            l lVar = this.f8754d;
            e eVar = m.f8727j;
            lVar.b(t.a(11, 1, eVar));
            j jVar = this.f8751a;
            if (jVar != null) {
                jVar.onPurchasesUpdated(eVar, (List<Purchase>) null);
                return;
            }
            return;
        }
        e zzd = zzb.zzd(intent, "BillingBroadcastManager");
        String action = intent.getAction();
        String string = extras.getString("INTENT_SOURCE");
        int i10 = 2;
        if (string != "LAUNCH_BILLING_FLOW" && (string == null || !string.equals("LAUNCH_BILLING_FLOW"))) {
            i10 = 1;
        }
        if (action.equals("com.android.vending.billing.PURCHASES_UPDATED")) {
            List zzh = zzb.zzh(extras);
            if (zzd.b() == 0) {
                this.f8754d.c(t.b(i10));
            } else {
                e(extras, zzd, i10);
            }
            this.f8751a.onPurchasesUpdated(zzd, zzh);
        } else if (!action.equals("com.android.vending.billing.ALTERNATIVE_BILLING")) {
        } else {
            if (zzd.b() != 0) {
                e(extras, zzd, i10);
                this.f8751a.onPurchasesUpdated(zzd, zzu.zzk());
            } else if (this.f8753c == null) {
                zzb.zzj("BillingBroadcastManager", "AlternativeBillingListener is null.");
                l lVar2 = this.f8754d;
                e eVar2 = m.f8727j;
                lVar2.b(t.a(15, i10, eVar2));
                this.f8751a.onPurchasesUpdated(eVar2, zzu.zzk());
            } else {
                String string2 = extras.getString("ALTERNATIVE_BILLING_USER_CHOICE_DATA");
                if (string2 == null) {
                    zzb.zzj("BillingBroadcastManager", "Couldn't find alternative billing user choice data in bundle.");
                    l lVar3 = this.f8754d;
                    e eVar3 = m.f8727j;
                    lVar3.b(t.a(16, i10, eVar3));
                    this.f8751a.onPurchasesUpdated(eVar3, zzu.zzk());
                    return;
                }
                try {
                    a aVar = new a(string2);
                    this.f8754d.c(t.b(i10));
                    this.f8753c.a(aVar);
                } catch (JSONException unused) {
                    zzb.zzj("BillingBroadcastManager", String.format("Error when parsing invalid alternative choice data: [%s]", new Object[]{string2}));
                    l lVar4 = this.f8754d;
                    e eVar4 = m.f8727j;
                    lVar4.b(t.a(17, i10, eVar4));
                    this.f8751a.onPurchasesUpdated(eVar4, zzu.zzk());
                }
            }
        }
    }

    /* synthetic */ x(y yVar, j jVar, c cVar, l lVar, k0 k0Var) {
        this.f8756f = yVar;
        this.f8751a = jVar;
        this.f8754d = lVar;
        this.f8753c = cVar;
        this.f8752b = null;
    }
}
