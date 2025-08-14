package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.Rect;
import android.media.AudioManager;
import android.os.PowerManager;
import android.text.TextUtils;
import android.view.Display;
import android.view.WindowManager;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.util.zzab;
import com.google.android.gms.ads.internal.zzt;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public final class zzcou implements zzbnb {
    private final Context zza;
    private final zzaub zzb;
    private final PowerManager zzc;

    public zzcou(Context context, zzaub zzaub) {
        this.zza = context;
        this.zzb = zzaub;
        this.zzc = (PowerManager) context.getSystemService("power");
    }

    /* renamed from: zza */
    public final JSONObject zzb(zzcox zzcox) throws JSONException {
        JSONObject jSONObject;
        Integer num;
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject2 = new JSONObject();
        zzaue zzaue = zzcox.zzf;
        if (zzaue == null) {
            jSONObject = new JSONObject();
        } else if (this.zzb.zzd() != null) {
            boolean z10 = zzaue.zza;
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("afmaVersion", this.zzb.zzb()).put("activeViewJSON", this.zzb.zzd()).put("timestamp", zzcox.zzd).put("adFormat", this.zzb.zza()).put("hashCode", this.zzb.zzc()).put("isMraid", false).put("isStopped", false).put("isPaused", zzcox.zzb).put("isNative", this.zzb.zze()).put("isScreenOn", this.zzc.isInteractive()).put("appMuted", zzt.zzr().zze()).put("appVolume", (double) zzt.zzr().zza()).put("deviceVolume", (double) zzab.zzb(this.zza.getApplicationContext()));
            if (((Boolean) zzba.zzc().zzb(zzbbr.zzfA)).booleanValue()) {
                AudioManager audioManager = (AudioManager) this.zza.getApplicationContext().getSystemService("audio");
                if (audioManager == null) {
                    num = null;
                } else {
                    num = Integer.valueOf(audioManager.getMode());
                }
                if (num != null) {
                    jSONObject3.put("audioMode", num);
                }
            }
            Rect rect = new Rect();
            Display defaultDisplay = ((WindowManager) this.zza.getSystemService("window")).getDefaultDisplay();
            rect.right = defaultDisplay.getWidth();
            rect.bottom = defaultDisplay.getHeight();
            jSONObject3.put("windowVisibility", zzaue.zzb).put("isAttachedToWindow", z10).put("viewBox", new JSONObject().put("top", zzaue.zzc.top).put("bottom", zzaue.zzc.bottom).put(TtmlNode.LEFT, zzaue.zzc.left).put(TtmlNode.RIGHT, zzaue.zzc.right)).put("adBox", new JSONObject().put("top", zzaue.zzd.top).put("bottom", zzaue.zzd.bottom).put(TtmlNode.LEFT, zzaue.zzd.left).put(TtmlNode.RIGHT, zzaue.zzd.right)).put("globalVisibleBox", new JSONObject().put("top", zzaue.zze.top).put("bottom", zzaue.zze.bottom).put(TtmlNode.LEFT, zzaue.zze.left).put(TtmlNode.RIGHT, zzaue.zze.right)).put("globalVisibleBoxVisible", zzaue.zzf).put("localVisibleBox", new JSONObject().put("top", zzaue.zzg.top).put("bottom", zzaue.zzg.bottom).put(TtmlNode.LEFT, zzaue.zzg.left).put(TtmlNode.RIGHT, zzaue.zzg.right)).put("localVisibleBoxVisible", zzaue.zzh).put("hitBox", new JSONObject().put("top", zzaue.zzi.top).put("bottom", zzaue.zzi.bottom).put(TtmlNode.LEFT, zzaue.zzi.left).put(TtmlNode.RIGHT, zzaue.zzi.right)).put("screenDensity", (double) this.zza.getResources().getDisplayMetrics().density);
            jSONObject3.put("isVisible", zzcox.zza);
            if (((Boolean) zzba.zzc().zzb(zzbbr.zzbm)).booleanValue()) {
                JSONArray jSONArray2 = new JSONArray();
                List<Rect> list = zzaue.zzk;
                if (list != null) {
                    for (Rect rect2 : list) {
                        jSONArray2.put(new JSONObject().put("top", rect2.top).put("bottom", rect2.bottom).put(TtmlNode.LEFT, rect2.left).put(TtmlNode.RIGHT, rect2.right));
                    }
                }
                jSONObject3.put("scrollableContainerBoxes", jSONArray2);
            }
            if (!TextUtils.isEmpty(zzcox.zze)) {
                jSONObject3.put("doneReasonCode", "u");
            }
            jSONObject = jSONObject3;
        } else {
            throw new JSONException("Active view Info cannot be null.");
        }
        jSONArray.put(jSONObject);
        jSONObject2.put("units", jSONArray);
        return jSONObject2;
    }
}
