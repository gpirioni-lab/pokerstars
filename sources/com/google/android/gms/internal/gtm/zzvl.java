package com.google.android.gms.internal.gtm;

public enum zzvl implements zzxl {
    STRING_FIELD_VALIDATION_UNKNOWN(0),
    MANDATORY(1),
    HINT(2),
    NONE(3);
    
    private static final zzxm zze = null;
    private final int zzg;

    static {
        zze = new zzvj();
    }

    private zzvl(int i10) {
        this.zzg = i10;
    }

    public static zzvl zzb(int i10) {
        if (i10 == 0) {
            return STRING_FIELD_VALIDATION_UNKNOWN;
        }
        if (i10 == 1) {
            return MANDATORY;
        }
        if (i10 == 2) {
            return HINT;
        }
        if (i10 != 3) {
            return null;
        }
        return NONE;
    }

    public final String toString() {
        return Integer.toString(this.zzg);
    }

    public final int zza() {
        return this.zzg;
    }
}
