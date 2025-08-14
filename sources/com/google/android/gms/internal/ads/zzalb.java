package com.google.android.gms.internal.ads;

import android.os.Process;
import java.util.concurrent.BlockingQueue;

public final class zzalb extends Thread {
    private static final boolean zza = zzamb.zzb;
    private final BlockingQueue zzb;
    /* access modifiers changed from: private */
    public final BlockingQueue zzc;
    private final zzakz zzd;
    private volatile boolean zze = false;
    private final zzamc zzf;
    private final zzalg zzg;

    public zzalb(BlockingQueue blockingQueue, BlockingQueue blockingQueue2, zzakz zzakz, zzalg zzalg) {
        this.zzb = blockingQueue;
        this.zzc = blockingQueue2;
        this.zzd = zzakz;
        this.zzg = zzalg;
        this.zzf = new zzamc(this, blockingQueue2, zzalg);
    }

    private void zzc() throws InterruptedException {
        zzalp zzalp = (zzalp) this.zzb.take();
        zzalp.zzm("cache-queue-take");
        zzalp.zzt(1);
        try {
            zzalp.zzw();
            zzaky zza2 = this.zzd.zza(zzalp.zzj());
            if (zza2 == null) {
                zzalp.zzm("cache-miss");
                if (!this.zzf.zzc(zzalp)) {
                    this.zzc.put(zzalp);
                }
                return;
            }
            long currentTimeMillis = System.currentTimeMillis();
            if (zza2.zza(currentTimeMillis)) {
                zzalp.zzm("cache-hit-expired");
                zzalp.zze(zza2);
                if (!this.zzf.zzc(zzalp)) {
                    this.zzc.put(zzalp);
                }
                zzalp.zzt(2);
                return;
            }
            zzalp.zzm("cache-hit");
            zzalv zzh = zzalp.zzh(new zzall(zza2.zza, zza2.zzg));
            zzalp.zzm("cache-hit-parsed");
            if (!zzh.zzc()) {
                zzalp.zzm("cache-parsing-failed");
                this.zzd.zzc(zzalp.zzj(), true);
                zzalp.zze((zzaky) null);
                if (!this.zzf.zzc(zzalp)) {
                    this.zzc.put(zzalp);
                }
                zzalp.zzt(2);
                return;
            }
            if (zza2.zzf < currentTimeMillis) {
                zzalp.zzm("cache-hit-refresh-needed");
                zzalp.zze(zza2);
                zzh.zzd = true;
                if (!this.zzf.zzc(zzalp)) {
                    this.zzg.zzb(zzalp, zzh, new zzala(this, zzalp));
                } else {
                    this.zzg.zzb(zzalp, zzh, (Runnable) null);
                }
            } else {
                this.zzg.zzb(zzalp, zzh, (Runnable) null);
            }
            zzalp.zzt(2);
        } finally {
            zzalp.zzt(2);
        }
    }

    public final void run() {
        if (zza) {
            zzamb.zzd("start new dispatcher", new Object[0]);
        }
        Process.setThreadPriority(10);
        this.zzd.zzb();
        while (true) {
            try {
                zzc();
            } catch (InterruptedException unused) {
                if (this.zze) {
                    Thread.currentThread().interrupt();
                    return;
                }
                zzamb.zzb("Ignoring spurious interrupt of CacheDispatcher thread; use quit() to terminate it", new Object[0]);
            }
        }
    }

    public final void zzb() {
        this.zze = true;
        interrupt();
    }
}
