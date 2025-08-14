package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.client.zzcb;
import com.google.android.gms.ads.internal.client.zze;
import com.google.android.gms.ads.internal.client.zzl;
import com.google.android.gms.ads.internal.util.zzs;
import com.google.android.gms.ads.internal.zzt;
import java.util.concurrent.ScheduledExecutorService;

public final class zzelu implements zzeln {
    private final zzfby zza;
    /* access modifiers changed from: private */
    public final zzchd zzb;
    private final Context zzc;
    /* access modifiers changed from: private */
    public final zzelk zzd;
    /* access modifiers changed from: private */
    public final zzfhu zze;
    @Nullable
    private zzcss zzf;

    public zzelu(zzchd zzchd, Context context, zzelk zzelk, zzfby zzfby) {
        this.zzb = zzchd;
        this.zzc = context;
        this.zzd = zzelk;
        this.zza = zzfby;
        this.zze = zzchd.zzz();
        zzfby.zzu(zzelk.zzd());
    }

    public final boolean zza() {
        zzcss zzcss = this.zzf;
        return zzcss != null && zzcss.zzf();
    }

    public final boolean zzb(zzl zzl, String str, zzell zzell, zzelm zzelm) throws RemoteException {
        zzfhr zzfhr;
        zzt.zzp();
        if (zzs.zzE(this.zzc) && zzl.zzs == null) {
            zzcaa.zzg("Failed to load the ad because app ID is missing.");
            this.zzb.zzB().execute(new zzelp(this));
            return false;
        } else if (str == null) {
            zzcaa.zzg("Ad unit ID should not be null for NativeAdLoader.");
            this.zzb.zzB().execute(new zzelq(this));
            return false;
        } else {
            zzfcv.zza(this.zzc, zzl.zzf);
            if (((Boolean) zzba.zzc().zzb(zzbbr.zziz)).booleanValue() && zzl.zzf) {
                this.zzb.zzk().zzn(true);
            }
            int i10 = ((zzelo) zzell).zza;
            zzfby zzfby = this.zza;
            zzfby.zzE(zzl);
            zzfby.zzz(i10);
            zzfca zzG = zzfby.zzG();
            zzfhg zzb2 = zzfhf.zzb(this.zzc, zzfhq.zzf(zzG), 8, zzl);
            zzcb zzcb = zzG.zzn;
            if (zzcb != null) {
                this.zzd.zzd().zzm(zzcb);
            }
            zzdgl zzh = this.zzb.zzh();
            zzcvq zzcvq = new zzcvq();
            zzcvq.zze(this.zzc);
            zzcvq.zzi(zzG);
            zzh.zzf(zzcvq.zzj());
            zzdbt zzdbt = new zzdbt();
            zzdbt.zzk(this.zzd.zzd(), this.zzb.zzB());
            zzh.zze(zzdbt.zzn());
            zzh.zzd(this.zzd.zzc());
            zzh.zzc(new zzcpz((ViewGroup) null));
            zzdgm zzg = zzh.zzg();
            if (((Boolean) zzbdd.zzc.zze()).booleanValue()) {
                zzfhr zzf2 = zzg.zzf();
                zzf2.zzh(8);
                zzf2.zzb(zzl.zzp);
                zzfhr = zzf2;
            } else {
                zzfhr = null;
            }
            this.zzb.zzx().zzc(1);
            zzfyo zzfyo = zzcan.zza;
            zzgzb.zzb(zzfyo);
            ScheduledExecutorService zzC = this.zzb.zzC();
            zzctl zza2 = zzg.zza();
            zzcss zzcss = new zzcss(zzfyo, zzC, zza2.zzi(zza2.zzj()));
            this.zzf = zzcss;
            zzcss.zze(new zzelt(this, zzelm, zzfhr, zzb2, zzg));
            return true;
        }
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzf() {
        this.zzd.zza().zzbF(zzfdb.zzd(4, (String) null, (zze) null));
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzg() {
        this.zzd.zza().zzbF(zzfdb.zzd(6, (String) null, (zze) null));
    }
}
