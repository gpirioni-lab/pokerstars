package com.google.android.gms.internal.ads;

import android.graphics.SurfaceTexture;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.util.zzs;
import java.util.concurrent.TimeUnit;

public final class zzccd {
    private final long zza = TimeUnit.MILLISECONDS.toNanos(((Long) zzba.zzc().zzb(zzbbr.zzD)).longValue());
    private long zzb;
    private boolean zzc = true;

    zzccd() {
    }

    public final void zza(SurfaceTexture surfaceTexture, zzcbo zzcbo) {
        if (zzcbo != null) {
            long timestamp = surfaceTexture.getTimestamp();
            if (this.zzc || Math.abs(timestamp - this.zzb) >= this.zza) {
                this.zzc = false;
                this.zzb = timestamp;
                zzs.zza.post(new zzccc(zzcbo));
            }
        }
    }

    public final void zzb() {
        this.zzc = true;
    }
}
