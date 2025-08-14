package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.util.zze;
import java.util.HashMap;
import java.util.Map;

public final /* synthetic */ class zzbhu implements zzbir {
    public static final /* synthetic */ zzbhu zza = new zzbhu();

    private /* synthetic */ zzbhu() {
    }

    public final void zza(Object obj, Map map) {
        boolean z10;
        zzcgj zzcgj = (zzcgj) obj;
        zzbir zzbir = zzbiq.zza;
        if (!((Boolean) zzba.zzc().zzb(zzbbr.zzhS)).booleanValue()) {
            zzcaa.zzj("canOpenAppGmsgHandler disabled.");
            return;
        }
        String str = (String) map.get("package_name");
        if (TextUtils.isEmpty(str)) {
            zzcaa.zzj("Package name missing in canOpenApp GMSG.");
            return;
        }
        HashMap hashMap = new HashMap();
        if (zzcgj.getContext().getPackageManager().getLaunchIntentForPackage(str) != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        Boolean valueOf = Boolean.valueOf(z10);
        hashMap.put(str, valueOf);
        zze.zza("/canOpenApp;" + str + ";" + valueOf);
        ((zzbll) zzcgj).zzd("openableApp", hashMap);
    }
}
