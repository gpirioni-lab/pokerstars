package com.google.android.gms.internal.ads;

import android.content.Context;

public final /* synthetic */ class zzeeb implements zzdfy {
    public final /* synthetic */ zzedq zza;

    public /* synthetic */ zzeeb(zzedq zzedq) {
        this.zza = zzedq;
    }

    public final void zza(boolean z10, Context context, zzcwv zzcwv) {
        zzedq zzedq = this.zza;
        try {
            ((zzfcw) zzedq.zzb).zzv(z10);
            ((zzfcw) zzedq.zzb).zzw(context);
        } catch (zzfcf e10) {
            throw new zzdfx(e10.getCause());
        }
    }
}
