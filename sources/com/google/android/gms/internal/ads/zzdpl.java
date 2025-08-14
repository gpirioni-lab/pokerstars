package com.google.android.gms.internal.ads;

import android.content.Context;

public final class zzdpl implements zzgyt {
    private final zzgzg zza;
    private final zzgzg zzb;
    private final zzgzg zzc;
    private final zzgzg zzd;
    private final zzgzg zze;

    public zzdpl(zzgzg zzgzg, zzgzg zzgzg2, zzgzg zzgzg3, zzgzg zzgzg4, zzgzg zzgzg5) {
        this.zza = zzgzg;
        this.zzb = zzgzg2;
        this.zzc = zzgzg3;
        this.zzd = zzgzg4;
        this.zze = zzgzg5;
    }

    public final /* bridge */ /* synthetic */ Object zzb() {
        int i10;
        Context zza2 = ((zzchj) this.zza).zza();
        String zza3 = ((zzdvw) this.zzb).zzb();
        zzcag zza4 = ((zzchv) this.zzc).zza();
        zzaxo zzaxo = (zzaxo) this.zzd.zzb();
        String str = (String) this.zze.zzb();
        zzaxe zzaxe = new zzaxe(new zzaxk(zza2));
        zzbad zza5 = zzbae.zza();
        zza5.zza(zza4.zzb);
        zza5.zzc(zza4.zzc);
        if (true != zza4.zzd) {
            i10 = 2;
        } else {
            i10 = 0;
        }
        zza5.zzb(i10);
        zzaxe.zzb(new zzdpk(zzaxo, zza3, (zzbae) zza5.zzal(), str));
        return zzaxe;
    }
}
