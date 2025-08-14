package com.google.android.gms.ads.internal.overlay;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.util.zze;
import com.google.android.gms.ads.internal.zzt;
import com.google.android.gms.internal.ads.zzbbr;
import com.google.android.gms.internal.ads.zzcan;
import com.google.android.gms.internal.ads.zzcfi;
import com.google.android.gms.internal.ads.zzfpa;
import com.google.android.gms.internal.ads.zzfpb;
import com.google.android.gms.internal.ads.zzfpc;
import com.google.android.gms.internal.ads.zzfpd;
import com.google.android.gms.internal.ads.zzfpm;
import com.google.android.gms.internal.ads.zzfpo;
import com.google.android.gms.internal.ads.zzfpp;
import com.google.android.gms.internal.ads.zzfpq;
import com.google.android.gms.internal.ads.zzfpr;
import com.google.android.gms.internal.ads.zzfql;
import com.google.firebase.messaging.Constants;
import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import java.util.HashMap;
import java.util.Map;

public final class zzw {
    @Nullable
    private String zza = null;
    @Nullable
    private String zzb = null;
    @Nullable
    private zzcfi zzc = null;
    @Nullable
    private zzfpc zzd = null;
    private boolean zze = false;
    private zzfpp zzf;

    private final zzfpr zzl() {
        zzfpq zzc2 = zzfpr.zzc();
        if (!((Boolean) zzba.zzc().zzb(zzbbr.zzkj)).booleanValue() || TextUtils.isEmpty(this.zzb)) {
            String str = this.zza;
            if (str != null) {
                zzc2.zzb(str);
            } else {
                zzf("Missing session token and/or appId", "onLMDupdate");
            }
        } else {
            zzc2.zza(this.zzb);
        }
        return zzc2.zzc();
    }

    private final void zzm() {
        if (this.zzf == null) {
            this.zzf = new zzv(this);
        }
    }

    public final synchronized void zza(@Nullable zzcfi zzcfi, Context context) {
        this.zzc = zzcfi;
        if (!zzk(context)) {
            zzf("Unable to bind", "on_play_store_bind");
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("action", "fetch_completed");
        zze("on_play_store_bind", hashMap);
    }

    public final void zzb() {
        zzfpc zzfpc;
        if (!this.zze || (zzfpc = this.zzd) == null) {
            zze.zza("LastMileDelivery not connected");
            return;
        }
        zzfpc.zza(zzl(), this.zzf);
        zzd("onLMDOverlayCollapse");
    }

    public final void zzc() {
        zzfpc zzfpc;
        if (!this.zze || (zzfpc = this.zzd) == null) {
            zze.zza("LastMileDelivery not connected");
            return;
        }
        zzfpa zzc2 = zzfpb.zzc();
        if (!((Boolean) zzba.zzc().zzb(zzbbr.zzkj)).booleanValue() || TextUtils.isEmpty(this.zzb)) {
            String str = this.zza;
            if (str != null) {
                zzc2.zzb(str);
            } else {
                zzf("Missing session token and/or appId", "onLMDupdate");
            }
        } else {
            zzc2.zza(this.zzb);
        }
        zzfpc.zzb(zzc2.zzc(), this.zzf);
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public final void zzd(String str) {
        zze(str, new HashMap());
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public final void zze(String str, Map map) {
        zzcan.zze.execute(new zzu(this, str, map));
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public final void zzf(String str, String str2) {
        zze.zza(str);
        if (this.zzc != null) {
            HashMap hashMap = new HashMap();
            hashMap.put(WebComponentsConstants.StarsWebConstants.MESSAGE, str);
            hashMap.put("action", str2);
            zze("onError", hashMap);
        }
    }

    public final void zzg() {
        zzfpc zzfpc;
        if (!this.zze || (zzfpc = this.zzd) == null) {
            zze.zza("LastMileDelivery not connected");
            return;
        }
        zzfpc.zzc(zzl(), this.zzf);
        zzd("onLMDOverlayExpand");
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzh(String str, Map map) {
        zzcfi zzcfi = this.zzc;
        if (zzcfi != null) {
            zzcfi.zzd(str, map);
        }
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public final void zzi(zzfpo zzfpo) {
        if (!TextUtils.isEmpty(zzfpo.zzb())) {
            if (!((Boolean) zzba.zzc().zzb(zzbbr.zzkj)).booleanValue()) {
                this.zza = zzfpo.zzb();
            }
        }
        switch (zzfpo.zza()) {
            case 8152:
                zzd("onLMDOverlayOpened");
                return;
            case 8153:
                zzd("onLMDOverlayClicked");
                return;
            case 8155:
                zzd("onLMDOverlayClose");
                return;
            case 8157:
                this.zza = null;
                this.zzb = null;
                this.zze = false;
                return;
            case 8160:
            case 8161:
            case 8162:
                HashMap hashMap = new HashMap();
                hashMap.put(Constants.IPC_BUNDLE_KEY_SEND_ERROR, String.valueOf(zzfpo.zza()));
                zze("onLMDOverlayFailedToOpen", hashMap);
                return;
            default:
                return;
        }
    }

    public final void zzj(@Nullable zzcfi zzcfi, @Nullable zzfpm zzfpm) {
        if (zzcfi == null) {
            zzf("adWebview missing", "onLMDShow");
            return;
        }
        this.zzc = zzcfi;
        if (this.zze || zzk(zzcfi.getContext())) {
            if (((Boolean) zzba.zzc().zzb(zzbbr.zzkj)).booleanValue()) {
                this.zzb = zzfpm.zzg();
            }
            zzm();
            zzfpc zzfpc = this.zzd;
            if (zzfpc != null) {
                zzfpc.zzd(zzfpm, this.zzf);
                return;
            }
            return;
        }
        zzf("LMDOverlay not bound", "on_play_store_bind");
    }

    public final synchronized boolean zzk(Context context) {
        if (!zzfql.zza(context)) {
            return false;
        }
        try {
            this.zzd = zzfpd.zza(context);
        } catch (NullPointerException e10) {
            zze.zza("Error connecting LMD Overlay service");
            zzt.zzo().zzu(e10, "LastMileDeliveryOverlay.bindLastMileDeliveryService");
        }
        if (this.zzd == null) {
            this.zze = false;
            return false;
        }
        zzm();
        this.zze = true;
        return true;
    }
}
