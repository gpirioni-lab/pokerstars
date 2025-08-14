package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.View;
import java.util.concurrent.Executor;

public final class zzcqg implements zzgyt {
    private final zzgzg zza;
    private final zzgzg zzb;
    private final zzgzg zzc;
    private final zzgzg zzd;
    private final zzgzg zze;
    private final zzgzg zzf;
    private final zzgzg zzg;
    private final zzgzg zzh;
    private final zzgzg zzi;
    private final zzgzg zzj;

    public zzcqg(zzgzg zzgzg, zzgzg zzgzg2, zzgzg zzgzg3, zzgzg zzgzg4, zzgzg zzgzg5, zzgzg zzgzg6, zzgzg zzgzg7, zzgzg zzgzg8, zzgzg zzgzg9, zzgzg zzgzg10) {
        this.zza = zzgzg;
        this.zzb = zzgzg2;
        this.zzc = zzgzg3;
        this.zzd = zzgzg4;
        this.zze = zzgzg5;
        this.zzf = zzgzg6;
        this.zzg = zzgzg7;
        this.zzh = zzgzg8;
        this.zzi = zzgzg9;
        this.zzj = zzgzg10;
    }

    public static zzcqf zzc(zzcsd zzcsd, Context context, zzfbf zzfbf, View view, zzcfi zzcfi, zzcsc zzcsc, zzdin zzdin, zzddy zzddy, zzgyn zzgyn, Executor executor) {
        return new zzcqf(zzcsd, context, zzfbf, view, zzcfi, zzcsc, zzdin, zzddy, zzgyn, executor);
    }

    /* renamed from: zza */
    public final zzcqf zzb() {
        return new zzcqf(((zzcud) this.zza).zzb(), (Context) this.zzb.zzb(), ((zzcqm) this.zzc).zza(), ((zzcql) this.zzd).zza(), ((zzcqx) this.zze).zza(), ((zzcqn) this.zzf).zza(), ((zzdgk) this.zzg).zza(), (zzddy) this.zzh.zzb(), zzgys.zza(this.zzi), (Executor) this.zzj.zzb());
    }
}
