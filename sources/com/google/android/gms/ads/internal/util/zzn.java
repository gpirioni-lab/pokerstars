package com.google.android.gms.ads.internal.util;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import androidx.browser.customtabs.d;
import com.google.android.gms.internal.ads.zzbcq;
import com.google.android.gms.internal.ads.zzbcs;
import com.google.android.gms.internal.ads.zzgzh;

final class zzn implements zzbcq {
    final /* synthetic */ zzbcs zza;
    final /* synthetic */ Context zzb;
    final /* synthetic */ Uri zzc;

    zzn(zzs zzs, zzbcs zzbcs, Context context, Uri uri) {
        this.zza = zzbcs;
        this.zzb = context;
        this.zzc = uri;
    }

    public final void zza() {
        d a10 = new d.b(this.zza.zza()).a();
        a10.f1634a.setPackage(zzgzh.zza(this.zzb));
        a10.a(this.zzb, this.zzc);
        this.zza.zzf((Activity) this.zzb);
    }
}
