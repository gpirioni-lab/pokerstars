package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.zza;
import com.google.android.gms.ads.internal.zzl;
import com.google.android.gms.ads.internal.zzt;
import com.google.common.util.concurrent.ListenableFuture;

public final /* synthetic */ class zzcfr implements zzfxk {
    public final /* synthetic */ Context zza;
    public final /* synthetic */ zzaqx zzb;
    public final /* synthetic */ zzcag zzc;
    public final /* synthetic */ zza zzd;
    public final /* synthetic */ zzecs zze;
    public final /* synthetic */ String zzf;

    public /* synthetic */ zzcfr(Context context, zzaqx zzaqx, zzcag zzcag, zza zza2, zzecs zzecs, String str) {
        this.zza = context;
        this.zzb = zzaqx;
        this.zzc = zzcag;
        this.zzd = zza2;
        this.zze = zzecs;
        this.zzf = str;
    }

    public final ListenableFuture zza() {
        Context context = this.zza;
        zzaqx zzaqx = this.zzb;
        zzcag zzcag = this.zzc;
        zza zza2 = this.zzd;
        zzecs zzecs = this.zze;
        String str = this.zzf;
        zzt.zzz();
        zzcfi zza3 = zzcfu.zza(context, zzcgx.zza(), "", false, false, zzaqx, (zzbct) null, zzcag, (zzbcj) null, (zzl) null, zza2, zzaxe.zza(), (zzfbe) null, (zzfbi) null, zzecs);
        zzcar zza4 = zzcar.zza(zza3);
        zza3.zzN().zzA(new zzcfs(zza4));
        zza3.loadUrl(str);
        return zza4;
    }
}
