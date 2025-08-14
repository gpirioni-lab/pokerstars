package com.google.android.gms.tagmanager;

import android.content.Context;
import android.provider.Settings;
import com.google.android.gms.internal.gtm.zza;
import com.google.android.gms.internal.gtm.zzam;
import java.util.Map;

final class zzbh extends zzbt {
    private static final String zza = zza.DEVICE_ID.toString();
    private final Context zzb;

    public zzbh(Context context) {
        super(zza, new String[0]);
        this.zzb = context;
    }

    public final zzam zza(Map map) {
        String string = Settings.Secure.getString(this.zzb.getContentResolver(), "android_id");
        if (string == null) {
            return zzfu.zza();
        }
        return zzfu.zzb(string);
    }

    public final boolean zzb() {
        return true;
    }
}
