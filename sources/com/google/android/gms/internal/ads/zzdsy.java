package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import com.google.android.gms.ads.internal.zzt;

public final /* synthetic */ class zzdsy implements Runnable {
    public final /* synthetic */ zzdtj zza;
    public final /* synthetic */ zzcas zzb;

    public /* synthetic */ zzdsy(zzdtj zzdtj, zzcas zzcas) {
        this.zza = zzdtj;
        this.zzb = zzcas;
    }

    public final void run() {
        zzcas zzcas = this.zzb;
        String zzc = zzt.zzo().zzh().zzh().zzc();
        if (!TextUtils.isEmpty(zzc)) {
            zzcas.zzc(zzc);
        } else {
            zzcas.zzd(new Exception());
        }
    }
}
