package com.google.android.gms.internal.ads;

final class zzfqq extends zzfqp {
    private final char zza;

    zzfqq(char c10) {
        this.zza = c10;
    }

    public final String toString() {
        int i10 = this.zza;
        char[] cArr = {'\\', 'u', 0, 0, 0, 0};
        for (int i11 = 0; i11 < 4; i11++) {
            cArr[5 - i11] = "0123456789ABCDEF".charAt(i10 & 15);
            i10 >>= 4;
        }
        String copyValueOf = String.copyValueOf(cArr);
        return "CharMatcher.is('" + copyValueOf + "')";
    }

    public final boolean zzb(char c10) {
        return c10 == this.zza;
    }
}
