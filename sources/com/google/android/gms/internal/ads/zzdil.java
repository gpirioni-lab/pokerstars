package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import androidx.collection.g;

public final class zzdil {
    zzbfx zza;
    zzbfu zzb;
    zzbgk zzc;
    zzbgh zzd;
    zzblj zze;
    final g zzf = new g();
    final g zzg = new g();

    public final zzdil zza(zzbfu zzbfu) {
        this.zzb = zzbfu;
        return this;
    }

    public final zzdil zzb(zzbfx zzbfx) {
        this.zza = zzbfx;
        return this;
    }

    public final zzdil zzc(String str, zzbgd zzbgd, @Nullable zzbga zzbga) {
        this.zzf.put(str, zzbgd);
        if (zzbga != null) {
            this.zzg.put(str, zzbga);
        }
        return this;
    }

    public final zzdil zzd(zzblj zzblj) {
        this.zze = zzblj;
        return this;
    }

    public final zzdil zze(zzbgh zzbgh) {
        this.zzd = zzbgh;
        return this;
    }

    public final zzdil zzf(zzbgk zzbgk) {
        this.zzc = zzbgk;
        return this;
    }

    public final zzdin zzg() {
        return new zzdin(this);
    }
}
