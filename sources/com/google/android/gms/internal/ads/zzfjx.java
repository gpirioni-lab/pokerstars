package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.webkit.WebView;
import com.google.android.exoplayer2.ExoPlayer;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

public final class zzfjx extends zzfju {
    /* access modifiers changed from: private */
    public WebView zza;
    private Long zzb = null;
    private final Map zzc;

    public zzfjx(Map map, String str) {
        this.zzc = map;
    }

    public final void zzc() {
        long j10;
        super.zzc();
        if (this.zzb == null) {
            j10 = 4000;
        } else {
            j10 = TimeUnit.MILLISECONDS.convert(System.nanoTime() - this.zzb.longValue(), TimeUnit.NANOSECONDS);
        }
        new Handler().postDelayed(new zzfjw(this), Math.max(4000 - j10, ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS));
        this.zza = null;
    }

    public final void zzg(zzfit zzfit, zzfir zzfir) {
        JSONObject jSONObject = new JSONObject();
        Map zzi = zzfir.zzi();
        Iterator it = zzi.keySet().iterator();
        if (!it.hasNext()) {
            zzh(zzfit, zzfir, jSONObject);
        } else {
            zzfja zzfja = (zzfja) zzi.get((String) it.next());
            throw null;
        }
    }

    public final void zzk() {
        WebView webView = new WebView(zzfjl.zzb().zza());
        this.zza = webView;
        webView.getSettings().setJavaScriptEnabled(true);
        this.zza.getSettings().setAllowContentAccess(false);
        this.zza.getSettings().setAllowFileAccess(false);
        zzj(this.zza);
        zzfjn.zzi(this.zza, (String) null);
        Iterator it = this.zzc.keySet().iterator();
        if (!it.hasNext()) {
            this.zzb = Long.valueOf(System.nanoTime());
            return;
        }
        zzfja zzfja = (zzfja) this.zzc.get((String) it.next());
        throw null;
    }
}
