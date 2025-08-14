package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.client.zze;
import com.google.android.gms.ads.internal.util.zzg;

public final class zzebc implements zzcxw, zzcwl {
    private static final Object zza = new Object();
    private static int zzb;
    private final zzg zzc;
    private final zzebm zzd;

    public zzebc(zzebm zzebm, zzg zzg) {
        this.zzd = zzebm;
        this.zzc = zzg;
    }

    private final void zzb(boolean z10) {
        int i10;
        int intValue;
        if (((Boolean) zzba.zzc().zzb(zzbbr.zzgb)).booleanValue() && !this.zzc.zzQ()) {
            Object obj = zza;
            synchronized (obj) {
                i10 = zzb;
                intValue = ((Integer) zzba.zzc().zzb(zzbbr.zzgc)).intValue();
            }
            if (i10 < intValue) {
                this.zzd.zzd(z10);
                synchronized (obj) {
                    zzb++;
                }
            }
        }
    }

    public final void zzbF(zze zze) {
        zzb(false);
    }

    public final void zzr() {
        zzb(true);
    }
}
