package com.google.android.gms.internal.ads;

public final class zzpu {
    private final zzdr[] zza;
    private final zzqm zzb;
    private final zzdu zzc;

    public zzpu(zzdr... zzdrArr) {
        zzqm zzqm = new zzqm();
        zzdu zzdu = new zzdu();
        zzdr[] zzdrArr2 = new zzdr[2];
        this.zza = zzdrArr2;
        System.arraycopy(zzdrArr, 0, zzdrArr2, 0, 0);
        this.zzb = zzqm;
        this.zzc = zzdu;
        zzdrArr2[0] = zzqm;
        zzdrArr2[1] = zzdu;
    }

    public final long zza(long j10) {
        return this.zzc.zzi(j10);
    }

    public final long zzb() {
        return this.zzb.zzo();
    }

    public final zzch zzc(zzch zzch) {
        this.zzc.zzk(zzch.zzc);
        this.zzc.zzj(zzch.zzd);
        return zzch;
    }

    public final boolean zzd(boolean z10) {
        this.zzb.zzp(z10);
        return z10;
    }

    public final zzdr[] zze() {
        return this.zza;
    }
}
