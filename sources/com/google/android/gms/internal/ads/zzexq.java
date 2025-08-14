package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.client.zzbe;
import com.google.android.gms.ads.internal.client.zzbh;
import com.google.android.gms.ads.internal.client.zze;
import com.google.android.gms.ads.internal.client.zzl;
import com.google.android.gms.ads.internal.client.zzq;
import com.google.android.gms.ads.internal.util.zzs;
import com.google.android.gms.ads.internal.zzt;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;

public final class zzexq implements zzeln {
    private final Context zza;
    /* access modifiers changed from: private */
    public final Executor zzb;
    private final zzchd zzc;
    /* access modifiers changed from: private */
    public final zzekx zzd;
    /* access modifiers changed from: private */
    public final zzelb zze;
    /* access modifiers changed from: private */
    public final ViewGroup zzf;
    @Nullable
    private zzbcp zzg;
    /* access modifiers changed from: private */
    public final zzcyx zzh;
    /* access modifiers changed from: private */
    public final zzfhu zzi;
    /* access modifiers changed from: private */
    public final zzdbe zzj;
    private final zzfby zzk;
    /* access modifiers changed from: private */
    public ListenableFuture zzl;

    public zzexq(Context context, Executor executor, zzq zzq, zzchd zzchd, zzekx zzekx, zzelb zzelb, zzfby zzfby, zzdbe zzdbe) {
        this.zza = context;
        this.zzb = executor;
        this.zzc = zzchd;
        this.zzd = zzekx;
        this.zze = zzelb;
        this.zzk = zzfby;
        this.zzh = zzchd.zzf();
        this.zzi = zzchd.zzz();
        this.zzf = new FrameLayout(context);
        this.zzj = zzdbe;
        zzfby.zzr(zzq);
    }

    public final boolean zza() {
        ListenableFuture listenableFuture = this.zzl;
        return listenableFuture != null && !listenableFuture.isDone();
    }

    public final boolean zzb(zzl zzl2, String str, @Nullable zzell zzell, zzelm zzelm) throws RemoteException {
        zzcqz zzcqz;
        zzfhr zzfhr;
        if (str == null) {
            zzcaa.zzg("Ad unit ID should not be null for banner ad.");
            this.zzb.execute(new zzexm(this));
            return false;
        } else if (zza()) {
            return false;
        } else {
            if (((Boolean) zzba.zzc().zzb(zzbbr.zziz)).booleanValue() && zzl2.zzf) {
                this.zzc.zzk().zzn(true);
            }
            zzfby zzfby = this.zzk;
            zzfby.zzs(str);
            zzfby.zzE(zzl2);
            zzfca zzG = zzfby.zzG();
            zzfhg zzb2 = zzfhf.zzb(this.zza, zzfhq.zzf(zzG), 3, zzl2);
            if (!((Boolean) zzbdp.zze.zze()).booleanValue() || !this.zzk.zzg().zzk) {
                if (((Boolean) zzba.zzc().zzb(zzbbr.zzhO)).booleanValue()) {
                    zzcqy zze2 = this.zzc.zze();
                    zzcvq zzcvq = new zzcvq();
                    zzcvq.zze(this.zza);
                    zzcvq.zzi(zzG);
                    zze2.zzi(zzcvq.zzj());
                    zzdbt zzdbt = new zzdbt();
                    zzdbt.zzj(this.zzd, this.zzb);
                    zzdbt.zzk(this.zzd, this.zzb);
                    zze2.zzf(zzdbt.zzn());
                    zze2.zze(new zzejg(this.zzg));
                    zze2.zzd(new zzdgh(zzdin.zza, (zzbh) null));
                    zze2.zzg(new zzcrw(this.zzh, this.zzj));
                    zze2.zzc(new zzcpz(this.zzf));
                    zzcqz = zze2.zzk();
                } else {
                    zzcqy zze3 = this.zzc.zze();
                    zzcvq zzcvq2 = new zzcvq();
                    zzcvq2.zze(this.zza);
                    zzcvq2.zzi(zzG);
                    zze3.zzi(zzcvq2.zzj());
                    zzdbt zzdbt2 = new zzdbt();
                    zzdbt2.zzj(this.zzd, this.zzb);
                    zzdbt2.zza(this.zzd, this.zzb);
                    zzdbt2.zza(this.zze, this.zzb);
                    zzdbt2.zzl(this.zzd, this.zzb);
                    zzdbt2.zzd(this.zzd, this.zzb);
                    zzdbt2.zze(this.zzd, this.zzb);
                    zzdbt2.zzf(this.zzd, this.zzb);
                    zzdbt2.zzb(this.zzd, this.zzb);
                    zzdbt2.zzk(this.zzd, this.zzb);
                    zzdbt2.zzi(this.zzd, this.zzb);
                    zze3.zzf(zzdbt2.zzn());
                    zze3.zze(new zzejg(this.zzg));
                    zze3.zzd(new zzdgh(zzdin.zza, (zzbh) null));
                    zze3.zzg(new zzcrw(this.zzh, this.zzj));
                    zze3.zzc(new zzcpz(this.zzf));
                    zzcqz = zze3.zzk();
                }
                zzcqz zzcqz2 = zzcqz;
                if (((Boolean) zzbdd.zzc.zze()).booleanValue()) {
                    zzfhr zzj2 = zzcqz2.zzj();
                    zzj2.zzh(3);
                    zzj2.zzb(zzl2.zzp);
                    zzfhr = zzj2;
                } else {
                    zzfhr = null;
                }
                zzctl zzd2 = zzcqz2.zzd();
                ListenableFuture zzi2 = zzd2.zzi(zzd2.zzj());
                this.zzl = zzi2;
                zzfye.zzr(zzi2, new zzexp(this, zzelm, zzfhr, zzb2, zzcqz2), this.zzb);
                return true;
            }
            zzekx zzekx = this.zzd;
            if (zzekx != null) {
                zzekx.zzbF(zzfdb.zzd(7, (String) null, (zze) null));
            }
            return false;
        }
    }

    public final ViewGroup zzd() {
        return this.zzf;
    }

    public final zzfby zzi() {
        return this.zzk;
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzm() {
        this.zzd.zzbF(zzfdb.zzd(6, (String) null, (zze) null));
    }

    public final void zzn() {
        this.zzh.zzd(this.zzj.zzc());
    }

    public final void zzo(zzbe zzbe) {
        this.zze.zza(zzbe);
    }

    public final void zzp(zzcyy zzcyy) {
        this.zzh.zzo(zzcyy, this.zzb);
    }

    public final void zzq(zzbcp zzbcp) {
        this.zzg = zzbcp;
    }

    public final boolean zzr() {
        ViewParent parent = this.zzf.getParent();
        if (!(parent instanceof View)) {
            return false;
        }
        View view = (View) parent;
        zzt.zzp();
        return zzs.zzT(view, view.getContext());
    }
}
