package com.google.android.gms.internal.ads;

import android.os.Bundle;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.common.util.concurrent.ListenableFuture;

public final class zzegz extends zzegs {
    private final zzchd zza;
    private final zzcvq zzb;
    private final zzdbv zzc;
    private final zzehc zzd;
    private final zzfbs zze;
    private final zzeds zzf;

    public zzegz(zzchd zzchd, zzcvq zzcvq, zzdbv zzdbv, zzfbs zzfbs, zzehc zzehc, zzeds zzeds) {
        this.zza = zzchd;
        this.zzb = zzcvq;
        this.zzc = zzdbv;
        this.zze = zzfbs;
        this.zzd = zzehc;
        this.zzf = zzeds;
    }

    /* access modifiers changed from: protected */
    public final ListenableFuture zzc(zzfca zzfca, Bundle bundle, zzfbe zzfbe, zzfbr zzfbr) {
        zzfbs zzfbs;
        zzcvq zzcvq = this.zzb;
        zzcvq.zzi(zzfca);
        zzcvq.zzf(bundle);
        zzcvq.zzg(new zzcvk(zzfbr, zzfbe, this.zzd));
        if (((Boolean) zzba.zzc().zzb(zzbbr.zzdn)).booleanValue() && (zzfbs = this.zze) != null) {
            this.zzb.zzh(zzfbs);
        }
        if (((Boolean) zzba.zzc().zzb(zzbbr.zzdo)).booleanValue()) {
            this.zzb.zzd(this.zzf);
        }
        zzdnu zzi = this.zza.zzi();
        zzi.zzd(this.zzb.zzj());
        zzi.zzc(this.zzc);
        zzctl zzb2 = zzi.zze().zzb();
        return zzb2.zzi(zzb2.zzj());
    }
}
