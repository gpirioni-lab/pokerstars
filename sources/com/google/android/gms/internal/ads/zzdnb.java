package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.zza;
import com.google.android.gms.ads.internal.zzb;
import com.google.common.util.concurrent.ListenableFuture;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.concurrent.Executor;
import org.json.JSONObject;

public final class zzdnb {
    /* access modifiers changed from: private */
    public final zzdmo zza = new zzdmo();
    private final zza zzb;
    private final zzcfu zzc;
    private final Context zzd;
    private final zzdrh zze;
    private final zzfgo zzf;
    private final Executor zzg;
    private final zzaqx zzh;
    private final zzcag zzi;
    private final zzbjg zzj;
    private final zzech zzk;
    private final zzfik zzl;
    private final zzecs zzm;
    private ListenableFuture zzn;

    zzdnb(zzdmy zzdmy) {
        this.zzd = zzdmy.zzc;
        this.zzg = zzdmy.zzg;
        this.zzh = zzdmy.zzh;
        this.zzi = zzdmy.zzi;
        this.zzb = zzdmy.zza;
        this.zzc = zzdmy.zzb;
        this.zzj = new zzbjg();
        this.zzk = zzdmy.zzf;
        this.zzl = zzdmy.zzj;
        this.zze = zzdmy.zzd;
        this.zzf = zzdmy.zze;
        this.zzm = zzdmy.zzk;
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ zzcfi zza(zzcfi zzcfi) {
        zzcfi zzcfi2 = zzcfi;
        zzcfi2.zzad("/result", this.zzj);
        zzcgv zzN = zzcfi.zzN();
        zzdmo zzdmo = this.zza;
        zzb zzb2 = r2;
        zzb zzb3 = new zzb(this.zzd, (zzbxb) null, (zzbtt) null);
        zzN.zzM((com.google.android.gms.ads.internal.client.zza) null, zzdmo, zzdmo, zzdmo, zzdmo, false, (zzbit) null, zzb2, (zzbrg) null, (zzbxb) null, this.zzk, this.zzl, this.zze, this.zzf, (zzbjk) null, (zzddw) null, (zzbjj) null, (zzbjd) null, (zzcob) null);
        return zzcfi2;
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ ListenableFuture zzc(String str, JSONObject jSONObject, zzcfi zzcfi) throws Exception {
        return this.zzj.zzb(zzcfi, str, jSONObject);
    }

    public final synchronized ListenableFuture zzd(String str, JSONObject jSONObject) {
        ListenableFuture listenableFuture = this.zzn;
        if (listenableFuture == null) {
            return zzfye.zzh((Object) null);
        }
        return zzfye.zzn(listenableFuture, new zzdmp(this, str, jSONObject), this.zzg);
    }

    public final synchronized void zze(zzfbe zzfbe, zzfbi zzfbi) {
        ListenableFuture listenableFuture = this.zzn;
        if (listenableFuture != null) {
            zzfye.zzr(listenableFuture, new zzdmv(this, zzfbe, zzfbi), this.zzg);
        }
    }

    public final synchronized void zzf() {
        ListenableFuture listenableFuture = this.zzn;
        if (listenableFuture != null) {
            zzfye.zzr(listenableFuture, new zzdmr(this), this.zzg);
            this.zzn = null;
        }
    }

    public final synchronized void zzg(String str, Map map) {
        ListenableFuture listenableFuture = this.zzn;
        if (listenableFuture != null) {
            zzfye.zzr(listenableFuture, new zzdmu(this, "sendMessageToNativeJs", map), this.zzg);
        }
    }

    public final synchronized void zzh() {
        Context context = this.zzd;
        zzcag zzcag = this.zzi;
        zzbbj zzbbj = zzbbr.zzdz;
        ListenableFuture zzm2 = zzfye.zzm(zzfye.zzk(new zzcfr(context, this.zzh, zzcag, this.zzb, this.zzm, (String) zzba.zzc().zzb(zzbbj)), zzcan.zze), new zzdmq(this), this.zzg);
        this.zzn = zzm2;
        zzcaq.zza(zzm2, "NativeJavascriptExecutor.initializeEngine");
    }

    public final synchronized void zzi(String str, zzbir zzbir) {
        ListenableFuture listenableFuture = this.zzn;
        if (listenableFuture != null) {
            zzfye.zzr(listenableFuture, new zzdms(this, str, zzbir), this.zzg);
        }
    }

    public final void zzj(WeakReference weakReference, String str, zzbir zzbir) {
        zzi(str, new zzdna(this, weakReference, str, zzbir, (zzdmz) null));
    }

    public final synchronized void zzk(String str, zzbir zzbir) {
        ListenableFuture listenableFuture = this.zzn;
        if (listenableFuture != null) {
            zzfye.zzr(listenableFuture, new zzdmt(this, str, zzbir), this.zzg);
        }
    }
}
