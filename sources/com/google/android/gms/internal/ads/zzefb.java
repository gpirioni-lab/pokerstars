package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.google.android.gms.ads.internal.overlay.zzm;
import com.google.android.gms.ads.internal.zzt;

public final /* synthetic */ class zzefb implements zzdfy {
    public final /* synthetic */ zzcas zza;

    public /* synthetic */ zzefb(zzcas zzcas) {
        this.zza = zzcas;
    }

    public final void zza(boolean z10, Context context, zzcwv zzcwv) {
        zzcas zzcas = this.zza;
        try {
            zzt.zzi();
            zzm.zza(context, (AdOverlayInfoParcel) zzcas.get(), true);
        } catch (Exception unused) {
        }
    }
}
