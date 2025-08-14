package com.google.android.gms.internal.ads;

import java.util.Map;

public final /* synthetic */ class zzbhr implements zzbir {
    public final /* synthetic */ zzddw zza;
    public final /* synthetic */ zzcob zzb;

    public /* synthetic */ zzbhr(zzddw zzddw, zzcob zzcob) {
        this.zza = zzddw;
        this.zzb = zzcob;
    }

    public final void zza(Object obj, Map map) {
        zzddw zzddw = this.zza;
        zzcob zzcob = this.zzb;
        zzcfi zzcfi = (zzcfi) obj;
        zzbiq.zzc(map, zzddw);
        String str = (String) map.get("u");
        if (str == null) {
            zzcaa.zzj("URL missing from click GMSG.");
            return;
        }
        zzfxv zzu = zzfxv.zzu(zzbiq.zza(zzcfi, str));
        zzbht zzbht = new zzbht(zzcob);
        zzfyo zzfyo = zzcan.zza;
        zzfye.zzr(zzfye.zzn(zzu, zzbht, zzfyo), new zzbif(zzcfi), zzfyo);
    }
}
