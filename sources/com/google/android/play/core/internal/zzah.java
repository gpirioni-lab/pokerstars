package com.google.android.play.core.internal;

import androidx.annotation.Nullable;
import com.google.android.play.core.tasks.zzi;

public abstract class zzah implements Runnable {
    @Nullable
    private final zzi zza;

    zzah() {
        this.zza = null;
    }

    public zzah(@Nullable zzi zzi) {
        this.zza = zzi;
    }

    public final void run() {
        try {
            zza();
        } catch (Exception e10) {
            zzc(e10);
        }
    }

    /* access modifiers changed from: protected */
    public abstract void zza();

    /* access modifiers changed from: package-private */
    @Nullable
    public final zzi zzb() {
        return this.zza;
    }

    public final void zzc(Exception exc) {
        zzi zzi = this.zza;
        if (zzi != null) {
            zzi.zzd(exc);
        }
    }
}
