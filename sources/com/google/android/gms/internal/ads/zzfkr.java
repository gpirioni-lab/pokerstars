package com.google.android.gms.internal.ads;

import java.util.ArrayDeque;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public final class zzfkr {
    private final BlockingQueue zza;
    private final ThreadPoolExecutor zzb;
    private final ArrayDeque zzc = new ArrayDeque();
    private zzfkq zzd = null;

    public zzfkr() {
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        this.zza = linkedBlockingQueue;
        this.zzb = new ThreadPoolExecutor(1, 1, 1, TimeUnit.SECONDS, linkedBlockingQueue);
    }

    private final void zzc() {
        zzfkq zzfkq = (zzfkq) this.zzc.poll();
        this.zzd = zzfkq;
        if (zzfkq != null) {
            zzfkq.executeOnExecutor(this.zzb, new Object[0]);
        }
    }

    public final void zza(zzfkq zzfkq) {
        this.zzd = null;
        zzc();
    }

    public final void zzb(zzfkq zzfkq) {
        zzfkq.zzb(this);
        this.zzc.add(zzfkq);
        if (this.zzd == null) {
            zzc();
        }
    }
}
