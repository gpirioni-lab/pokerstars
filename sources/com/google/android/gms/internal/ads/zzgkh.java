package com.google.android.gms.internal.ads;

public final class zzgkh extends zzgrq implements zzgtb {
    /* access modifiers changed from: private */
    public static final zzgkh zzb;
    private int zzd;
    /* access modifiers changed from: private */
    public int zze;
    private zzgkk zzf;

    static {
        zzgkh zzgkh = new zzgkh();
        zzb = zzgkh;
        zzgrq.zzaU(zzgkh.class, zzgkh);
    }

    private zzgkh() {
    }

    public static zzgkg zzc() {
        return (zzgkg) zzb.zzaA();
    }

    public static zzgkh zze(zzgqi zzgqi, zzgrc zzgrc) throws zzgsc {
        return (zzgkh) zzgrq.zzaG(zzb, zzgqi, zzgrc);
    }

    static /* synthetic */ void zzh(zzgkh zzgkh, zzgkk zzgkk) {
        zzgkk.getClass();
        zzgkh.zzf = zzgkk;
        zzgkh.zzd |= 1;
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
            return new zzgkh();
        } else {
            if (i11 == 4) {
                return new zzgkg((zzgkf) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zzb;
        }
    }

    public final zzgkk zzf() {
        zzgkk zzgkk = this.zzf;
        return zzgkk == null ? zzgkk.zze() : zzgkk;
    }
}
