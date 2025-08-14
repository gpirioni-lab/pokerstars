package com.google.android.gms.internal.ads;

public final class zzgxk extends zzgrq implements zzgtb {
    /* access modifiers changed from: private */
    public static final zzgxk zzb;
    private int zzd;
    private String zze = "";
    private long zzf;
    private boolean zzg;
    private int zzh;
    private String zzi = "";
    private String zzj = "";

    static {
        zzgxk zzgxk = new zzgxk();
        zzb = zzgxk;
        zzgrq.zzaU(zzgxk.class, zzgxk);
    }

    private zzgxk() {
    }

    public static zzgxj zza() {
        return (zzgxj) zzb.zzaA();
    }

    static /* synthetic */ void zzd(zzgxk zzgxk, String str) {
        zzgxk.zzd |= 1;
        zzgxk.zze = str;
    }

    static /* synthetic */ void zze(zzgxk zzgxk, long j10) {
        zzgxk.zzd |= 2;
        zzgxk.zzf = j10;
    }

    static /* synthetic */ void zzf(zzgxk zzgxk, boolean z10) {
        zzgxk.zzd |= 4;
        zzgxk.zzg = z10;
    }

    /* access modifiers changed from: protected */
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzgrq.zzaR(zzb, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001\u0003ဇ\u0002\u0004᠌\u0003\u0005ဈ\u0004\u0006ဈ\u0005", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", zzgxl.zza, "zzi", "zzj"});
        } else if (i11 == 3) {
            return new zzgxk();
        } else {
            if (i11 == 4) {
                return new zzgxj((zzgvk) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zzb;
        }
    }
}
