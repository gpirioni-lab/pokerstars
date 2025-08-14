package com.android.billingclient.api;

import android.content.Context;
import com.google.android.gms.internal.play_billing.zzb;
import com.google.android.gms.internal.play_billing.zzfb;
import com.google.android.gms.internal.play_billing.zzff;
import com.google.android.gms.internal.play_billing.zzfm;
import com.google.android.gms.internal.play_billing.zzfy;
import com.google.android.gms.internal.play_billing.zzfz;
import com.google.android.gms.internal.play_billing.zzgd;

final class n implements l {

    /* renamed from: a  reason: collision with root package name */
    private final zzfm f8744a;

    /* renamed from: b  reason: collision with root package name */
    private final o f8745b;

    n(Context context, zzfm zzfm) {
        this.f8745b = new o(context);
        this.f8744a = zzfm;
    }

    public final void a(zzgd zzgd) {
        try {
            zzfy zzv = zzfz.zzv();
            zzfm zzfm = this.f8744a;
            if (zzfm != null) {
                zzv.zzk(zzfm);
            }
            zzv.zzl(zzgd);
            this.f8745b.a((zzfz) zzv.zzc());
        } catch (Throwable unused) {
            zzb.zzj("BillingLogger", "Unable to log.");
        }
    }

    public final void b(zzfb zzfb) {
        try {
            zzfy zzv = zzfz.zzv();
            zzfm zzfm = this.f8744a;
            if (zzfm != null) {
                zzv.zzk(zzfm);
            }
            zzv.zzi(zzfb);
            this.f8745b.a((zzfz) zzv.zzc());
        } catch (Throwable unused) {
            zzb.zzj("BillingLogger", "Unable to log.");
        }
    }

    public final void c(zzff zzff) {
        try {
            zzfy zzv = zzfz.zzv();
            zzfm zzfm = this.f8744a;
            if (zzfm != null) {
                zzv.zzk(zzfm);
            }
            zzv.zzj(zzff);
            this.f8745b.a((zzfz) zzv.zzc());
        } catch (Throwable unused) {
            zzb.zzj("BillingLogger", "Unable to log.");
        }
    }
}
