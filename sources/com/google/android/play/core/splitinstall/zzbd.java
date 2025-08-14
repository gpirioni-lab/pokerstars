package com.google.android.play.core.splitinstall;

import android.content.Context;
import com.google.android.play.core.internal.zzcs;

public final class zzbd implements zzcs {
    private final zzcs zza;

    public zzbd(zzcs zzcs) {
        this.zza = zzcs;
    }

    public final /* bridge */ /* synthetic */ Object zza() {
        Context zzb = ((zzad) this.zza).zzb();
        return new zzbc(zzb, zzb.getPackageName());
    }
}
