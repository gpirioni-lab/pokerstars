package com.google.android.gms.tagmanager;

import android.content.Context;
import com.google.android.gms.internal.gtm.zza;
import com.google.android.gms.internal.gtm.zzam;
import java.util.Map;

final class zzi extends zzbt {
    private static final String zza = zza.APP_ID.toString();
    private final Context zzb;

    public zzi(Context context) {
        super(zza, new String[0]);
        this.zzb = context;
    }

    public final zzam zza(Map map) {
        return zzfu.zzb(this.zzb.getPackageName());
    }

    public final boolean zzb() {
        return true;
    }
}
