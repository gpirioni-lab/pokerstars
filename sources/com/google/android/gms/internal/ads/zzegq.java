package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.view.ViewGroup;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.common.util.concurrent.ListenableFuture;

public final class zzegq extends zzegs {
    private final zzchd zza;
    private final zzdgh zzb;
    private final zzcvq zzc;
    private final zzdbv zzd;
    private final zzehc zze;
    private final zzeds zzf;

    public zzegq(zzchd zzchd, zzdgh zzdgh, zzcvq zzcvq, zzdbv zzdbv, zzehc zzehc, zzeds zzeds) {
        this.zza = zzchd;
        this.zzb = zzdgh;
        this.zzc = zzcvq;
        this.zzd = zzdbv;
        this.zze = zzehc;
        this.zzf = zzeds;
    }

    /* access modifiers changed from: protected */
    public final ListenableFuture zzc(zzfca zzfca, Bundle bundle, zzfbe zzfbe, zzfbr zzfbr) {
        zzcvq zzcvq = this.zzc;
        zzcvq.zzi(zzfca);
        zzcvq.zzf(bundle);
        zzcvq.zzg(new zzcvk(zzfbr, zzfbe, this.zze));
        if (((Boolean) zzba.zzc().zzb(zzbbr.zzdo)).booleanValue()) {
            this.zzc.zzd(this.zzf);
        }
        zzdgl zzh = this.zza.zzh();
        zzh.zzf(this.zzc.zzj());
        zzh.zze(this.zzd);
        zzh.zzd(this.zzb);
        zzh.zzc(new zzcpz((ViewGroup) null));
        zzctl zza2 = zzh.zzg().zza();
        return zza2.zzi(zza2.zzj());
    }
}
