package com.google.android.gms.internal.ads;

import android.view.View;
import com.google.android.gms.ads.internal.zzt;

final class zzdhw implements zzfya {
    final /* synthetic */ View zza;
    final /* synthetic */ zzdhx zzb;

    zzdhw(zzdhx zzdhx, View view) {
        this.zzb = zzdhx;
        this.zza = view;
    }

    public final void zza(Throwable th2) {
        zzt.zzo().zzu(th2, "omid native display exp");
    }

    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        this.zzb.zzab(this.zza, (zzfip) obj);
    }
}
