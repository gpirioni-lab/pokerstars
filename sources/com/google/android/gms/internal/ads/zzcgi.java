package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.webkit.JavascriptInterface;
import com.google.android.gms.ads.internal.util.zze;
import com.google.android.gms.ads.internal.util.zzs;

public final class zzcgi {
    private final zzcgj zza;
    private final zzcgh zzb;

    public zzcgi(zzcgj zzcgj, zzcgh zzcgh) {
        this.zzb = zzcgh;
        this.zza = zzcgj;
    }

    /* JADX WARNING: type inference failed for: r0v1, types: [com.google.android.gms.internal.ads.zzcgj, com.google.android.gms.internal.ads.zzcgq] */
    @JavascriptInterface
    public String getClickSignals(String str) {
        if (TextUtils.isEmpty(str)) {
            zze.zza("Click string is empty, not proceeding.");
            return "";
        }
        ? r02 = this.zza;
        zzaqx zzI = r02.zzI();
        if (zzI == null) {
            zze.zza("Signal utils is empty, ignoring.");
            return "";
        }
        zzaqt zzc = zzI.zzc();
        if (r02.getContext() == null) {
            zze.zza("Context is null, ignoring.");
            return "";
        }
        Context context = this.zza.getContext();
        zzcgj zzcgj = this.zza;
        return zzc.zzf(context, str, (View) zzcgj, zzcgj.zzi());
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [com.google.android.gms.internal.ads.zzcgj, com.google.android.gms.internal.ads.zzcgq] */
    @JavascriptInterface
    public String getViewSignals() {
        ? r02 = this.zza;
        zzaqx zzI = r02.zzI();
        if (zzI == null) {
            zze.zza("Signal utils is empty, ignoring.");
            return "";
        }
        zzaqt zzc = zzI.zzc();
        if (r02.getContext() == null) {
            zze.zza("Context is null, ignoring.");
            return "";
        }
        Context context = this.zza.getContext();
        zzcgj zzcgj = this.zza;
        return zzc.zzh(context, (View) zzcgj, zzcgj.zzi());
    }

    @JavascriptInterface
    public void notify(String str) {
        if (TextUtils.isEmpty(str)) {
            zzcaa.zzj("URL is empty, ignoring message");
        } else {
            zzs.zza.post(new zzcgg(this, str));
        }
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zza(String str) {
        zzcgh zzcgh = this.zzb;
        Uri parse = Uri.parse(str);
        zzcfp zzaJ = ((zzcgb) zzcgh.zza).zzaJ();
        if (zzaJ == null) {
            zzcaa.zzg("Unable to pass GMSG, no AdWebViewClient for AdWebView!");
        } else {
            zzaJ.zzj(parse);
        }
    }
}
