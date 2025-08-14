package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.util.zzg;
import com.google.android.gms.ads.internal.util.zzs;
import com.google.android.gms.ads.internal.zzt;
import java.util.Map;

public abstract class zzbyg {
    @VisibleForTesting
    static zzbyg zza;

    public static synchronized zzbyg zzd(Context context) {
        synchronized (zzbyg.class) {
            zzbyg zzbyg = zza;
            if (zzbyg != null) {
                return zzbyg;
            }
            Context applicationContext = context.getApplicationContext();
            zzbbr.zza(applicationContext);
            zzg zzh = zzt.zzo().zzh();
            zzh.zzr(applicationContext);
            zzbxk zzbxk = new zzbxk((zzbxj) null);
            zzbxk.zzb(applicationContext);
            zzbxk.zzc(zzt.zzB());
            zzbxk.zza(zzh);
            zzbxk.zzd(zzt.zzn());
            zzbyg zze = zzbxk.zze();
            zza = zze;
            zze.zza().zza();
            zza.zzb().zzc();
            zzbyk zzc = zza.zzc();
            if (((Boolean) zzba.zzc().zzb(zzbbr.zzar)).booleanValue()) {
                zzt.zzp();
                Map zzs = zzs.zzs((String) zzba.zzc().zzb(zzbbr.zzat));
                for (String zzc2 : zzs.keySet()) {
                    zzc.zzc(zzc2);
                }
                zzc.zzd(new zzbyi(zzc, zzs));
            }
            zzbyg zzbyg2 = zza;
            return zzbyg2;
        }
    }

    /* access modifiers changed from: package-private */
    public abstract zzbxd zza();

    /* access modifiers changed from: package-private */
    public abstract zzbxh zzb();

    /* access modifiers changed from: package-private */
    public abstract zzbyk zzc();
}
