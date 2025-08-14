package com.google.android.gms.internal.ads;

public final class zzgnu extends zzgrq implements zzgtb {
    /* access modifiers changed from: private */
    public static final zzgnu zzb;
    private int zzd;
    private String zze = "";
    private zzgmv zzf;

    static {
        zzgnu zzgnu = new zzgnu();
        zzb = zzgnu;
        zzgrq.zzaU(zzgnu.class, zzgnu);
    }

    private zzgnu() {
    }

    public static zzgnu zzd() {
        return zzb;
    }

    public static zzgnu zze(zzgqi zzgqi, zzgrc zzgrc) throws zzgsc {
        return (zzgnu) zzgrq.zzaG(zzb, zzgqi, zzgrc);
    }

    public final zzgmv zza() {
        zzgmv zzgmv = this.zzf;
        return zzgmv == null ? zzgmv.zzd() : zzgmv;
    }

    /* access modifiers changed from: protected */
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzgrq.zzaR(zzb, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002ဉ\u0000", new Object[]{"zzd", "zze", "zzf"});
        } else if (i11 == 3) {
            return new zzgnu();
        } else {
            if (i11 == 4) {
                return new zzgnt((zzgns) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zzb;
        }
    }

    public final String zzf() {
        return this.zze;
    }

    public final boolean zzg() {
        return (this.zzd & 1) != 0;
    }
}
