package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.client.zzba;

public final class zzdbe implements zzczd {
    private int zza = ((Integer) zzba.zzc().zzb(zzbbr.zzbe)).intValue();

    public final void zzbr(zzbun zzbun) {
    }

    public final synchronized void zzbs(zzfbr zzfbr) {
        if (((Boolean) zzba.zzc().zzb(zzbbr.zzbf)).booleanValue()) {
            try {
                this.zza = zzfbr.zzb.zzb.zzc;
            } catch (NullPointerException unused) {
            }
        }
    }

    public final synchronized int zzc() {
        return this.zza;
    }
}
