package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.collection.a;
import androidx.collection.g;
import com.google.android.gms.ads.internal.client.zzdq;
import com.google.android.gms.ads.internal.zzt;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public final class zzdmj extends zzbfp {
    private final Context zza;
    private final zzdic zzb;
    private zzdjc zzc;
    /* access modifiers changed from: private */
    public zzdhx zzd;

    public zzdmj(Context context, zzdic zzdic, zzdjc zzdjc, zzdhx zzdhx) {
        this.zza = context;
        this.zzb = zzdic;
        this.zzc = zzdjc;
        this.zzd = zzdhx;
    }

    private final zzbej zzd(String str) {
        return new zzdmi(this, "_videoMediaView");
    }

    public final zzdq zze() {
        return this.zzb.zzj();
    }

    public final zzbet zzf() throws RemoteException {
        try {
            return this.zzd.zzc().zza();
        } catch (NullPointerException e10) {
            zzt.zzo().zzu(e10, "InternalNativeCustomTemplateAdShim.getMediaContent");
            return null;
        }
    }

    public final zzbew zzg(String str) {
        return (zzbew) this.zzb.zzh().get(str);
    }

    public final IObjectWrapper zzh() {
        return ObjectWrapper.wrap(this.zza);
    }

    public final String zzi() {
        return this.zzb.zzA();
    }

    public final String zzj(String str) {
        return (String) this.zzb.zzi().get(str);
    }

    public final List zzk() {
        try {
            g zzh = this.zzb.zzh();
            g zzi = this.zzb.zzi();
            String[] strArr = new String[(zzh.size() + zzi.size())];
            int i10 = 0;
            for (int i11 = 0; i11 < zzh.size(); i11++) {
                strArr[i10] = (String) zzh.i(i11);
                i10++;
            }
            for (int i12 = 0; i12 < zzi.size(); i12++) {
                strArr[i10] = (String) zzi.i(i12);
                i10++;
            }
            return Arrays.asList(strArr);
        } catch (NullPointerException e10) {
            zzt.zzo().zzu(e10, "InternalNativeCustomTemplateAdShim.getAvailableAssetNames");
            return new ArrayList();
        }
    }

    public final void zzl() {
        zzdhx zzdhx = this.zzd;
        if (zzdhx != null) {
            zzdhx.zzb();
        }
        this.zzd = null;
        this.zzc = null;
    }

    public final void zzm() {
        try {
            String zzC = this.zzb.zzC();
            if (zzC != "Google") {
                if (zzC == null || !zzC.equals("Google")) {
                    if (TextUtils.isEmpty(zzC)) {
                        zzcaa.zzj("Not starting OMID session. OM partner name has not been configured.");
                        return;
                    }
                    zzdhx zzdhx = this.zzd;
                    if (zzdhx != null) {
                        zzdhx.zzf(zzC, false);
                        return;
                    }
                    return;
                }
            }
            zzcaa.zzj("Illegal argument specified for omid partner name.");
        } catch (NullPointerException e10) {
            zzt.zzo().zzu(e10, "InternalNativeCustomTemplateAdShim.initializeDisplayOpenMeasurement");
        }
    }

    public final void zzn(String str) {
        zzdhx zzdhx = this.zzd;
        if (zzdhx != null) {
            zzdhx.zzD(str);
        }
    }

    public final void zzo() {
        zzdhx zzdhx = this.zzd;
        if (zzdhx != null) {
            zzdhx.zzG();
        }
    }

    public final void zzp(IObjectWrapper iObjectWrapper) {
        zzdhx zzdhx;
        Object unwrap = ObjectWrapper.unwrap(iObjectWrapper);
        if ((unwrap instanceof View) && this.zzb.zzu() != null && (zzdhx = this.zzd) != null) {
            zzdhx.zzH((View) unwrap);
        }
    }

    public final boolean zzq() {
        zzdhx zzdhx = this.zzd;
        if ((zzdhx == null || zzdhx.zzU()) && this.zzb.zzr() != null && this.zzb.zzs() == null) {
            return true;
        }
        return false;
    }

    public final boolean zzr(IObjectWrapper iObjectWrapper) {
        zzdjc zzdjc;
        Object unwrap = ObjectWrapper.unwrap(iObjectWrapper);
        if (!(unwrap instanceof ViewGroup) || (zzdjc = this.zzc) == null || !zzdjc.zzf((ViewGroup) unwrap)) {
            return false;
        }
        this.zzb.zzq().zzao(zzd("_videoMediaView"));
        return true;
    }

    public final boolean zzs(IObjectWrapper iObjectWrapper) {
        zzdjc zzdjc;
        Object unwrap = ObjectWrapper.unwrap(iObjectWrapper);
        if (!(unwrap instanceof ViewGroup) || (zzdjc = this.zzc) == null || !zzdjc.zzg((ViewGroup) unwrap)) {
            return false;
        }
        this.zzb.zzs().zzao(zzd("_videoMediaView"));
        return true;
    }

    public final boolean zzt() {
        zzfip zzu = this.zzb.zzu();
        if (zzu != null) {
            zzt.zzA().zzi(zzu);
            if (this.zzb.zzr() == null) {
                return true;
            }
            this.zzb.zzr().zzd("onSdkLoaded", new a());
            return true;
        }
        zzcaa.zzj("Trying to start OMID session before creation.");
        return false;
    }
}
