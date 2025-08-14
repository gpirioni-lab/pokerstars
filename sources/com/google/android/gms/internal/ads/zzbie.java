package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.zzt;
import com.pokerstars.mpsrv.mpsrvConstants;
import java.io.IOException;
import java.util.Map;

final class zzbie implements zzbir {
    zzbie() {
    }

    public final /* bridge */ /* synthetic */ void zza(Object obj, Map map) {
        zzcfi zzcfi = (zzcfi) obj;
        try {
            String str = (String) map.get("enabled");
            if (!zzfqo.zzc(mpsrvConstants.PYRC2LTrue, str)) {
                if (!zzfqo.zzc(mpsrvConstants.PYRC2LFalse, str)) {
                    return;
                }
            }
            zzfoj.zzi(zzcfi.getContext()).zzm(Boolean.parseBoolean(str));
        } catch (IOException e10) {
            zzt.zzo().zzu(e10, "DefaultGmsgHandlers.SetPaidv2PersonalizationEnabled");
        }
    }
}
