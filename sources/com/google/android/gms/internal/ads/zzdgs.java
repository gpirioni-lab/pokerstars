package com.google.android.gms.internal.ads;

import android.view.ViewGroup;
import com.google.android.gms.ads.internal.client.zzba;

public final class zzdgs implements zzgyt {
    private final zzgzg zza;
    private final zzgzg zzb;
    private final zzgzg zzc;
    private final zzgzg zzd;
    private final zzgzg zze;
    private final zzgzg zzf;

    public zzdgs(zzgzg zzgzg, zzgzg zzgzg2, zzgzg zzgzg3, zzgzg zzgzg4, zzgzg zzgzg5, zzgzg zzgzg6) {
        this.zza = zzgzg;
        this.zzb = zzgzg2;
        this.zzc = zzgzg3;
        this.zzd = zzgzg4;
        this.zze = zzgzg5;
        this.zzf = zzgzg6;
    }

    public final /* bridge */ /* synthetic */ Object zzb() {
        zzcvq zza2 = ((zzcwa) this.zzb).zza();
        zzdbv zza3 = ((zzdco) this.zzc).zza();
        zzdgh zza4 = ((zzdgj) this.zzd).zza();
        zzcyx zza5 = ((zzcqb) this.zze).zzb();
        zzehc zzehc = (zzehc) this.zzf.zzb();
        zzcqy zze2 = ((zzchd) this.zza.zzb()).zze();
        zze2.zzi(zza2.zzj());
        zze2.zzf(zza3);
        zze2.zzd(zza4);
        zze2.zze(new zzejg((zzbcp) null));
        zze2.zzg(new zzcrw(zza5, (zzdbe) null));
        zze2.zzc(new zzcpz((ViewGroup) null));
        if (((Boolean) zzba.zzc().zzb(zzbbr.zzdr)).booleanValue()) {
            zze2.zzj(zzehj.zzb(zzehc));
        }
        zzcsh zzc2 = zze2.zzk().zzc();
        zzgzb.zzb(zzc2);
        return zzc2;
    }
}
