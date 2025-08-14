package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.concurrent.atomic.AtomicBoolean;

public final class zzemy {
    private final AtomicBoolean zza = new AtomicBoolean(false);
    @Nullable
    private zzemx zzb;

    /* access modifiers changed from: package-private */
    @Nullable
    public final zzemx zza() {
        return this.zzb;
    }

    /* access modifiers changed from: package-private */
    public final void zzb(zzemx zzemx) {
        this.zzb = zzemx;
    }

    public final void zzc(boolean z10) {
        this.zza.set(true);
    }

    public final boolean zzd() {
        return this.zza.get();
    }
}
