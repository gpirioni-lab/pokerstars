package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.zzt;
import java.util.List;

final class zzdka implements zzfya {
    final /* synthetic */ zzdkb zza;

    zzdka(zzdkb zzdkb) {
        this.zza = zzdkb;
    }

    public final void zza(Throwable th2) {
        zzt.zzo().zzu(th2, "omid native display exp");
    }

    /* renamed from: zzc */
    public final void zzb(List list) {
        try {
            this.zza.zzb((zzcfi) list.get(0));
        } catch (ClassCastException | IndexOutOfBoundsException e10) {
            zzt.zzo().zzu(e10, "omid native display exp");
        }
    }
}
