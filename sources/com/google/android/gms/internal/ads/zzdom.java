package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.client.zzq;
import com.google.android.gms.ads.internal.zza;

public final class zzdom {
    private final zzcfu zza;
    private final Context zzb;
    private final zzaqx zzc;
    private final zzbct zzd;
    private final zzcag zze;
    private final zza zzf;
    private final zzaxe zzg;
    /* access modifiers changed from: private */
    public final zzcyx zzh;
    private final zzecs zzi;

    public zzdom(zzcfu zzcfu, Context context, zzaqx zzaqx, zzbct zzbct, zzcag zzcag, zza zza2, zzaxe zzaxe, zzcyx zzcyx, zzecs zzecs) {
        this.zza = zzcfu;
        this.zzb = context;
        this.zzc = zzaqx;
        this.zzd = zzbct;
        this.zze = zzcag;
        this.zzf = zza2;
        this.zzg = zzaxe;
        this.zzh = zzcyx;
        this.zzi = zzecs;
    }

    public final zzcfi zza(zzq zzq, zzfbe zzfbe, zzfbi zzfbi) throws zzcft {
        return zzcfu.zza(this.zzb, zzcgx.zzc(zzq), zzq.zza, false, false, this.zzc, this.zzd, this.zze, (zzbcj) null, new zzdob(this), this.zzf, this.zzg, zzfbe, zzfbi, this.zzi);
    }
}
