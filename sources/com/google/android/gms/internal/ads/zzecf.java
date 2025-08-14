package com.google.android.gms.internal.ads;

import android.database.sqlite.SQLiteDatabase;

public final /* synthetic */ class zzecf implements zzffh {
    public final /* synthetic */ zzech zza;
    public final /* synthetic */ zzcaf zzb;
    public final /* synthetic */ String zzc;

    public /* synthetic */ zzecf(zzech zzech, zzcaf zzcaf, String str) {
        this.zza = zzech;
        this.zzb = zzcaf;
        this.zzc = str;
    }

    public final Object zza(Object obj) {
        this.zza.zzg((SQLiteDatabase) obj, this.zzb, this.zzc);
        return null;
    }
}
