package com.google.android.gms.internal.gtm;

public enum zzvf implements zzxl {
    MESSAGE_ENCODING_UNKNOWN(0),
    LENGTH_PREFIXED(1),
    DELIMITED(2);
    
    private static final zzxm zzd = null;
    private final int zzf;

    static {
        zzd = new zzvd();
    }

    private zzvf(int i10) {
        this.zzf = i10;
    }

    public static zzvf zzb(int i10) {
        if (i10 == 0) {
            return MESSAGE_ENCODING_UNKNOWN;
        }
        if (i10 == 1) {
            return LENGTH_PREFIXED;
        }
        if (i10 != 2) {
            return null;
        }
        return DELIMITED;
    }

    public final String toString() {
        return Integer.toString(this.zzf);
    }

    public final int zza() {
        return this.zzf;
    }
}
