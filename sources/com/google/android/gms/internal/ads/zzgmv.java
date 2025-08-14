package com.google.android.gms.internal.ads;

public final class zzgmv extends zzgrq implements zzgtb {
    /* access modifiers changed from: private */
    public static final zzgmv zzb;
    /* access modifiers changed from: private */
    public String zzd = "";
    /* access modifiers changed from: private */
    public zzgqi zze = zzgqi.zzb;
    /* access modifiers changed from: private */
    public int zzf;

    static {
        zzgmv zzgmv = new zzgmv();
        zzb = zzgmv;
        zzgrq.zzaU(zzgmv.class, zzgmv);
    }

    private zzgmv() {
    }

    public static zzgmu zza() {
        return (zzgmu) zzb.zzaA();
    }

    public static zzgmv zzd() {
        return zzb;
    }

    public static zzgmv zze(byte[] bArr, zzgrc zzgrc) throws zzgsc {
        return (zzgmv) zzgrq.zzaI(zzb, bArr, zzgrc);
    }

    /* access modifiers changed from: protected */
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzgrq.zzaR(zzb, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002\n\u0003\f", new Object[]{"zzd", "zze", "zzf"});
        } else if (i11 == 3) {
            return new zzgmv();
        } else {
            if (i11 == 4) {
                return new zzgmu((zzgmt) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zzb;
        }
    }

    public final zzgnw zzf() {
        zzgnw zzb2 = zzgnw.zzb(this.zzf);
        return zzb2 == null ? zzgnw.UNRECOGNIZED : zzb2;
    }

    public final zzgqi zzg() {
        return this.zze;
    }

    public final String zzh() {
        return this.zzd;
    }
}
