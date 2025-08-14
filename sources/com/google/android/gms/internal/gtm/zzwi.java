package com.google.android.gms.internal.gtm;

public enum zzwi implements zzxl {
    SPEED(1),
    CODE_SIZE(2),
    LITE_RUNTIME(3);
    
    private static final zzxm zzd = null;
    private final int zzf;

    static {
        zzd = new zzwg();
    }

    private zzwi(int i10) {
        this.zzf = i10;
    }

    public static zzwi zzb(int i10) {
        if (i10 == 1) {
            return SPEED;
        }
        if (i10 == 2) {
            return CODE_SIZE;
        }
        if (i10 != 3) {
            return null;
        }
        return LITE_RUNTIME;
    }

    public final String toString() {
        return Integer.toString(this.zzf);
    }

    public final int zza() {
        return this.zzf;
    }
}
