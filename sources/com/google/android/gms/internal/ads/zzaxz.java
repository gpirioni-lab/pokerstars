package com.google.android.gms.internal.ads;

public final class zzaxz extends zzgrq implements zzgtb {
    /* access modifiers changed from: private */
    public static final zzaxz zzb;
    private zzgrz zzd = zzgrq.zzaN();

    static {
        zzaxz zzaxz = new zzaxz();
        zzb = zzaxz;
        zzgrq.zzaU(zzaxz.class, zzaxz);
    }

    private zzaxz() {
    }

    public static zzaxt zza() {
        return (zzaxt) zzb.zzaA();
    }

    static /* synthetic */ void zzd(zzaxz zzaxz, zzaxs zzaxs) {
        zzaxs.getClass();
        zzgrz zzgrz = zzaxz.zzd;
        if (!zzgrz.zzc()) {
            zzaxz.zzd = zzgrq.zzaO(zzgrz);
        }
        zzaxz.zzd.add(zzaxs);
    }

    /* access modifiers changed from: protected */
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzgrq.zzaR(zzb, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzd", zzaxs.class});
        } else if (i11 == 3) {
            return new zzaxz();
        } else {
            if (i11 == 4) {
                return new zzaxt((zzaxl) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zzb;
        }
    }
}
