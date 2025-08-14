package com.google.android.gms.tagmanager;

import com.google.android.gms.internal.gtm.zza;
import com.google.android.gms.internal.gtm.zzam;
import com.google.android.gms.internal.gtm.zzb;
import java.util.Map;

final class zzea extends zzbt {
    private static final String zza = zza.RANDOM.toString();
    private static final String zzb = zzb.MIN.toString();
    private static final String zzc = zzb.MAX.toString();

    public zzea() {
        super(zza, new String[0]);
    }

    public final zzam zza(Map map) {
        zzam zzam = (zzam) map.get(zzb);
        zzam zzam2 = (zzam) map.get(zzc);
        double d10 = 0.0d;
        double d11 = 2.147483647E9d;
        if (!(zzam == null || zzam == zzfu.zza() || zzam2 == null || zzam2 == zzfu.zza())) {
            zzft zzd = zzfu.zzd(zzfu.zzk(zzam));
            zzft zzd2 = zzfu.zzd(zzfu.zzk(zzam2));
            if (!(zzd == zzfu.zzc() || zzd2 == zzfu.zzc())) {
                double doubleValue = zzd.doubleValue();
                double doubleValue2 = zzd2.doubleValue();
                if (doubleValue <= doubleValue2) {
                    d10 = doubleValue;
                    d11 = doubleValue2;
                }
            }
        }
        return zzfu.zzb(Long.valueOf(Math.round((Math.random() * (d11 - d10)) + d10)));
    }

    public final boolean zzb() {
        return false;
    }
}
