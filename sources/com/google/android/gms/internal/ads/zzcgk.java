package com.google.android.gms.internal.ads;

import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import androidx.annotation.Nullable;
import java.util.Map;

public final class zzcgk extends zzcgl {
    public zzcgk(zzcfi zzcfi, zzaxe zzaxe, boolean z10, @Nullable zzecs zzecs) {
        super(zzcfi, zzaxe, z10, zzecs);
    }

    public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        return zzN(webView, str, (Map) null);
    }
}
