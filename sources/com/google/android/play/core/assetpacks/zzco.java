package com.google.android.play.core.assetpacks;

import java.util.HashMap;
import java.util.Map;

final class zzco {
    private final Map zza = new HashMap();

    zzco() {
    }

    /* access modifiers changed from: package-private */
    public final synchronized double zza(String str) {
        Double d10 = (Double) this.zza.get(str);
        if (d10 == null) {
            return 0.0d;
        }
        return d10.doubleValue();
    }

    /* access modifiers changed from: package-private */
    public final synchronized double zzb(String str, zzdg zzdg) {
        double d10;
        d10 = (((double) ((zzce) zzdg).zzf) + 1.0d) / ((double) ((zzce) zzdg).zzg);
        this.zza.put(str, Double.valueOf(d10));
        return d10;
    }

    /* access modifiers changed from: package-private */
    public final synchronized void zzc(String str) {
        this.zza.put(str, Double.valueOf(0.0d));
    }
}
