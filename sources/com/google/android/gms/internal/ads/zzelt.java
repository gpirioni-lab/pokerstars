package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.client.zze;

final class zzelt implements zzfya {
    final /* synthetic */ zzelm zza;
    final /* synthetic */ zzfhr zzb;
    final /* synthetic */ zzfhg zzc;
    final /* synthetic */ zzdgm zzd;
    final /* synthetic */ zzelu zze;

    zzelt(zzelu zzelu, zzelm zzelm, zzfhr zzfhr, zzfhg zzfhg, zzdgm zzdgm) {
        this.zze = zzelu;
        this.zza = zzelm;
        this.zzb = zzfhr;
        this.zzc = zzfhg;
        this.zzd = zzdgm;
    }

    public final void zza(Throwable th2) {
        zzfhr zzfhr;
        zze zza2 = this.zzd.zza().zza(th2);
        this.zzd.zzb().zzbF(zza2);
        this.zze.zzb.zzB().execute(new zzels(this, zza2));
        zzfcv.zzb(zza2.zza, th2, "NativeAdLoader.onFailure");
        this.zza.zza();
        if (!((Boolean) zzbdd.zzc.zze()).booleanValue() || (zzfhr = this.zzb) == null) {
            zzfhu zze2 = this.zze.zze;
            zzfhg zzfhg = this.zzc;
            zzfhg.zza(zza2);
            zzfhg.zzg(th2);
            zzfhg.zzf(false);
            zze2.zzb(zzfhg.zzl());
            return;
        }
        zzfhr.zzc(zza2);
        zzfhg zzfhg2 = this.zzc;
        zzfhg2.zzg(th2);
        zzfhg2.zzf(false);
        zzfhr.zza(zzfhg2);
        zzfhr.zzg();
    }

    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        zzfhr zzfhr;
        zzcse zzcse = (zzcse) obj;
        synchronized (this.zze) {
            zzcse.zzn().zza(this.zze.zzd.zzd());
            this.zza.zzb(zzcse);
            this.zze.zzb.zzB().execute(new zzelr(this));
            if (!((Boolean) zzbdd.zzc.zze()).booleanValue() || (zzfhr = this.zzb) == null) {
                zzfhu zze2 = this.zze.zze;
                zzfhg zzfhg = this.zzc;
                zzfhg.zzb(zzcse.zzp().zzb);
                zzfhg.zzd(zzcse.zzl().zzg());
                zzfhg.zzf(true);
                zze2.zzb(zzfhg.zzl());
            } else {
                zzfhr.zzf(zzcse.zzp().zzb);
                zzfhr.zze(zzcse.zzl().zzg());
                zzfhg zzfhg2 = this.zzc;
                zzfhg2.zzf(true);
                zzfhr.zza(zzfhg2);
                zzfhr.zzg();
            }
        }
    }
}
