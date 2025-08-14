package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.View;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.client.zzay;
import com.google.android.gms.ads.internal.util.zzs;
import com.google.android.gms.ads.internal.zza;
import com.google.android.gms.ads.internal.zzl;
import com.google.android.gms.ads.internal.zzt;
import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import java.util.Map;
import org.json.JSONObject;

public final class zzblx implements zzblp, zzbln {
    private final zzcfi zza;

    public zzblx(Context context, zzcag zzcag, @Nullable zzaqx zzaqx, zza zza2) throws zzcft {
        zzt.zzz();
        zzcfi zza3 = zzcfu.zza(context, zzcgx.zza(), "", false, false, (zzaqx) null, (zzbct) null, zzcag, (zzbcj) null, (zzl) null, (zza) null, zzaxe.zza(), (zzfbe) null, (zzfbi) null, (zzecs) null);
        this.zza = zza3;
        ((View) zza3).setWillNotDraw(true);
    }

    private static final void zzs(Runnable runnable) {
        zzay.zzb();
        if (zzbzt.zzu()) {
            runnable.run();
        } else {
            zzs.zza.post(runnable);
        }
    }

    public final void zza(String str) {
        zzs(new zzbls(this, str));
    }

    public final /* synthetic */ void zzb(String str, String str2) {
        zzblm.zzc(this, str, str2);
    }

    public final void zzc() {
        this.zza.destroy();
    }

    public final /* synthetic */ void zzd(String str, Map map) {
        zzblm.zza(this, str, map);
    }

    public final /* synthetic */ void zze(String str, JSONObject jSONObject) {
        zzblm.zzb(this, str, jSONObject);
    }

    public final void zzf(String str) {
        zzs(new zzblt(this, str));
    }

    public final void zzg(String str) {
        zzs(new zzblv(this, str));
    }

    public final void zzh(String str) {
        zzs(new zzblu(this, String.format("<!DOCTYPE html><html><head><script src=\"%s\"></script></head><body></body></html>", new Object[]{str})));
    }

    public final boolean zzi() {
        return this.zza.zzaz();
    }

    public final zzbmw zzj() {
        return new zzbmw(this);
    }

    public final void zzk(zzbme zzbme) {
        this.zza.zzN().zzG(new zzblq(zzbme));
    }

    public final /* synthetic */ void zzl(String str, JSONObject jSONObject) {
        zzblm.zzd(this, str, jSONObject);
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzm(String str) {
        this.zza.zza(str);
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzn(String str) {
        this.zza.loadData(str, "text/html", WebComponentsConstants.UTF_8);
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzo(String str) {
        this.zza.loadUrl(str);
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzp(String str) {
        this.zza.loadData(str, "text/html", WebComponentsConstants.UTF_8);
    }

    public final void zzq(String str, zzbir zzbir) {
        this.zza.zzad(str, new zzblw(this, zzbir));
    }

    public final void zzr(String str, zzbir zzbir) {
        this.zza.zzav(str, new zzblr(zzbir));
    }
}
