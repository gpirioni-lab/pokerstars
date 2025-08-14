package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.Nullable;

public final class zzcns implements zzcxd {
    private final zzfcw zza;

    public zzcns(zzfcw zzfcw) {
        this.zza = zzfcw;
    }

    public final void zzbn(@Nullable Context context) {
        try {
            this.zza.zzg();
        } catch (zzfcf e10) {
            zzcaa.zzk("Cannot invoke onDestroy for the mediation adapter.", e10);
        }
    }

    public final void zzbp(@Nullable Context context) {
        try {
            this.zza.zzt();
        } catch (zzfcf e10) {
            zzcaa.zzk("Cannot invoke onPause for the mediation adapter.", e10);
        }
    }

    public final void zzbq(@Nullable Context context) {
        try {
            this.zza.zzu();
            if (context != null) {
                this.zza.zzs(context);
            }
        } catch (zzfcf e10) {
            zzcaa.zzk("Cannot invoke onResume for the mediation adapter.", e10);
        }
    }
}
