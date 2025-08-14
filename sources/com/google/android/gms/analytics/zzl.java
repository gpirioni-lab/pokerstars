package com.google.android.gms.analytics;

import android.net.Uri;
import com.google.android.gms.common.internal.Preconditions;
import java.util.HashSet;
import java.util.List;

final class zzl implements Runnable {
    final /* synthetic */ zzh zza;
    final /* synthetic */ zzr zzb;

    zzl(zzr zzr, zzh zzh) {
        this.zzb = zzr;
        this.zza = zzh;
    }

    public final void run() {
        zzh zzh = this.zza;
        zzh.zzd().zze(zzh);
        for (zzs zza2 : this.zzb.zzc) {
            zza2.zza();
        }
        zzh zzh2 = this.zza;
        Preconditions.checkNotMainThread("deliver should be called from worker thread");
        Preconditions.checkArgument(zzh2.zzm(), "Measurement must be submitted");
        List<zzt> zzf = zzh2.zzf();
        if (!zzf.isEmpty()) {
            HashSet hashSet = new HashSet();
            for (zzt zzt : zzf) {
                Uri zzb2 = zzt.zzb();
                if (!hashSet.contains(zzb2)) {
                    hashSet.add(zzb2);
                    zzt.zze(zzh2);
                }
            }
        }
    }
}
