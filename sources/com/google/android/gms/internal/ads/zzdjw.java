package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.gms.ads.internal.client.zzay;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.client.zzq;
import com.google.android.gms.ads.internal.util.zzbx;
import com.google.android.gms.ads.internal.zzb;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

public final class zzdjw {
    private final zzdom zza;
    private final zzdnb zzb;
    private ViewTreeObserver.OnScrollChangedListener zzc = null;

    public zzdjw(zzdom zzdom, zzdnb zzdnb) {
        this.zza = zzdom;
        this.zzb = zzdnb;
    }

    private static final int zzf(Context context, String str, int i10) {
        try {
            i10 = Integer.parseInt(str);
        } catch (NumberFormatException unused) {
        }
        zzay.zzb();
        return zzbzt.zzx(context, i10);
    }

    public final View zza(@NonNull View view, @NonNull WindowManager windowManager) throws zzcft {
        zzcfi zza2 = this.zza.zza(zzq.zzc(), (zzfbe) null, (zzfbi) null);
        View view2 = (View) zza2;
        view2.setVisibility(4);
        view2.setContentDescription("policy_validator");
        zza2.zzad("/sendMessageToSdk", new zzdjs(this));
        zza2.zzad("/hideValidatorOverlay", new zzdjt(this, windowManager, view));
        zza2.zzad("/open", new zzbjc((zzb) null, (zzbqz) null, (zzech) null, (zzdrh) null, (zzfgo) null, (zzcob) null));
        this.zzb.zzj(new WeakReference(zza2), "/loadNativeAdPolicyViolations", new zzdju(this, view, windowManager));
        this.zzb.zzj(new WeakReference(zza2), "/showValidatorOverlay", zzdjv.zza);
        return (View) zza2;
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzb(zzcfi zzcfi, Map map) {
        this.zzb.zzg("sendMessageToNativeJs", map);
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzc(WindowManager windowManager, View view, zzcfi zzcfi, Map map) {
        zzcaa.zze("Hide native ad policy validator overlay.");
        zzcfi.zzF().setVisibility(8);
        if (zzcfi.zzF().getWindowToken() != null) {
            windowManager.removeView(zzcfi.zzF());
        }
        zzcfi.destroy();
        ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        if (this.zzc != null && viewTreeObserver != null && viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnScrollChangedListener(this.zzc);
        }
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzd(Map map, boolean z10, int i10, String str, String str2) {
        HashMap hashMap = new HashMap();
        hashMap.put("messageType", "validatorHtmlLoaded");
        hashMap.put(TtmlNode.ATTR_ID, (String) map.get(TtmlNode.ATTR_ID));
        this.zzb.zzg("sendMessageToNativeJs", hashMap);
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zze(View view, WindowManager windowManager, zzcfi zzcfi, Map map) {
        int i10;
        zzcfi.zzN().zzA(new zzdjq(this, map));
        if (map != null) {
            Context context = view.getContext();
            int zzf = zzf(context, (String) map.get("validator_width"), ((Integer) zzba.zzc().zzb(zzbbr.zzhK)).intValue());
            int zzf2 = zzf(context, (String) map.get("validator_height"), ((Integer) zzba.zzc().zzb(zzbbr.zzhL)).intValue());
            int zzf3 = zzf(context, (String) map.get("validator_x"), 0);
            int zzf4 = zzf(context, (String) map.get("validator_y"), 0);
            zzcfi.zzag(zzcgx.zzb(zzf, zzf2));
            try {
                zzcfi.zzG().getSettings().setUseWideViewPort(((Boolean) zzba.zzc().zzb(zzbbr.zzhM)).booleanValue());
                zzcfi.zzG().getSettings().setLoadWithOverviewMode(((Boolean) zzba.zzc().zzb(zzbbr.zzhN)).booleanValue());
            } catch (NullPointerException unused) {
            }
            WindowManager.LayoutParams zzb2 = zzbx.zzb();
            zzb2.x = zzf3;
            zzb2.y = zzf4;
            windowManager.updateViewLayout(zzcfi.zzF(), zzb2);
            String str = (String) map.get("orientation");
            Rect rect = new Rect();
            if (view.getGlobalVisibleRect(rect)) {
                if (IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(str) || "2".equals(str)) {
                    i10 = rect.bottom;
                } else {
                    i10 = rect.top;
                }
                this.zzc = new zzdjr(view, zzcfi, str, zzb2, i10 - zzf4, windowManager);
                ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
                if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
                    viewTreeObserver.addOnScrollChangedListener(this.zzc);
                }
            }
            String str2 = (String) map.get("overlay_url");
            if (!TextUtils.isEmpty(str2)) {
                zzcfi.loadUrl(str2);
            }
        }
    }
}
