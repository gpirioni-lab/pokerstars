package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.client.zze;

final class zzezg implements zzfya {
    final /* synthetic */ zzelm zza;
    final /* synthetic */ zzfhr zzb;
    final /* synthetic */ zzfhg zzc;
    final /* synthetic */ zzdfq zzd;
    final /* synthetic */ zzezh zze;

    zzezg(zzezh zzezh, zzelm zzelm, zzfhr zzfhr, zzfhg zzfhg, zzdfq zzdfq) {
        this.zze = zzezh;
        this.zza = zzelm;
        this.zzb = zzfhr;
        this.zzc = zzfhg;
        this.zzd = zzdfq;
    }

    public final void zza(Throwable th2) {
        zzfhr zzfhr;
        zze zza2 = this.zzd.zza().zza(th2);
        synchronized (this.zze) {
            this.zze.zzi = null;
            this.zzd.zzb().zzbF(zza2);
            if (((Boolean) zzba.zzc().zzb(zzbbr.zzhQ)).booleanValue()) {
                this.zze.zzb.execute(new zzeze(this, zza2));
                this.zze.zzb.execute(new zzezf(this, zza2));
            }
            zzfcv.zzb(zza2.zza, th2, "InterstitialAdLoader.onFailure");
            this.zza.zza();
            if (!((Boolean) zzbdd.zzc.zze()).booleanValue() || (zzfhr = this.zzb) == null) {
                zzfhu zze2 = this.zze.zzg;
                zzfhg zzfhg = this.zzc;
                zzfhg.zza(zza2);
                zzfhg.zzg(th2);
                zzfhg.zzf(false);
                zze2.zzb(zzfhg.zzl());
            } else {
                zzfhr.zzc(zza2);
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
        zzdep zzdep = (zzdep) obj;
        synchronized (this.zze) {
            this.zze.zzi = null;
            zzbbj zzbbj = zzbbr.zzhQ;
            if (((Boolean) zzba.zzc().zzb(zzbbj)).booleanValue()) {
                zzdan zzn = zzdep.zzn();
                zzn.zza(this.zze.zzd);
                zzn.zzd(this.zze.zze);
            }
            this.zza.zzb(zzdep);
            if (((Boolean) zzba.zzc().zzb(zzbbj)).booleanValue()) {
                this.zze.zzb.execute(new zzezc(this));
                this.zze.zzb.execute(new zzezd(this));
            }
            if (!((Boolean) zzbdd.zzc.zze()).booleanValue() || (zzfhr = this.zzb) == null) {
                zzfhu zze2 = this.zze.zzg;
                zzfhg zzfhg = this.zzc;
                zzfhg.zzb(zzdep.zzp().zzb);
                zzfhg.zzd(zzdep.zzl().zzg());
                zzfhg.zzf(true);
                zze2.zzb(zzfhg.zzl());
            } else {
                zzfhr.zzf(zzdep.zzp().zzb);
                zzfhr.zze(zzdep.zzl().zzg());
                zzfhg zzfhg2 = this.zzc;
                zzfhg2.zzf(true);
                zzfhr.zza(zzfhg2);
                zzfhr.zzg();
            }
        }
    }
}
