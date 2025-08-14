package com.google.android.gms.internal.ads;

abstract class zzadj {
    protected final zzace zza;

    protected zzadj(zzace zzace) {
        this.zza = zzace;
    }

    /* access modifiers changed from: protected */
    public abstract boolean zza(zzfb zzfb) throws zzcd;

    /* access modifiers changed from: protected */
    public abstract boolean zzb(zzfb zzfb, long j10) throws zzcd;

    public final boolean zzf(zzfb zzfb, long j10) throws zzcd {
        return zza(zzfb) && zzb(zzfb, j10);
    }
}
