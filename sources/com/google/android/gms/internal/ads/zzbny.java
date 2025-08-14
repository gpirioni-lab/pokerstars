package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.concurrent.atomic.AtomicBoolean;

public final class zzbny {
    private static zzbny zza;
    private final AtomicBoolean zzb = new AtomicBoolean(false);

    @VisibleForTesting
    zzbny() {
    }

    public static zzbny zza() {
        if (zza == null) {
            zza = new zzbny();
        }
        return zza;
    }

    @Nullable
    public final Thread zzb(Context context, @Nullable String str) {
        if (!this.zzb.compareAndSet(false, true)) {
            return null;
        }
        Thread thread = new Thread(new zzbnx(this, context, str));
        thread.start();
        return thread;
    }
}
