package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.Nullable;

public final class zzcwe implements zzgyt {
    private final zzcwd zza;
    private final zzgzg zzb;
    private final zzgzg zzc;
    private final zzgzg zzd;
    private final zzgzg zze;

    public zzcwe(zzcwd zzcwd, zzgzg zzgzg, zzgzg zzgzg2, zzgzg zzgzg3, zzgzg zzgzg4) {
        this.zza = zzcwd;
        this.zzb = zzgzg;
        this.zzc = zzgzg2;
        this.zzd = zzgzg3;
        this.zze = zzgzg4;
    }

    @Nullable
    public final /* synthetic */ Object zzb() {
        String str;
        Context context = (Context) this.zzb.zzb();
        zzcag zza2 = ((zzchv) this.zzc).zza();
        zzfbe zza3 = ((zzcsu) this.zzd).zza();
        zzbwx zzbwx = new zzbwx();
        if (zza3.zzB == null) {
            return null;
        }
        zzfbk zzfbk = zza3.zzt;
        if (zzfbk == null) {
            str = null;
        } else {
            str = zzfbk.zzb;
        }
        return new zzbww(context, zza2, zza3.zzB, str, zzbwx);
    }
}
