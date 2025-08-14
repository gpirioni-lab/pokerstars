package com.google.android.gms.internal.gtm;

public enum zzvi implements zzxl {
    REPEATED_FIELD_ENCODING_UNKNOWN(0),
    PACKED(1),
    EXPANDED(2);
    
    private static final zzxm zzd = null;
    private final int zzf;

    static {
        zzd = new zzvg();
    }

    private zzvi(int i10) {
        this.zzf = i10;
    }

    public static zzvi zzb(int i10) {
        if (i10 == 0) {
            return REPEATED_FIELD_ENCODING_UNKNOWN;
        }
        if (i10 == 1) {
            return PACKED;
        }
        if (i10 != 2) {
            return null;
        }
        return EXPANDED;
    }

    public final String toString() {
        return Integer.toString(this.zzf);
    }

    public final int zza() {
        return this.zzf;
    }
}
