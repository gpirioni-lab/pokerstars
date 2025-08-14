package com.google.android.gms.internal.ads;

import java.util.Map;

public final /* synthetic */ class zzfcg implements zzbir {
    public final /* synthetic */ zzddw zza;
    public final /* synthetic */ zzcob zzb;
    public final /* synthetic */ zzfik zzc;
    public final /* synthetic */ zzech zzd;

    public /* synthetic */ zzfcg(zzddw zzddw, zzcob zzcob, zzfik zzfik, zzech zzech) {
        this.zza = zzddw;
        this.zzb = zzcob;
        this.zzc = zzfik;
        this.zzd = zzech;
    }

    public final void zza(Object obj, Map map) {
        zzddw zzddw = this.zza;
        zzcob zzcob = this.zzb;
        zzfik zzfik = this.zzc;
        zzech zzech = this.zzd;
        zzcfi zzcfi = (zzcfi) obj;
        zzbiq.zzc(map, zzddw);
        String str = (String) map.get("u");
        if (str == null) {
            zzcaa.zzj("URL missing from click GMSG.");
        } else {
            zzfye.zzr(zzbiq.zza(zzcfi, str), new zzfci(zzcfi, zzcob, zzfik, zzech), zzcan.zza);
        }
    }
}
