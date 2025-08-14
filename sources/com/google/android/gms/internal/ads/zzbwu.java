package com.google.android.gms.internal.ads;

import android.graphics.Bitmap;

public final /* synthetic */ class zzbwu implements Runnable {
    public final /* synthetic */ zzbww zza;
    public final /* synthetic */ Bitmap zzb;

    public /* synthetic */ zzbwu(zzbww zzbww, Bitmap bitmap) {
        this.zza = zzbww;
        this.zzb = bitmap;
    }

    public final void run() {
        this.zza.zzf(this.zzb);
    }
}
