package com.google.android.gms.internal.ads;

final class zzaco implements zzaca {
    final /* synthetic */ zzacr zza;
    private final long zzb;

    public zzaco(zzacr zzacr, long j10) {
        this.zza = zzacr;
        this.zzb = j10;
    }

    public final long zze() {
        return this.zzb;
    }

    public final zzaby zzg(long j10) {
        zzaby zza2 = this.zza.zzg[0].zza(j10);
        int i10 = 1;
        while (true) {
            zzacr zzacr = this.zza;
            if (i10 >= zzacr.zzg.length) {
                return zza2;
            }
            zzaby zza3 = zzacr.zzg[i10].zza(j10);
            if (zza3.zza.zzc < zza2.zza.zzc) {
                zza2 = zza3;
            }
            i10++;
        }
    }

    public final boolean zzh() {
        return true;
    }
}
