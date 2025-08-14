package com.google.android.gms.internal.ads;

import android.view.ViewGroup;
import android.view.ViewParent;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.client.zze;
import java.util.concurrent.Executor;

final class zzexp implements zzfya {
    final /* synthetic */ zzelm zza;
    final /* synthetic */ zzfhr zzb;
    final /* synthetic */ zzfhg zzc;
    final /* synthetic */ zzcqz zzd;
    final /* synthetic */ zzexq zze;

    zzexp(zzexq zzexq, zzelm zzelm, zzfhr zzfhr, zzfhg zzfhg, zzcqz zzcqz) {
        this.zze = zzexq;
        this.zza = zzelm;
        this.zzb = zzfhr;
        this.zzc = zzfhg;
        this.zzd = zzcqz;
    }

    public final void zza(Throwable th2) {
        zzfhr zzfhr;
        zze zza2 = this.zzd.zzd().zza(th2);
        synchronized (this.zze) {
            this.zze.zzl = null;
            this.zzd.zzf().zzbF(zza2);
            if (((Boolean) zzba.zzc().zzb(zzbbr.zzhO)).booleanValue()) {
                this.zze.zzb.execute(new zzexo(this, zza2));
            }
            zzexq zzexq = this.zze;
            zzexq.zzh.zzd(zzexq.zzj.zzc());
            zzfcv.zzb(zza2.zza, th2, "BannerAdLoader.onFailure");
            this.zza.zza();
            if (!((Boolean) zzbdd.zzc.zze()).booleanValue() || (zzfhr = this.zzb) == null) {
                zzfhu zzj = this.zze.zzi;
                zzfhg zzfhg = this.zzc;
                zzfhg.zza(zza2);
                zzfhg.zzg(th2);
                zzfhg.zzf(false);
                zzj.zzb(zzfhg.zzl());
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
        zzcqc zzcqc = (zzcqc) obj;
        synchronized (this.zze) {
            this.zze.zzl = null;
            this.zze.zzf.removeAllViews();
            if (zzcqc.zzc() != null) {
                ViewParent parent = zzcqc.zzc().getParent();
                if (parent instanceof ViewGroup) {
                    String str = "";
                    if (zzcqc.zzl() != null) {
                        str = zzcqc.zzl().zzg();
                    }
                    zzcaa.zzj("Banner view provided from " + str + " already has a parent view. Removing its old parent.");
                    ((ViewGroup) parent).removeView(zzcqc.zzc());
                }
            }
            zzbbj zzbbj = zzbbr.zzhO;
            if (((Boolean) zzba.zzc().zzb(zzbbj)).booleanValue()) {
                zzdan zzn = zzcqc.zzn();
                zzn.zza(this.zze.zzd);
                zzn.zzc(this.zze.zze);
            }
            this.zze.zzf.addView(zzcqc.zzc());
            this.zza.zzb(zzcqc);
            if (((Boolean) zzba.zzc().zzb(zzbbj)).booleanValue()) {
                zzexq zzexq = this.zze;
                Executor zzk = zzexq.zzb;
                zzekx zzg = zzexq.zzd;
                zzg.getClass();
                zzk.execute(new zzexn(zzg));
            }
            this.zze.zzh.zzd(zzcqc.zza());
            if (!((Boolean) zzbdd.zzc.zze()).booleanValue() || (zzfhr = this.zzb) == null) {
                zzfhu zzj = this.zze.zzi;
                zzfhg zzfhg = this.zzc;
                zzfhg.zzb(zzcqc.zzp().zzb);
                zzfhg.zzd(zzcqc.zzl().zzg());
                zzfhg.zzf(true);
                zzj.zzb(zzfhg.zzl());
            } else {
                zzfhr.zzf(zzcqc.zzp().zzb);
                zzfhr.zze(zzcqc.zzl().zzg());
                zzfhg zzfhg2 = this.zzc;
                zzfhg2.zzf(true);
                zzfhr.zza(zzfhg2);
                zzfhr.zzg();
            }
        }
    }
}
