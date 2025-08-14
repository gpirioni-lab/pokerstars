package com.google.android.gms.internal.ads;

import android.webkit.WebView;

final class zzfjw implements Runnable {
    final /* synthetic */ zzfjx zza;
    private final WebView zzb;

    zzfjw(zzfjx zzfjx) {
        this.zza = zzfjx;
        this.zzb = zzfjx.zza;
    }

    public final void run() {
        this.zzb.destroy();
    }
}
