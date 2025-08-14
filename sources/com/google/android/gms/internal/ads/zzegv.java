package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.common.util.concurrent.ListenableFuture;

public final class zzegv extends zzegs {
    private final zzchd zza;
    private final zzcvq zzb;
    private final zzejg zzc;
    private final zzdbv zzd;
    private final zzdgh zze;
    private final zzcyx zzf;
    private final ViewGroup zzg;
    private final zzdbe zzh;
    private final zzehc zzi;
    private final zzeds zzj;

    public zzegv(zzchd zzchd, zzcvq zzcvq, zzejg zzejg, zzdbv zzdbv, zzdgh zzdgh, zzcyx zzcyx, @Nullable ViewGroup viewGroup, @Nullable zzdbe zzdbe, zzehc zzehc, zzeds zzeds) {
        this.zza = zzchd;
        this.zzb = zzcvq;
        this.zzc = zzejg;
        this.zzd = zzdbv;
        this.zze = zzdgh;
        this.zzf = zzcyx;
        this.zzg = viewGroup;
        this.zzh = zzdbe;
        this.zzi = zzehc;
        this.zzj = zzeds;
    }

    /* access modifiers changed from: protected */
    public final ListenableFuture zzc(zzfca zzfca, Bundle bundle, zzfbe zzfbe, zzfbr zzfbr) {
        zzcvq zzcvq = this.zzb;
        zzcvq.zzi(zzfca);
        zzcvq.zzf(bundle);
        zzcvq.zzg(new zzcvk(zzfbr, zzfbe, this.zzi));
        if (((Boolean) zzba.zzc().zzb(zzbbr.zzdo)).booleanValue()) {
            this.zzb.zzd(this.zzj);
        }
        zzcqy zze2 = this.zza.zze();
        zze2.zzi(this.zzb.zzj());
        zze2.zzf(this.zzd);
        zze2.zze(this.zzc);
        zze2.zzd(this.zze);
        zze2.zzg(new zzcrw(this.zzf, this.zzh));
        zze2.zzc(new zzcpz(this.zzg));
        zzctl zzd2 = zze2.zzk().zzd();
        return zzd2.zzi(zzd2.zzj());
    }
}
