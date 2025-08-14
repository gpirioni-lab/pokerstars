package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.util.zze;
import com.google.android.gms.ads.internal.zzt;

public final /* synthetic */ class zzdbq implements Runnable {
    public final /* synthetic */ zzdbr zza;
    public final /* synthetic */ Object zzb;

    public /* synthetic */ zzdbq(zzdbr zzdbr, Object obj) {
        this.zza = zzdbr;
        this.zzb = obj;
    }

    public final void run() {
        try {
            this.zza.zza(this.zzb);
        } catch (Throwable th2) {
            zzt.zzo().zzt(th2, "EventEmitter.notify");
            zze.zzb("Event emitter exception.", th2);
        }
    }
}
