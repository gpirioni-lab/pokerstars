package com.google.android.gms.internal.ads;

import android.webkit.WebView;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class zzfir {
    private final zzfiz zza;
    private final WebView zzb;
    private final List zzc = new ArrayList();
    private final Map zzd = new HashMap();
    private final String zze;
    @Nullable
    private final String zzf;
    private final zzfis zzg;

    private zzfir(zzfiz zzfiz, WebView webView, String str, List list, @Nullable String str2, String str3, zzfis zzfis) {
        this.zza = zzfiz;
        this.zzb = webView;
        this.zzg = zzfis;
        this.zzf = str2;
        this.zze = "";
    }

    public static zzfir zzb(zzfiz zzfiz, WebView webView, @Nullable String str, String str2) {
        return new zzfir(zzfiz, webView, (String) null, (List) null, str, "", zzfis.HTML);
    }

    public static zzfir zzc(zzfiz zzfiz, WebView webView, @Nullable String str, String str2) {
        return new zzfir(zzfiz, webView, (String) null, (List) null, str, "", zzfis.JAVASCRIPT);
    }

    public final WebView zza() {
        return this.zzb;
    }

    public final zzfis zzd() {
        return this.zzg;
    }

    public final zzfiz zze() {
        return this.zza;
    }

    @Nullable
    public final String zzf() {
        return this.zzf;
    }

    public final String zzg() {
        return this.zze;
    }

    public final List zzh() {
        return Collections.unmodifiableList(this.zzc);
    }

    public final Map zzi() {
        return Collections.unmodifiableMap(this.zzd);
    }
}
