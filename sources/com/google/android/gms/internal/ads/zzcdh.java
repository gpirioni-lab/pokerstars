package com.google.android.gms.internal.ads;

final class zzcdh extends zzamx {
    static final zzcdh zzb = new zzcdh();

    zzcdh() {
    }

    public final zzanb zza(String str, byte[] bArr, String str2) {
        if ("moov".equals(str)) {
            return new zzand();
        }
        if ("mvhd".equals(str)) {
            return new zzane();
        }
        return new zzanf(str);
    }
}
