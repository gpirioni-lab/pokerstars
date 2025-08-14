package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.util.zzca;
import java.util.Map;

final class zzbmg implements zzbir {
    final /* synthetic */ zzblp zza;
    final /* synthetic */ zzca zzb;
    final /* synthetic */ zzbmu zzc;

    zzbmg(zzbmu zzbmu, zzaqx zzaqx, zzblp zzblp, zzca zzca) {
        this.zzc = zzbmu;
        this.zza = zzblp;
        this.zzb = zzca;
    }

    /* JADX WARNING: type inference failed for: r1v1, types: [java.lang.Object, com.google.android.gms.internal.ads.zzbir] */
    public final /* bridge */ /* synthetic */ void zza(Object obj, Map map) {
        zzbmv zzbmv = (zzbmv) obj;
        synchronized (this.zzc.zza) {
            zzcaa.zzi("JS Engine is requesting an update");
            if (this.zzc.zzi == 0) {
                zzcaa.zzi("Starting reload.");
                this.zzc.zzi = 2;
                this.zzc.zzd((zzaqx) null);
            }
            this.zza.zzr("/requestReload", this.zzb.zza());
        }
    }
}
