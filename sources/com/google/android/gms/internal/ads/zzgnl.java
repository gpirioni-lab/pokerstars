package com.google.android.gms.internal.ads;

public final class zzgnl extends zzgrq implements zzgtb {
    /* access modifiers changed from: private */
    public static final zzgnl zzb;
    private int zzd;
    /* access modifiers changed from: private */
    public int zze;
    private zzgno zzf;

    static {
        zzgnl zzgnl = new zzgnl();
        zzb = zzgnl;
        zzgrq.zzaU(zzgnl.class, zzgnl);
    }

    private zzgnl() {
    }

    public static zzgnk zzc() {
        return (zzgnk) zzb.zzaA();
    }

    public static zzgnl zze(zzgqi zzgqi, zzgrc zzgrc) throws zzgsc {
        return (zzgnl) zzgrq.zzaG(zzb, zzgqi, zzgrc);
    }

    static /* synthetic */ void zzh(zzgnl zzgnl, zzgno zzgno) {
        zzgno.getClass();
        zzgnl.zzf = zzgno;
        zzgnl.zzd |= 1;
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
            return new zzgnl();
        } else {
            if (i11 == 4) {
                return new zzgnk((zzgnj) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zzb;
        }
    }

    public final zzgno zzf() {
        zzgno zzgno = this.zzf;
        return zzgno == null ? zzgno.zzc() : zzgno;
    }
}
