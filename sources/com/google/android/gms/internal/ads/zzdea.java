package com.google.android.gms.internal.ads;

import java.util.List;

public final class zzdea {
    private final List zza;
    private final zzfik zzb;
    private boolean zzc;

    public zzdea(zzfbe zzfbe, zzfik zzfik) {
        this.zza = zzfbe.zzq;
        this.zzb = zzfik;
    }

    public final void zza() {
        if (!this.zzc) {
            this.zzb.zzd(this.zza);
            this.zzc = true;
        }
    }
}
