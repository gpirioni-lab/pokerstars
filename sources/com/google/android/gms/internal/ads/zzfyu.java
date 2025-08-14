package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;

public final class zzfyu {
    public static zzfyo zza(ExecutorService executorService) {
        zzfyo zzfyo;
        if (executorService instanceof zzfyo) {
            return (zzfyo) executorService;
        }
        if (executorService instanceof ScheduledExecutorService) {
            zzfyo = new zzfyt((ScheduledExecutorService) executorService);
        } else {
            zzfyo = new zzfyq(executorService);
        }
        return zzfyo;
    }

    public static Executor zzb() {
        return zzfxs.INSTANCE;
    }

    static Executor zzc(Executor executor, zzfws zzfws) {
        executor.getClass();
        if (executor == zzfxs.INSTANCE) {
            return executor;
        }
        return new zzfyp(executor, zzfws);
    }
}
