package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.text.TextUtils;
import com.google.android.gms.ads.internal.client.zzay;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.client.zze;
import com.google.android.gms.ads.internal.client.zzu;
import com.google.firebase.messaging.Constants;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public final class zzdts implements zzcwl, zzczd, zzcya {
    private final zzdue zza;
    private final String zzb;
    private final String zzc;
    private int zzd;
    private zzdtr zze;
    private zzcwb zzf;
    private zze zzg;
    private String zzh = "";
    private String zzi = "";
    private String zzj = "";
    private JSONObject zzk;
    private boolean zzl;
    private boolean zzm;

    zzdts(zzdue zzdue, zzfca zzfca, String str) {
        this.zza = zzdue;
        this.zzc = str;
        this.zzb = zzfca.zzf;
        this.zzd = 0;
        this.zze = zzdtr.AD_REQUESTED;
    }

    private static JSONObject zzh(zze zze2) throws JSONException {
        JSONObject jSONObject;
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("errorDomain", zze2.zzc);
        jSONObject2.put("errorCode", zze2.zza);
        jSONObject2.put("errorDescription", zze2.zzb);
        zze zze3 = zze2.zzd;
        if (zze3 == null) {
            jSONObject = null;
        } else {
            jSONObject = zzh(zze3);
        }
        jSONObject2.put("underlyingError", jSONObject);
        return jSONObject2;
    }

    private final JSONObject zzi(zzcwb zzcwb) throws JSONException {
        JSONObject jSONObject;
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("winningAdapterClassName", zzcwb.zzg());
        jSONObject2.put("responseSecsSinceEpoch", zzcwb.zzc());
        jSONObject2.put("responseId", zzcwb.zzi());
        if (((Boolean) zzba.zzc().zzb(zzbbr.zziQ)).booleanValue()) {
            String zzd2 = zzcwb.zzd();
            if (!TextUtils.isEmpty(zzd2)) {
                zzcaa.zze("Bidding data: ".concat(String.valueOf(zzd2)));
                jSONObject2.put("biddingData", new JSONObject(zzd2));
            }
        }
        if (!TextUtils.isEmpty(this.zzh)) {
            jSONObject2.put("adRequestUrl", this.zzh);
        }
        if (!TextUtils.isEmpty(this.zzi)) {
            jSONObject2.put("postBody", this.zzi);
        }
        if (!TextUtils.isEmpty(this.zzj)) {
            jSONObject2.put("adResponseBody", this.zzj);
        }
        JSONObject jSONObject3 = this.zzk;
        if (jSONObject3 != null) {
            jSONObject2.put("adResponseHeaders", jSONObject3);
        }
        JSONArray jSONArray = new JSONArray();
        for (zzu zzu : zzcwb.zzj()) {
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("adapterClassName", zzu.zza);
            jSONObject4.put("latencyMillis", zzu.zzb);
            if (((Boolean) zzba.zzc().zzb(zzbbr.zziR)).booleanValue()) {
                jSONObject4.put("credentials", zzay.zzb().zzh(zzu.zzd));
            }
            zze zze2 = zzu.zzc;
            if (zze2 == null) {
                jSONObject = null;
            } else {
                jSONObject = zzh(zze2);
            }
            jSONObject4.put(Constants.IPC_BUNDLE_KEY_SEND_ERROR, jSONObject);
            jSONArray.put(jSONObject4);
        }
        jSONObject2.put("adNetworks", jSONArray);
        return jSONObject2;
    }

    public final void zza(zzcse zzcse) {
        if (this.zza.zzp()) {
            this.zzf = zzcse.zzl();
            this.zze = zzdtr.AD_LOADED;
            if (((Boolean) zzba.zzc().zzb(zzbbr.zziX)).booleanValue()) {
                this.zza.zzf(this.zzb, this);
            }
        }
    }

    public final void zzbF(zze zze2) {
        if (this.zza.zzp()) {
            this.zze = zzdtr.AD_LOAD_FAILED;
            this.zzg = zze2;
            if (((Boolean) zzba.zzc().zzb(zzbbr.zziX)).booleanValue()) {
                this.zza.zzf(this.zzb, this);
            }
        }
    }

    public final void zzbr(zzbun zzbun) {
        if (!((Boolean) zzba.zzc().zzb(zzbbr.zziX)).booleanValue() && this.zza.zzp()) {
            this.zza.zzf(this.zzb, this);
        }
    }

    public final void zzbs(zzfbr zzfbr) {
        if (this.zza.zzp()) {
            int i10 = 0;
            if (!zzfbr.zzb.zza.isEmpty()) {
                this.zzd = ((zzfbe) zzfbr.zzb.zza.get(0)).zzb;
            }
            if (!TextUtils.isEmpty(zzfbr.zzb.zzb.zzk)) {
                this.zzh = zzfbr.zzb.zzb.zzk;
            }
            if (!TextUtils.isEmpty(zzfbr.zzb.zzb.zzl)) {
                this.zzi = zzfbr.zzb.zzb.zzl;
            }
            if (((Boolean) zzba.zzc().zzb(zzbbr.zziT)).booleanValue() && this.zza.zzr()) {
                if (!TextUtils.isEmpty(zzfbr.zzb.zzb.zzm)) {
                    this.zzj = zzfbr.zzb.zzb.zzm;
                }
                if (zzfbr.zzb.zzb.zzn.length() > 0) {
                    this.zzk = zzfbr.zzb.zzb.zzn;
                }
                zzdue zzdue = this.zza;
                JSONObject jSONObject = this.zzk;
                if (jSONObject != null) {
                    i10 = jSONObject.toString().length();
                }
                if (!TextUtils.isEmpty(this.zzj)) {
                    i10 += this.zzj.length();
                }
                zzdue.zzj((long) i10);
            }
        }
    }

    public final String zzc() {
        return this.zzc;
    }

    public final JSONObject zzd() throws JSONException {
        IBinder iBinder;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(RemoteConfigConstants.ResponseFieldKey.STATE, this.zze);
        jSONObject.put("format", zzfbe.zza(this.zzd));
        if (((Boolean) zzba.zzc().zzb(zzbbr.zziX)).booleanValue()) {
            jSONObject.put("isOutOfContext", this.zzl);
            if (this.zzl) {
                jSONObject.put("shown", this.zzm);
            }
        }
        zzcwb zzcwb = this.zzf;
        JSONObject jSONObject2 = null;
        if (zzcwb != null) {
            jSONObject2 = zzi(zzcwb);
        } else {
            zze zze2 = this.zzg;
            if (!(zze2 == null || (iBinder = zze2.zze) == null)) {
                zzcwb zzcwb2 = (zzcwb) iBinder;
                jSONObject2 = zzi(zzcwb2);
                if (zzcwb2.zzj().isEmpty()) {
                    JSONArray jSONArray = new JSONArray();
                    jSONArray.put(zzh(this.zzg));
                    jSONObject2.put("errors", jSONArray);
                }
            }
        }
        jSONObject.put("responseInfo", jSONObject2);
        return jSONObject;
    }

    public final void zze() {
        this.zzl = true;
    }

    public final void zzf() {
        this.zzm = true;
    }

    public final boolean zzg() {
        return this.zze != zzdtr.AD_REQUESTED;
    }
}
