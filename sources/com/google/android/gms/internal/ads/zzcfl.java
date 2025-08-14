package com.google.android.gms.internal.ads;

import android.view.View;

public final /* synthetic */ class zzcfl implements Runnable {
    public final /* synthetic */ zzcfp zza;
    public final /* synthetic */ View zzb;
    public final /* synthetic */ zzbxb zzc;
    public final /* synthetic */ int zzd;

    public /* synthetic */ zzcfl(zzcfp zzcfp, View view, zzbxb zzbxb, int i10) {
        this.zza = zzcfp;
        this.zzb = view;
        this.zzc = zzbxb;
        this.zzd = i10;
    }

    public final void run() {
        this.zza.zzo(this.zzb, this.zzc, this.zzd);
    }
}
