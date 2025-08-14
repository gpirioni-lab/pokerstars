package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.ads.internal.zzt;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Map;
import org.json.JSONObject;

public final class zzdyp {
    @VisibleForTesting
    public ListenableFuture zza;
    /* access modifiers changed from: private */
    public final zzczb zzb;
    private final zzdxx zzc;
    private final zzfge zzd;
    private final zzfca zze;
    private final zzcag zzf;
    private final zzfhu zzg;
    private final zzfhr zzh;
    private final Context zzi;
    private final zzfyo zzj;

    zzdyp(zzczb zzczb, zzdxx zzdxx, zzfge zzfge, zzfca zzfca, zzcag zzcag, zzfhu zzfhu, zzfhr zzfhr, Context context, zzfyo zzfyo) {
        this.zzb = zzczb;
        this.zzc = zzdxx;
        this.zzd = zzfge;
        this.zze = zzfca;
        this.zzf = zzcag;
        this.zzg = zzfhu;
        this.zzh = zzfhr;
        this.zzi = context;
        this.zzj = zzfyo;
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ zzbtv zza(zzbun zzbun, zzeaa zzeaa) {
        Context context = this.zzi;
        zzeaa.zzc.put("Content-Type", zzeaa.zze);
        zzeaa.zzc.put("User-Agent", zzt.zzp().zzc(context, zzbun.zzb.zza));
        String str = zzeaa.zza;
        int i10 = zzeaa.zzb;
        Map map = zzeaa.zzc;
        Bundle bundle = new Bundle();
        for (Map.Entry entry : map.entrySet()) {
            bundle.putString((String) entry.getKey(), (String) entry.getValue());
        }
        return new zzbtv(str, i10, bundle, zzeaa.zzd, zzeaa.zzf, zzbun.zzd, zzbun.zzh);
    }

    public final ListenableFuture zzc(zzbun zzbun, JSONObject jSONObject, zzbuq zzbuq) {
        this.zzb.zzbr(zzbun);
        zzffj zza2 = this.zzd.zzb(zzffy.PROXY, zzfye.zzm(this.zzd.zzb(zzffy.PREPARE_HTTP_REQUEST, zzfye.zzh(new zzeae(jSONObject, zzbuq))).zze(new zzeaf(zzbun.zzg, this.zzh, zzfhf.zza(this.zzi, 9))).zza(), new zzdyn(this, zzbun), this.zzj)).zzf(new zzdyk(this.zzc)).zza();
        this.zza = zza2;
        ListenableFuture zzn = zzfye.zzn(this.zzd.zzb(zzffy.PRE_PROCESS, zza2).zze(new zzdym(jSONObject, zzbuq)).zzf(zzt.zzf().zza(this.zzi, this.zzf, this.zzg).zza("google.afma.response.normalize", zzdzn.zza, zzbnf.zzb)).zza(), new zzdyl(this), this.zzj);
        zzfye.zzr(zzn, new zzdyo(this), this.zzj);
        return zzn;
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ ListenableFuture zzd(InputStream inputStream) throws Exception {
        return zzfye.zzh(new zzfbr(new zzfbo(this.zze), zzfbq.zza(new InputStreamReader(inputStream))));
    }
}
