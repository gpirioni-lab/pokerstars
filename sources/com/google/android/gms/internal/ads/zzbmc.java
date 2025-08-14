package com.google.android.gms.internal.ads;

import java.util.ArrayList;

public final /* synthetic */ class zzbmc implements Runnable {
    public final /* synthetic */ zzbmu zza;
    public final /* synthetic */ zzbmt zzb;
    public final /* synthetic */ zzblp zzc;
    public final /* synthetic */ ArrayList zzd;
    public final /* synthetic */ long zze;

    public /* synthetic */ zzbmc(zzbmu zzbmu, zzbmt zzbmt, zzblp zzblp, ArrayList arrayList, long j10) {
        this.zza = zzbmu;
        this.zzb = zzbmt;
        this.zzc = zzblp;
        this.zzd = arrayList;
        this.zze = j10;
    }

    public final void run() {
        this.zza.zzi(this.zzb, this.zzc, this.zzd, this.zze);
    }
}
