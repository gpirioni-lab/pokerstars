package com.google.android.gms.internal.ads;

public final class zzfib extends zzgrq implements zzgtb {
    /* access modifiers changed from: private */
    public static final zzfib zzb;
    private int zzd;
    private zzfhx zze;

    static {
        zzfib zzfib = new zzfib();
        zzb = zzfib;
        zzgrq.zzaU(zzfib.class, zzfib);
    }

    private zzfib() {
    }

    public static zzfia zza() {
        return (zzfia) zzb.zzaA();
    }

    static /* synthetic */ void zzd(zzfib zzfib, zzfhx zzfhx) {
        zzfhx.getClass();
        zzfib.zze = zzfhx;
        zzfib.zzd |= 1;
    }

    /* access modifiers changed from: protected */
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzgrq.zzaR(zzb, "\u0000\u0001\u0000\u0001\u0006\u0006\u0001\u0000\u0000\u0000\u0006ဉ\u0000", new Object[]{"zzd", "zze"});
        } else if (i11 == 3) {
            return new zzfib();
        } else {
            if (i11 == 4) {
                return new zzfia((zzfhy) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zzb;
        }
    }
}
