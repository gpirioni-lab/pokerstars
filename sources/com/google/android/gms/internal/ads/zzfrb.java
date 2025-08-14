package com.google.android.gms.internal.ads;

import java.util.Arrays;

public final class zzfrb {
    private final String zza;
    private final zzfqz zzb;
    private zzfqz zzc;

    /* synthetic */ zzfrb(String str, zzfra zzfra) {
        zzfqz zzfqz = new zzfqz((zzfqy) null);
        this.zzb = zzfqz;
        this.zzc = zzfqz;
        str.getClass();
        this.zza = str;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(32);
        sb2.append(this.zza);
        sb2.append('{');
        zzfqz zzfqz = this.zzb.zzb;
        String str = "";
        while (zzfqz != null) {
            Object obj = zzfqz.zza;
            sb2.append(str);
            if (obj == null || !obj.getClass().isArray()) {
                sb2.append(obj);
            } else {
                String deepToString = Arrays.deepToString(new Object[]{obj});
                sb2.append(deepToString, 1, deepToString.length() - 1);
            }
            zzfqz = zzfqz.zzb;
            str = ", ";
        }
        sb2.append('}');
        return sb2.toString();
    }

    public final zzfrb zza(Object obj) {
        zzfqz zzfqz = new zzfqz((zzfqy) null);
        this.zzc.zzb = zzfqz;
        this.zzc = zzfqz;
        zzfqz.zza = obj;
        return this;
    }
}
