package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.client.zza;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.client.zze;
import com.google.android.gms.ads.internal.zzt;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

public final class zzcon implements zzcwi, zzcxw, zzcxc, zza, zzcwy {
    /* access modifiers changed from: private */
    public final Context zza;
    private final Executor zzb;
    private final Executor zzc;
    private final ScheduledExecutorService zzd;
    /* access modifiers changed from: private */
    public final zzfbr zze;
    /* access modifiers changed from: private */
    public final zzfbe zzf;
    /* access modifiers changed from: private */
    public final zzfig zzg;
    /* access modifiers changed from: private */
    public final zzfck zzh;
    private final zzaqx zzi;
    private final zzbct zzj;
    private final zzfhr zzk;
    private final WeakReference zzl;
    private final WeakReference zzm;
    @Nullable
    private final zzcvk zzn;
    private boolean zzo;
    private final AtomicBoolean zzp = new AtomicBoolean();
    private final zzbcv zzq;

    zzcon(Context context, Executor executor, Executor executor2, ScheduledExecutorService scheduledExecutorService, zzfbr zzfbr, zzfbe zzfbe, zzfig zzfig, zzfck zzfck, @Nullable View view, @Nullable zzcfi zzcfi, zzaqx zzaqx, zzbct zzbct, zzbcv zzbcv, zzfhr zzfhr, @Nullable zzcvk zzcvk) {
        this.zza = context;
        this.zzb = executor;
        this.zzc = executor2;
        this.zzd = scheduledExecutorService;
        this.zze = zzfbr;
        this.zzf = zzfbe;
        this.zzg = zzfig;
        this.zzh = zzfck;
        this.zzi = zzaqx;
        View view2 = view;
        this.zzl = new WeakReference(view);
        zzcfi zzcfi2 = zzcfi;
        this.zzm = new WeakReference(zzcfi);
        this.zzj = zzbct;
        this.zzq = zzbcv;
        this.zzk = zzfhr;
        this.zzn = zzcvk;
    }

    /* access modifiers changed from: private */
    public final void zzs() {
        String str;
        int i10;
        List list;
        if (!((Boolean) zzba.zzc().zzb(zzbbr.zzks)).booleanValue() || ((list = this.zzf.zzd) != null && !list.isEmpty())) {
            if (((Boolean) zzba.zzc().zzb(zzbbr.zzdl)).booleanValue()) {
                str = this.zzi.zzc().zzh(this.zza, (View) this.zzl.get(), (Activity) null);
            } else {
                str = null;
            }
            if ((!((Boolean) zzba.zzc().zzb(zzbbr.zzao)).booleanValue() || !this.zze.zzb.zzb.zzg) && ((Boolean) zzbdj.zzh.zze()).booleanValue()) {
                if (((Boolean) zzbdj.zzg.zze()).booleanValue() && ((i10 = this.zzf.zzb) == 1 || i10 == 2 || i10 == 5)) {
                    zzcfi zzcfi = (zzcfi) this.zzm.get();
                }
                zzfye.zzr((zzfxv) zzfye.zzo(zzfxv.zzu(zzfye.zzh((Object) null)), ((Long) zzba.zzc().zzb(zzbbr.zzaT)).longValue(), TimeUnit.MILLISECONDS, this.zzd), new zzcom(this, str), this.zzb);
                return;
            }
            zzfck zzfck = this.zzh;
            zzfig zzfig = this.zzg;
            zzfbr zzfbr = this.zze;
            zzfbe zzfbe = this.zzf;
            zzfck.zza(zzfig.zzd(zzfbr, zzfbe, false, str, (String) null, zzfbe.zzd));
        }
    }

    private final void zzt(int i10, int i11) {
        View view;
        if (i10 <= 0 || !((view = (View) this.zzl.get()) == null || view.getHeight() == 0 || view.getWidth() == 0)) {
            zzs();
        } else {
            this.zzd.schedule(new zzcog(this, i10, i11), (long) i11, TimeUnit.MILLISECONDS);
        }
    }

