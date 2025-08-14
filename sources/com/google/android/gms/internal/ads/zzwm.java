package com.google.android.gms.internal.ads;

final class zzwm implements Comparable {
    private final boolean zza;
    private final boolean zzb;

    public zzwm(zzam zzam, int i10) {
        this.zza = 1 != (zzam.zze & 1) ? false : true;
        this.zzb = zzxd.zzn(i10, false);
    }

    /* renamed from: zza */
    public final int compareTo(zzwm zzwm) {
        return zzfts.zzj().zzd(this.zzb, zzwm.zzb).zzd(this.zza, zzwm.zza).zza();
    }
}
