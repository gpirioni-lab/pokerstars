package com.google.android.gms.ads.internal.util;

import android.content.Context;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.client.zzcz;
import com.google.android.gms.ads.internal.client.zze;

final class zzat extends zzcz {
    final /* synthetic */ Context zza;
    final /* synthetic */ zzaw zzb;

    zzat(zzaw zzaw, Context context) {
        this.zzb = zzaw;
        this.zza = context;
    }

    public final void zze(@Nullable zze zze) {
        if (zze != null) {
            this.zzb.zzi(this.zza, zze.zzb, true, true);
        }
    }
}
