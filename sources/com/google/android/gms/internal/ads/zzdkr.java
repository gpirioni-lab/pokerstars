package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.client.zzba;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.List;
import java.util.concurrent.Callable;
import org.json.JSONObject;

public final /* synthetic */ class zzdkr implements Callable {
    public final /* synthetic */ zzdks zza;
    public final /* synthetic */ ListenableFuture zzb;
    public final /* synthetic */ ListenableFuture zzc;
    public final /* synthetic */ ListenableFuture zzd;
    public final /* synthetic */ ListenableFuture zze;
    public final /* synthetic */ ListenableFuture zzf;
    public final /* synthetic */ JSONObject zzg;
    public final /* synthetic */ ListenableFuture zzh;
    public final /* synthetic */ ListenableFuture zzi;
    public final /* synthetic */ ListenableFuture zzj;
    public final /* synthetic */ ListenableFuture zzk;

    public /* synthetic */ zzdkr(zzdks zzdks, ListenableFuture listenableFuture, ListenableFuture listenableFuture2, ListenableFuture listenableFuture3, ListenableFuture listenableFuture4, ListenableFuture listenableFuture5, JSONObject jSONObject, ListenableFuture listenableFuture6, ListenableFuture listenableFuture7, ListenableFuture listenableFuture8, ListenableFuture listenableFuture9) {
        this.zza = zzdks;
        this.zzb = listenableFuture;
        this.zzc = listenableFuture2;
        this.zzd = listenableFuture3;
        this.zze = listenableFuture4;
        this.zzf = listenableFuture5;
        this.zzg = jSONObject;
        this.zzh = listenableFuture6;
        this.zzi = listenableFuture7;
        this.zzj = listenableFuture8;
        this.zzk = listenableFuture9;
    }

    public final Object call() {
        ListenableFuture listenableFuture = this.zzb;
        ListenableFuture listenableFuture2 = this.zzc;
        ListenableFuture listenableFuture3 = this.zzd;
        ListenableFuture listenableFuture4 = this.zze;
        ListenableFuture listenableFuture5 = this.zzf;
        JSONObject jSONObject = this.zzg;
        ListenableFuture listenableFuture6 = this.zzh;
        ListenableFuture listenableFuture7 = this.zzi;
        ListenableFuture listenableFuture8 = this.zzj;
        ListenableFuture listenableFuture9 = this.zzk;
        zzdic zzdic = (zzdic) listenableFuture.get();
        zzdic.zzP((List) listenableFuture2.get());
        zzdic.zzM((zzbew) listenableFuture3.get());
        zzdic.zzQ((zzbew) listenableFuture4.get());
        zzdic.zzJ((zzbeo) listenableFuture5.get());
        zzdic.zzS(zzdlf.zzj(jSONObject));
        zzdic.zzL(zzdlf.zzi(jSONObject));
        zzcfi zzcfi = (zzcfi) listenableFuture6.get();
        if (zzcfi != null) {
            zzdic.zzad(zzcfi);
            zzdic.zzac(zzcfi.zzF());
            zzdic.zzab(zzcfi.zzq());
        }
        zzcfi zzcfi2 = (zzcfi) listenableFuture7.get();
        if (zzcfi2 != null) {
            zzdic.zzO(zzcfi2);
            zzdic.zzae(zzcfi2.zzF());
        }
        if (((Boolean) zzba.zzc().zzb(zzbbr.zzeX)).booleanValue()) {
            zzdic.zzU(listenableFuture8);
            zzdic.zzX(new zzcas());
        } else {
            zzcfi zzcfi3 = (zzcfi) listenableFuture8.get();
            if (zzcfi3 != null) {
                zzdic.zzT(zzcfi3);
            }
        }
        for (zzdlj zzdlj : (List) listenableFuture9.get()) {
            if (zzdlj.zza != 1) {
                zzdic.zzN(zzdlj.zzb, zzdlj.zzd);
            } else {
                zzdic.zzZ(zzdlj.zzb, zzdlj.zzc);
            }
        }
        return zzdic;
    }
}
