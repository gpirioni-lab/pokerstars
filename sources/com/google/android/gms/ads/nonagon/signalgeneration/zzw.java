package com.google.android.gms.ads.nonagon.signalgeneration;

import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.util.zzs;
import com.google.android.gms.ads.internal.zzt;
import com.google.android.gms.internal.ads.zzbbr;
import com.google.android.gms.internal.ads.zzbdd;
import com.google.android.gms.internal.ads.zzbyo;
import com.google.android.gms.internal.ads.zzbyv;
import com.google.android.gms.internal.ads.zzcaa;
import com.google.android.gms.internal.ads.zzdrc;
import com.google.android.gms.internal.ads.zzdrm;
import com.google.android.gms.internal.ads.zzfhg;
import com.google.android.gms.internal.ads.zzfhr;
import com.google.android.gms.internal.ads.zzfya;
import com.google.common.util.concurrent.ListenableFuture;
import org.json.JSONException;
import org.json.JSONObject;

final class zzw implements zzfya {
    final /* synthetic */ ListenableFuture zza;
    final /* synthetic */ zzbyv zzb;
    final /* synthetic */ zzbyo zzc;
    final /* synthetic */ zzfhg zzd;
    final /* synthetic */ long zze;
    final /* synthetic */ zzaa zzf;

    zzw(zzaa zzaa, ListenableFuture listenableFuture, zzbyv zzbyv, zzbyo zzbyo, zzfhg zzfhg, long j10) {
        this.zzf = zzaa;
        this.zza = listenableFuture;
        this.zzb = zzbyv;
        this.zzc = zzbyo;
        this.zzd = zzfhg;
        this.zze = j10;
    }

    public final void zza(Throwable th2) {
        long currentTimeMillis = zzt.zzB().currentTimeMillis() - this.zze;
        String message = th2.getMessage();
        zzt.zzo().zzu(th2, "SignalGeneratorImpl.generateSignals");
        zzaa zzaa = this.zzf;
        zzf.zzc(zzaa.zzr, zzaa.zzj, "sgf", new Pair("sgf_reason", message), new Pair("tqgt", String.valueOf(currentTimeMillis)));
        zzfhr zzr = zzaa.zzr(this.zza, this.zzb);
        if (((Boolean) zzbdd.zze.zze()).booleanValue() && zzr != null) {
            zzfhg zzfhg = this.zzd;
            zzfhg.zzg(th2);
            zzfhg.zzf(false);
            zzr.zza(zzfhg);
            zzr.zzg();
        }
        try {
            zzbyo zzbyo = this.zzc;
            zzbyo.zzb("Internal error. " + message);
        } catch (RemoteException e10) {
            zzcaa.zzh("", e10);
        }
    }

