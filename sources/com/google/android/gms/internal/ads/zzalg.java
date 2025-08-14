package com.google.android.gms.internal.ads;

import android.os.Handler;
import java.util.concurrent.Executor;

public final class zzalg {
    private final Executor zza;

    public zzalg(Handler handler) {
        this.zza = new zzale(this, handler);
    }

    public final void zza(zzalp zzalp, zzaly zzaly) {
        zzalp.zzm("post-error");
        zzalv zza2 = zzalv.zza(zzaly);
        Executor executor = this.zza;
        ((zzale) executor).zza.post(new zzalf(zzalp, zza2, (Runnable) null));
    }

    public final void zzb(zzalp zzalp, zzalv zzalv, Runnable runnable) {
        zzalp.zzq();
        zzalp.zzm("post-response");
        Executor executor = this.zza;
        ((zzale) executor).zza.post(new zzalf(zzalp, zzalv, runnable));
    }
}
