package com.google.android.gms.internal.ads;

import android.view.ViewGroup;

public final /* synthetic */ class zzdiz implements Runnable {
    public final /* synthetic */ zzdjc zza;
    public final /* synthetic */ ViewGroup zzb;

    public /* synthetic */ zzdiz(zzdjc zzdjc, ViewGroup viewGroup) {
        this.zza = zzdjc;
        this.zzb = viewGroup;
    }

    public final void run() {
        this.zza.zza(this.zzb);
    }
}
