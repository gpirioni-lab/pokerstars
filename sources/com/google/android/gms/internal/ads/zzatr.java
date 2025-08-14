package com.google.android.gms.internal.ads;

public final class zzatr extends zzgrq implements zzgtb {
    /* access modifiers changed from: private */
    public static final zzatr zzb;
    private int zzd;
    private zzatu zze;
    private zzgqi zzf;
    private zzgqi zzg;

    static {
        zzatr zzatr = new zzatr();
        zzb = zzatr;
        zzgrq.zzaU(zzatr.class, zzatr);
    }

    private zzatr() {
        zzgqi zzgqi = zzgqi.zzb;
        this.zzf = zzgqi;
        this.zzg = zzgqi;
    }

    public static zzatr zzc(zzgqi zzgqi, zzgrc zzgrc) throws zzgsc {
        return (zzatr) zzgrq.zzaG(zzb, zzgqi, zzgrc);
    }

    /* access modifiers changed from: protected */
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzgrq.zzaR(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002ည\u0001\u0003ည\u0002", new Object[]{"zzd", "zze", "zzf", "zzg"});
        } else if (i11 == 3) {
            return new zzatr();
        } else {
            if (i11 == 4) {
                return new zzatq((zzatp) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zzb;
        }
    }

    public final zzatu zzd() {
        zzatu zzatu = this.zze;
        return zzatu == null ? zzatu.zzg() : zzatu;
    }

    public final zzgqi zze() {
        return this.zzg;
    }

    public final zzgqi zzf() {
        return this.zzf;
    }
}
