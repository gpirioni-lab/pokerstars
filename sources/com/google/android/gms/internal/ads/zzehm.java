package com.google.android.gms.internal.ads;

import android.content.Context;

public final /* synthetic */ class zzehm implements zzdfy {
    public final /* synthetic */ zzedq zza;

    public /* synthetic */ zzehm(zzedq zzedq) {
        this.zza = zzedq;
    }

    public final void zza(boolean z10, Context context, zzcwv zzcwv) {
        zzedq zzedq = this.zza;
        try {
            ((zzfcw) zzedq.zzb).zzv(z10);
            ((zzfcw) zzedq.zzb).zzz(context);
        } catch (zzfcf e10) {
            throw new zzdfx(e10.getCause());
        }
    }
}
