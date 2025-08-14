package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Binder;
import com.google.android.gms.ads.internal.util.zzs;
import com.google.android.gms.ads.internal.zzt;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.ExecutionException;
import org.json.JSONObject;

public final class zzdxs {
    private final zzfyo zza;
    private final zzdwy zzb;
    private final zzgyn zzc;
    private final zzfhu zzd;
    private final Context zze;
    private final zzcag zzf;

    public zzdxs(zzfyo zzfyo, zzdwy zzdwy, zzgyn zzgyn, zzfhu zzfhu, Context context, zzcag zzcag) {
        this.zza = zzfyo;
        this.zzb = zzdwy;
        this.zzc = zzgyn;
        this.zzd = zzfhu;
        this.zze = context;
        this.zzf = zzcag;
    }

    private final ListenableFuture zzh(zzbun zzbun, zzdxr zzdxr, zzdxr zzdxr2, zzfxl zzfxl) {
        ListenableFuture listenableFuture;
        String str = zzbun.zzd;
        zzt.zzp();
        if (zzs.zzz(str)) {
            listenableFuture = zzfye.zzg(new zzdxh(1));
        } else {
            listenableFuture = zzfye.zzf(zzdxr.zza(zzbun), ExecutionException.class, zzdxi.zza, this.zza);
        }
        return zzfye.zzf(zzfye.zzn(zzfxv.zzu(listenableFuture), zzfxl, this.zza), zzdxh.class, new zzdxq(this, zzdxr2, zzbun, zzfxl), this.zza);
    }

    public final ListenableFuture zza(zzbun zzbun) {
        return zzh(zzbun, new zzdxo(this.zzb), new zzdxp(this), new zzdxn(zzbun));
    }

    public final ListenableFuture zzb(JSONObject jSONObject) {
        return zzfye.zzn(zzfxv.zzu(zzfye.zzh(jSONObject)), zzt.zzf().zza(this.zze, this.zzf, this.zzd).zza("AFMA_getAdDictionary", zzbnf.zza, zzdxm.zza), this.zza);
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ ListenableFuture zzc(zzdxr zzdxr, zzbun zzbun, zzfxl zzfxl, zzdxh zzdxh) throws Exception {
        return zzfye.zzn(zzdxr.zza(zzbun), zzfxl, this.zza);
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ ListenableFuture zzd(zzbun zzbun) {
        return ((zzdzo) this.zzc.zzb()).zzb(zzbun, Binder.getCallingUid());
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ ListenableFuture zze(zzbun zzbun) {
        return this.zzb.zzc(zzbun.zzh);
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ ListenableFuture zzf(zzbun zzbun) {
        return ((zzdzo) this.zzc.zzb()).zzi(zzbun.zzh);
    }

    public final ListenableFuture zzg(zzbun zzbun) {
        return zzh(zzbun, new zzdxk(this), new zzdxl(this), zzdxj.zza);
    }
}
