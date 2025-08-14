package com.google.android.gms.internal.ads;

public final class zzgyr implements zzgyt {
    private zzgzg zza;

    public static void zza(zzgzg zzgzg, zzgzg zzgzg2) {
        zzgyr zzgyr = (zzgyr) zzgzg;
        if (zzgyr.zza == null) {
            zzgyr.zza = zzgzg2;
            return;
        }
        throw new IllegalStateException();
    }

    public final Object zzb() {
        zzgzg zzgzg = this.zza;
        if (zzgzg != null) {
            return zzgzg.zzb();
        }
        throw new IllegalStateException();
    }
}
