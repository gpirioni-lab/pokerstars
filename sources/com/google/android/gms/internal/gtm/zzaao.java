package com.google.android.gms.internal.gtm;

public enum zzaao {
    DOUBLE(zzaap.DOUBLE, 1),
    FLOAT(zzaap.FLOAT, 5),
    INT64(r5, 0),
    UINT64(r5, 0),
    INT32(r11, 0),
    FIXED64(r5, 1),
    FIXED32(r11, 5),
    BOOL(zzaap.BOOLEAN, 0),
    STRING(zzaap.STRING, 2),
    GROUP(r13, 3),
    MESSAGE(r13, 2),
    BYTES(zzaap.BYTE_STRING, 2),
    UINT32(r11, 0),
    ENUM(zzaap.ENUM, 0),
    SFIXED32(r11, 5),
    SFIXED64(r5, 1),
    SINT32(r11, 0),
    SINT64(r5, 0);
    
    private final zzaap zzt;

    private zzaao(zzaap zzaap, int i10) {
        this.zzt = zzaap;
    }

    public final zzaap zza() {
        return this.zzt;
    }
}
