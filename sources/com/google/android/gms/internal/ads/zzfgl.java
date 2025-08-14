package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;

public final class zzfgl {
    private final Executor zza;
    private final zzcaf zzb;

    public zzfgl(Executor executor, zzcaf zzcaf) {
        this.zza = executor;
        this.zzb = zzcaf;
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zza(String str) {
        this.zzb.zza(str);
    }

    public final void zzb(String str) {
        this.zza.execute(new zzfgk(this, str));
    }
}
