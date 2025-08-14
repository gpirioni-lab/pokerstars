package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.TrafficStats;
import com.google.android.gms.ads.internal.zza;
import com.google.android.gms.ads.internal.zzl;
import com.google.android.gms.ads.internal.zzt;

public final /* synthetic */ class zzcfq implements zzfry {
    public final /* synthetic */ Context zza;
    public final /* synthetic */ zzcgx zzb;
    public final /* synthetic */ String zzc;
    public final /* synthetic */ boolean zzd;
    public final /* synthetic */ boolean zze;
    public final /* synthetic */ zzaqx zzf;
    public final /* synthetic */ zzbct zzg;
    public final /* synthetic */ zzcag zzh;
    public final /* synthetic */ zzl zzi;
    public final /* synthetic */ zza zzj;
    public final /* synthetic */ zzaxe zzk;
    public final /* synthetic */ zzfbe zzl;
    public final /* synthetic */ zzfbi zzm;
    public final /* synthetic */ zzecs zzn;

    public /* synthetic */ zzcfq(Context context, zzcgx zzcgx, String str, boolean z10, boolean z11, zzaqx zzaqx, zzbct zzbct, zzcag zzcag, zzbcj zzbcj, zzl zzl2, zza zza2, zzaxe zzaxe, zzfbe zzfbe, zzfbi zzfbi, zzecs zzecs) {
        this.zza = context;
        this.zzb = zzcgx;
        this.zzc = str;
        this.zzd = z10;
        this.zze = z11;
        this.zzf = zzaqx;
        this.zzg = zzbct;
        this.zzh = zzcag;
        this.zzi = zzl2;
        this.zzj = zza2;
        this.zzk = zzaxe;
        this.zzl = zzfbe;
        this.zzm = zzfbi;
        this.zzn = zzecs;
    }

    public final Object zza() {
        Context context = this.zza;
        zzcgx zzcgx = this.zzb;
        String str = this.zzc;
        boolean z10 = this.zzd;
        boolean z11 = this.zze;
        zzaqx zzaqx = this.zzf;
        zzbct zzbct = this.zzg;
        zzcag zzcag = this.zzh;
        zzl zzl2 = this.zzi;
        zza zza2 = this.zzj;
        zzaxe zzaxe = this.zzk;
        zzfbe zzfbe = this.zzl;
        zzfbi zzfbi = this.zzm;
        zzecs zzecs = this.zzn;
        try {
            TrafficStats.setThreadStatsTag(264);
            int i10 = zzcgb.zza;
            zzecs zzecs2 = zzecs;
            zzcfx zzcfx = new zzcfx(new zzcgb(new zzcgw(context), zzcgx, str, z10, z11, zzaqx, zzbct, zzcag, (zzbcj) null, zzl2, zza2, zzaxe, zzfbe, zzfbi));
            zzcfx.setWebViewClient(zzt.zzq().zzd(zzcfx, zzaxe, z11, zzecs2));
            zzcfx.setWebChromeClient(new zzcfh(zzcfx));
            return zzcfx;
        } finally {
            TrafficStats.clearThreadStatsTag();
        }
    }
}
