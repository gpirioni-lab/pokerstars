package com.google.android.gms.internal.ads;

import android.content.Context;

public final /* synthetic */ class zzeif implements zzdfy {
    public final /* synthetic */ zzedq zza;

    public /* synthetic */ zzeif(zzedq zzedq) {
        this.zza = zzedq;
    }

    public final void zza(boolean z10, Context context, zzcwv zzcwv) {
        zzedq zzedq = this.zza;
        try {
            ((zzfcw) zzedq.zzb).zzv(z10);
            ((zzfcw) zzedq.zzb).zzA();
        } catch (zzfcf e10) {
            zzcaa.zzk("Cannot show rewarded video.", e10);
            throw new zzdfx(e10.getCause());
        }
    }
}
