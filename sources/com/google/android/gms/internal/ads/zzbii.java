package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.overlay.zzl;
import java.util.Map;

final class zzbii implements zzbir {
    zzbii() {
    }

    public final /* bridge */ /* synthetic */ void zza(Object obj, Map map) {
        zzcfi zzcfi = (zzcfi) obj;
        if (zzcfi.zzJ() != null) {
            zzcfi.zzJ().zza();
        }
        zzl zzL = zzcfi.zzL();
        if (zzL != null) {
            zzL.zzb();
            return;
        }
        zzl zzM = zzcfi.zzM();
        if (zzM != null) {
            zzM.zzb();
        } else {
            zzcaa.zzj("A GMSG tried to close something that wasn't an overlay.");
        }
    }
}
