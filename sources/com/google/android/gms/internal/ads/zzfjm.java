package com.google.android.gms.internal.ads;

import android.webkit.WebView;

final class zzfjm implements Runnable {
    final /* synthetic */ WebView zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ zzfjn zzc;

    zzfjm(zzfjn zzfjn, WebView webView, String str) {
        this.zzc = zzfjn;
        this.zza = webView;
        this.zzb = str;
    }

    public final void run() {
        zzfjn.zzi(this.zza, this.zzb);
    }
}
