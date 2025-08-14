package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import com.pokerstars.mpsrv.mpsrvConstants;
import java.util.Map;

public final class zzcnq implements zzcms {
    private final zzdue zza;

    zzcnq(zzdue zzdue) {
        this.zza = zzdue;
    }

    public final void zza(Map map) {
        String str = (String) map.get("test_mode_enabled");
        if (!TextUtils.isEmpty(str)) {
            this.zza.zzn(str.equals(mpsrvConstants.PYRC2LTrue));
        }
    }
}
