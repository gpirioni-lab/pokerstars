package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.zzt;
import java.util.concurrent.Callable;

final class zzbut implements Callable {
    final /* synthetic */ Context zza;
    final /* synthetic */ zzbuv zzb;

    zzbut(zzbuv zzbuv, Context context) {
        this.zzb = zzbuv;
        this.zza = context;
    }

    public final /* bridge */ /* synthetic */ Object call() throws Exception {
        zzbus zzbus;
        zzbuu zzbuu = (zzbuu) this.zzb.zza.get(this.zza);
        if (zzbuu == null || zzbuu.zza + ((Long) zzbda.zza.zze()).longValue() < zzt.zzB().currentTimeMillis()) {
            zzbus = new zzbur(this.zza).zza();
        } else {
            zzbus = new zzbur(this.zza, zzbuu.zzb).zza();
        }
        zzbuv zzbuv = this.zzb;
        zzbuv.zza.put(this.zza, new zzbuu(zzbuv, zzbus));
        return zzbus;
    }
}
