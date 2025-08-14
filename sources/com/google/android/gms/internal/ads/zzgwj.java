package com.google.android.gms.internal.ads;

public final class zzgwj extends zzgrq implements zzgtb {
    /* access modifiers changed from: private */
    public static final zzgwj zzb;
    private int zzd;
    private zzgqi zze;
    private zzgqi zzf;
    private zzgqi zzg;

    static {
        zzgwj zzgwj = new zzgwj();
        zzb = zzgwj;
        zzgrq.zzaU(zzgwj.class, zzgwj);
    }

    private zzgwj() {
        zzgqi zzgqi = zzgqi.zzb;
        this.zze = zzgqi;
        this.zzf = zzgqi;
        this.zzg = zzgqi;
    }

    /* access modifiers changed from: protected */
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzgrq.zzaR(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ည\u0000\u0002ည\u0001\u0003ည\u0002", new Object[]{"zzd", "zze", "zzf", "zzg"});
        } else if (i11 == 3) {
            return new zzgwj();
        } else {
            if (i11 == 4) {
                return new zzgwi((zzgvk) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zzb;
        }
    }
}
