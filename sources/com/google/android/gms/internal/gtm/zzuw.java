package com.google.android.gms.internal.gtm;

public enum zzuw implements zzxl {
    ENUM_TYPE_UNKNOWN(0),
    OPEN(1),
    CLOSED(2);
    
    private static final zzxm zzd = null;
    private final int zzf;

    static {
        zzd = new zzuu();
    }

    private zzuw(int i10) {
        this.zzf = i10;
    }

    public static zzuw zzb(int i10) {
        if (i10 == 0) {
            return ENUM_TYPE_UNKNOWN;
        }
        if (i10 == 1) {
            return OPEN;
        }
        if (i10 != 2) {
            return null;
        }
        return CLOSED;
    }

    public final String toString() {
        return Integer.toString(this.zzf);
    }

    public final int zza() {
        return this.zzf;
    }
}
