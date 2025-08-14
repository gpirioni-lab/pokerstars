package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.client.zza;
import com.google.android.gms.ads.internal.overlay.zzo;
import com.google.android.gms.ads.internal.overlay.zzz;

public final class zzdne extends zzdmo implements zzddw {
    private zzddw zza;

    public final synchronized void zzbK() {
        zzddw zzddw = this.zza;
        if (zzddw != null) {
            zzddw.zzbK();
        }
    }

    /* access modifiers changed from: protected */
    public final synchronized void zzi(zza zza2, zzbhh zzbhh, zzo zzo, zzbhj zzbhj, zzz zzz, zzddw zzddw) {
        super.zzh(zza2, zzbhh, zzo, zzbhj, zzz);
        this.zza = zzddw;
    }

    public final synchronized void zzs() {
        zzddw zzddw = this.zza;
        if (zzddw != null) {
            zzddw.zzs();
        }
    }
}
