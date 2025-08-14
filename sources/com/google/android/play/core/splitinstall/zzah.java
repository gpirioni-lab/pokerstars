package com.google.android.play.core.splitinstall;

import com.google.android.play.core.internal.zzcr;
import com.google.android.play.core.internal.zzcs;

public final class zzah implements zzcs {
    private final zzac zza;
    private final zzcs zzb;

    public zzah(zzac zzac, zzcs zzcs) {
        this.zza = zzac;
        this.zzb = zzcs;
    }

    public final /* bridge */ /* synthetic */ Object zza() {
        zzl zzl = (zzl) this.zzb.zza();
        zzcr.zza(zzl);
        return zzl;
    }
}
