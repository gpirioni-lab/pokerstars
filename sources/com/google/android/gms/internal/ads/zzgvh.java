package com.google.android.gms.internal.ads;

public final class zzgvh extends zzgrq implements zzgtb {
    /* access modifiers changed from: private */
    public static final zzgvh zzb;
    /* access modifiers changed from: private */
    public int zzd;
    /* access modifiers changed from: private */
    public long zze;
    /* access modifiers changed from: private */
    public long zzf;

    static {
        zzgvh zzgvh = new zzgvh();
        zzb = zzgvh;
        zzgrq.zzaU(zzgvh.class, zzgvh);
    }

    private zzgvh() {
    }

    public static zzgvg zza() {
        return (zzgvg) zzb.zzaA();
    }

    /* access modifiers changed from: protected */
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzgrq.zzaR(zzb, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u0004\u0002\u0002\u0003\u0002", new Object[]{"zzd", "zze", "zzf"});
        } else if (i11 == 3) {
            return new zzgvh();
        } else {
            if (i11 == 4) {
                return new zzgvg((zzgvf) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zzb;
        }
    }
}
