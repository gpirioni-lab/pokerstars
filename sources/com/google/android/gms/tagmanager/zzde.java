package com.google.android.gms.tagmanager;

import android.util.Log;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.util.Clock;

@VisibleForTesting
final class zzde implements zzeb {
    private double zza = ((double) Math.min(1, 5));
    private long zzb;
    private final Object zzc = new Object();
    private final String zzd = "refreshing";
    private final Clock zze;

    public zzde(int i10, int i11, long j10, long j11, String str, Clock clock) {
        this.zze = clock;
    }

    public final boolean zza() {
        synchronized (this.zzc) {
            long currentTimeMillis = this.zze.currentTimeMillis();
            long j10 = currentTimeMillis - this.zzb;
            if (j10 < 5000) {
                String str = this.zzd;
                Log.w("GoogleTagManager", "Excessive " + str + " detected; call ignored.");
                return false;
            }
            double d10 = this.zza;
            if (d10 < 5.0d) {
                double d11 = ((double) j10) / 900000.0d;
                if (d11 > 0.0d) {
                    d10 = Math.min(5.0d, d10 + d11);
                    this.zza = d10;
                }
            }
            this.zzb = currentTimeMillis;
            if (d10 >= 1.0d) {
                this.zza = d10 - 4.0d;
                return true;
            }
            String str2 = this.zzd;
            Log.w("GoogleTagManager", "Excessive " + str2 + " detected; call ignored.");
            return false;
        }
    }
}
