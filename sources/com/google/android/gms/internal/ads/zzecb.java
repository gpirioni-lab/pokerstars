package com.google.android.gms.internal.ads;

import android.database.sqlite.SQLiteDatabase;

public final /* synthetic */ class zzecb implements Runnable {
    public final /* synthetic */ SQLiteDatabase zza;
    public final /* synthetic */ String zzb;
    public final /* synthetic */ zzcaf zzc;

    public /* synthetic */ zzecb(SQLiteDatabase sQLiteDatabase, String str, zzcaf zzcaf) {
        this.zza = sQLiteDatabase;
        this.zzb = str;
        this.zzc = zzcaf;
    }

    public final void run() {
        zzech.zzf(this.zza, this.zzb, this.zzc);
    }
}
