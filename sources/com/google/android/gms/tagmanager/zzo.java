package com.google.android.gms.tagmanager;

import android.content.Context;
import android.net.Uri;
import android.util.Log;
import com.google.android.gms.internal.gtm.zza;
import com.google.android.gms.internal.gtm.zzam;
import com.google.android.gms.internal.gtm.zzb;
import com.pokerstars.mpsrv.mpsrvConstants;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

final class zzo extends zzfs {
    static final String zza;
    private static final String zzb;
    private static final String zzc = zzb.URL.toString();
    private static final String zzd = zzb.ADDITIONAL_PARAMS.toString();
    private static final String zze = zzb.UNREPEATABLE.toString();
    private static final Set zzf = new HashSet();
    private final zzn zzg;
    private final Context zzh;

    static {
        String zza2 = zza.ARBITRARY_PIXEL.toString();
        zzb = zza2;
        zza = "gtm_" + zza2 + "_unrepeatable";
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public zzo(Context context) {
        super(zzb, zzc);
        zzm zzm = new zzm(context);
        this.zzg = zzm;
        this.zzh = context;
    }

    private final synchronized boolean zzd(String str) {
        Set set = zzf;
        if (set.contains(str)) {
            return true;
        }
        if (!this.zzh.getSharedPreferences(zza, 0).contains(str)) {
            return false;
        }
        set.add(str);
        return true;
    }

    public final void zzc(Map map) {
        String str;
        String str2 = zze;
        if (map.get(str2) != null) {
            str = zzfu.zzm(zzfu.zzk((zzam) map.get(str2)));
        } else {
            str = null;
        }
        if (str == null || !zzd(str)) {
            Uri.Builder buildUpon = Uri.parse(zzfu.zzm(zzfu.zzk((zzam) map.get(zzc)))).buildUpon();
            zzam zzam = (zzam) map.get(zzd);
            if (zzam != null) {
                Object zzk = zzfu.zzk(zzam);
                if (!(zzk instanceof List)) {
                    Log.e("GoogleTagManager", "ArbitraryPixel: additional params not a list: not sending partial hit: ".concat(String.valueOf(buildUpon.build().toString())));
                    return;
                }
                for (Object next : (List) zzk) {
                    if (!(next instanceof Map)) {
                        Log.e("GoogleTagManager", "ArbitraryPixel: additional params contains non-map: not sending partial hit: ".concat(String.valueOf(buildUpon.build().toString())));
                        return;
                    }
                    for (Map.Entry entry : ((Map) next).entrySet()) {
                        buildUpon.appendQueryParameter(entry.getKey().toString(), entry.getValue().toString());
                    }
                }
            }
            String uri = buildUpon.build().toString();
            zzbg.zzb(((zzm) this.zzg).zza).zza(uri);
            zzdg.zzb.zzd("ArbitraryPixel: url = ".concat(String.valueOf(uri)));
            if (str != null) {
                synchronized (zzo.class) {
                    zzf.add(str);
                    zzff.zza(this.zzh, zza, str, mpsrvConstants.PYRC2LTrue);
                }
            }
        }
    }
}
