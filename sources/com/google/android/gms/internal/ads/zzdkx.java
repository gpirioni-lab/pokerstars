package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.client.zzq;
import com.google.common.util.concurrent.ListenableFuture;

public final /* synthetic */ class zzdkx implements zzfxl {
    public final /* synthetic */ zzdlf zza;
    public final /* synthetic */ zzq zzb;
    public final /* synthetic */ zzfbe zzc;
    public final /* synthetic */ zzfbi zzd;
    public final /* synthetic */ String zze;
    public final /* synthetic */ String zzf;

    public /* synthetic */ zzdkx(zzdlf zzdlf, zzq zzq, zzfbe zzfbe, zzfbi zzfbi, String str, String str2) {
        this.zza = zzdlf;
        this.zzb = zzq;
        this.zzc = zzfbe;
        this.zzd = zzfbi;
        this.zze = str;
        this.zzf = str2;
    }

    public final ListenableFuture zza(Object obj) {
        return this.zza.zzb(this.zzb, this.zzc, this.zzd, this.zze, this.zzf, obj);
    }
}
