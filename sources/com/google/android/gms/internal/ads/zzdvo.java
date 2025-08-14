package com.google.android.gms.internal.ads;

import android.content.Context;
import android.webkit.CookieManager;
import com.google.android.gms.ads.internal.zzt;
import java.util.concurrent.TimeUnit;

public final class zzdvo implements zzgyt {
    private final zzgzg zza;
    private final zzgzg zzb;

    public zzdvo(zzgzg zzgzg, zzgzg zzgzg2) {
        this.zza = zzgzg;
        this.zzb = zzgzg2;
    }

    public final /* bridge */ /* synthetic */ Object zzb() {
        CookieManager zzb2 = zzt.zzq().zzb((Context) this.zzb.zzb());
        zzffy zzffy = zzffy.WEBVIEW_COOKIE;
        return zzffo.zza(new zzdvl(zzb2), zzffy, (zzfge) this.zza.zzb()).zzi(1, TimeUnit.SECONDS).zzc(Exception.class, new zzffr(zzdvm.zza)).zza();
    }
}
