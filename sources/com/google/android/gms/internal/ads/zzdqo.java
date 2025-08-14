package com.google.android.gms.internal.ads;

import java.util.Map;

public final class zzdqo implements zzfgf {
    private final Map zza;
    private final zzaxe zzb;

    zzdqo(zzaxe zzaxe, Map map) {
        this.zza = map;
        this.zzb = zzaxe;
    }

    public final void zzbG(zzffy zzffy, String str) {
    }

    public final void zzbH(zzffy zzffy, String str, Throwable th2) {
        if (this.zza.containsKey(zzffy)) {
            this.zzb.zzc(((zzdqn) this.zza.get(zzffy)).zzc);
        }
    }

    public final void zzbI(zzffy zzffy, String str) {
        if (this.zza.containsKey(zzffy)) {
            this.zzb.zzc(((zzdqn) this.zza.get(zzffy)).zza);
        }
    }

    public final void zzd(zzffy zzffy, String str) {
        if (this.zza.containsKey(zzffy)) {
            this.zzb.zzc(((zzdqn) this.zza.get(zzffy)).zzb);
        }
    }
}
