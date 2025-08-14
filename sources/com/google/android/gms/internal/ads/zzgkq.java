package com.google.android.gms.internal.ads;

public final class zzgkq extends zzgrq implements zzgtb {
    /* access modifiers changed from: private */
    public static final zzgkq zzb;
    private int zzd;
    private zzgkw zze;
    private zzgmi zzf;

    static {
        zzgkq zzgkq = new zzgkq();
        zzb = zzgkq;
        zzgrq.zzaU(zzgkq.class, zzgkq);
    }

    private zzgkq() {
    }

    public static zzgkp zza() {
        return (zzgkp) zzb.zzaA();
    }

    public static zzgkq zzd(zzgqi zzgqi, zzgrc zzgrc) throws zzgsc {
        return (zzgkq) zzgrq.zzaG(zzb, zzgqi, zzgrc);
    }

    static /* synthetic */ void zzg(zzgkq zzgkq, zzgkw zzgkw) {
        zzgkw.getClass();
        zzgkq.zze = zzgkw;
        zzgkq.zzd |= 1;
    }

    static /* synthetic */ void zzh(zzgkq zzgkq, zzgmi zzgmi) {
        zzgmi.getClass();
        zzgkq.zzf = zzgmi;
        zzgkq.zzd |= 2;
    }

    /* access modifiers changed from: protected */
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzgrq.zzaR(zzb, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001", new Object[]{"zzd", "zze", "zzf"});
        } else if (i11 == 3) {
            return new zzgkq();
        } else {
            if (i11 == 4) {
                return new zzgkp((zzgko) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zzb;
        }
    }

    public final zzgkw zze() {
        zzgkw zzgkw = this.zze;
        return zzgkw == null ? zzgkw.zze() : zzgkw;
    }

    public final zzgmi zzf() {
        zzgmi zzgmi = this.zzf;
        return zzgmi == null ? zzgmi.zzf() : zzgmi;
    }
}
