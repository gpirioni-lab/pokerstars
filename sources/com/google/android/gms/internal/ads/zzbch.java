package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.Map;

@Deprecated
public final class zzbch {
    private final Map zza = new HashMap();
    private final zzbcj zzb;

    public zzbch(zzbcj zzbcj) {
        this.zzb = zzbcj;
    }

    public final zzbcj zza() {
        return this.zzb;
    }

    public final void zzb(String str, @Nullable zzbcg zzbcg) {
        this.zza.put(str, zzbcg);
    }

    public final void zzc(String str, String str2, long j10) {
        zzbcj zzbcj = this.zzb;
        zzbcg zzbcg = (zzbcg) this.zza.get(str2);
        String[] strArr = {str};
        if (zzbcg != null) {
            zzbcj.zze(zzbcg, j10, strArr);
        }
        this.zza.put(str, new zzbcg(j10, (String) null, (zzbcg) null));
    }
}
