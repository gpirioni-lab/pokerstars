package com.google.android.gms.internal.ads;

import java.util.Set;

public final class zzcxa extends zzdbs {
    private boolean zzb = false;

    public zzcxa(Set set) {
        super(set);
    }

    public final synchronized void zza() {
        if (!this.zzb) {
            zzt(zzcwz.zza);
            this.zzb = true;
        }
    }
}
