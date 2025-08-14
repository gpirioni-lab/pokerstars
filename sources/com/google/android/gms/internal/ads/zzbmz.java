package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.client.zzba;

public final class zzbmz {
    private final Object zza = new Object();
    private final Object zzb = new Object();
    private zzbni zzc;
    private zzbni zzd;

    private static final Context zzc(Context context) {
        Context applicationContext = context.getApplicationContext();
        return applicationContext == null ? context : applicationContext;
    }

    public final zzbni zza(Context context, zzcag zzcag, @Nullable zzfhu zzfhu) {
        zzbni zzbni;
        synchronized (this.zza) {
            if (this.zzc == null) {
                this.zzc = new zzbni(zzc(context), zzcag, (String) zzba.zzc().zzb(zzbbr.zza), zzfhu);
            }
            zzbni = this.zzc;
        }
        return zzbni;
    }

    public final zzbni zzb(Context context, zzcag zzcag, zzfhu zzfhu) {
        zzbni zzbni;
        synchronized (this.zzb) {
            if (this.zzd == null) {
                this.zzd = new zzbni(zzc(context), zzcag, (String) zzbdt.zzb.zze(), zzfhu);
            }
            zzbni = this.zzd;
        }
        return zzbni;
    }
}
