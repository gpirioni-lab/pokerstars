package com.google.android.gms.internal.ads;

import com.google.android.gms.common.internal.Objects;

public final class zzbva extends zzbvc {
    private final String zza;
    private final int zzb;

    public zzbva(String str, int i10) {
        this.zza = str;
        this.zzb = i10;
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof zzbva)) {
            zzbva zzbva = (zzbva) obj;
            if (!Objects.equal(this.zza, zzbva.zza) || !Objects.equal(Integer.valueOf(this.zzb), Integer.valueOf(zzbva.zzb))) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final int zzb() {
        return this.zzb;
    }

    public final String zzc() {
        return this.zza;
    }
}
