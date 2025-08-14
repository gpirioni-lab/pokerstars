package com.google.android.gms.internal.ads;

import android.view.View;

public final /* synthetic */ class zzdhn implements Runnable {
    public final /* synthetic */ zzdhx zza;
    public final /* synthetic */ View zzb;
    public final /* synthetic */ boolean zzc;
    public final /* synthetic */ int zzd;

    public /* synthetic */ zzdhn(zzdhx zzdhx, View view, boolean z10, int i10) {
        this.zza = zzdhx;
        this.zzb = view;
        this.zzc = z10;
        this.zzd = i10;
    }

    public final void run() {
        this.zza.zzv(this.zzb, this.zzc, this.zzd);
    }
}
