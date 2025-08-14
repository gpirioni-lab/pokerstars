package com.google.android.gms.internal.ads;

public final class zzgni extends zzgrq implements zzgtb {
    /* access modifiers changed from: private */
    public static final zzgni zzb;
    /* access modifiers changed from: private */
    public int zzd;
    private zzgrz zze = zzgrq.zzaN();

    static {
        zzgni zzgni = new zzgni();
        zzb = zzgni;
        zzgrq.zzaU(zzgni.class, zzgni);
    }

    private zzgni() {
    }

    public static zzgnf zza() {
        return (zzgnf) zzb.zzaA();
    }

    static /* synthetic */ void zze(zzgni zzgni, zzgnh zzgnh) {
        zzgnh.getClass();
        zzgrz zzgrz = zzgni.zze;
        if (!zzgrz.zzc()) {
            zzgni.zze = zzgrq.zzaO(zzgrz);
        }
        zzgni.zze.add(zzgnh);
    }

    /* access modifiers changed from: protected */
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzgrq.zzaR(zzb, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u000b\u0002\u001b", new Object[]{"zzd", "zze", zzgnh.class});
        } else if (i11 == 3) {
            return new zzgni();
        } else {
            if (i11 == 4) {
                return new zzgnf((zzgne) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zzb;
        }
    }
}
