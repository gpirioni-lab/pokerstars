package com.google.android.gms.ads.internal.util;

import android.content.Context;
import com.google.android.gms.ads.internal.client.zzay;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.internal.ads.zzall;
import com.google.android.gms.internal.ads.zzalp;
import com.google.android.gms.internal.ads.zzals;
import com.google.android.gms.internal.ads.zzaly;
import com.google.android.gms.internal.ads.zzamd;
import com.google.android.gms.internal.ads.zzame;
import com.google.android.gms.internal.ads.zzaml;
import com.google.android.gms.internal.ads.zzamp;
import com.google.android.gms.internal.ads.zzbbr;
import com.google.android.gms.internal.ads.zzbkn;
import com.google.android.gms.internal.ads.zzbzt;
import java.io.File;
import java.util.regex.Pattern;

public final class zzax extends zzame {
    private final Context zzc;

    private zzax(Context context, zzamd zzamd) {
        super(zzamd);
        this.zzc = context;
    }

    public static zzals zzb(Context context) {
        zzals zzals = new zzals(new zzaml(new File(context.getCacheDir(), "admob_volley"), 20971520), new zzax(context, new zzamp()), 4);
        zzals.zzd();
        return zzals;
    }

    public final zzall zza(zzalp zzalp) throws zzaly {
        if (zzalp.zza() == 0) {
            if (Pattern.matches((String) zzba.zzc().zzb(zzbbr.zzen), zzalp.zzk())) {
                zzay.zzb();
                if (zzbzt.zzs(this.zzc, 13400000)) {
                    zzall zza = new zzbkn(this.zzc).zza(zzalp);
                    if (zza != null) {
                        zze.zza("Got gmscore asset response: ".concat(String.valueOf(zzalp.zzk())));
                        return zza;
                    }
                    zze.zza("Failed to get gmscore asset response: ".concat(String.valueOf(zzalp.zzk())));
                }
            }
        }
        return super.zza(zzalp);
    }
}
