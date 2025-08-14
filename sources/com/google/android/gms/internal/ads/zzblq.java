package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.util.zze;
import com.google.android.gms.ads.internal.util.zzs;
import com.google.android.gms.ads.internal.zzt;
import java.util.ArrayList;

public final /* synthetic */ class zzblq implements zzcgu {
    public final /* synthetic */ zzbme zza;

    public /* synthetic */ zzblq(zzbme zzbme) {
        this.zza = zzbme;
    }

    public final void zza() {
        zzbme zzbme = this.zza;
        zzbmu zzbmu = zzbme.zza;
        ArrayList arrayList = zzbme.zzb;
        long j10 = zzbme.zzc;
        zzbmt zzbmt = zzbme.zzd;
        zzblp zzblp = zzbme.zze;
        arrayList.add(Long.valueOf(zzt.zzB().currentTimeMillis() - j10));
        String valueOf = String.valueOf(arrayList.get(0));
        zze.zza("LoadNewJavascriptEngine(onEngLoaded) latency is " + valueOf + " ms.");
        zzs.zza.postDelayed(new zzbmc(zzbmu, zzbmt, zzblp, arrayList, j10), (long) ((Integer) zzba.zzc().zzb(zzbbr.zzc)).intValue());
    }
}
