package com.google.android.gms.internal.ads;

public final class zzgmq extends zzgrq implements zzgtb {
    /* access modifiers changed from: private */
    public static final zzgmq zzb;
    /* access modifiers changed from: private */
    public String zzd = "";
    /* access modifiers changed from: private */
    public zzgqi zze = zzgqi.zzb;
    /* access modifiers changed from: private */
    public int zzf;

    static {
        zzgmq zzgmq = new zzgmq();
        zzb = zzgmq;
        zzgrq.zzaU(zzgmq.class, zzgmq);
    }

    private zzgmq() {
    }

    public static zzgmn zza() {
        return (zzgmn) zzb.zzaA();
    }

    public static zzgmq zze() {
        return zzb;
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
            return new zzgmq();
        } else {
            if (i11 == 4) {
                return new zzgmn((zzgmm) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zzb;
        }
    }

    public final zzgmp zzc() {
        int i10 = this.zzf;
        zzgmp zzgmp = zzgmp.UNKNOWN_KEYMATERIAL;
        zzgmp zzgmp2 = i10 != 0 ? i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 4 ? null : zzgmp.REMOTE : zzgmp.ASYMMETRIC_PUBLIC : zzgmp.ASYMMETRIC_PRIVATE : zzgmp.SYMMETRIC : zzgmp.UNKNOWN_KEYMATERIAL;
        return zzgmp2 == null ? zzgmp.UNRECOGNIZED : zzgmp2;
    }

    public final zzgqi zzf() {
        return this.zze;
    }

    public final String zzg() {
        return this.zzd;
    }
}
