package com.google.android.gms.internal.ads;

import android.content.Context;

@Deprecated
public final class zzls {
    private final zziv zza;

    @Deprecated
    public zzls(Context context, zzcer zzcer) {
        this.zza = new zziv(context, zzcer);
    }

    @Deprecated
    public final zzls zza(zzko zzko) {
        zziv zziv = this.zza;
        zzdy.zzf(!zziv.zzq);
        zzko.getClass();
        zziv.zzf = new zzin(zzko);
        return this;
    }

    @Deprecated
    public final zzls zzb(zzxl zzxl) {
        zziv zziv = this.zza;
        zzdy.zzf(!zziv.zzq);
        zzxl.getClass();
        zziv.zze = new zzio(zzxl);
        return this;
    }

    @Deprecated
    public final zzlt zzc() {
        zziv zziv = this.zza;
        zzdy.zzf(!zziv.zzq);
        zziv.zzq = true;
        return new zzlt(zziv);
    }
}
