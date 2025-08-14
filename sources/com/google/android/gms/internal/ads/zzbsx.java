package com.google.android.gms.internal.ads;

import java.util.List;

final class zzbsx extends zzbsq {
    final /* synthetic */ List zza;

    zzbsx(zzbsz zzbsz, List list) {
        this.zza = list;
    }

    public final void zze(String str) {
        zzcaa.zzg("Error recording click: ".concat(String.valueOf(str)));
    }

    public final void zzf(List list) {
        zzcaa.zzi("Recorded click: ".concat(this.zza.toString()));
    }
}
