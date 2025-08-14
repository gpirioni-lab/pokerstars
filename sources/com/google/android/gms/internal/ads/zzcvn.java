package com.google.android.gms.internal.ads;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import com.google.android.gms.ads.internal.client.zzba;

public final class zzcvn implements zzgyt {
    private final zzgzg zza;
    private final zzgzg zzb;
    private final zzgzg zzc;
    private final zzgzg zzd;
    private final zzgzg zze;
    private final zzgzg zzf;
    private final zzgzg zzg;
    private final zzgzg zzh;
    private final zzgzg zzi;
    private final zzgzg zzj;
    private final zzgzg zzk;

    public zzcvn(zzgzg zzgzg, zzgzg zzgzg2, zzgzg zzgzg3, zzgzg zzgzg4, zzgzg zzgzg5, zzgzg zzgzg6, zzgzg zzgzg7, zzgzg zzgzg8, zzgzg zzgzg9, zzgzg zzgzg10, zzgzg zzgzg11) {
        this.zza = zzgzg;
        this.zzb = zzgzg2;
        this.zzc = zzgzg3;
        this.zzd = zzgzg4;
        this.zze = zzgzg5;
        this.zzf = zzgzg6;
        this.zzg = zzgzg7;
        this.zzh = zzgzg8;
        this.zzi = zzgzg9;
        this.zzj = zzgzg10;
        this.zzk = zzgzg11;
    }

    /* renamed from: zza */
    public final zzcvm zzb() {
        zzcag zza2 = ((zzchv) this.zzb).zza();
        ApplicationInfo zza3 = ((zzdvq) this.zzc).zzb();
        String zza4 = ((zzdvw) this.zzd).zzb();
        zzbbj zzbbj = zzbbr.zza;
        return new zzcvm((zzfge) this.zza.zzb(), zza2, zza3, zza4, zzba.zza().zza(), (PackageInfo) this.zzf.zzb(), zzgys.zza(this.zzg), ((zzchh) this.zzh).zzb(), (String) this.zzi.zzb(), ((zzesn) this.zzj).zzb(), ((zzcvz) this.zzk).zza());
    }
}