    public final /* bridge */ /* synthetic */ void zzb(@Nullable Object obj) {
        zzam zzam = (zzam) obj;
        zzfhr zzr = zzaa.zzr(this.zza, this.zzb);
        if (!((Boolean) zzba.zzc().zzb(zzbbr.zzht)).booleanValue()) {
            try {
                this.zzc.zzb("QueryInfo generation has been disabled.");
            } catch (RemoteException e10) {
                zzcaa.zzg("QueryInfo generation has been disabled.".concat(e10.toString()));
            }
            if (((Boolean) zzbdd.zze.zze()).booleanValue() && zzr != null) {
                zzfhg zzfhg = this.zzd;
                zzfhg.zzc("QueryInfo generation has been disabled.");
                zzfhg.zzf(false);
                zzr.zza(zzfhg);
                zzr.zzg();
                return;
            }
            return;
        }
        long currentTimeMillis = zzt.zzB().currentTimeMillis() - this.zze;
        if (zzam == null) {
            try {
                this.zzc.zzc((String) null, (String) null, (Bundle) null);
                zzaa zzaa = this.zzf;
                zzf.zzc(zzaa.zzr, zzaa.zzj, "sgs", new Pair("rid", "-1"));
                this.zzd.zzf(true);
                if (((Boolean) zzbdd.zze.zze()).booleanValue() && zzr != null) {
                    zzr.zza(this.zzd);
                    zzr.zzg();
                }
            } catch (RemoteException e11) {
                zzfhg zzfhg2 = this.zzd;
                zzfhg2.zzg(e11);
                zzfhg2.zzf(false);
                zzcaa.zzh("", e11);
                zzt.zzo().zzu(e11, "SignalGeneratorImpl.generateSignals.onSuccess");
                if (((Boolean) zzbdd.zze.zze()).booleanValue() && zzr != null) {
                    zzr.zza(this.zzd);
                    zzr.zzg();
                }
            } catch (Throwable th2) {
                if (((Boolean) zzbdd.zze.zze()).booleanValue() && zzr != null) {
                    zzr.zza(this.zzd);
                    zzr.zzg();
                }
                throw th2;
            }
        } else {
            try {
                JSONObject jSONObject = new JSONObject(zzam.zzb);
                String optString = jSONObject.optString("request_id", "");
                if (TextUtils.isEmpty(optString)) {
                    zzcaa.zzj("The request ID is empty in request JSON.");
                    this.zzc.zzb("Internal error: request ID is empty in request JSON.");
                    zzaa zzaa2 = this.zzf;
                    zzf.zzc(zzaa2.zzr, zzaa2.zzj, "sgf", new Pair("sgf_reason", "rid_missing"));
                    zzfhg zzfhg3 = this.zzd;
                    zzfhg3.zzc("Request ID empty");
                    zzfhg3.zzf(false);
                    if (((Boolean) zzbdd.zze.zze()).booleanValue() && zzr != null) {
                        zzr.zza(this.zzd);
                        zzr.zzg();
                        return;
                    }
                    return;
                }
                zzaa zzaa3 = this.zzf;
                zzaa.zzG(zzaa3, optString, zzam.zzb, zzaa3.zzj);
                Bundle bundle = zzam.zzc;
                zzaa zzaa4 = this.zzf;
                if (zzaa4.zzw && bundle != null && bundle.getInt(zzaa4.zzy, -1) == -1) {
                    zzaa zzaa5 = this.zzf;
                    bundle.putInt(zzaa5.zzy, zzaa5.zzz.get());
                }
                zzaa zzaa6 = this.zzf;
                if (zzaa6.zzv && bundle != null && TextUtils.isEmpty(bundle.getString(zzaa6.zzx))) {
                    if (TextUtils.isEmpty(this.zzf.zzB)) {
                        zzaa zzaa7 = this.zzf;
                        zzs zzp = zzt.zzp();
                        zzaa zzaa8 = this.zzf;
                        zzaa7.zzB = zzp.zzc(zzaa8.zzg, zzaa8.zzA.zza);
                    }
                    zzaa zzaa9 = this.zzf;
                    bundle.putString(zzaa9.zzx, zzaa9.zzB);
                }
                this.zzc.zzc(zzam.zza, zzam.zzb, bundle);
                zzaa zzaa10 = this.zzf;
                zzdrm zzp2 = zzaa10.zzr;
                zzdrc zzo = zzaa10.zzj;
                Pair[] pairArr = new Pair[2];
                pairArr[0] = new Pair("tqgt", String.valueOf(currentTimeMillis));
                String str = "na";
                if (((Boolean) zzba.zzc().zzb(zzbbr.zzjg)).booleanValue()) {
                    try {
                        str = jSONObject.getJSONObject("extras").getBoolean("accept_3p_cookie") ? IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE : SessionDescription.SUPPORTED_SDP_VERSION;
                    } catch (JSONException e12) {
                        zzcaa.zzh("Error retrieving JSONObject from the requestJson, ", e12);
                    }
                }
                pairArr[1] = new Pair("tpc", str);
                zzf.zzc(zzp2, zzo, "sgs", pairArr);
                this.zzd.zzf(true);
                if (((Boolean) zzbdd.zze.zze()).booleanValue() && zzr != null) {
                    zzr.zza(this.zzd);
                    zzr.zzg();
                }
            } catch (JSONException e13) {
                zzcaa.zzj("Failed to create JSON object from the request string.");
                zzbyo zzbyo = this.zzc;
                String obj2 = e13.toString();
                zzbyo.zzb("Internal error for request JSON: " + obj2);
                zzaa zzaa11 = this.zzf;
                zzf.zzc(zzaa11.zzr, zzaa11.zzj, "sgf", new Pair("sgf_reason", "request_invalid"));
                zzfhg zzfhg4 = this.zzd;
                zzfhg4.zzg(e13);
                zzfhg4.zzf(false);
                zzt.zzo().zzu(e13, "SignalGeneratorImpl.generateSignals.onSuccess");
                if (((Boolean) zzbdd.zze.zze()).booleanValue() && zzr != null) {
                    zzr.zza(this.zzd);
                    zzr.zzg();
                }
            }
        }
    }
}
