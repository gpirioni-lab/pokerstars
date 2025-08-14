package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

public final class zzcrw {
    private final zzcyx zza;
    @Nullable
    private final zzdbe zzb;

    public zzcrw(zzcyx zzcyx, @Nullable zzdbe zzdbe) {
        this.zza = zzcyx;
        this.zzb = zzdbe;
    }

    public final zzcyx zza() {
        return this.zza;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public final zzdbe zzb() {
        return this.zzb;
    }

    /* access modifiers changed from: package-private */
    public final zzddo zzc() {
        zzdbe zzdbe = this.zzb;
        if (zzdbe != null) {
            return new zzddo(zzdbe, zzcan.zzf);
        }
        return new zzddo(new zzcrv(this), zzcan.zzf);
    }
}
