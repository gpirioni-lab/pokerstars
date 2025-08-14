package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.Nullable;
import com.google.common.util.concurrent.ListenableFuture;

public final class zzeua implements zzesj {
    private final Context zza;
    private final String zzb;
    private final zzfyo zzc;

    public zzeua(@Nullable zzbup zzbup, Context context, String str, zzfyo zzfyo) {
        this.zza = context;
        this.zzb = str;
        this.zzc = zzfyo;
    }

    public final int zza() {
        return 42;
    }

    public final ListenableFuture zzb() {
        return this.zzc.zzb(new zzetz(this));
    }
}
