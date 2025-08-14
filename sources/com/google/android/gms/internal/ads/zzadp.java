package com.google.android.gms.internal.ads;

final class zzadp implements zzaca {
    final /* synthetic */ zzaca zza;
    final /* synthetic */ zzadq zzb;

    zzadp(zzadq zzadq, zzaca zzaca) {
        this.zzb = zzadq;
        this.zza = zzaca;
    }

    public final long zze() {
        return this.zza.zze();
    }

    public final zzaby zzg(long j10) {
        zzaby zzg = this.zza.zzg(j10);
        zzacb zzacb = zzg.zza;
        zzacb zzacb2 = new zzacb(zzacb.zzb, zzacb.zzc + this.zzb.zzb);
        zzacb zzacb3 = zzg.zzb;
        return new zzaby(zzacb2, new zzacb(zzacb3.zzb, zzacb3.zzc + this.zzb.zzb));
    }

    public final boolean zzh() {
        return this.zza.zzh();
    }
}
