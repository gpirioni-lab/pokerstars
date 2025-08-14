package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.zzt;

final class zzdhv implements zzfya {
    final /* synthetic */ String zza = "Google";
    final /* synthetic */ zzdhx zzb;

    zzdhv(zzdhx zzdhx, String str, boolean z10) {
        this.zzb = zzdhx;
    }

    public final void zza(Throwable th2) {
        zzt.zzo().zzu(th2, "omid native display exp");
    }

    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        this.zzb.zze.zzT((zzcfi) obj);
        zzdhx zzdhx = this.zzb;
        zzcas zzp = zzdhx.zze.zzp();
        zzfip zzf = zzdhx.zzf(this.zza, true);
        if (zzf != null && zzp != null) {
            zzp.zzc(zzf);
        } else if (zzp != null) {
            zzp.cancel(false);
        }
    }
}
