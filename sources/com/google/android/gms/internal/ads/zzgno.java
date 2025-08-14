package com.google.android.gms.internal.ads;

public final class zzgno extends zzgrq implements zzgtb {
    /* access modifiers changed from: private */
    public static final zzgno zzb;
    private String zzd = "";

    static {
        zzgno zzgno = new zzgno();
        zzb = zzgno;
        zzgrq.zzaU(zzgno.class, zzgno);
    }

    private zzgno() {
    }

    public static zzgno zzc() {
        return zzb;
    }

    public static zzgno zzd(zzgqi zzgqi, zzgrc zzgrc) throws zzgsc {
        return (zzgno) zzgrq.zzaG(zzb, zzgqi, zzgrc);
    }

    /* access modifiers changed from: protected */
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzgrq.zzaR(zzb, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001Ȉ", new Object[]{"zzd"});
        } else if (i11 == 3) {
            return new zzgno();
        } else {
            if (i11 == 4) {
                return new zzgnn((zzgnm) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zzb;
        }
    }

    public final String zze() {
        return this.zzd;
    }
}
