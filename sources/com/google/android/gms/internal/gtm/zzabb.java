package com.google.android.gms.internal.gtm;

public enum zzabb implements zzxl {
    DF_NONE(0),
    DF_HTTPHEADER(1),
    DF_COOKIE(2),
    DF_URL(3),
    DF_CGI_ARGS(4),
    DF_HOST_ORDER(5),
    DF_BYTE_SWAPPED(6),
    DF_LOGGING_ELEMENT_TYPE_ID(7);
    
    private static final zzxm zzi = null;
    private final int zzk;

    static {
        zzi = new zzaba();
    }

    private zzabb(int i10) {
        this.zzk = i10;
    }

    public static zzxm zzb() {
        return zzi;
    }

    public final String toString() {
        return Integer.toString(this.zzk);
    }

    public final int zza() {
        return this.zzk;
    }
}
