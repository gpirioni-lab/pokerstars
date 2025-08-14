package com.google.android.gms.internal.ads;

import android.annotation.SuppressLint;
import android.content.Context;

public final class zzfjl {
    @SuppressLint({"StaticFieldLeak"})
    private static final zzfjl zza = new zzfjl();
    private Context zzb;

    private zzfjl() {
    }

    public static zzfjl zzb() {
        return zza;
    }

    public final Context zza() {
        return this.zzb;
    }

    public final void zzc(Context context) {
        this.zzb = context != null ? context.getApplicationContext() : null;
    }
}
