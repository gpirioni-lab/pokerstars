package com.google.android.gms.internal.gtm;

public enum zzuz implements zzxl {
    FIELD_PRESENCE_UNKNOWN(0),
    EXPLICIT(1),
    IMPLICIT(2),
    LEGACY_REQUIRED(3);
    
    private static final zzxm zze = null;
    private final int zzg;

    static {
        zze = new zzux();
    }

    private zzuz(int i10) {
        this.zzg = i10;
    }

    public static zzuz zzb(int i10) {
        if (i10 == 0) {
            return FIELD_PRESENCE_UNKNOWN;
        }
        if (i10 == 1) {
            return EXPLICIT;
        }
        if (i10 == 2) {
            return IMPLICIT;
        }
        if (i10 != 3) {
            return null;
        }
        return LEGACY_REQUIRED;
    }

    public final String toString() {
        return Integer.toString(this.zzg);
    }

    public final int zza() {
        return this.zzg;
    }
}
