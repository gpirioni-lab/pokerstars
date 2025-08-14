package com.google.android.gms.tagmanager;

import java.util.Iterator;
import java.util.List;

final class zzas implements zzav {
    final /* synthetic */ DataLayer zza;

    zzas(DataLayer dataLayer) {
        this.zza = dataLayer;
    }

    public final void zza(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            zzat zzat = (zzat) it.next();
            DataLayer dataLayer = this.zza;
            dataLayer.zzi(dataLayer.zza(zzat.zza, zzat.zzb));
        }
        this.zza.zzh.countDown();
    }
}
