package com.google.android.gms.internal.ads;

import android.view.View;

final class zzava implements Runnable {
    final /* synthetic */ View zza;
    final /* synthetic */ zzave zzb;

    zzava(zzave zzave, View view) {
        this.zzb = zzave;
        this.zza = view;
    }

    public final void run() {
        this.zzb.zzc(this.zza);
    }
}
