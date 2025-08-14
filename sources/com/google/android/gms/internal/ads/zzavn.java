package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

public final class zzavn {
    final long zza;
    final String zzb;
    final int zzc;

    zzavn(long j10, String str, int i10) {
        this.zza = j10;
        this.zzb = str;
        this.zzc = i10;
    }

    public final boolean equals(@Nullable Object obj) {
        if (obj != null && (obj instanceof zzavn)) {
            zzavn zzavn = (zzavn) obj;
            return zzavn.zza == this.zza && zzavn.zzc == this.zzc;
        }
    }

    public final int hashCode() {
        return (int) this.zza;
    }
}
