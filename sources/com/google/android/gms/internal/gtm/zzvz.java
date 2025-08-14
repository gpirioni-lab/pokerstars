package com.google.android.gms.internal.gtm;

public enum zzvz implements zzxl {
    RETENTION_UNKNOWN(0),
    RETENTION_RUNTIME(1),
    RETENTION_SOURCE(2);
    
    private static final zzxm zzd = null;
    private final int zzf;

    static {
        zzd = new zzvx();
    }

    private zzvz(int i10) {
        this.zzf = i10;
    }

    public static zzvz zzb(int i10) {
        if (i10 == 0) {
            return RETENTION_UNKNOWN;
        }
        if (i10 == 1) {
            return RETENTION_RUNTIME;
        }
        if (i10 != 2) {
            return null;
        }
        return RETENTION_SOURCE;
    }

    public final String toString() {
        return Integer.toString(this.zzf);
    }

    public final int zza() {
        return this.zzf;
    }
}
