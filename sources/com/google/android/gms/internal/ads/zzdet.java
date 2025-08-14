package com.google.android.gms.internal.ads;

import android.view.View;
import androidx.annotation.Nullable;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Executor;

public class zzdet {
    private final zzdfy zza;
    @Nullable
    private final zzcfi zzb;

    public zzdet(zzdfy zzdfy, @Nullable zzcfi zzcfi) {
        this.zza = zzdfy;
        this.zzb = zzcfi;
    }

    public static final zzddo zzh(zzfhd zzfhd) {
        return new zzddo(zzfhd, zzcan.zzf);
    }

    public static final zzddo zzi(zzdgd zzdgd) {
        return new zzddo(zzdgd, zzcan.zzf);
    }

    @Nullable
    public final View zza() {
        zzcfi zzcfi = this.zzb;
        if (zzcfi == null) {
            return null;
        }
        return zzcfi.zzG();
    }

    @Nullable
    public final View zzb() {
        zzcfi zzcfi = this.zzb;
        if (zzcfi != null) {
            return zzcfi.zzG();
        }
        return null;
    }

    @Nullable
    public final zzcfi zzc() {
        return this.zzb;
    }

    public final zzddo zzd(Executor executor) {
        return new zzddo(new zzder(this.zzb), executor);
    }

    public final zzdfy zze() {
        return this.zza;
    }

    public Set zzf(zzcvf zzcvf) {
        return Collections.singleton(new zzddo(zzcvf, zzcan.zzf));
    }

    public Set zzg(zzcvf zzcvf) {
        return Collections.singleton(new zzddo(zzcvf, zzcan.zzf));
    }
}
