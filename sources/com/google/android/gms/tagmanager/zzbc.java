package com.google.android.gms.tagmanager;

import java.util.Arrays;

final class zzbc {
    final String zza;
    final byte[] zzb;

    zzbc(String str, byte[] bArr) {
        this.zza = str;
        this.zzb = bArr;
    }

    public final String toString() {
        String str = this.zza;
        int hashCode = Arrays.hashCode(this.zzb);
        return "KeyAndSerialized: key = " + str + " serialized hash = " + hashCode;
    }
}
