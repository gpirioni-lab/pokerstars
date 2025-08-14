package com.google.android.gms.tagmanager;

import android.content.Context;
import com.google.android.gms.internal.gtm.zza;
import com.google.android.gms.internal.gtm.zzam;
import com.google.android.gms.internal.gtm.zzb;
import java.util.Map;

final class zzcv extends zzbt {
    private static final String zza = zza.INSTALL_REFERRER.toString();
    private static final String zzb = zzb.COMPONENT.toString();
    private final Context zzc;

    public zzcv(Context context) {
        super(zza, new String[0]);
        this.zzc = context;
    }

    public final zzam zza(Map map) {
        String str;
        String str2 = zzb;
        if (((zzam) map.get(str2)) != null) {
            str = zzfu.zzm(zzfu.zzk((zzam) map.get(str2)));
        } else {
            str = null;
        }
        String zzb2 = zzcw.zzb(this.zzc, str);
        if (zzb2 != null) {
            return zzfu.zzb(zzb2);
        }
        return zzfu.zza();
    }

    public final boolean zzb() {
        return true;
    }
}
