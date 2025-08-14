package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.client.zzel;
import com.google.android.gms.ads.internal.client.zzq;
import com.google.android.gms.ads.internal.util.zzbu;
import com.google.android.gms.ads.internal.zza;
import com.google.android.gms.ads.internal.zzb;
import com.google.android.gms.ads.internal.zzl;
import com.google.android.gms.ads.internal.zzt;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.common.util.concurrent.ListenableFuture;
import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public final class zzdlf {
    private final Context zza;
    private final zzdko zzb;
    private final zzaqx zzc;
    private final zzcag zzd;
    private final zza zze;
    private final zzaxe zzf;
    private final Executor zzg;
    private final zzbek zzh;
    private final zzdlx zzi;
    private final zzdom zzj;
    private final ScheduledExecutorService zzk;
    private final zzdnh zzl;
    private final zzdrh zzm;
    private final zzfgo zzn;
    private final zzfik zzo;
    private final zzech zzp;
    private final zzecs zzq;

    public zzdlf(Context context, zzdko zzdko, zzaqx zzaqx, zzcag zzcag, zza zza2, zzaxe zzaxe, Executor executor, zzfca zzfca, zzdlx zzdlx, zzdom zzdom, ScheduledExecutorService scheduledExecutorService, zzdrh zzdrh, zzfgo zzfgo, zzfik zzfik, zzech zzech, zzdnh zzdnh, zzecs zzecs) {
        this.zza = context;
        this.zzb = zzdko;
        this.zzc = zzaqx;
        this.zzd = zzcag;
        this.zze = zza2;
        this.zzf = zzaxe;
        this.zzg = executor;
        this.zzh = zzfca.zzi;
        this.zzi = zzdlx;
        this.zzj = zzdom;
        this.zzk = scheduledExecutorService;
        this.zzm = zzdrh;
        this.zzn = zzfgo;
        this.zzo = zzfik;
        this.zzp = zzech;
        this.zzl = zzdnh;
        this.zzq = zzecs;
    }

    @Nullable
    public static final zzel zzi(JSONObject jSONObject) {
        JSONObject optJSONObject;
        JSONObject optJSONObject2 = jSONObject.optJSONObject("mute");
        if (optJSONObject2 == null || (optJSONObject = optJSONObject2.optJSONObject("default_reason")) == null) {
            return null;
        }
        return zzr(optJSONObject);
    }

    public static final List zzj(JSONObject jSONObject) {
        JSONObject optJSONObject = jSONObject.optJSONObject("mute");
        if (optJSONObject == null) {
            return zzfud.zzl();
        }
        JSONArray optJSONArray = optJSONObject.optJSONArray("reasons");
        if (optJSONArray == null || optJSONArray.length() <= 0) {
            return zzfud.zzl();
        }
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < optJSONArray.length(); i10++) {
            zzel zzr = zzr(optJSONArray.optJSONObject(i10));
            if (zzr != null) {
                arrayList.add(zzr);
            }
        }
        return zzfud.zzj(arrayList);
    }

    private final zzq zzk(int i10, int i11) {
        if (i10 == 0) {
            if (i11 == 0) {
                return zzq.zzc();
            }
            i10 = 0;
        }
        return new zzq(this.zza, new AdSize(i10, i11));
    }

    private static ListenableFuture zzl(ListenableFuture listenableFuture, Object obj) {
        return zzfye.zzf(listenableFuture, Exception.class, new zzdlc((Object) null), zzcan.zzf);
    }

    private static ListenableFuture zzm(boolean z10, ListenableFuture listenableFuture, Object obj) {
        if (z10) {
            return zzfye.zzn(listenableFuture, new zzdla(listenableFuture), zzcan.zzf);
        }
        return zzl(listenableFuture, (Object) null);
    }

    private final ListenableFuture zzn(@Nullable JSONObject jSONObject, boolean z10) {
        if (jSONObject == null) {
            return zzfye.zzh((Object) null);
        }
        String optString = jSONObject.optString(ImagesContract.URL);
        if (TextUtils.isEmpty(optString)) {
            return zzfye.zzh((Object) null);
        }
        double optDouble = jSONObject.optDouble("scale", 1.0d);
        boolean optBoolean = jSONObject.optBoolean("is_transparent", true);
        int optInt = jSONObject.optInt("width", -1);
        int optInt2 = jSONObject.optInt("height", -1);
        if (z10) {
            return zzfye.zzh(new zzbei((Drawable) null, Uri.parse(optString), optDouble, optInt, optInt2));
        }
        return zzm(jSONObject.optBoolean("require"), zzfye.zzm(this.zzb.zzb(optString, optDouble, optBoolean), new zzdld(optString, optDouble, optInt, optInt2), this.zzg), (Object) null);
    }

    private final ListenableFuture zzo(@Nullable JSONArray jSONArray, boolean z10, boolean z11) {
        int i10;
        if (jSONArray == null || jSONArray.length() <= 0) {
            return zzfye.zzh(Collections.emptyList());
        }
        ArrayList arrayList = new ArrayList();
        if (z11) {
            i10 = jSONArray.length();
        } else {
            i10 = 1;
        }
        for (int i11 = 0; i11 < i10; i11++) {
            arrayList.add(zzn(jSONArray.optJSONObject(i11), z10));
        }
        return zzfye.zzm(zzfye.zzd(arrayList), zzdlb.zza, this.zzg);
    }

    private final ListenableFuture zzp(JSONObject jSONObject, zzfbe zzfbe, zzfbi zzfbi) {
        ListenableFuture zzb2 = this.zzi.zzb(jSONObject.optString("base_url"), jSONObject.optString("html"), zzfbe, zzfbi, zzk(jSONObject.optInt("width", 0), jSONObject.optInt("height", 0)));
        return zzfye.zzn(zzb2, new zzdle(zzb2), zzcan.zzf);
    }

    @Nullable
    private static Integer zzq(JSONObject jSONObject, String str) {
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject(str);
            return Integer.valueOf(Color.rgb(jSONObject2.getInt("r"), jSONObject2.getInt("g"), jSONObject2.getInt("b")));
        } catch (JSONException unused) {
            return null;
        }
    }

    @Nullable
    private static final zzel zzr(@Nullable JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        String optString = jSONObject.optString("reason");
        String optString2 = jSONObject.optString("ping_url");
        if (TextUtils.isEmpty(optString) || TextUtils.isEmpty(optString2)) {
            return null;
        }
        return new zzel(optString, optString2);
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ zzbef zza(JSONObject jSONObject, List list) {
        Integer num = null;
        if (list == null || list.isEmpty()) {
            return null;
        }
        String optString = jSONObject.optString("text");
        Integer zzq2 = zzq(jSONObject, "bg_color");
        Integer zzq3 = zzq(jSONObject, "text_color");
        int optInt = jSONObject.optInt("text_size", -1);
        boolean optBoolean = jSONObject.optBoolean("allow_pub_rendering");
        int optInt2 = jSONObject.optInt("animation_ms", 1000);
        int optInt3 = jSONObject.optInt("presentation_ms", 4000);
        if (optInt > 0) {
            num = Integer.valueOf(optInt);
        }
        return new zzbef(optString, list, zzq2, zzq3, num, optInt3 + optInt2, this.zzh.zze, optBoolean);
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ ListenableFuture zzb(zzq zzq2, zzfbe zzfbe, zzfbi zzfbi, String str, String str2, Object obj) throws Exception {
        zzcfi zza2 = this.zzj.zza(zzq2, zzfbe, zzfbi);
        zzcar zza3 = zzcar.zza(zza2);
        zzdne zzb2 = this.zzl.zzb();
        zzdne zzdne = zzb2;
        zzcgv zzN = zza2.zzN();
        zzb zzb3 = r3;
        zzb zzb4 = new zzb(this.zza, (zzbxb) null, (zzbtt) null);
        zzN.zzM(zzb2, zzdne, zzb2, zzb2, zzb2, false, (zzbit) null, zzb3, (zzbrg) null, (zzbxb) null, this.zzp, this.zzo, this.zzm, this.zzn, (zzbjk) null, zzb2, (zzbjj) null, (zzbjd) null, (zzcob) null);
        if (((Boolean) zzba.zzc().zzb(zzbbr.zzdB)).booleanValue()) {
            zza2.zzad("/getNativeAdViewSignals", zzbiq.zzs);
        }
        zza2.zzad("/getNativeClickMeta", zzbiq.zzt);
        zza2.zzN().zzA(new zzdkz(zza3));
        zza2.zzab(str, str2, (String) null);
        return zza3;
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ ListenableFuture zzc(String str, Object obj) throws Exception {
        zzt.zzz();
        zzcfi zza2 = zzcfu.zza(this.zza, zzcgx.zza(), "native-omid", false, false, this.zzc, (zzbct) null, this.zzd, (zzbcj) null, (zzl) null, this.zze, this.zzf, (zzfbe) null, (zzfbi) null, this.zzq);
        zzcar zza3 = zzcar.zza(zza2);
        zza2.zzN().zzA(new zzdkv(zza3));
        if (((Boolean) zzba.zzc().zzb(zzbbr.zzeU)).booleanValue()) {
            zza2.loadData(Base64.encodeToString(str.getBytes(), 1), "text/html", "base64");
        } else {
            zza2.loadData(str, "text/html", WebComponentsConstants.UTF_8);
        }
        return zza3;
    }

    public final ListenableFuture zzd(JSONObject jSONObject, String str) {
        JSONObject optJSONObject = jSONObject.optJSONObject("attribution");
        if (optJSONObject == null) {
            return zzfye.zzh((Object) null);
        }
        JSONArray optJSONArray = optJSONObject.optJSONArray("images");
        JSONObject optJSONObject2 = optJSONObject.optJSONObject("image");
        if (optJSONArray == null && optJSONObject2 != null) {
            optJSONArray = new JSONArray();
            optJSONArray.put(optJSONObject2);
        }
        return zzm(optJSONObject.optBoolean("require"), zzfye.zzm(zzo(optJSONArray, false, true), new zzdkw(this, optJSONObject), this.zzg), (Object) null);
    }

    public final ListenableFuture zze(JSONObject jSONObject, String str) {
        return zzn(jSONObject.optJSONObject(str), this.zzh.zzb);
    }

    public final ListenableFuture zzf(JSONObject jSONObject, String str) {
        JSONArray optJSONArray = jSONObject.optJSONArray("images");
        zzbek zzbek = this.zzh;
        return zzo(optJSONArray, zzbek.zzb, zzbek.zzd);
    }

    public final ListenableFuture zzg(JSONObject jSONObject, String str, zzfbe zzfbe, zzfbi zzfbi) {
        if (!((Boolean) zzba.zzc().zzb(zzbbr.zzjn)).booleanValue()) {
            return zzfye.zzh((Object) null);
        }
        JSONArray optJSONArray = jSONObject.optJSONArray("images");
        if (optJSONArray == null || optJSONArray.length() <= 0) {
            return zzfye.zzh((Object) null);
        }
        JSONObject optJSONObject = optJSONArray.optJSONObject(0);
        if (optJSONObject == null) {
            return zzfye.zzh((Object) null);
        }
        String optString = optJSONObject.optString("base_url");
        String optString2 = optJSONObject.optString("html");
        zzq zzk2 = zzk(optJSONObject.optInt("width", 0), optJSONObject.optInt("height", 0));
        if (TextUtils.isEmpty(optString2)) {
            return zzfye.zzh((Object) null);
        }
        ListenableFuture zzn2 = zzfye.zzn(zzfye.zzh((Object) null), new zzdkx(this, zzk2, zzfbe, zzfbi, optString, optString2), zzcan.zze);
        return zzfye.zzn(zzn2, new zzdky(zzn2), zzcan.zzf);
    }

    public final ListenableFuture zzh(JSONObject jSONObject, zzfbe zzfbe, zzfbi zzfbi) {
        ListenableFuture listenableFuture;
        JSONObject zzg2 = zzbu.zzg(jSONObject, "html_containers", "instream");
        if (zzg2 != null) {
            return zzp(zzg2, zzfbe, zzfbi);
        }
        JSONObject optJSONObject = jSONObject.optJSONObject("video");
        if (optJSONObject == null) {
            return zzfye.zzh((Object) null);
        }
        String optString = optJSONObject.optString("vast_xml");
        boolean z10 = false;
        if (((Boolean) zzba.zzc().zzb(zzbbr.zzjm)).booleanValue() && optJSONObject.has("html")) {
            z10 = true;
        }
        if (TextUtils.isEmpty(optString)) {
            if (!z10) {
                zzcaa.zzj("Required field 'vast_xml' or 'html' is missing");
                return zzfye.zzh((Object) null);
            }
        } else if (!z10) {
            listenableFuture = this.zzi.zza(optJSONObject);
            return zzl(zzfye.zzo(listenableFuture, (long) ((Integer) zzba.zzc().zzb(zzbbr.zzdC)).intValue(), TimeUnit.SECONDS, this.zzk), (Object) null);
        }
        listenableFuture = zzp(optJSONObject, zzfbe, zzfbi);
        return zzl(zzfye.zzo(listenableFuture, (long) ((Integer) zzba.zzc().zzb(zzbbr.zzdC)).intValue(), TimeUnit.SECONDS, this.zzk), (Object) null);
    }
}
