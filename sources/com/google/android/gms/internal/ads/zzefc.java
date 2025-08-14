package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.browser.customtabs.d;
import com.google.android.gms.ads.internal.client.zza;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.google.android.gms.ads.internal.overlay.zzc;
import com.google.android.gms.ads.internal.overlay.zzx;
import com.google.android.gms.ads.internal.overlay.zzz;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;

public final class zzefc implements zzedn {
    private final Context zza;
    private final zzdfq zzb;
    private final Executor zzc;
    private final zzfbd zzd;

    public zzefc(Context context, Executor executor, zzdfq zzdfq, zzfbd zzfbd) {
        this.zza = context;
        this.zzb = zzdfq;
        this.zzc = executor;
        this.zzd = zzfbd;
    }

    @Nullable
    private static String zzd(zzfbe zzfbe) {
        try {
            return zzfbe.zzw.getString("tab_url");
        } catch (Exception unused) {
            return null;
        }
    }

    public final ListenableFuture zza(zzfbr zzfbr, zzfbe zzfbe) {
        Uri uri;
        String zzd2 = zzd(zzfbe);
        if (zzd2 != null) {
            uri = Uri.parse(zzd2);
        } else {
            uri = null;
        }
        return zzfye.zzn(zzfye.zzh((Object) null), new zzefa(this, uri, zzfbr, zzfbe), this.zzc);
    }

    public final boolean zzb(zzfbr zzfbr, zzfbe zzfbe) {
        Context context = this.zza;
        if (!(context instanceof Activity) || !zzbcs.zzg(context) || TextUtils.isEmpty(zzd(zzfbe))) {
            return false;
        }
        return true;
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ ListenableFuture zzc(Uri uri, zzfbr zzfbr, zzfbe zzfbe, Object obj) throws Exception {
        try {
            d a10 = new d.b().a();
            a10.f1634a.setData(uri);
            zzc zzc2 = new zzc(a10.f1634a, (zzx) null);
            zzcas zzcas = new zzcas();
            zzdeq zze = this.zzb.zze(new zzcst(zzfbr, zzfbe, (String) null), new zzdet(new zzefb(zzcas), (zzcfi) null));
            zzcas.zzc(new AdOverlayInfoParcel(zzc2, (zza) null, zze.zza(), (zzz) null, new zzcag(0, 0, false, false, false), (zzcfi) null, (zzddw) null));
            this.zzd.zza();
            return zzfye.zzh(zze.zzg());
        } catch (Throwable th2) {
            zzcaa.zzh("Error in CustomTabsAdRenderer", th2);
            throw th2;
        }
    }
}
