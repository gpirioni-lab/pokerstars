package com.google.android.gms.internal.ads;

import android.os.Bundle;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.common.util.concurrent.ListenableFuture;

public final class zzegt extends zzegs {
    private final zzchd zza;
    private final zzcvq zzb;
    private final zzdbv zzc;
    private final zzehc zzd;
    private final zzeds zze;

    zzegt(zzchd zzchd, zzcvq zzcvq, zzdbv zzdbv, zzehc zzehc, zzeds zzeds) {
        this.zza = zzchd;
        this.zzb = zzcvq;
        this.zzc = zzdbv;
        this.zzd = zzehc;
        this.zze = zzeds;
    }

    /* access modifiers changed from: protected */
    public final ListenableFuture zzc(zzfca zzfca, Bundle bundle, zzfbe zzfbe, zzfbr zzfbr) {
        zzcvq zzcvq = this.zzb;
        zzcvq.zzi(zzfca);
        zzcvq.zzf(bundle);
        zzcvq.zzg(new zzcvk(zzfbr, zzfbe, this.zzd));
        if (((Boolean) zzba.zzc().zzb(zzbbr.zzdo)).booleanValue()) {
            this.zzb.zzd(this.zze);
        }
        zzcpp zzd2 = this.zza.zzd();
        zzd2.zzd(this.zzb.zzj());
        zzd2.zzc(this.zzc);
        zzctl zzb2 = zzd2.zze().zzb();
        return zzb2.zzi(zzb2.zzj());
    }
}
