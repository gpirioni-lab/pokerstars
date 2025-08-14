package com.google.android.gms.internal.ads;

import java.util.List;

final class zzbsw extends zzbsq {
    final /* synthetic */ List zza;

    zzbsw(zzbsz zzbsz, List list) {
        this.zza = list;
    }

    public final void zze(String str) {
        zzcaa.zzg("Error recording impression urls: ".concat(String.valueOf(str)));
    }

    public final void zzf(List list) {
        zzcaa.zzi("Recorded impression urls: ".concat(this.zza.toString()));
    }
}
