package com.google.android.gms.internal.ads;

final class zzbgy extends zzbfz {
    final /* synthetic */ zzbhb zza;

    /* synthetic */ zzbgy(zzbhb zzbhb, zzbgx zzbgx) {
        this.zza = zzbhb;
    }

    public final void zze(zzbfq zzbfq, String str) {
        zzbhb zzbhb = this.zza;
        if (zzbhb.zzb != null) {
            zzbhb.zzb.onCustomClick(zzbhb.zzf(zzbfq), str);
        }
    }
}
