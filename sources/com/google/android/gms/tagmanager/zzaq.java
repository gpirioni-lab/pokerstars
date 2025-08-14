package com.google.android.gms.tagmanager;

import android.util.Log;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.internal.gtm.zza;
import com.google.android.gms.internal.gtm.zzam;
import com.google.android.gms.internal.gtm.zzb;
import java.util.HashMap;
import java.util.Map;

@VisibleForTesting
final class zzaq extends zzbt {
    private static final String zza = zza.FUNCTION_CALL.toString();
    private static final String zzb = zzb.FUNCTION_CALL_NAME.toString();
    private static final String zzc = zzb.ADDITIONAL_PARAMS.toString();
    private final zzap zzd;

    public zzaq(zzap zzap) {
        super(zza, zzb);
        this.zzd = zzap;
    }

    public final zzam zza(Map map) {
        String zzm = zzfu.zzm(zzfu.zzk((zzam) map.get(zzb)));
        HashMap hashMap = new HashMap();
        zzam zzam = (zzam) map.get(zzc);
        if (zzam != null) {
            Object zzk = zzfu.zzk(zzam);
            if (!(zzk instanceof Map)) {
                Log.w("GoogleTagManager", "FunctionCallMacro: expected ADDITIONAL_PARAMS to be a map.");
                return zzfu.zza();
            }
            for (Map.Entry entry : ((Map) zzk).entrySet()) {
                hashMap.put(entry.getKey().toString(), entry.getValue());
            }
        }
        try {
            return zzfu.zzb(this.zzd.zza(zzm, hashMap));
        } catch (Exception e10) {
            String message = e10.getMessage();
            Log.w("GoogleTagManager", "Custom macro/tag " + zzm + " threw exception " + message);
            return zzfu.zza();
        }
    }

    public final boolean zzb() {
        return false;
    }
}
