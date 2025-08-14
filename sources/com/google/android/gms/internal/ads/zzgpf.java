package com.google.android.gms.internal.ads;

import com.google.common.primitives.UnsignedBytes;

public final class zzgpf {
    public static String zza(byte[] bArr) {
        StringBuilder sb2 = new StringBuilder(r1 + r1);
        for (byte b10 : bArr) {
            byte b11 = b10 & UnsignedBytes.MAX_VALUE;
            sb2.append("0123456789abcdef".charAt(b11 >> 4));
            sb2.append("0123456789abcdef".charAt(b11 & 15));
        }
        return sb2.toString();
    }
}
