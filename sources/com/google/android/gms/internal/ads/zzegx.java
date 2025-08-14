package com.google.android.gms.internal.ads;

import android.os.Bundle;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.common.util.concurrent.ListenableFuture;

public final class zzegx extends zzegs {
    private final zzchd zza;
    private final zzcvq zzb;
    private final zzejg zzc;
    private final zzdbv zzd;
    private final zzehc zze;
    private final zzeds zzf;

    public zzegx(zzchd zzchd, zzcvq zzcvq, zzejg zzejg, zzdbv zzdbv, zzehc zzehc, zzeds zzeds) {
        this.zza = zzchd;
        this.zzb = zzcvq;
        this.zzc = zzejg;
        this.zzd = zzdbv;
        this.zze = zzehc;
        this.zzf = zzeds;
    }

    /* access modifiers changed from: protected */
    public final ListenableFuture zzc(zzfca zzfca, Bundle bundle, zzfbe zzfbe, zzfbr zzfbr) {
        zzcvq zzcvq = this.zzb;
        zzcvq.zzi(zzfca);
        zzcvq.zzf(bundle);
        zzcvq.zzg(new zzcvk(zzfbr, zzfbe, this.zze));
        if (((Boolean) zzba.zzc().zzb(zzbbr.zzdo)).booleanValue()) {
            this.zzb.zzd(this.zzf);
        }
        zzdfp zzg = this.zza.zzg();
        zzg.zze(this.zzb.zzj());
        zzg.zzd(this.zzd);
        zzg.zzc(this.zzc);
        zzctl zza2 = zzg.zzf().zza();
        return zza2.zzi(zza2.zzj());
    }
}
