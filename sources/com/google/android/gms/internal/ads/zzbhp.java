package com.google.android.gms.internal.ads;

import java.util.Map;

public final /* synthetic */ class zzbhp implements zzbir {
    public static final /* synthetic */ zzbhp zza = new zzbhp();

    private /* synthetic */ zzbhp() {
    }

    public final void zza(Object obj, Map map) {
        zzcgq zzcgq = (zzcgq) obj;
        zzbir zzbir = zzbiq.zza;
        String str = (String) map.get("tx");
        String str2 = (String) map.get("ty");
        String str3 = (String) map.get("td");
        try {
            int parseInt = Integer.parseInt(str);
            int parseInt2 = Integer.parseInt(str2);
            int parseInt3 = Integer.parseInt(str3);
            zzaqx zzI = zzcgq.zzI();
            if (zzI != null) {
                zzI.zzc().zzl(parseInt, parseInt2, parseInt3);
            }
        } catch (NumberFormatException unused) {
            zzcaa.zzj("Could not parse touch parameters from gmsg.");
        }
    }
}
