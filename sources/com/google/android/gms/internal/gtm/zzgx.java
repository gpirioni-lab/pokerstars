package com.google.android.gms.internal.gtm;

import android.content.Context;
import androidx.annotation.Nullable;
import com.google.firebase.perf.FirebasePerformance;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public final class zzgx implements zzhc {
    private static zzgx zza;
    private static final Object zzb = new Object();
    private static final Set zzc = new HashSet(Arrays.asList(new String[]{FirebasePerformance.HttpMethod.GET, FirebasePerformance.HttpMethod.HEAD, FirebasePerformance.HttpMethod.POST, FirebasePerformance.HttpMethod.PUT}));
    private final zzhd zzd;
    private final zzif zze;

    private zzgx(Context context) {
        zzhf zzd2 = zzhf.zzd(context);
        zzif zzif = new zzif();
        this.zzd = zzd2;
        this.zze = zzif;
    }

    public static zzhc zza(Context context) {
        zzgx zzgx;
        synchronized (zzb) {
            if (zza == null) {
                zza = new zzgx(context);
            }
            zzgx = zza;
        }
        return zzgx;
    }

    public final boolean zzb(String str, @Nullable String str2, @Nullable String str3, @Nullable Map map, @Nullable String str4) {
        if (str2 != null && !zzc.contains(str2)) {
            zzho.zze(String.format("Unsupport http method %s. Drop the hit.", new Object[]{str2}));
            return false;
        } else if (zzhv.zza().zzd() || this.zze.zza()) {
            this.zzd.zzb(str, str2, str3, map, str4);
            return true;
        } else {
            zzho.zze("Too many hits sent too quickly (rate throttled).");
            return false;
        }
    }
}
