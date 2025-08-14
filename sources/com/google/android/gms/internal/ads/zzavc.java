package com.google.android.gms.internal.ads;

import android.webkit.ValueCallback;
import android.webkit.WebView;

final class zzavc implements Runnable {
    final ValueCallback zza;
    final /* synthetic */ zzauu zzb;
    final /* synthetic */ WebView zzc;
    final /* synthetic */ boolean zzd;
    final /* synthetic */ zzave zze;

    zzavc(zzave zzave, zzauu zzauu, WebView webView, boolean z10) {
        this.zze = zzave;
        this.zzb = zzauu;
        this.zzc = webView;
        this.zzd = z10;
        this.zza = new zzavb(this, zzauu, webView, z10);
    }

    public final void run() {
        if (this.zzc.getSettings().getJavaScriptEnabled()) {
            try {
                this.zzc.evaluateJavascript("(function() { return  {text:document.body.innerText}})();", this.zza);
            } catch (Throwable unused) {
                this.zza.onReceiveValue("");
            }
        }
    }
}
