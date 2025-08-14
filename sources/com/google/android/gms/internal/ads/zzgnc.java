package com.google.android.gms.internal.ads;

public final class zzgnc extends zzgrq implements zzgtb {
    /* access modifiers changed from: private */
    public static final zzgnc zzb;
    private int zzd;
    private zzgmq zze;
    /* access modifiers changed from: private */
    public int zzf;
    /* access modifiers changed from: private */
    public int zzg;
    /* access modifiers changed from: private */
    public int zzh;

    static {
        zzgnc zzgnc = new zzgnc();
        zzb = zzgnc;
        zzgrq.zzaU(zzgnc.class, zzgnc);
    }

    private zzgnc() {
    }

    public static zzgnb zzd() {
        return (zzgnb) zzb.zzaA();
    }

    static /* synthetic */ void zzg(zzgnc zzgnc, zzgmq zzgmq) {
        zzgmq.getClass();
        zzgnc.zze = zzgmq;
        zzgnc.zzd |= 1;
    }

    public final int zza() {
        return this.zzg;
    }

    /* access modifiers changed from: protected */
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzgrq.zzaR(zzb, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002\f\u0003\u000b\u0004\f", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh"});
        } else if (i11 == 3) {
            return new zzgnc();
        } else {
            if (i11 == 4) {
                return new zzgnb((zzgmz) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zzb;
        }
    }

    public final zzgmq zzc() {
        zzgmq zzgmq = this.zze;
        return zzgmq == null ? zzgmq.zze() : zzgmq;
    }

    public final zzgnw zzf() {
        zzgnw zzb2 = zzgnw.zzb(this.zzh);
        return zzb2 == null ? zzgnw.UNRECOGNIZED : zzb2;
    }

    public final boolean zzj() {
        return (this.zzd & 1) != 0;
    }

    public final int zzk() {
        int i10 = this.zzf;
        int i11 = 3;
        if (i10 == 0) {
            i11 = 2;
        } else if (i10 != 1) {
            i11 = i10 != 2 ? i10 != 3 ? 0 : 5 : 4;
        }
        if (i11 == 0) {
            return 1;
        }
        return i11;
    }
}
