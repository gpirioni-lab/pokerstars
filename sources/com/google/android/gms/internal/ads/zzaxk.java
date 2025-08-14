package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.VisibleForTesting;
import java.util.concurrent.ExecutorService;

public final class zzaxk {
    @VisibleForTesting
    zzaua zza;
    @VisibleForTesting
    boolean zzb;
    /* access modifiers changed from: private */
    public final ExecutorService zzc;

    public zzaxk() {
        this.zzc = zzbzp.zzb;
    }

    public zzaxk(Context context) {
        ExecutorService executorService = zzbzp.zzb;
        this.zzc = executorService;
        executorService.execute(new zzaxf(this, context));
    }
}
