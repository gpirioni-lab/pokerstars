package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.zza;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

public final class zzdmy implements Callable {
    /* access modifiers changed from: private */
    public final zza zza;
    /* access modifiers changed from: private */
    public final zzcfu zzb;
    /* access modifiers changed from: private */
    public final Context zzc;
    /* access modifiers changed from: private */
    public final zzdrh zzd;
    /* access modifiers changed from: private */
    public final zzfgo zze;
    /* access modifiers changed from: private */
    public final zzech zzf;
    /* access modifiers changed from: private */
    public final Executor zzg;
    /* access modifiers changed from: private */
    public final zzaqx zzh;
    /* access modifiers changed from: private */
    public final zzcag zzi;
    /* access modifiers changed from: private */
    public final zzfik zzj;
    /* access modifiers changed from: private */
    public final zzecs zzk;

    public zzdmy(Context context, Executor executor, zzaqx zzaqx, zzcag zzcag, zza zza2, zzcfu zzcfu, zzech zzech, zzfik zzfik, zzdrh zzdrh, zzfgo zzfgo, zzecs zzecs) {
        this.zzc = context;
        this.zzg = executor;
        this.zzh = zzaqx;
        this.zzi = zzcag;
        this.zza = zza2;
        this.zzb = zzcfu;
        this.zzf = zzech;
        this.zzj = zzfik;
        this.zzd = zzdrh;
        this.zze = zzfgo;
        this.zzk = zzecs;
    }

    public final /* bridge */ /* synthetic */ Object call() throws Exception {
        zzdnb zzdnb = new zzdnb(this);
        zzdnb.zzh();
        return zzdnb;
    }
}
