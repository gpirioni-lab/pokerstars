package com.google.android.gms.internal.gtm;

public enum zzvc implements zzxl {
    JSON_FORMAT_UNKNOWN(0),
    ALLOW(1),
    LEGACY_BEST_EFFORT(2);
    
    private static final zzxm zzd = null;
    private final int zzf;

    static {
        zzd = new zzva();
    }

    private zzvc(int i10) {
        this.zzf = i10;
    }

    public static zzvc zzb(int i10) {
        if (i10 == 0) {
            return JSON_FORMAT_UNKNOWN;
        }
        if (i10 == 1) {
            return ALLOW;
        }
        if (i10 != 2) {
            return null;
        }
        return LEGACY_BEST_EFFORT;
    }

    public final String toString() {
        return Integer.toString(this.zzf);
    }

    public final int zza() {
        return this.zzf;
    }
}
