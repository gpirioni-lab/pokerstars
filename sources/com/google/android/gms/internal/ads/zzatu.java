package com.google.android.gms.internal.ads;

public final class zzatu extends zzgrq implements zzgtb {
    /* access modifiers changed from: private */
    public static final zzatu zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";
    private long zzg;
    private long zzh;
    private long zzi;

    static {
        zzatu zzatu = new zzatu();
        zzb = zzatu;
        zzgrq.zzaU(zzatu.class, zzatu);
    }

    private zzatu() {
    }

    public static zzatt zze() {
        return (zzatt) zzb.zzaA();
    }

    public static zzatu zzg() {
        return zzb;
    }

    public static zzatu zzh(zzgqi zzgqi) throws zzgsc {
        return (zzatu) zzgrq.zzaE(zzb, zzgqi);
    }

    public static zzatu zzi(zzgqi zzgqi, zzgrc zzgrc) throws zzgsc {
        return (zzatu) zzgrq.zzaG(zzb, zzgqi, zzgrc);
    }

    static /* synthetic */ void zzl(zzatu zzatu, String str) {
        str.getClass();
        zzatu.zzd |= 1;
        zzatu.zze = str;
    }

    static /* synthetic */ void zzm(zzatu zzatu, long j10) {
        zzatu.zzd |= 16;
        zzatu.zzi = j10;
    }

    static /* synthetic */ void zzn(zzatu zzatu, String str) {
        str.getClass();
        zzatu.zzd |= 2;
        zzatu.zzf = str;
    }

    static /* synthetic */ void zzo(zzatu zzatu, long j10) {
        zzatu.zzd |= 4;
        zzatu.zzg = j10;
    }

    static /* synthetic */ void zzp(zzatu zzatu, long j10) {
        zzatu.zzd |= 8;
        zzatu.zzh = j10;
    }

    public final long zza() {
        return this.zzh;
    }

    /* access modifiers changed from: protected */
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzgrq.zzaR(zzb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဃ\u0002\u0004ဃ\u0003\u0005ဃ\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
        } else if (i11 == 3) {
            return new zzatu();
        } else {
            if (i11 == 4) {
                return new zzatt((zzats) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zzb;
        }
    }

    public final long zzc() {
        return this.zzg;
    }

    public final long zzd() {
        return this.zzi;
    }

    public final String zzj() {
        return this.zzf;
    }

    public final String zzk() {
        return this.zze;
    }
}
