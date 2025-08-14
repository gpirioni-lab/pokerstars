package com.google.android.gms.internal.ads;

import android.os.Handler;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

public final class zzxr {
    private final CopyOnWriteArrayList zza = new CopyOnWriteArrayList();

    public final void zza(Handler handler, zzxs zzxs) {
        zzc(zzxs);
        this.zza.add(new zzxq(handler, zzxs));
    }

    public final void zzb(int i10, long j10, long j11) {
        Iterator it = this.zza.iterator();
        while (it.hasNext()) {
            zzxq zzxq = (zzxq) it.next();
            if (!zzxq.zzc) {
                zzxq.zza.post(new zzxp(zzxq, i10, j10, j11));
            }
        }
    }

    public final void zzc(zzxs zzxs) {
        Iterator it = this.zza.iterator();
        while (it.hasNext()) {
            zzxq zzxq = (zzxq) it.next();
            if (zzxq.zzb == zzxs) {
                zzxq.zzc();
                this.zza.remove(zzxq);
            }
        }
    }
}
