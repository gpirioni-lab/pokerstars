package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.util.Map;

public final class zzcnk implements zzcms {
    private final zzfbd zza;

    public zzcnk(zzfbd zzfbd) {
        this.zza = zzfbd;
    }

    public final void zza(Map map) {
        String str = (String) map.get("render_in_browser");
        if (!TextUtils.isEmpty(str)) {
            try {
                this.zza.zzb(Boolean.parseBoolean(str));
            } catch (Exception e10) {
                throw new IllegalStateException("Invalid render_in_browser state", e10);
            }
        }
    }
}
