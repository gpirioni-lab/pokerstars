package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Map;

final class zzdgf implements zzcsh {
    private final Map zza;
    private final Map zzb;
    private final Map zzc;
    private final zzgzg zzd;
    private final zzdin zze;

    zzdgf(Map map, Map map2, Map map3, zzgzg zzgzg, zzdin zzdin) {
        this.zza = map;
        this.zzb = map2;
        this.zzc = map3;
        this.zzd = zzgzg;
        this.zze = zzdin;
    }

    @Nullable
    public final zzedn zza(int i10, String str) {
        zzedn zza2;
        zzedn zzedn = (zzedn) this.zza.get(str);
        if (zzedn != null) {
            return zzedn;
        }
        if (i10 != 1) {
            if (i10 != 4) {
                return null;
            }
            zzegb zzegb = (zzegb) this.zzc.get(str);
            if (zzegb != null) {
                return new zzedo(zzegb, zzcsj.zza);
            }
            zzedn zzedn2 = (zzedn) this.zzb.get(str);
            if (zzedn2 == null) {
                return null;
            }
            return zzcsl.zza(zzedn2);
        } else if (this.zze.zze() == null || (zza2 = ((zzcsh) this.zzd.zzb()).zza(i10, str)) == null) {
            return null;
        } else {
            return zzcsl.zza(zza2);
        }
    }
}
