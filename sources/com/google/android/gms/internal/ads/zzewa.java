package com.google.android.gms.internal.ads;

import android.os.Build;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.util.zzcl;
import java.util.HashMap;
import java.util.concurrent.Callable;

public final /* synthetic */ class zzewa implements Callable {
    public static final /* synthetic */ zzewa zza = new zzewa();

    private /* synthetic */ zzewa() {
    }

    public final Object call() {
        HashMap hashMap = new HashMap();
        String str = (String) zzba.zzc().zzb(zzbbr.zzL);
        if (str != null && !str.isEmpty()) {
            if (Build.VERSION.SDK_INT >= ((Integer) zzba.zzc().zzb(zzbbr.zzM)).intValue()) {
                for (String str2 : str.split(",", -1)) {
                    hashMap.put(str2, zzcl.zza(str2));
                }
            }
        }
        return new zzewc(hashMap);
    }
}
