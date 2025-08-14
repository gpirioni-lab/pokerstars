package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.zzt;
import java.util.Map;

public final /* synthetic */ class zzfch implements zzbir {
    public final /* synthetic */ zzfik zza;
    public final /* synthetic */ zzech zzb;

    public /* synthetic */ zzfch(zzfik zzfik, zzech zzech) {
        this.zza = zzfik;
        this.zzb = zzech;
    }

    public final void zza(Object obj, Map map) {
        zzfik zzfik = this.zza;
        zzech zzech = this.zzb;
        zzcez zzcez = (zzcez) obj;
        String str = (String) map.get("u");
        if (str == null) {
            zzcaa.zzj("URL missing from httpTrack GMSG.");
        } else if (!zzcez.zzD().zzaj) {
            zzfik.zzc(str, (zzfhr) null);
        } else {
            zzech.zzd(new zzecj(zzt.zzB().currentTimeMillis(), ((zzcgf) zzcez).zzP().zzb, str, 2));
        }
    }
}
