package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.util.DefaultClock;

final class zzif {
    private double zza = 60.0d;
    private long zzb;
    private final Object zzc = new Object();
    private final Clock zzd = DefaultClock.getInstance();

    public final boolean zza() {
        synchronized (this.zzc) {
            long currentTimeMillis = this.zzd.currentTimeMillis();
            double d10 = this.zza;
            if (d10 < 60.0d) {
                double d11 = ((double) (currentTimeMillis - this.zzb)) / 2000.0d;
                if (d11 > 0.0d) {
                    d10 = Math.min(60.0d, d10 + d11);
                    this.zza = d10;
                }
            }
            this.zzb = currentTimeMillis;
            if (d10 >= 1.0d) {
                this.zza = d10 - 4.0d;
                return true;
            }
            zzho.zze("No more tokens available.");
            return false;
        }
    }
}
