package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.util.JsonReader;
import android.util.JsonToken;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.util.zzbu;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

public final class zzfbi {
    public final List zza;
    public final String zzb;
    public final int zzc;
    public final String zzd;
    public final int zze;
    public final long zzf;
    public final boolean zzg;
    public final String zzh;
    @Nullable
    public final zzfbg zzi;
    public final Bundle zzj;
    public final String zzk;
    public final String zzl;
    public final String zzm;
    public final JSONObject zzn;
    public final String zzo;

    zzfbi(JsonReader jsonReader) throws IllegalStateException, IOException, JSONException, NumberFormatException {
        List emptyList = Collections.emptyList();
        Bundle bundle = new Bundle();
        JSONObject jSONObject = new JSONObject();
        jsonReader.beginObject();
        int i10 = 0;
        String str = "";
        String str2 = str;
        String str3 = str2;
        String str4 = str3;
        String str5 = str4;
        zzfbg zzfbg = null;
        long j10 = 0;
        boolean z10 = false;
        String str6 = str5;
        String str7 = str6;
        int i11 = 0;
        while (jsonReader.hasNext()) {
            String str8 = str4;
            String nextName = jsonReader.nextName();
            JSONObject jSONObject2 = jSONObject;
            if ("nofill_urls".equals(nextName)) {
                emptyList = zzbu.zzd(jsonReader);
            } else if ("refresh_interval".equals(nextName)) {
                i10 = jsonReader.nextInt();
            } else if ("gws_query_id".equals(nextName)) {
                str6 = jsonReader.nextString();
            } else if ("analytics_query_ad_event_id".equals(nextName)) {
                str7 = jsonReader.nextString();
            } else if ("is_idless".equals(nextName)) {
                z10 = jsonReader.nextBoolean();
            } else if ("response_code".equals(nextName)) {
                i11 = jsonReader.nextInt();
            } else if ("latency".equals(nextName)) {
                j10 = jsonReader.nextLong();
            } else {
                String str9 = str3;
                if (!((Boolean) zzba.zzc().zzb(zzbbr.zzhV)).booleanValue() || !"public_error".equals(nextName) || jsonReader.peek() != JsonToken.BEGIN_OBJECT) {
                    JsonReader jsonReader2 = jsonReader;
                    if ("bidding_data".equals(nextName)) {
                        str = jsonReader.nextString();
                    } else {
                        if (((Boolean) zzba.zzc().zzb(zzbbr.zzjw)).booleanValue() && zzfbh.zza(nextName, "topics_should_record_observation")) {
                            jsonReader.nextBoolean();
                        } else if ("adapter_response_replacement_key".equals(nextName)) {
                            str5 = jsonReader.nextString();
                        } else if ("response_info_extras".equals(nextName)) {
                            if (((Boolean) zzba.zzc().zzb(zzbbr.zzgI)).booleanValue()) {
                                try {
                                    Bundle zza2 = zzbu.zza(zzbu.zzh(jsonReader));
                                    if (zza2 != null) {
                                        bundle = zza2;
                                    }
                                } catch (IOException | JSONException unused) {
                                } catch (IllegalStateException unused2) {
                                    jsonReader.skipValue();
                                }
                            } else {
                                jsonReader.skipValue();
                            }
                        } else if ("adRequestPostBody".equals(nextName)) {
                            if (((Boolean) zzba.zzc().zzb(zzbbr.zziS)).booleanValue()) {
                                str3 = jsonReader.nextString();
                            } else {
                                jsonReader.skipValue();
                            }
                        } else if ("adRequestUrl".equals(nextName)) {
                            if (((Boolean) zzba.zzc().zzb(zzbbr.zziS)).booleanValue()) {
                                str2 = jsonReader.nextString();
                            } else {
                                jsonReader.skipValue();
                            }
                        } else {
                            zzbbj zzbbj = zzbbr.zziT;
                            if (((Boolean) zzba.zzc().zzb(zzbbj)).booleanValue() && zzfbh.zza(nextName, "adResponseBody")) {
                                str4 = jsonReader.nextString();
                                jSONObject = jSONObject2;
                                str3 = str9;
                            } else if (!((Boolean) zzba.zzc().zzb(zzbbj)).booleanValue() || !zzfbh.zza(nextName, "adResponseHeaders")) {
                                jsonReader.skipValue();
                            } else {
                                jSONObject = zzbu.zzh(jsonReader);
                                str4 = str8;
                                str3 = str9;
                            }
                        }
                    }
                } else {
                    zzfbg = new zzfbg(jsonReader);
                }
                str4 = str8;
                jSONObject = jSONObject2;
                str3 = str9;
            }
            str4 = str8;
            jSONObject = jSONObject2;
        }
        JSONObject jSONObject3 = jSONObject;
        String str10 = str4;
        jsonReader.endObject();
        this.zza = emptyList;
        this.zzc = i10;
        this.zzb = str6;
        this.zzd = str7;
        this.zze = i11;
        this.zzf = j10;
        this.zzi = zzfbg;
        this.zzg = z10;
        this.zzh = str;
        this.zzj = bundle;
        this.zzk = str2;
        this.zzl = str3;
        this.zzm = str4;
        this.zzn = jSONObject;
        this.zzo = str5;
    }
}
