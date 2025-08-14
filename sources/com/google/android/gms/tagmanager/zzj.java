package com.google.android.gms.tagmanager;

import android.content.Context;
import android.content.pm.PackageManager;
import android.util.Log;
import com.google.android.gms.internal.gtm.zza;
import com.google.android.gms.internal.gtm.zzam;
import java.util.Map;

final class zzj extends zzbt {
    private static final String zza = zza.APP_NAME.toString();
    private final Context zzb;

    public zzj(Context context) {
        super(zza, new String[0]);
        this.zzb = context;
    }

    public final zzam zza(Map map) {
        try {
            PackageManager packageManager = this.zzb.getPackageManager();
            return zzfu.zzb(packageManager.getApplicationLabel(packageManager.getApplicationInfo(this.zzb.getPackageName(), 0)).toString());
        } catch (PackageManager.NameNotFoundException e10) {
            Log.e("GoogleTagManager", "App name is not found.", e10);
            return zzfu.zza();
        }
    }

    public final boolean zzb() {
        return true;
    }
}
