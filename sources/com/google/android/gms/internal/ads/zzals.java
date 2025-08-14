package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;

public final class zzals {
    private final AtomicInteger zza = new AtomicInteger();
    private final Set zzb = new HashSet();
    private final PriorityBlockingQueue zzc = new PriorityBlockingQueue();
    private final PriorityBlockingQueue zzd = new PriorityBlockingQueue();
    private final zzakz zze;
    private final zzali zzf;
    private final zzalj[] zzg;
    private zzalb zzh;
    private final List zzi = new ArrayList();
    private final List zzj = new ArrayList();
    private final zzalg zzk;

    public zzals(zzakz zzakz, zzali zzali, int i10) {
        zzalg zzalg = new zzalg(new Handler(Looper.getMainLooper()));
        this.zze = zzakz;
        this.zzf = zzali;
        this.zzg = new zzalj[4];
        this.zzk = zzalg;
    }

    public final zzalp zza(zzalp zzalp) {
        zzalp.zzf(this);
        synchronized (this.zzb) {
            this.zzb.add(zzalp);
        }
        zzalp.zzg(this.zza.incrementAndGet());
        zzalp.zzm("add-to-queue");
        zzc(zzalp, 0);
        this.zzc.add(zzalp);
        return zzalp;
    }

    /* access modifiers changed from: package-private */
    public final void zzb(zzalp zzalp) {
        synchronized (this.zzb) {
            this.zzb.remove(zzalp);
        }
        synchronized (this.zzi) {
            for (zzalr zza2 : this.zzi) {
                zza2.zza();
            }
        }
        zzc(zzalp, 5);
    }

    /* access modifiers changed from: package-private */
    public final void zzc(zzalp zzalp, int i10) {
        synchronized (this.zzj) {
            for (zzalq zza2 : this.zzj) {
                zza2.zza();
            }
        }
    }

    public final void zzd() {
        zzalb zzalb = this.zzh;
        if (zzalb != null) {
            zzalb.zzb();
        }
        zzalj[] zzaljArr = this.zzg;
        for (int i10 = 0; i10 < 4; i10++) {
            zzalj zzalj = zzaljArr[i10];
            if (zzalj != null) {
                zzalj.zza();
            }
        }
        zzalb zzalb2 = new zzalb(this.zzc, this.zzd, this.zze, this.zzk);
        this.zzh = zzalb2;
        zzalb2.start();
        for (int i11 = 0; i11 < 4; i11++) {
            zzalj zzalj2 = new zzalj(this.zzd, this.zzf, this.zze, this.zzk);
            this.zzg[i11] = zzalj2;
            zzalj2.start();
        }
    }
}
