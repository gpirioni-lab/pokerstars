package com.google.android.gms.internal.gtm;

public enum zzvr implements zzxl {
    STRING(0),
    CORD(1),
    STRING_PIECE(2);
    
    private static final zzxm zzd = null;
    private final int zzf;

    static {
        zzd = new zzvp();
    }

    private zzvr(int i10) {
        this.zzf = i10;
    }

    public static zzvr zzb(int i10) {
        if (i10 == 0) {
            return STRING;
        }
        if (i10 == 1) {
            return CORD;
        }
        if (i10 != 2) {
            return null;
        }
        return STRING_PIECE;
    }

    public final String toString() {
        return Integer.toString(this.zzf);
    }

    public final int zza() {
        return this.zzf;
    }
}
