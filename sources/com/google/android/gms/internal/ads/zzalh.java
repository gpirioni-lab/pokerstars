package com.google.android.gms.internal.ads;

import android.text.TextUtils;

public final class zzalh {
    private final String zza;
    private final String zzb;

    public zzalh(String str, String str2) {
        this.zza = str;
        this.zzb = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzalh.class == obj.getClass()) {
            zzalh zzalh = (zzalh) obj;
            if (!TextUtils.equals(this.zza, zzalh.zza) || !TextUtils.equals(this.zzb, zzalh.zzb)) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (this.zza.hashCode() * 31) + this.zzb.hashCode();
    }

    public final String toString() {
        String str = this.zza;
        String str2 = this.zzb;
        return "Header[name=" + str + ",value=" + str2 + "]";
    }

    public final String zza() {
        return this.zza;
    }

    public final String zzb() {
        return this.zzb;
    }
}
