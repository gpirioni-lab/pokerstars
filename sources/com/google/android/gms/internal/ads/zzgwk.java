package com.google.android.gms.internal.ads;

public final class zzgwk extends zzgrq implements zzgtb {
    /* access modifiers changed from: private */
    public static final zzgwk zzb;
    private int zzd;
    private zzgwj zze;
    private zzgrz zzf = zzgrq.zzaN();
    private zzgqi zzg;
    private zzgqi zzh;
    private int zzi;
    private byte zzj = 2;

    static {
        zzgwk zzgwk = new zzgwk();
        zzb = zzgwk;
        zzgrq.zzaU(zzgwk.class, zzgwk);
    }

    private zzgwk() {
        zzgqi zzgqi = zzgqi.zzb;
        this.zzg = zzgqi;
        this.zzh = zzgqi;
    }

    public static zzgwh zza() {
        return (zzgwh) zzb.zzaA();
    }

    static /* synthetic */ void zzd(zzgwk zzgwk, zzgwg zzgwg) {
        zzgwg.getClass();
        zzgrz zzgrz = zzgwk.zzf;
        if (!zzgrz.zzc()) {
            zzgwk.zzf = zzgrq.zzaO(zzgrz);
        }
        zzgwk.zzf.add(zzgwg);
    }

    /* access modifiers changed from: protected */
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zzj);
        }
        byte b10 = 1;
        if (i11 == 2) {
            return zzgrq.zzaR(zzb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0001\u0001\u0001ဉ\u0000\u0002Л\u0003ည\u0001\u0004ည\u0002\u0005င\u0003", new Object[]{"zzd", "zze", "zzf", zzgwg.class, "zzg", "zzh", "zzi"});
        } else if (i11 == 3) {
            return new zzgwk();
        } else {
            if (i11 == 4) {
                return new zzgwh((zzgvk) null);
            }
            if (i11 == 5) {
                return zzb;
            }
            if (obj == null) {
                b10 = 0;
            }
            this.zzj = b10;
            return null;
        }
    }
}
