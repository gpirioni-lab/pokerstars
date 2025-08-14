package com.google.android.gms.internal.gtm;

public enum zzat implements zzxl {
    STRING(1),
    LIST(2),
    MAP(3),
    MACRO_REFERENCE(4),
    FUNCTION_ID(5),
    INTEGER(6),
    TEMPLATE(7),
    BOOLEAN(8);
    
    private static final zzxm zzi = null;
    private final int zzk;

    static {
        zzi = new zzar();
    }

    private zzat(int i10) {
        this.zzk = i10;
    }

    public static zzat zzb(int i10) {
        switch (i10) {
            case 1:
                return STRING;
            case 2:
                return LIST;
            case 3:
                return MAP;
            case 4:
                return MACRO_REFERENCE;
            case 5:
                return FUNCTION_ID;
            case 6:
                return INTEGER;
            case 7:
                return TEMPLATE;
            case 8:
                return BOOLEAN;
            default:
                return null;
        }
    }

    public final String toString() {
        return Integer.toString(this.zzk);
    }

    public final int zza() {
        return this.zzk;
    }
}
