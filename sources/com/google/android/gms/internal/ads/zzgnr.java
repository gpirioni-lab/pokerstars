package com.google.android.gms.internal.ads;

public final class zzgnr extends zzgrq implements zzgtb {
    /* access modifiers changed from: private */
    public static final zzgnr zzb;
    private int zzd;
    /* access modifiers changed from: private */
    public int zze;
    private zzgnu zzf;

    static {
        zzgnr zzgnr = new zzgnr();
        zzb = zzgnr;
        zzgrq.zzaU(zzgnr.class, zzgnr);
    }

    private zzgnr() {
    }

    public static zzgnq zzc() {
        return (zzgnq) zzb.zzaA();
    }

    public static zzgnr zze(zzgqi zzgqi, zzgrc zzgrc) throws zzgsc {
        return (zzgnr) zzgrq.zzaG(zzb, zzgqi, zzgrc);
    }

    static /* synthetic */ void zzh(zzgnr zzgnr, zzgnu zzgnu) {
        zzgnu.getClass();
        zzgnr.zzf = zzgnu;
        zzgnr.zzd |= 1;
    }

    public final int zza() {
        return this.zze;
    }

    /* access modifiers changed from: protected */
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzgrq.zzaR(zzb, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000", new Object[]{"zzd", "zze", "zzf"});
        } else if (i11 == 3) {
            return new zzgnr();
        } else {
            if (i11 == 4) {
                return new zzgnq((zzgnp) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zzb;
        }
    }

    public final zzgnu zzf() {
        zzgnu zzgnu = this.zzf;
        return zzgnu == null ? zzgnu.zzd() : zzgnu;
    }
}
