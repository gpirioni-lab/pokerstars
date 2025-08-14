package com.google.android.gms.internal.ads;

import android.database.sqlite.SQLiteDatabase;

final class zzecg implements zzfya {
    final /* synthetic */ zzffh zza;

    zzecg(zzech zzech, zzffh zzffh) {
        this.zza = zzffh;
    }

    public final void zza(Throwable th2) {
        zzcaa.zzg("Failed to get offline buffered ping database: ".concat(String.valueOf(th2.getMessage())));
    }

    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        try {
            this.zza.zza((SQLiteDatabase) obj);
        } catch (Exception e10) {
            zzcaa.zzg("Error executing function on offline buffered ping database: ".concat(String.valueOf(e10.getMessage())));
        }
    }
}