    public final void onAdClicked() {
        if ((!((Boolean) zzba.zzc().zzb(zzbbr.zzao)).booleanValue() || !this.zze.zzb.zzb.zzg) && ((Boolean) zzbdj.zzd.zze()).booleanValue()) {
            zzfye.zzr(zzfye.zze(zzfxv.zzu(this.zzj.zza()), Throwable.class, zzcoh.zza, zzcan.zzf), new zzcol(this), this.zzb);
            return;
        }
        zzfck zzfck = this.zzh;
        zzfig zzfig = this.zzg;
        zzfbr zzfbr = this.zze;
        zzfbe zzfbe = this.zzf;
        List zzc2 = zzfig.zzc(zzfbr, zzfbe, zzfbe.zzc);
        int i10 = 1;
        if (true == zzt.zzo().zzx(this.zza)) {
            i10 = 2;
        }
        zzfck.zzc(zzc2, i10);
    }

    public final void zza() {
    }

    public final void zzb() {
    }

    public final void zzbw(zzbvd zzbvd, String str, String str2) {
        zzfck zzfck = this.zzh;
        zzfig zzfig = this.zzg;
        zzfbe zzfbe = this.zzf;
        zzfck.zza(zzfig.zze(zzfbe, zzfbe.zzi, zzbvd));
    }

    public final void zzc() {
    }

    public final void zze() {
        zzfck zzfck = this.zzh;
        zzfig zzfig = this.zzg;
        zzfbr zzfbr = this.zze;
        zzfbe zzfbe = this.zzf;
        zzfck.zza(zzfig.zzc(zzfbr, zzfbe, zzfbe.zzj));
    }

    public final void zzf() {
        zzfck zzfck = this.zzh;
        zzfig zzfig = this.zzg;
        zzfbr zzfbr = this.zze;
        zzfbe zzfbe = this.zzf;
        zzfck.zza(zzfig.zzc(zzfbr, zzfbe, zzfbe.zzh));
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzm() {
        this.zzb.execute(new zzcok(this));
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzn(int i10, int i11) {
        zzt(i10 - 1, i11);
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzo(int i10, int i11) {
        this.zzb.execute(new zzcoi(this, i10, i11));
    }

    public final void zzp(zze zze2) {
        if (((Boolean) zzba.zzc().zzb(zzbbr.zzbs)).booleanValue()) {
            this.zzh.zza(this.zzg.zzc(this.zze, this.zzf, zzfig.zzf(2, zze2.zza, this.zzf.zzp)));
        }
    }

    public final void zzq() {
        if (this.zzp.compareAndSet(false, true)) {
            int intValue = ((Integer) zzba.zzc().zzb(zzbbr.zzdu)).intValue();
            if (intValue > 0) {
                zzt(intValue, ((Integer) zzba.zzc().zzb(zzbbr.zzdv)).intValue());
                return;
            }
            if (((Boolean) zzba.zzc().zzb(zzbbr.zzdt)).booleanValue()) {
                this.zzc.execute(new zzcoj(this));
            } else {
                zzs();
            }
        }
    }

    public final synchronized void zzr() {
        zzcvk zzcvk;
        if (this.zzo) {
            ArrayList arrayList = new ArrayList(this.zzf.zzd);
            arrayList.addAll(this.zzf.zzg);
            this.zzh.zza(this.zzg.zzd(this.zze, this.zzf, true, (String) null, (String) null, arrayList));
        } else {
            zzfck zzfck = this.zzh;
            zzfig zzfig = this.zzg;
            zzfbr zzfbr = this.zze;
            zzfbe zzfbe = this.zzf;
            zzfck.zza(zzfig.zzc(zzfbr, zzfbe, zzfbe.zzn));
            if (((Boolean) zzba.zzc().zzb(zzbbr.zzdq)).booleanValue() && (zzcvk = this.zzn) != null) {
                this.zzh.zza(this.zzg.zzc(this.zzn.zzc(), this.zzn.zzb(), zzfig.zzg(zzcvk.zzb().zzn, zzcvk.zza().zzf())));
            }
            zzfck zzfck2 = this.zzh;
            zzfig zzfig2 = this.zzg;
            zzfbr zzfbr2 = this.zze;
            zzfbe zzfbe2 = this.zzf;
            zzfck2.zza(zzfig2.zzc(zzfbr2, zzfbe2, zzfbe2.zzg));
        }
        this.zzo = true;
    }
}
