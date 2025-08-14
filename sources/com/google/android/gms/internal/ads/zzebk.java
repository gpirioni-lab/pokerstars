package com.google.android.gms.internal.ads;

import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;

public final /* synthetic */ class zzebk implements zzffh {
    public final /* synthetic */ zzebl zza;
    public final /* synthetic */ boolean zzb;
    public final /* synthetic */ ArrayList zzc;
    public final /* synthetic */ zzazi zzd;
    public final /* synthetic */ zzazr zze;

    public /* synthetic */ zzebk(zzebl zzebl, boolean z10, ArrayList arrayList, zzazi zzazi, zzazr zzazr) {
        this.zza = zzebl;
        this.zzb = z10;
        this.zzc = arrayList;
        this.zzd = zzazi;
        this.zze = zzazr;
    }

    public final Object zza(Object obj) {
        zzebl zzebl = this.zza;
        boolean z10 = this.zzb;
        ArrayList arrayList = this.zzc;
        zzazi zzazi = this.zzd;
        zzazr zzazr = this.zze;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        if (zzebl.zzb.zzf()) {
            return null;
        }
        byte[] zze2 = zzebm.zze(zzebl.zzb, z10, arrayList, zzazi, zzazr);
        zzebp.zzg(sQLiteDatabase, z10, true);
        zzebp.zzd(sQLiteDatabase, zzebl.zzb.zzf.zzd(), zze2);
        return null;
    }
}
