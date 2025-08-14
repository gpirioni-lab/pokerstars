package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import androidx.annotation.Nullable;

public final class zzfd implements zzdz {
    protected zzfd() {
    }

    public final long zza() {
        return SystemClock.elapsedRealtime();
    }

    public final zzej zzb(Looper looper, @Nullable Handler.Callback callback) {
        return new zzfg(new Handler(looper, callback));
    }
}
