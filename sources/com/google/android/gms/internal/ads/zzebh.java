package com.google.android.gms.internal.ads;

import android.database.sqlite.SQLiteDatabase;

public final /* synthetic */ class zzebh implements zzffh {
    public final /* synthetic */ zzebi zza;
    public final /* synthetic */ long zzb;

    public /* synthetic */ zzebh(zzebi zzebi, long j10) {
        this.zza = zzebi;
        this.zzb = j10;
    }

    public final Object zza(Object obj) {
        zzebi zzebi = this.zza;
        long j10 = this.zzb;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        if (zzebi.zzf()) {
            return null;
        }
        zzazm zzg = zzazn.zzg();
        zzg.zzh(j10);
        byte[] zzax = ((zzazn) zzg.zzal()).zzax();
        zzebp.zzg(sQLiteDatabase, false, false);
        zzebp.zzd(sQLiteDatabase, j10, zzax);
        return null;
    }
}
