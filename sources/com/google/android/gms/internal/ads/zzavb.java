package com.google.android.gms.internal.ads;

import android.webkit.ValueCallback;
import android.webkit.WebView;

public final /* synthetic */ class zzavb implements ValueCallback {
    public final /* synthetic */ zzavc zza;
    public final /* synthetic */ zzauu zzb;
    public final /* synthetic */ WebView zzc;
    public final /* synthetic */ boolean zzd;

    public /* synthetic */ zzavb(zzavc zzavc, zzauu zzauu, WebView webView, boolean z10) {
        this.zza = zzavc;
        this.zzb = zzauu;
        this.zzc = webView;
        this.zzd = z10;
    }

    public final void onReceiveValue(Object obj) {
        zzavc zzavc = this.zza;
        zzauu zzauu = this.zzb;
        WebView webView = this.zzc;
        boolean z10 = this.zzd;
        zzavc.zze.zzd(zzauu, webView, (String) obj, z10);
    }
}
