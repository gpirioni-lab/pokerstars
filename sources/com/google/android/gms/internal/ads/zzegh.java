package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

public final class zzegh implements zzegb {
    private final zzdgm zza;
    private final zzfyo zzb;
    private final zzdks zzc;
    private final zzfcx zzd;
    private final zzdnh zze;

    public zzegh(zzdgm zzdgm, zzfyo zzfyo, zzdks zzdks, zzfcx zzfcx, zzdnh zzdnh) {
        this.zza = zzdgm;
        this.zzb = zzfyo;
        this.zzc = zzdks;
        this.zzd = zzfcx;
        this.zze = zzdnh;
    }

    private final ListenableFuture zzg(zzfbr zzfbr, zzfbe zzfbe, JSONObject jSONObject) {
        ListenableFuture zza2 = this.zzd.zza();
        ListenableFuture zza3 = this.zzc.zza(zzfbr, zzfbe, jSONObject);
        return zzfye.zzc(zza2, zza3).zza(new zzegc(this, zza3, zza2, zzfbr, zzfbe, jSONObject), this.zzb);
    }

    public final ListenableFuture zza(zzfbr zzfbr, zzfbe zzfbe) {
        return zzfye.zzn(zzfye.zzn(this.zzd.zza(), new zzege(this, zzfbe), this.zzb), new zzegf(this, zzfbr, zzfbe), this.zzb);
    }

    public final boolean zzb(zzfbr zzfbr, zzfbe zzfbe) {
        zzfbk zzfbk = zzfbe.zzt;
        return (zzfbk == null || zzfbk.zzc == null) ? false : true;
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ zzdhx zzc(ListenableFuture listenableFuture, ListenableFuture listenableFuture2, zzfbr zzfbr, zzfbe zzfbe, JSONObject jSONObject) throws Exception {
        zzdic zzdic = (zzdic) listenableFuture.get();
        zzdnb zzdnb = (zzdnb) listenableFuture2.get();
        zzdid zzd2 = this.zza.zzd(new zzcst(zzfbr, zzfbe, (String) null), new zzdio(zzdic), new zzdhb(jSONObject, zzdnb));
        zzd2.zzh().zzb();
        zzd2.zzk().zza(zzdnb);
        zzd2.zzg().zza(zzdic.zzs());
        zzd2.zzl().zza(this.zze);
        return zzd2.zza();
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ ListenableFuture zzd(zzdnb zzdnb, JSONObject jSONObject) throws Exception {
        this.zzd.zzb(zzfye.zzh(zzdnb));
        if (jSONObject.optBoolean(FirebaseAnalytics.Param.SUCCESS)) {
            return zzfye.zzh(jSONObject.getJSONObject("json").getJSONArray("ads"));
        }
        throw new zzbmx("process json failed");
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ ListenableFuture zze(zzfbe zzfbe, zzdnb zzdnb) throws Exception {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("isNonagon", true);
        if (((Boolean) zzba.zzc().zzb(zzbbr.zzii)).booleanValue() && PlatformVersion.isAtLeastR()) {
            jSONObject.put("skipDeepLinkValidation", true);
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("response", zzfbe.zzt.zzc);
        jSONObject2.put("sdk_params", jSONObject);
        return zzfye.zzn(zzdnb.zzd("google.afma.nativeAds.preProcessJson", jSONObject2), new zzegd(this, zzdnb), this.zzb);
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ ListenableFuture zzf(zzfbr zzfbr, zzfbe zzfbe, JSONArray jSONArray) throws Exception {
        if (jSONArray.length() == 0) {
            return zzfye.zzg(new zzdve(3));
        }
        if (zzfbr.zza.zza.zzk <= 1) {
            return zzfye.zzm(zzg(zzfbr, zzfbe, jSONArray.getJSONObject(0)), zzegg.zza, this.zzb);
        }
        int length = jSONArray.length();
        this.zzd.zzc(Math.min(length, zzfbr.zza.zza.zzk));
        ArrayList arrayList = new ArrayList(zzfbr.zza.zza.zzk);
        for (int i10 = 0; i10 < zzfbr.zza.zza.zzk; i10++) {
            if (i10 < length) {
                arrayList.add(zzg(zzfbr, zzfbe, jSONArray.getJSONObject(i10)));
            } else {
                arrayList.add(zzfye.zzg(new zzdve(3)));
            }
        }
        return zzfye.zzh(arrayList);
    }
}
