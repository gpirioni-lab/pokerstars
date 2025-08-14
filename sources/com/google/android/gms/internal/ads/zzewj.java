package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.client.zze;

final class zzewj implements zzfya {
    final /* synthetic */ zzelm zza;
    final /* synthetic */ zzfhr zzb;
    final /* synthetic */ zzfhg zzc;
    final /* synthetic */ zzewl zzd;
    final /* synthetic */ zzewm zze;

    zzewj(zzewm zzewm, zzelm zzelm, zzfhr zzfhr, zzfhg zzfhg, zzewl zzewl) {
        this.zze = zzewm;
        this.zza = zzelm;
        this.zzb = zzfhr;
        this.zzc = zzfhg;
        this.zzd = zzewl;
    }

    /* JADX WARNING: type inference failed for: r0v17, types: [java.lang.Object, com.google.android.gms.internal.ads.zzcvp] */
    public final void zza(Throwable th2) {
        zze zze2;
        zzfhr zzfhr;
        zzcpm zzcpm = (zzcpm) this.zze.zze.zzd();
        if (zzcpm == null) {
            zze2 = zzfdb.zzb(th2, (zzeds) null);
        } else {
            zze2 = zzcpm.zzb().zza(th2);
        }
        synchronized (this.zze) {
            this.zze.zzj = null;
            if (zzcpm != null) {
                zzcpm.zzc().zzbF(zze2);
                if (((Boolean) zzba.zzc().zzb(zzbbr.zzhP)).booleanValue()) {
                    this.zze.zzc.execute(new zzewi(this, zze2));
                }
            } else {
                this.zze.zzd.zzbF(zze2);
                this.zze.zzm(this.zzd).zzh().zzb().zzc().zzh();
            }
            zzfcv.zzb(zze2.zza, th2, "AppOpenAdLoader.onFailure");
            this.zza.zza();
            if (!((Boolean) zzbdd.zzc.zze()).booleanValue() || (zzfhr = this.zzb) == null) {
                zzfhu zzh = this.zze.zzh;
                zzfhg zzfhg = this.zzc;
                zzfhg.zza(zze2);
                zzfhg.zzg(th2);
                zzfhg.zzf(false);
                zzh.zzb(zzfhg.zzl());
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
        zzcse zzcse = (zzcse) obj;
        synchronized (this.zze) {
            this.zze.zzj = null;
            if (((Boolean) zzba.zzc().zzb(zzbbr.zzhP)).booleanValue()) {
                zzcse.zzn().zzb(this.zze.zzd);
            }
            this.zza.zzb(zzcse);
            if (!((Boolean) zzbdd.zzc.zze()).booleanValue() || (zzfhr = this.zzb) == null) {
                zzfhu zzh = this.zze.zzh;
                zzfhg zzfhg = this.zzc;
                zzfhg.zzb(zzcse.zzp().zzb);
                zzfhg.zzd(zzcse.zzl().zzg());
                zzfhg.zzf(true);
                zzh.zzb(zzfhg.zzl());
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
