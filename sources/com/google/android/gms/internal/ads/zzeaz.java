package com.google.android.gms.internal.ads;

import android.database.sqlite.SQLiteDatabase;

final class zzeaz implements zzfya {
    final /* synthetic */ zzffh zza;

    zzeaz(zzeba zzeba, zzffh zzffh) {
        this.zza = zzffh;
    }

    public final void zza(Throwable th2) {
        zzcaa.zzg("Failed to get offline signal database: ".concat(String.valueOf(th2.getMessage())));
    }

    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        try {
            this.zza.zza((SQLiteDatabase) obj);
        } catch (Exception e10) {
            zzcaa.zzg("Error executing function on offline signal database: ".concat(String.valueOf(e10.getMessage())));
        }
    }
}
