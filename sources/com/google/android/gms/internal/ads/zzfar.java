package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.client.zze;
import com.google.android.gms.ads.internal.client.zzl;
import com.google.android.gms.ads.internal.client.zzq;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;

public final class zzfar implements zzeln {
    private final Context zza;
    /* access modifiers changed from: private */
    public final Executor zzb;
    private final zzchd zzc;
    /* access modifiers changed from: private */
    public final zzfah zzd;
    /* access modifiers changed from: private */
    public final zzeyv zze;
    private final zzfbs zzf;
    /* access modifiers changed from: private */
    public final zzfhu zzg;
    private final zzfby zzh;
    private ListenableFuture zzi;

    public zzfar(Context context, Executor executor, zzchd zzchd, zzeyv zzeyv, zzfah zzfah, zzfby zzfby, zzfbs zzfbs) {
        this.zza = context;
        this.zzb = executor;
        this.zzc = zzchd;
        this.zze = zzeyv;
        this.zzd = zzfah;
        this.zzh = zzfby;
        this.zzf = zzfbs;
        this.zzg = zzchd.zzz();
    }

    /* access modifiers changed from: private */
    public final zzdnu zzk(zzeyt zzeyt) {
        zzdnu zzi2 = this.zzc.zzi();
        zzcvq zzcvq = new zzcvq();
        zzcvq.zze(this.zza);
        zzcvq.zzi(((zzfaq) zzeyt).zza);
        zzcvq.zzh(this.zzf);
        zzi2.zzd(zzcvq.zzj());
        zzi2.zzc(new zzdbt().zzn());
        return zzi2;
    }

    public final boolean zza() {
        throw null;
    }

    public final boolean zzb(zzl zzl, String str, zzell zzell, zzelm zzelm) throws RemoteException {
        zzfhr zzfhr;
        zzbvk zzbvk = new zzbvk(zzl, str);
        if (zzbvk.zzb == null) {
            zzcaa.zzg("Ad unit ID should not be null for rewarded video ad.");
            this.zzb.execute(new zzfak(this));
        } else {
            ListenableFuture listenableFuture = this.zzi;
            if (listenableFuture == null || listenableFuture.isDone()) {
                if (((Boolean) zzbdd.zzc.zze()).booleanValue()) {
                    zzeyv zzeyv = this.zze;
                    if (zzeyv.zzd() != null) {
                        zzfhr zzh2 = ((zzdnv) zzeyv.zzd()).zzh();
                        zzh2.zzh(5);
                        zzh2.zzb(zzbvk.zza.zzp);
                        zzfhr = zzh2;
                        zzfcv.zza(this.zza, zzbvk.zza.zzf);
                        if (((Boolean) zzba.zzc().zzb(zzbbr.zziz)).booleanValue() && zzbvk.zza.zzf) {
                            this.zzc.zzk().zzn(true);
                        }
                        zzfby zzfby = this.zzh;
                        zzfby.zzs(zzbvk.zzb);
                        zzfby.zzr(zzq.zzd());
                        zzfby.zzE(zzbvk.zza);
                        zzfca zzG = zzfby.zzG();
                        zzfhg zzb2 = zzfhf.zzb(this.zza, zzfhq.zzf(zzG), 5, zzbvk.zza);
                        zzfaq zzfaq = new zzfaq((zzfap) null);
                        zzfaq.zza = zzG;
                        ListenableFuture zzc2 = this.zze.zzc(new zzeyw(zzfaq, (zzbun) null), new zzfal(this), (Object) null);
                        this.zzi = zzc2;
                        zzfye.zzr(zzc2, new zzfao(this, zzelm, zzfhr, zzb2, zzfaq), this.zzb);
                        return true;
                    }
                }
                zzfhr = null;
                zzfcv.zza(this.zza, zzbvk.zza.zzf);
                this.zzc.zzk().zzn(true);
                zzfby zzfby2 = this.zzh;
                zzfby2.zzs(zzbvk.zzb);
                zzfby2.zzr(zzq.zzd());
                zzfby2.zzE(zzbvk.zza);
                zzfca zzG2 = zzfby2.zzG();
                zzfhg zzb22 = zzfhf.zzb(this.zza, zzfhq.zzf(zzG2), 5, zzbvk.zza);
                zzfaq zzfaq2 = new zzfaq((zzfap) null);
                zzfaq2.zza = zzG2;
                ListenableFuture zzc22 = this.zze.zzc(new zzeyw(zzfaq2, (zzbun) null), new zzfal(this), (Object) null);
                this.zzi = zzc22;
                zzfye.zzr(zzc22, new zzfao(this, zzelm, zzfhr, zzb22, zzfaq2), this.zzb);
                return true;
            }
        }
        return false;
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzi() {
        this.zzd.zzbF(zzfdb.zzd(6, (String) null, (zze) null));
    }

    /* access modifiers changed from: package-private */
    public final void zzj(int i10) {
        this.zzh.zzo().zza(i10);
    }
}
