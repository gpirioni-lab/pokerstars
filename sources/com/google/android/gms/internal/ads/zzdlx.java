package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.client.zzq;
import com.google.android.gms.ads.internal.zzb;
import com.google.android.gms.ads.internal.zzt;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;
import org.json.JSONObject;

public final class zzdlx {
    private final zzfca zza;
    private final Executor zzb;
    private final zzdom zzc;
    private final zzdnh zzd;
    private final Context zze;
    private final zzdrh zzf;
    private final zzfgo zzg;
    private final zzfik zzh;
    private final zzech zzi;

    public zzdlx(zzfca zzfca, Executor executor, zzdom zzdom, Context context, zzdrh zzdrh, zzfgo zzfgo, zzfik zzfik, zzech zzech, zzdnh zzdnh) {
        this.zza = zzfca;
        this.zzb = executor;
        this.zzc = zzdom;
        this.zze = context;
        this.zzf = zzdrh;
        this.zzg = zzfgo;
        this.zzh = zzfik;
        this.zzi = zzech;
        this.zzd = zzdnh;
    }

    private final void zzh(zzcfi zzcfi) {
        zzi(zzcfi);
        zzcfi.zzad("/video", zzbiq.zzl);
        zzcfi.zzad("/videoMeta", zzbiq.zzm);
        zzcfi.zzad("/precache", new zzcdv());
        zzcfi.zzad("/delayPageLoaded", zzbiq.zzp);
        zzcfi.zzad("/instrument", zzbiq.zzn);
        zzcfi.zzad("/log", zzbiq.zzg);
        zzcfi.zzad("/click", new zzbhr((zzddw) null, (zzcob) null));
        if (this.zza.zzb != null) {
            zzcfi.zzN().zzD(true);
            zzcfi.zzad("/open", new zzbjc((zzb) null, (zzbqz) null, (zzech) null, (zzdrh) null, (zzfgo) null, (zzcob) null));
        } else {
            zzcfi.zzN().zzD(false);
        }
        if (zzt.zzn().zzu(zzcfi.getContext())) {
            zzcfi.zzad("/logScionEvent", new zzbiw(zzcfi.getContext()));
        }
    }

    private static final void zzi(zzcfi zzcfi) {
        zzcfi.zzad("/videoClicked", zzbiq.zzh);
        zzcfi.zzN().zzF(true);
        if (((Boolean) zzba.zzc().zzb(zzbbr.zzdB)).booleanValue()) {
            zzcfi.zzad("/getNativeAdViewSignals", zzbiq.zzs);
        }
        zzcfi.zzad("/getNativeClickMeta", zzbiq.zzt);
    }

    public final ListenableFuture zza(JSONObject jSONObject) {
        return zzfye.zzn(zzfye.zzn(zzfye.zzh((Object) null), new zzdln(this), this.zzb), new zzdlo(this, jSONObject), this.zzb);
    }

    public final ListenableFuture zzb(String str, String str2, zzfbe zzfbe, zzfbi zzfbi, zzq zzq) {
        return zzfye.zzn(zzfye.zzh((Object) null), new zzdlq(this, zzq, zzfbe, zzfbi, str, str2), this.zzb);
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ ListenableFuture zzc(JSONObject jSONObject, zzcfi zzcfi) throws Exception {
        zzcar zza2 = zzcar.zza(zzcfi);
        if (this.zza.zzb != null) {
            zzcfi.zzag(zzcgx.zzd());
        } else {
            zzcfi.zzag(zzcgx.zze());
        }
        zzcfi.zzN().zzA(new zzdlm(this, zzcfi, zza2));
        zzcfi.zzl("google.afma.nativeAds.renderVideo", jSONObject);
        return zza2;
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ ListenableFuture zzd(zzq zzq, zzfbe zzfbe, zzfbi zzfbi, String str, String str2, Object obj) throws Exception {
        zzcfi zza2 = this.zzc.zza(zzq, zzfbe, zzfbi);
        zzcar zza3 = zzcar.zza(zza2);
        if (this.zza.zzb != null) {
            zzh(zza2);
            zza2.zzag(zzcgx.zzd());
        } else {
            zzdne zzb2 = this.zzd.zzb();
            zzdne zzdne = zzb2;
            zzcgv zzN = zza2.zzN();
            zzb zzb3 = r3;
            zzb zzb4 = new zzb(this.zze, (zzbxb) null, (zzbtt) null);
            zzN.zzM(zzb2, zzdne, zzb2, zzb2, zzb2, false, (zzbit) null, zzb3, (zzbrg) null, (zzbxb) null, this.zzi, this.zzh, this.zzf, this.zzg, (zzbjk) null, zzb2, (zzbjj) null, (zzbjd) null, (zzcob) null);
            zzi(zza2);
        }
        zza2.zzN().zzA(new zzdlr(this, zza2, zza3));
        zza2.zzab(str, str2, (String) null);
        return zza3;
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ ListenableFuture zze(Object obj) throws Exception {
        zzcfi zza2 = this.zzc.zza(zzq.zzc(), (zzfbe) null, (zzfbi) null);
        zzcar zza3 = zzcar.zza(zza2);
        zzh(zza2);
        zza2.zzN().zzG(new zzdlp(zza3));
        zza2.loadUrl((String) zzba.zzc().zzb(zzbbr.zzdA));
        return zza3;
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzf(zzcfi zzcfi, zzcar zzcar, boolean z10, int i10, String str, String str2) {
        if (!(this.zza.zza == null || zzcfi.zzq() == null)) {
            zzcfi.zzq().zzs(this.zza.zza);
        }
        zzcar.zzb();
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzg(zzcfi zzcfi, zzcar zzcar, boolean z10, int i10, String str, String str2) {
        if (z10) {
            if (!(this.zza.zza == null || zzcfi.zzq() == null)) {
                zzcfi.zzq().zzs(this.zza.zza);
            }
            zzcar.zzb();
            return;
        }
        zzcar.zzd(new zzehf(1, "Html video Web View failed to load. Error code: " + i10 + ", Description: " + str + ", Failing URL: " + str2));
    }
}
