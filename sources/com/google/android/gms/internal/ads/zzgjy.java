package com.google.android.gms.internal.ads;

import java.util.Arrays;

public final class zzgjy {
    private final zzfzu zza;
    private final int zzb;
    private final String zzc;
    private final String zzd;

    /* synthetic */ zzgjy(zzfzu zzfzu, int i10, String str, String str2, zzgjx zzgjx) {
        this.zza = zzfzu;
        this.zzb = i10;
        this.zzc = str;
        this.zzd = str2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzgjy)) {
            return false;
        }
        zzgjy zzgjy = (zzgjy) obj;
        if (this.zza != zzgjy.zza || this.zzb != zzgjy.zzb || !this.zzc.equals(zzgjy.zzc) || !this.zzd.equals(zzgjy.zzd)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.zza, Integer.valueOf(this.zzb), this.zzc, this.zzd});
    }

    public final String toString() {
        return String.format("(status=%s, keyId=%s, keyType='%s', keyPrefix='%s')", new Object[]{this.zza, Integer.valueOf(this.zzb), this.zzc, this.zzd});
    }

    public final int zza() {
        return this.zzb;
    }
}
