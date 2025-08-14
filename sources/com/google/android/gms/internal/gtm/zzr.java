package com.google.android.gms.internal.gtm;

public enum zzr implements zzxl {
    NO_CACHE(1),
    PRIVATE(2),
    PUBLIC(3);
    
    private static final zzxm zzd = null;
    private final int zzf;

    static {
        zzd = new zzp();
    }

    private zzr(int i10) {
        this.zzf = i10;
    }

    public static zzr zzb(int i10) {
        if (i10 == 1) {
            return NO_CACHE;
        }
        if (i10 == 2) {
            return PRIVATE;
        }
        if (i10 != 3) {
            return null;
        }
        return PUBLIC;
    }

    public final String toString() {
        return Integer.toString(this.zzf);
    }

    public final int zza() {
        return this.zzf;
    }
}
