package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import androidx.annotation.RequiresApi;

@RequiresApi
public final class zzzc extends Surface {
    private static int zzb;
    private static boolean zzc;
    public final boolean zza;
    private final zzza zzd;
    private boolean zze;

    /* synthetic */ zzzc(zzza zzza, SurfaceTexture surfaceTexture, boolean z10, zzzb zzzb) {
        super(surfaceTexture);
        this.zzd = zzza;
        this.zza = z10;
    }

    public static zzzc zza(Context context, boolean z10) {
        int i10 = 0;
        boolean z11 = true;
        if (z10 && !zzb(context)) {
            z11 = false;
        }
        zzdy.zzf(z11);
        zzza zzza = new zzza();
        if (z10) {
            i10 = zzb;
        }
        return zzza.zza(i10);
    }

    public static synchronized boolean zzb(Context context) {
        int i10;
        int i11;
        synchronized (zzzc.class) {
            if (!zzc) {
                if (!zzeh.zzc(context)) {
                    i11 = 0;
                } else if (zzeh.zzd()) {
                    i11 = 1;
                } else {
                    i11 = 2;
                }
                zzb = i11;
                zzc = true;
            }
            i10 = zzb;
        }
        if (i10 != 0) {
            return true;
        }
        return false;
    }

    public final void release() {
        super.release();
        synchronized (this.zzd) {
            if (!this.zze) {
                this.zzd.zzb();
                this.zze = true;
            }
        }
    }
}
