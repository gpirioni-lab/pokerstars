package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.client.zze;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeoutException;

final class zzehb implements zzfya {
    final /* synthetic */ long zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ zzfbe zzc;
    final /* synthetic */ zzfbi zzd;
    final /* synthetic */ zzfig zze;
    final /* synthetic */ zzfbr zzf;
    final /* synthetic */ zzehc zzg;

    zzehb(zzehc zzehc, long j10, String str, zzfbe zzfbe, zzfbi zzfbi, zzfig zzfig, zzfbr zzfbr) {
        this.zzg = zzehc;
        this.zza = j10;
        this.zzb = str;
        this.zzc = zzfbe;
        this.zzd = zzfbi;
        this.zze = zzfig;
        this.zzf = zzfbr;
    }

    public final void zza(Throwable th2) {
        Integer num;
        zze zze2;
        zzedr zzedr;
        zze zzb2;
        long elapsedRealtime = this.zzg.zza.elapsedRealtime() - this.zza;
        int i10 = 6;
        if (th2 instanceof TimeoutException) {
            num = null;
            i10 = 2;
        } else if (th2 instanceof zzegp) {
            num = null;
            i10 = 3;
        } else if (th2 instanceof CancellationException) {
            num = null;
            i10 = 4;
        } else if (th2 instanceof zzfcf) {
            num = null;
            i10 = 5;
        } else {
            if (th2 instanceof zzdve) {
                if (zzfdb.zza(th2).zza == 3) {
                    i10 = 1;
                }
                if (((Boolean) zzba.zzc().zzb(zzbbr.zzbz)).booleanValue() && (th2 instanceof zzedr) && (zzb2 = ((zzedr) th2).zzb()) != null) {
                    num = Integer.valueOf(zzb2.zza);
                }
            }
            num = null;
        }
        zzehc.zzg(this.zzg, this.zzb, i10, elapsedRealtime, this.zzc.zzag, num);
        zzehc zzehc = this.zzg;
        if (zzehc.zze) {
            zzehd zzb3 = zzehc.zzb;
            zzfbi zzfbi = this.zzd;
            zzfbe zzfbe = this.zzc;
            if (th2 instanceof zzedr) {
                zzedr = (zzedr) th2;
            } else {
                zzedr = null;
            }
            zzb3.zza(zzfbi, zzfbe, i10, zzedr, elapsedRealtime);
        }
        if (((Boolean) zzba.zzc().zzb(zzbbr.zzhY)).booleanValue()) {
            zzfik zzc2 = this.zzg.zzc;
            zzfig zzfig = this.zze;
            zzfbr zzfbr = this.zzf;
            zzfbe zzfbe2 = this.zzc;
            zzc2.zzd(zzfig.zzc(zzfbr, zzfbe2, zzfbe2.zzo));
        }
        zze zza2 = zzfdb.zza(th2);
        int i11 = zza2.zza;
        if ((i11 == 3 || i11 == 0) && (zze2 = zza2.zzd) != null && !zze2.zzc.equals(MobileAds.ERROR_DOMAIN)) {
            zza2 = zzfdb.zza(new zzedr(13, zza2.zzd));
        }
        this.zzg.zzf.zze(this.zzc, elapsedRealtime, zza2);
    }

    public final void zzb(Object obj) {
        long elapsedRealtime = this.zzg.zza.elapsedRealtime() - this.zza;
        zzehc.zzg(this.zzg, this.zzb, 0, elapsedRealtime, this.zzc.zzag, (Integer) null);
        zzehc zzehc = this.zzg;
        if (zzehc.zze) {
            zzehc.zzb.zza(this.zzd, this.zzc, 0, (zzedr) null, elapsedRealtime);
        }
        this.zzg.zzf.zzf(this.zzc, elapsedRealtime, (zze) null);
    }
}
