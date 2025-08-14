package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.client.zze;
import java.util.concurrent.Executor;

final class zzfao implements zzfya {
    final /* synthetic */ zzelm zza;
    final /* synthetic */ zzfhr zzb;
    final /* synthetic */ zzfhg zzc;
    final /* synthetic */ zzfaq zzd;
    final /* synthetic */ zzfar zze;

    zzfao(zzfar zzfar, zzelm zzelm, zzfhr zzfhr, zzfhg zzfhg, zzfaq zzfaq) {
        this.zze = zzfar;
        this.zza = zzelm;
        this.zzb = zzfhr;
        this.zzc = zzfhg;
        this.zzd = zzfaq;
    }

    public final void zza(Throwable th2) {
        zze zze2;
        zzfhr zzfhr;
        zzdnv zzdnv = (zzdnv) this.zze.zze.zzd();
        if (zzdnv == null) {
            zze2 = zzfdb.zzb(th2, (zzeds) null);
        } else {
            zze2 = zzdnv.zzb().zza(th2);
        }
        synchronized (this.zze) {
            if (zzdnv != null) {
                zzdnv.zza().zzbF(zze2);
                this.zze.zzb.execute(new zzfan(this, zze2));
            } else {
                this.zze.zzd.zzbF(zze2);
                this.zze.zzk(this.zzd).zze().zzb().zzc().zzh();
            }
            zzfcv.zzb(zze2.zza, th2, "RewardedAdLoader.onFailure");
            this.zza.zza();
            if (!((Boolean) zzbdd.zzc.zze()).booleanValue() || (zzfhr = this.zzb) == null) {
                zzfhu zzg = this.zze.zzg;
                zzfhg zzfhg = this.zzc;
                zzfhg.zza(zze2);
                zzfhg.zzg(th2);
                zzfhg.zzf(false);
                zzg.zzb(zzfhg.zzl());
            } else {
                zzfhr.zzc(zze2);
                zzfhg zzfhg2 = this.zzc;
                zzfhg2.zzg(th2);
                zzfhg2.zzf(false);
                zzfhr.zza(zzfhg2);
                zzfhr.zzg();
            }
        }
    }

    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        zzfhr zzfhr;
        zzdnq zzdnq = (zzdnq) obj;
        synchronized (this.zze) {
            zzdnq.zzn().zzd(this.zze.zzd);
            this.zza.zzb(zzdnq);
            zzfar zzfar = this.zze;
            Executor zzh = zzfar.zzb;
            zzfah zzf = zzfar.zzd;
            zzf.getClass();
            zzh.execute(new zzfam(zzf));
            this.zze.zzd.onAdMetadataChanged();
            if (!((Boolean) zzbdd.zzc.zze()).booleanValue() || (zzfhr = this.zzb) == null) {
                zzfhu zzg = this.zze.zzg;
                zzfhg zzfhg = this.zzc;
                zzfhg.zzb(zzdnq.zzp().zzb);
                zzfhg.zzd(zzdnq.zzl().zzg());
                zzfhg.zzf(true);
                zzg.zzb(zzfhg.zzl());
            } else {
                zzfhr.zzf(zzdnq.zzp().zzb);
                zzfhr.zze(zzdnq.zzl().zzg());
                zzfhg zzfhg2 = this.zzc;
                zzfhg2.zzf(true);
                zzfhr.zza(zzfhg2);
                zzfhr.zzg();
            }
        }
    }
}
