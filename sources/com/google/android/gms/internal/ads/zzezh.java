package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.client.zze;
import com.google.android.gms.ads.internal.client.zzl;
import com.google.android.gms.ads.internal.client.zzq;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;

public final class zzezh implements zzeln {
    private final Context zza;
    /* access modifiers changed from: private */
    public final Executor zzb;
    private final zzchd zzc;
    /* access modifiers changed from: private */
    public final zzekx zzd;
    /* access modifiers changed from: private */
    public final zzfah zze;
    @Nullable
    private zzbcp zzf;
    /* access modifiers changed from: private */
    public final zzfhu zzg;
    private final zzfby zzh;
    /* access modifiers changed from: private */
    public ListenableFuture zzi;

    public zzezh(Context context, Executor executor, zzchd zzchd, zzekx zzekx, zzfah zzfah, zzfby zzfby) {
        this.zza = context;
        this.zzb = executor;
        this.zzc = zzchd;
        this.zzd = zzekx;
        this.zzh = zzfby;
        this.zze = zzfah;
        this.zzg = zzchd.zzz();
    }

    public final boolean zza() {
        ListenableFuture listenableFuture = this.zzi;
        return listenableFuture != null && !listenableFuture.isDone();
    }

    public final boolean zzb(zzl zzl, String str, zzell zzell, zzelm zzelm) {
        zzdfq zzf2;
        zzfhr zzfhr;
        if (str == null) {
            zzcaa.zzg("Ad unit ID should not be null for interstitial ad.");
            this.zzb.execute(new zzezb(this));
            return false;
        } else if (zza()) {
            return false;
        } else {
            if (((Boolean) zzba.zzc().zzb(zzbbr.zziz)).booleanValue() && zzl.zzf) {
                this.zzc.zzk().zzn(true);
            }
            zzq zzq = ((zzeza) zzell).zza;
            zzfby zzfby = this.zzh;
            zzfby.zzs(str);
            zzfby.zzr(zzq);
            zzfby.zzE(zzl);
            zzfca zzG = zzfby.zzG();
            zzfhg zzb2 = zzfhf.zzb(this.zza, zzfhq.zzf(zzG), 4, zzl);
            if (((Boolean) zzba.zzc().zzb(zzbbr.zzhQ)).booleanValue()) {
                zzdfp zzg2 = this.zzc.zzg();
                zzcvq zzcvq = new zzcvq();
                zzcvq.zze(this.zza);
                zzcvq.zzi(zzG);
                zzg2.zze(zzcvq.zzj());
                zzdbt zzdbt = new zzdbt();
                zzdbt.zzj(this.zzd, this.zzb);
                zzdbt.zzk(this.zzd, this.zzb);
                zzg2.zzd(zzdbt.zzn());
                zzg2.zzc(new zzejg(this.zzf));
                zzf2 = zzg2.zzf();
            } else {
                zzdbt zzdbt2 = new zzdbt();
                zzfah zzfah = this.zze;
                if (zzfah != null) {
                    zzdbt2.zze(zzfah, this.zzb);
                    zzdbt2.zzf(this.zze, this.zzb);
                    zzdbt2.zzb(this.zze, this.zzb);
                }
                zzdfp zzg3 = this.zzc.zzg();
                zzcvq zzcvq2 = new zzcvq();
                zzcvq2.zze(this.zza);
                zzcvq2.zzi(zzG);
                zzg3.zze(zzcvq2.zzj());
                zzdbt2.zzj(this.zzd, this.zzb);
                zzdbt2.zze(this.zzd, this.zzb);
                zzdbt2.zzf(this.zzd, this.zzb);
                zzdbt2.zzb(this.zzd, this.zzb);
                zzdbt2.zza(this.zzd, this.zzb);
                zzdbt2.zzl(this.zzd, this.zzb);
                zzdbt2.zzk(this.zzd, this.zzb);
                zzdbt2.zzi(this.zzd, this.zzb);
                zzdbt2.zzc(this.zzd, this.zzb);
                zzg3.zzd(zzdbt2.zzn());
                zzg3.zzc(new zzejg(this.zzf));
                zzf2 = zzg3.zzf();
            }
            zzdfq zzdfq = zzf2;
            if (((Boolean) zzbdd.zzc.zze()).booleanValue()) {
                zzfhr zzf3 = zzdfq.zzf();
                zzf3.zzh(4);
                zzf3.zzb(zzl.zzp);
                zzfhr = zzf3;
            } else {
                zzfhr = null;
            }
            zzctl zza2 = zzdfq.zza();
            ListenableFuture zzi2 = zza2.zzi(zza2.zzj());
            this.zzi = zzi2;
            zzfye.zzr(zzi2, new zzezg(this, zzelm, zzfhr, zzb2, zzdfq), this.zzb);
            return true;
        }
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzh() {
        this.zzd.zzbF(zzfdb.zzd(6, (String) null, (zze) null));
    }

    public final void zzi(zzbcp zzbcp) {
        this.zzf = zzbcp;
    }
}
