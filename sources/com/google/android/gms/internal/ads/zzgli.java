package com.google.android.gms.internal.ads;

public final class zzgli extends zzgrq implements zzgtb {
    /* access modifiers changed from: private */
    public static final zzgli zzb;
    /* access modifiers changed from: private */
    public int zzd;

    static {
        zzgli zzgli = new zzgli();
        zzb = zzgli;
        zzgrq.zzaU(zzgli.class, zzgli);
    }

    private zzgli() {
    }

    public static zzglh zzc() {
        return (zzglh) zzb.zzaA();
    }

    public static zzgli zze() {
        return zzb;
    }

    public final int zza() {
        return this.zzd;
    }

    /* access modifiers changed from: protected */
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzgrq.zzaR(zzb, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u000b", new Object[]{"zzd"});
        } else if (i11 == 3) {
            return new zzgli();
        } else {
            if (i11 == 4) {
                return new zzglh((zzglg) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zzb;
        }
    }
}
