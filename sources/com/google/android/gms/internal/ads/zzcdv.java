package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.zzt;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public final class zzcdv implements zzbir {
    @Nullable
    private static final Integer zzb(Map map, String str) {
        if (!map.containsKey(str)) {
            return null;
        }
        try {
            return Integer.valueOf(Integer.parseInt((String) map.get(str)));
        } catch (NumberFormatException unused) {
            zzcaa.zzj("Precache invalid numeric parameter '" + str + "': " + ((String) map.get(str)));
            return null;
        }
    }

    public final /* bridge */ /* synthetic */ void zza(Object obj, Map map) {
        zzcdu zzcdu;
        zzcdm zzcdm;
        Map map2 = map;
        zzccj zzccj = (zzccj) obj;
        if (zzcaa.zzm(3)) {
            JSONObject jSONObject = new JSONObject(map2);
            jSONObject.remove("google.afma.Notify_dt");
            zzcaa.zze("Precache GMSG: ".concat(jSONObject.toString()));
        }
        zzcdn zzy = zzt.zzy();
        if (!map2.containsKey("abort")) {
            String str = (String) map2.get("src");
            Integer zzb = zzb(map2, "periodicReportIntervalMs");
            Integer zzb2 = zzb(map2, "exoPlayerRenderingIntervalMs");
            Integer zzb3 = zzb(map2, "exoPlayerIdleIntervalMs");
            zzcci zzcci = new zzcci((String) map2.get("flags"));
            boolean z10 = zzcci.zzl;
            if (str != null) {
                String[] strArr = {str};
                String str2 = (String) map2.get("demuxed");
                if (str2 != null) {
                    try {
                        JSONArray jSONArray = new JSONArray(str2);
                        String[] strArr2 = new String[jSONArray.length()];
                        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                            strArr2[i10] = jSONArray.getString(i10);
                        }
                        strArr = strArr2;
                    } catch (JSONException unused) {
                        zzcaa.zzj("Malformed demuxed URL list for precache: ".concat(str2));
                        strArr = null;
                    }
                }
                if (strArr == null) {
                    strArr = new String[]{str};
                }
                if (z10) {
                    Iterator it = zzy.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            zzcdm = null;
                            break;
                        }
                        zzcdm zzcdm2 = (zzcdm) it.next();
                        if (zzcdm2.zza == zzccj && str.equals(zzcdm2.zze())) {
                            zzcdm = zzcdm2;
                            break;
                        }
                    }
                } else {
                    zzcdm = zzy.zza(zzccj);
                }
                if (zzcdm != null) {
                    zzcaa.zzj("Precache task is already running.");
                    return;
                } else if (zzccj.zzj() == null) {
                    zzcaa.zzj("Precache requires a dependency provider.");
                    return;
                } else {
                    Integer zzb4 = zzb(map2, "player");
                    if (zzb4 == null) {
                        zzb4 = 0;
                    }
                    if (zzb != null) {
                        zzccj.zzA(zzb.intValue());
                    }
                    if (zzb2 != null) {
                        zzccj.zzy(zzb2.intValue());
                    }
                    if (zzb3 != null) {
                        zzccj.zzx(zzb3.intValue());
                    }
                    int intValue = zzb4.intValue();
                    zzcdg zzcdg = zzccj.zzj().zzb;
                    if (intValue > 0) {
                        int zzu = zzcca.zzu();
                        if (zzu < zzcci.zzh) {
                            zzcdu = new zzced(zzccj, zzcci);
                        } else if (zzu < zzcci.zzb) {
                            zzcdu = new zzcea(zzccj, zzcci);
                        } else {
                            zzcdu = new zzcdy(zzccj);
                        }
                    } else {
                        zzcdu = new zzcdx(zzccj);
                    }
                    new zzcdm(zzccj, zzcdu, str, strArr).zzb();
                }
            } else {
                zzcdm zza = zzy.zza(zzccj);
                if (zza != null) {
                    zzcdu = zza.zzb;
                } else {
                    zzcaa.zzj("Precache must specify a source.");
                    return;
                }
            }
            Integer zzb5 = zzb(map2, "minBufferMs");
            if (zzb5 != null) {
                zzcdu.zzs(zzb5.intValue());
            }
            Integer zzb6 = zzb(map2, "maxBufferMs");
            if (zzb6 != null) {
                zzcdu.zzr(zzb6.intValue());
            }
            Integer zzb7 = zzb(map2, "bufferForPlaybackMs");
            if (zzb7 != null) {
                zzcdu.zzp(zzb7.intValue());
            }
            Integer zzb8 = zzb(map2, "bufferForPlaybackAfterRebufferMs");
            if (zzb8 != null) {
                zzcdu.zzq(zzb8.intValue());
            }
        } else if (!zzy.zzd(zzccj)) {
            zzcaa.zzj("Precache abort but no precache task running.");
        }
    }
}
