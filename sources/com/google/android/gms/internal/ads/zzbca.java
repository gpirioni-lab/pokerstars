package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import androidx.annotation.Nullable;

@Deprecated
public final class zzbca {
    public static final void zza(zzbbz zzbbz, @Nullable zzbbx zzbbx) {
        if (zzbbx.zza() == null) {
            throw new IllegalArgumentException("Context can't be null. Please set up context in CsiConfiguration.");
        } else if (!TextUtils.isEmpty(zzbbx.zzb())) {
            zzbbz.zzd(zzbbx.zza(), zzbbx.zzb(), zzbbx.zzc(), zzbbx.zzd());
        } else {
            throw new IllegalArgumentException("AfmaVersion can't be null or empty. Please set up afmaVersion in CsiConfiguration.");
        }
    }
}
