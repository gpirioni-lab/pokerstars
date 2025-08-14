package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.client.zze;
import com.google.android.gms.ads.internal.client.zzl;
import com.google.android.gms.ads.internal.zzt;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

public final class zzctl {
    private final zzdwn zza;
    private final zzfca zzb;
    private final zzfge zzc;
    private final zzcmq zzd;
    private final zzehh zze;
    /* access modifiers changed from: private */
    public final zzdbn zzf;
    @Nullable
    private zzfbr zzg;
    private final zzdxs zzh;
    private final zzcvm zzi;
    private final Executor zzj;
    private final zzdxe zzk;
    private final zzeds zzl;
    private final zzdyi zzm;
    private final zzdyp zzn;

    zzctl(zzdwn zzdwn, zzfca zzfca, zzfge zzfge, zzcmq zzcmq, zzehh zzehh, zzdbn zzdbn, @Nullable zzfbr zzfbr, zzdxs zzdxs, zzcvm zzcvm, Executor executor, zzdxe zzdxe, zzeds zzeds, zzdyi zzdyi, zzdyp zzdyp) {
        this.zza = zzdwn;
        this.zzb = zzfca;
        this.zzc = zzfge;
        this.zzd = zzcmq;
        this.zze = zzehh;
        this.zzf = zzdbn;
        this.zzg = zzfbr;
        this.zzh = zzdxs;
        this.zzi = zzcvm;
        this.zzj = executor;
        this.zzk = zzdxe;
        this.zzl = zzeds;
        this.zzm = zzdyi;
        this.zzn = zzdyp;
    }

    public final zze zza(Throwable th2) {
        return zzfdb.zzb(th2, this.zzl);
    }

    public final zzdbn zzc() {
        return this.zzf;
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ zzfbr zzd(zzfbr zzfbr) throws Exception {
        this.zzd.zza(zzfbr);
        return zzfbr;
    }

    public final ListenableFuture zze(zzfdu zzfdu) {
        zzffj zza2 = this.zzc.zzb(zzffy.GET_CACHE_KEY, this.zzi.zzc()).zzf(new zzcti(this, zzfdu)).zza();
        zzfye.zzr(zza2, new zzctj(this), this.zzj);
        return zza2;
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ ListenableFuture zzf(zzfdu zzfdu, zzbun zzbun) throws Exception {
        zzbun.zzi = zzfdu;
        return this.zzh.zza(zzbun);
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ ListenableFuture zzg(ListenableFuture listenableFuture, ListenableFuture listenableFuture2, ListenableFuture listenableFuture3) throws Exception {
        return this.zzn.zzc((zzbun) listenableFuture.get(), (JSONObject) listenableFuture2.get(), (zzbuq) listenableFuture3.get());
    }

    public final ListenableFuture zzh(zzbun zzbun) {
        zzffj zza2 = this.zzc.zzb(zzffy.NOTIFY_CACHE_HIT, this.zzh.zzg(zzbun)).zza();
        zzfye.zzr(zza2, new zzctk(this), this.zzj);
        return zza2;
    }

    public final ListenableFuture zzi(ListenableFuture listenableFuture) {
        zzffv zzf2 = this.zzc.zzb(zzffy.RENDERER, listenableFuture).zze(new zzcth(this)).zzf(this.zze);
        if (!((Boolean) zzba.zzc().zzb(zzbbr.zzfq)).booleanValue()) {
            zzf2 = zzf2.zzi((long) ((Integer) zzba.zzc().zzb(zzbbr.zzfr)).intValue(), TimeUnit.SECONDS);
        }
        return zzf2.zza();
    }

    public final ListenableFuture zzj() {
        zzl zzl2 = this.zzb.zzd;
        if (zzl2.zzx == null && zzl2.zzs == null) {
            return zzk(this.zzi.zzc());
        }
        zzfge zzfge = this.zzc;
        return zzffo.zzc(this.zza.zza(), zzffy.PRELOADED_LOADER, zzfge).zza();
    }

    public final ListenableFuture zzk(ListenableFuture listenableFuture) {
        zzfbr zzfbr = this.zzg;
        if (zzfbr != null) {
            zzfge zzfge = this.zzc;
            return zzffo.zzc(zzfye.zzh(zzfbr), zzffy.SERVER_TRANSACTION, zzfge).zza();
        }
        zzt.zzc().zzj();
        if (!((Boolean) zzba.zzc().zzb(zzbbr.zzkn)).booleanValue() || ((Boolean) zzbdp.zzc.zze()).booleanValue()) {
            return this.zzc.zzb(zzffy.SERVER_TRANSACTION, listenableFuture).zzf(new zzctg(this.zzk)).zza();
        }
        ListenableFuture zzn2 = zzfye.zzn(listenableFuture, new zzctc(this.zzm), this.zzj);
        zzffj zza2 = this.zzc.zzb(zzffy.BUILD_URL, zzn2).zzf(new zzctd(this.zzh)).zza();
        return this.zzc.zza(zzffy.SERVER_TRANSACTION, listenableFuture, zzn2, zza2).zza(new zzcte(this, listenableFuture, zzn2, zza2)).zzf(zzctf.zza).zza();
    }

    public final void zzl(zzfbr zzfbr) {
        this.zzg = zzfbr;
    }
}
