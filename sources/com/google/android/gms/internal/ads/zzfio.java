package com.google.android.gms.internal.ads;

import android.content.Context;

public final class zzfio {
    private boolean zza;

    /* access modifiers changed from: package-private */
    public final void zza(Context context) {
        zzfke.zzb(context, "Application Context cannot be null");
        if (!this.zza) {
            this.zza = true;
            zzfjo.zzb().zzd(context);
            zzfjg.zza().zzd(context);
            zzfjy.zzb(context);
            zzfjz.zzd(context);
            zzfkc.zza(context);
            zzfjl.zzb().zzc(context);
            zzfjf.zza().zzd(context);
        }
    }

    /* access modifiers changed from: package-private */
    public final boolean zzb() {
        return this.zza;
    }
}
