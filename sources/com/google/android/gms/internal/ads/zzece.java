package com.google.android.gms.internal.ads;

import android.database.sqlite.SQLiteDatabase;

public final /* synthetic */ class zzece implements zzffh {
    public final /* synthetic */ zzech zza;
    public final /* synthetic */ String zzb;

    public /* synthetic */ zzece(zzech zzech, String str) {
        this.zza = zzech;
        this.zzb = str;
    }

    public final Object zza(Object obj) {
        zzech.zzi((SQLiteDatabase) obj, this.zzb);
        return null;
    }
}
