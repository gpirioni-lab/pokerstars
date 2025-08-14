package com.google.android.gms.internal.ads;

import android.view.View;

final class zzcfm implements View.OnAttachStateChangeListener {
    final /* synthetic */ zzbxb zza;
    final /* synthetic */ zzcfp zzb;

    zzcfm(zzcfp zzcfp, zzbxb zzbxb) {
        this.zzb = zzcfp;
        this.zza = zzbxb;
    }

    public final void onViewAttachedToWindow(View view) {
        this.zzb.zzR(view, this.zza, 10);
    }

    public final void onViewDetachedFromWindow(View view) {
    }
}
