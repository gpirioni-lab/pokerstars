package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

final class zzfxr extends zzfxd {
    /* access modifiers changed from: private */
    public zzfxq zza;

    zzfxr(zzfty zzfty, boolean z10, Executor executor, Callable callable) {
        super(zzfty, z10, false);
        this.zza = new zzfxp(this, callable, executor);
        zzv();
    }

    /* access modifiers changed from: package-private */
    public final void zzf(int i10, Object obj) {
    }

    /* access modifiers changed from: protected */
    public final void zzq() {
        zzfxq zzfxq = this.zza;
        if (zzfxq != null) {
            zzfxq.zzh();
        }
    }

    /* access modifiers changed from: package-private */
    public final void zzu() {
        zzfxq zzfxq = this.zza;
        if (zzfxq != null) {
            zzfxq.zzf();
        }
    }

    /* access modifiers changed from: package-private */
    public final void zzy(int i10) {
        super.zzy(i10);
        if (i10 == 1) {
            this.zza = null;
        }
    }
}
