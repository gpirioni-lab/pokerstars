package com.google.android.gms.internal.ads;

import java.util.Set;

public final class zzdem extends zzdbs {
    private boolean zzb;

    protected zzdem(Set set) {
        super(set);
    }

    public final void zza() {
        zzt(zzdei.zza);
    }

    public final void zzb() {
        zzt(zzdek.zza);
    }

    public final synchronized void zzc() {
        if (!this.zzb) {
            zzt(zzdej.zza);
            this.zzb = true;
        }
        zzt(zzdel.zza);
    }

    public final synchronized void zzd() {
        zzt(zzdej.zza);
        this.zzb = true;
    }
}
