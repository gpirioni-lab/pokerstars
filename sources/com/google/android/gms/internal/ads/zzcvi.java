package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.Nullable;
import java.util.ArrayList;

final class zzcvi implements zzcxw, zzcxd {
    private final Context zza;
    private final zzfbe zzb;
    private final zzbsh zzc;

    public zzcvi(Context context, zzfbe zzfbe, zzbsh zzbsh) {
        this.zza = context;
        this.zzb = zzfbe;
        this.zzc = zzbsh;
    }

    public final void zzbn(@Nullable Context context) {
    }

    public final void zzbp(@Nullable Context context) {
    }

    public final void zzbq(@Nullable Context context) {
    }

    public final void zzr() {
        zzbsi zzbsi = this.zzb.zzae;
        if (zzbsi != null && zzbsi.zza) {
            ArrayList arrayList = new ArrayList();
            if (!this.zzb.zzae.zzb.isEmpty()) {
                arrayList.add(this.zzb.zzae.zzb);
            }
        }
    }
}
