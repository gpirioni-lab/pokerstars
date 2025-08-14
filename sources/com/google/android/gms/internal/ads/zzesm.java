package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.util.zze;
import com.google.android.gms.ads.internal.zzt;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;

public final class zzesm {
    private final Context zza;
    private final Set zzb;
    private final Executor zzc;
    private final zzfhr zzd;
    private final zzdrh zze;
    private long zzf = 0;
    private int zzg = 0;

    public zzesm(Context context, Executor executor, Set set, zzfhr zzfhr, zzdrh zzdrh) {
        this.zza = context;
        this.zzc = executor;
        this.zzb = set;
        this.zzd = zzfhr;
        this.zze = zzdrh;
    }

    public final ListenableFuture zza(Object obj) {
        zzfhg zza2 = zzfhf.zza(this.zza, 8);
        zza2.zzh();
        ArrayList arrayList = new ArrayList(this.zzb.size());
        List arrayList2 = new ArrayList();
        zzbbj zzbbj = zzbbr.zzkz;
        if (!((String) zzba.zzc().zzb(zzbbj)).isEmpty()) {
            arrayList2 = Arrays.asList(((String) zzba.zzc().zzb(zzbbj)).split(","));
        }
        this.zzf = zzt.zzB().elapsedRealtime();
        for (zzesj zzesj : this.zzb) {
            if (!arrayList2.contains(String.valueOf(zzesj.zza()))) {
                long elapsedRealtime = zzt.zzB().elapsedRealtime();
                ListenableFuture zzb2 = zzesj.zzb();
                zzb2.addListener(new zzesk(this, elapsedRealtime, zzesj), zzcan.zzf);
                arrayList.add(zzb2);
            }
        }
        ListenableFuture zza3 = zzfye.zzb(arrayList).zza(new zzesl(arrayList, obj), this.zzc);
        if (zzfhu.zza()) {
            zzfhq.zza(zza3, this.zzd, zza2);
        }
        return zza3;
    }

    public final void zzb(long j10, zzesj zzesj) {
        long elapsedRealtime = zzt.zzB().elapsedRealtime() - j10;
        if (((Boolean) zzbdn.zza.zze()).booleanValue()) {
            zze.zza("Signal runtime (ms) : " + zzfrx.zzc(zzesj.getClass().getCanonicalName()) + " = " + elapsedRealtime);
        }
        if (((Boolean) zzba.zzc().zzb(zzbbr.zzbX)).booleanValue()) {
            zzdrg zza2 = this.zze.zza();
            zza2.zzb("action", "lat_ms");
            zza2.zzb("lat_grp", "sig_lat_grp");
            zza2.zzb("lat_id", String.valueOf(zzesj.zza()));
            zza2.zzb("clat_ms", String.valueOf(elapsedRealtime));
            if (((Boolean) zzba.zzc().zzb(zzbbr.zzbY)).booleanValue()) {
                synchronized (this) {
                    this.zzg++;
                }
                zza2.zzb("seq_num", zzt.zzo().zzg().zzd());
                synchronized (this) {
                    if (this.zzg == this.zzb.size() && this.zzf != 0) {
                        this.zzg = 0;
                        String valueOf = String.valueOf(zzt.zzB().elapsedRealtime() - this.zzf);
                        if (zzesj.zza() <= 39 || zzesj.zza() >= 52) {
                            zza2.zzb("lat_clsg", valueOf);
                        } else {
                            zza2.zzb("lat_gmssg", valueOf);
                        }
                    }
                }
            }
            zza2.zzh();
        }
    }
}
