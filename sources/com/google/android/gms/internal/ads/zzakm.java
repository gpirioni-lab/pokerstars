package com.google.android.gms.internal.ads;

final class zzakm implements zzaca {
    private final zzakj zza;
    private final int zzb;
    private final long zzc;
    private final long zzd;
    private final long zze;

    public zzakm(zzakj zzakj, int i10, long j10, long j11) {
        this.zza = zzakj;
        this.zzb = i10;
        this.zzc = j10;
        long j12 = (j11 - j10) / ((long) zzakj.zzd);
        this.zzd = j12;
        this.zze = zza(j12);
    }

    private final long zza(long j10) {
        return zzfk.zzq(j10 * ((long) this.zzb), 1000000, (long) this.zza.zzc);
    }

    public final long zze() {
        return this.zze;
    }

    public final zzaby zzg(long j10) {
        long max = Math.max(0, Math.min((((long) this.zza.zzc) * j10) / (((long) this.zzb) * 1000000), this.zzd - 1));
        long j11 = this.zzc + (((long) this.zza.zzd) * max);
        long zza2 = zza(max);
        zzacb zzacb = new zzacb(zza2, j11);
        if (zza2 >= j10 || max == this.zzd - 1) {
            return new zzaby(zzacb, zzacb);
        }
        long j12 = max + 1;
        return new zzaby(zzacb, new zzacb(zza(j12), this.zzc + (((long) this.zza.zzd) * j12)));
    }

    public final boolean zzh() {
        return true;
    }
}
