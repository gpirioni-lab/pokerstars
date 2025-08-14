package com.google.android.play.core.common;

import android.os.Bundle;
import com.google.android.play.core.internal.zzag;
import com.sumsub.sentry.u;
import com.urbanairship.analytics.Analytics;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class PlayCoreVersion {
    private static final Set zza = new HashSet(Arrays.asList(new String[]{"app_update", "review"}));
    private static final Set zzb = new HashSet(Arrays.asList(new String[]{"native", Analytics.EXTENSION_UNITY}));
    private static final Map zzc = new HashMap();
    private static final zzag zzd = new zzag("PlayCoreVersion");

    private PlayCoreVersion() {
    }

    public static synchronized void addVersion(String str, String str2, int i10) {
        synchronized (PlayCoreVersion.class) {
            if (!zza.contains(str)) {
                zzd.zze("Illegal module name: %s", str);
            } else if (!zzb.contains(str2)) {
                zzd.zze("Illegal platform name: %s", str2);
            } else {
                zzb(str).put(str2, Integer.valueOf(i10));
            }
        }
    }

    public static Bundle zza(String str) {
        Bundle bundle = new Bundle();
        Map zzb2 = zzb(str);
        bundle.putInt("playcore_version_code", ((Integer) zzb2.get(u.f32985m)).intValue());
        if (zzb2.containsKey("native")) {
            bundle.putInt("playcore_native_version", ((Integer) zzb2.get("native")).intValue());
        }
        if (zzb2.containsKey(Analytics.EXTENSION_UNITY)) {
            bundle.putInt("playcore_unity_version", ((Integer) zzb2.get(Analytics.EXTENSION_UNITY)).intValue());
        }
        return bundle;
    }

    public static synchronized Map zzb(String str) {
        Map map;
        synchronized (PlayCoreVersion.class) {
            Map map2 = zzc;
            if (!map2.containsKey(str)) {
                HashMap hashMap = new HashMap();
                hashMap.put(u.f32985m, 11003);
                map2.put(str, hashMap);
            }
            map = (Map) map2.get(str);
        }
        return map;
    }
}
