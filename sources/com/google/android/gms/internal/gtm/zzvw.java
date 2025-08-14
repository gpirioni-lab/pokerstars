package com.google.android.gms.internal.gtm;

public enum zzvw implements zzxl {
    JS_NORMAL(0),
    JS_STRING(1),
    JS_NUMBER(2);
    
    private static final zzxm zzd = null;
    private final int zzf;

    static {
        zzd = new zzvu();
    }

    private zzvw(int i10) {
        this.zzf = i10;
    }

    public static zzvw zzb(int i10) {
        if (i10 == 0) {
            return JS_NORMAL;
        }
        if (i10 == 1) {
            return JS_STRING;
        }
        if (i10 != 2) {
            return null;
        }
        return JS_NUMBER;
    }

    public final String toString() {
        return Integer.toString(this.zzf);
    }

    public final int zza() {
        return this.zzf;
    }
}
