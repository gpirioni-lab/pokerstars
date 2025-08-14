package com.google.android.gms.internal.ads;

public enum zzgva {
    DOUBLE(zzgvb.DOUBLE, 1),
    FLOAT(zzgvb.FLOAT, 5),
    INT64(r5, 0),
    UINT64(r5, 0),
    INT32(r11, 0),
    FIXED64(r5, 1),
    FIXED32(r11, 5),
    BOOL(zzgvb.BOOLEAN, 0),
    STRING(zzgvb.STRING, 2),
    GROUP(r13, 3),
    MESSAGE(r13, 2),
    BYTES(zzgvb.BYTE_STRING, 2),
    UINT32(r11, 0),
    ENUM(zzgvb.ENUM, 0),
    SFIXED32(r11, 5),
    SFIXED64(r5, 1),
    SINT32(r11, 0),
    SINT64(r5, 0);
    
    private final zzgvb zzt;

    private zzgva(zzgvb zzgvb, int i10) {
        this.zzt = zzgvb;
    }

    public final zzgvb zza() {
        return this.zzt;
    }
}
