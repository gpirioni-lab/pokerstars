package com.google.android.gms.internal.ads;

import android.net.TrafficStats;
import android.os.Process;
import android.os.SystemClock;
import java.util.concurrent.BlockingQueue;

public final class zzalj extends Thread {
    private final BlockingQueue zza;
    private final zzali zzb;
    private final zzakz zzc;
    private volatile boolean zzd = false;
    private final zzalg zze;

    public zzalj(BlockingQueue blockingQueue, zzali zzali, zzakz zzakz, zzalg zzalg) {
        this.zza = blockingQueue;
        this.zzb = zzali;
        this.zzc = zzakz;
        this.zze = zzalg;
    }

    private void zzb() throws InterruptedException {
        zzalp zzalp = (zzalp) this.zza.take();
        SystemClock.elapsedRealtime();
        zzalp.zzt(3);
        try {
            zzalp.zzm("network-queue-take");
            zzalp.zzw();
            TrafficStats.setThreadStatsTag(zzalp.zzc());
            zzall zza2 = this.zzb.zza(zzalp);
            zzalp.zzm("network-http-complete");
            if (!zza2.zze || !zzalp.zzv()) {
                zzalv zzh = zzalp.zzh(zza2);
                zzalp.zzm("network-parse-complete");
                if (zzh.zzb != null) {
                    this.zzc.zzd(zzalp.zzj(), zzh.zzb);
                    zzalp.zzm("network-cache-written");
                }
                zzalp.zzq();
                this.zze.zzb(zzalp, zzh, (Runnable) null);
                zzalp.zzs(zzh);
                zzalp.zzt(4);
                return;
            }
            zzalp.zzp("not-modified");
            zzalp.zzr();
        } catch (zzaly e10) {
            SystemClock.elapsedRealtime();
            this.zze.zza(zzalp, e10);
            zzalp.zzr();
        } catch (Exception e11) {
            zzamb.zzc(e11, "Unhandled exception %s", e11.toString());
            zzaly zzaly = new zzaly((Throwable) e11);
            SystemClock.elapsedRealtime();
            this.zze.zza(zzalp, zzaly);
            zzalp.zzr();
        } finally {
            zzalp.zzt(4);
        }
    }

    public final void run() {
        Process.setThreadPriority(10);
        while (true) {
            try {
                zzb();
            } catch (InterruptedException unused) {
                if (this.zzd) {
                    Thread.currentThread().interrupt();
                    return;
                }
                zzamb.zzb("Ignoring spurious interrupt of NetworkDispatcher thread; use quit() to terminate it", new Object[0]);
            }
        }
    }

    public final void zza() {
        this.zzd = true;
        interrupt();
    }
}
