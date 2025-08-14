package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import java.util.Map;

public final /* synthetic */ class zzdjf implements zzbir {
    public final /* synthetic */ zzdjg zza;
    public final /* synthetic */ zzbgq zzb;

    public /* synthetic */ zzdjf(zzdjg zzdjg, zzbgq zzbgq) {
        this.zza = zzdjg;
        this.zzb = zzbgq;
    }

    public final void zza(Object obj, Map map) {
        zzdjg zzdjg = this.zza;
        zzbgq zzbgq = this.zzb;
        try {
            zzdjg.zzb = Long.valueOf(Long.parseLong((String) map.get("timestamp")));
        } catch (NumberFormatException unused) {
            zzcaa.zzg("Failed to call parse unconfirmedClickTimestamp.");
        }
        zzdjg.zza = (String) map.get(TtmlNode.ATTR_ID);
        String str = (String) map.get("asset_id");
        if (zzbgq == null) {
            zzcaa.zze("Received unconfirmed click but UnconfirmedClickListener is null.");
            return;
        }
        try {
            zzbgq.zzf(str);
        } catch (RemoteException e10) {
            zzcaa.zzl("#007 Could not call remote method.", e10);
        }
    }
}
