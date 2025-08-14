package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Looper;
import com.google.android.exoplayer2.ExoPlayer;

public final class zziv {
    final Context zza;
    zzdz zzb = zzdz.zza;
    zzfry zzc;
    zzfry zzd;
    zzfry zze;
    zzfry zzf;
    zzfry zzg;
    zzfqw zzh;
    Looper zzi = zzfk.zzv();
    zzk zzj = zzk.zza;
    int zzk = 1;
    boolean zzl = true;
    zzlr zzm = zzlr.zze;
    long zzn = 500;
    long zzo = ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS;
    boolean zzp = true;
    boolean zzq;
    zzig zzr = new zzig(0.97f, 1.03f, 1000, 1.0E-7f, zzfk.zzp(20), zzfk.zzp(500), 0.999f, (zzif) null);

    public zziv(Context context, zzcer zzcer) {
        Context context2 = context;
        zzip zzip = new zzip(zzcer);
        zziq zziq = new zziq(context2);
        zzir zzir = new zzir(context2);
        zzis zzis = zzis.zza;
        zzit zzit = new zzit(context2);
        zziu zziu = zziu.zza;
        context.getClass();
        this.zza = context2;
        this.zzc = zzip;
        this.zzd = zziq;
        this.zze = zzir;
        this.zzf = zzis;
        this.zzg = zzit;
        this.zzh = zziu;
    }

    static /* synthetic */ zztr zza(Context context) {
        return new zztf(context, new zzaaw());
    }
}
