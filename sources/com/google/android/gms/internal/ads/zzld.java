package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.List;

final class zzld implements zzku {
    public final zztn zza;
    public final Object zzb = new Object();
    public final List zzc = new ArrayList();
    public int zzd;
    public boolean zze;

    public zzld(zztu zztu, boolean z10) {
        this.zza = new zztn(zztu, z10);
    }

    public final zzcw zza() {
        return this.zza.zzC();
    }

    public final Object zzb() {
        return this.zzb;
    }

    public final void zzc(int i10) {
        this.zzd = i10;
        this.zze = false;
        this.zzc.clear();
    }
}
