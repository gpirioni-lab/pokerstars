package com.google.android.gms.internal.ads;

import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.util.zzs;
import com.google.android.gms.ads.internal.zzt;
import java.io.File;
import java.util.Collections;
import java.util.Map;

public class zzcgl extends zzcfp {
    public zzcgl(zzcfi zzcfi, zzaxe zzaxe, boolean z10, @Nullable zzecs zzecs) {
        super(zzcfi, zzaxe, z10, new zzbre(zzcfi, zzcfi.zzE(), new zzbbb(zzcfi.getContext())), (zzbqz) null, zzecs);
    }

    /* access modifiers changed from: protected */
    @Nullable
    public final WebResourceResponse zzN(WebView webView, String str, @Nullable Map map) {
        String str2;
        if (!(webView instanceof zzcfi)) {
            zzcaa.zzj("Tried to intercept request from a WebView that wasn't an AdWebView.");
            return null;
        }
        zzcfi zzcfi = (zzcfi) webView;
        zzbxb zzbxb = this.zza;
        if (zzbxb != null) {
            zzbxb.zzd(str, map, 1);
        }
        if (!"mraid.js".equalsIgnoreCase(new File(str).getName())) {
            if (map == null) {
                map = Collections.emptyMap();
            }
            return super.zzc(str, map);
        }
        if (zzcfi.zzN() != null) {
            zzcfi.zzN().zzE();
        }
        if (zzcfi.zzO().zzi()) {
            str2 = (String) zzba.zzc().zzb(zzbbr.zzP);
        } else if (zzcfi.zzaA()) {
            str2 = (String) zzba.zzc().zzb(zzbbr.zzO);
        } else {
            str2 = (String) zzba.zzc().zzb(zzbbr.zzN);
        }
        zzt.zzp();
        return zzs.zzu(zzcfi.getContext(), zzcfi.zzn().zza, str2);
    }
}
