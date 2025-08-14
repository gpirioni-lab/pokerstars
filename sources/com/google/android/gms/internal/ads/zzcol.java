package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.zzt;
import java.util.List;

final class zzcol implements zzfya {
    final /* synthetic */ zzcon zza;

    zzcol(zzcon zzcon) {
        this.zza = zzcon;
    }

    public final void zza(Throwable th2) {
    }

    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        zzcon zzcon = this.zza;
        zzfck zzj = zzcon.zzh;
        List zzd = zzcon.zzg.zzd(zzcon.zze, zzcon.zzf, false, "", (String) obj, zzcon.zzf.zzc);
        int i10 = 1;
        if (true == zzt.zzo().zzx(this.zza.zza)) {
            i10 = 2;
        }
        zzj.zzc(zzd, i10);
    }
}
