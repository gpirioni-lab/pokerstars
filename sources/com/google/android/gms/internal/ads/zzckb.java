package com.google.android.gms.internal.ads;

final class zzckb implements zzdsh {
    private final zzciz zza;
    private final zzckh zzb;
    private Long zzc;
    private String zzd;

    /* synthetic */ zzckb(zzciz zzciz, zzckh zzckh, zzcka zzcka) {
        this.zza = zzciz;
        this.zzb = zzckh;
    }

    public final /* synthetic */ zzdsh zza(String str) {
        str.getClass();
        this.zzd = str;
        return this;
    }

    public final /* bridge */ /* synthetic */ zzdsh zzb(long j10) {
        this.zzc = Long.valueOf(j10);
        return this;
    }

    public final zzdsi zzc() {
        zzgzb.zzc(this.zzc, Long.class);
        zzgzb.zzc(this.zzd, String.class);
        return new zzckd(this.zza, this.zzb, this.zzc, this.zzd, (zzckc) null);
    }
}
