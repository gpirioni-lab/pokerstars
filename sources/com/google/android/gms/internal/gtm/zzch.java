package com.google.android.gms.internal.gtm;

import androidx.annotation.VisibleForTesting;

@VisibleForTesting
public final class zzch extends zzbu {
    private final zzax zza = new zzax();

    zzch(zzbx zzbx) {
        super(zzbx);
    }

    public final zzax zza() {
        zzV();
        return this.zza;
    }

    /* access modifiers changed from: protected */
    public final void zzd() {
        zzq().zzc().zzc(this.zza);
        zzfv zzB = zzB();
        zzB.zzV();
        String str = zzB.zzb;
        if (str != null) {
            this.zza.zzk(str);
        }
        zzB.zzV();
        String str2 = zzB.zza;
        if (str2 != null) {
            this.zza.zzl(str2);
        }
    }
}
