package com.google.android.gms.internal.ads;

public final class zzgwo extends zzgrq implements zzgtb {
    /* access modifiers changed from: private */
    public static final zzgwo zzb;
    private int zzd;
    private zzgwn zze;
    private zzgrz zzf = zzgrq.zzaN();
    private zzgqi zzg;
    private zzgqi zzh;
    private int zzi;
    private zzgqi zzj;
    private byte zzk = 2;

    static {
        zzgwo zzgwo = new zzgwo();
        zzb = zzgwo;
        zzgrq.zzaU(zzgwo.class, zzgwo);
    }

    private zzgwo() {
        zzgqi zzgqi = zzgqi.zzb;
        this.zzg = zzgqi;
        this.zzh = zzgqi;
        this.zzj = zzgqi;
    }

    /* access modifiers changed from: protected */
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zzk);
        }
        byte b10 = 1;
        if (i11 == 2) {
            return zzgrq.zzaR(zzb, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0001\u0001ဉ\u0000\u0002Л\u0003ည\u0001\u0004ည\u0002\u0005င\u0003\u0006ည\u0004", new Object[]{"zzd", "zze", "zzf", zzgwg.class, "zzg", "zzh", "zzi", "zzj"});
        } else if (i11 == 3) {
            return new zzgwo();
        } else {
            if (i11 == 4) {
                return new zzgwl((zzgvk) null);
            }
            if (i11 == 5) {
                return zzb;
            }
            if (obj == null) {
                b10 = 0;
            }
            this.zzk = b10;
            return null;
        }
    }
}
