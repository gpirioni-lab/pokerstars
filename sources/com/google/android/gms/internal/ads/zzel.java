package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

public final /* synthetic */ class zzel implements Runnable {
    public final /* synthetic */ CopyOnWriteArraySet zza;
    public final /* synthetic */ int zzb;
    public final /* synthetic */ zzem zzc;

    public /* synthetic */ zzel(CopyOnWriteArraySet copyOnWriteArraySet, int i10, zzem zzem) {
        this.zza = copyOnWriteArraySet;
        this.zzb = i10;
        this.zzc = zzem;
    }

    public final void run() {
        CopyOnWriteArraySet copyOnWriteArraySet = this.zza;
        int i10 = this.zzb;
        zzem zzem = this.zzc;
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            ((zzeo) it.next()).zza(i10, zzem);
        }
    }
}
