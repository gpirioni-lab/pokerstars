package com.google.android.gms.ads.internal.client;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.google.android.gms.ads.h5.OnH5AdsEventListener;
import com.google.android.gms.internal.ads.zzbfa;
import com.google.android.gms.internal.ads.zzbfg;
import com.google.android.gms.internal.ads.zzbgv;
import com.google.android.gms.internal.ads.zzbgw;
import com.google.android.gms.internal.ads.zzbjs;
import com.google.android.gms.internal.ads.zzbof;
import com.google.android.gms.internal.ads.zzbrv;
import com.google.android.gms.internal.ads.zzbrz;
import com.google.android.gms.internal.ads.zzbsc;
import com.google.android.gms.internal.ads.zzbth;
import com.google.android.gms.internal.ads.zzbvw;
import com.google.android.gms.internal.ads.zzbwi;
import com.google.android.gms.internal.ads.zzbyr;
import com.google.android.gms.internal.ads.zzcaa;
import java.util.HashMap;

public final class zzaw {
    /* access modifiers changed from: private */
    public final zzk zza;
    /* access modifiers changed from: private */
    public final zzi zzb;
    /* access modifiers changed from: private */
    public final zzeq zzc;
    /* access modifiers changed from: private */
    public final zzbgv zzd;
    private final zzbwi zze;
    /* access modifiers changed from: private */
    public final zzbrz zzf;
    /* access modifiers changed from: private */
    public final zzbgw zzg;
    /* access modifiers changed from: private */
    public zzbth zzh;

    public zzaw(zzk zzk, zzi zzi, zzeq zzeq, zzbgv zzbgv, zzbwi zzbwi, zzbrz zzbrz, zzbgw zzbgw) {
        this.zza = zzk;
        this.zzb = zzi;
        this.zzc = zzeq;
        this.zzd = zzbgv;
        this.zze = zzbwi;
        this.zzf = zzbrz;
        this.zzg = zzbgw;
    }

    static /* bridge */ /* synthetic */ void zzt(Context context, String str) {
        Bundle bundle = new Bundle();
        bundle.putString("action", "no_ads_fallback");
        bundle.putString("flow", str);
        zzay.zzb().zzn(context, zzay.zzc().zza, "gmob-apps", bundle, true);
    }

    public final zzbq zzc(Context context, String str, zzbof zzbof) {
        return (zzbq) new zzao(this, context, str, zzbof).zzd(context, false);
    }

    public final zzbu zzd(Context context, zzq zzq, String str, zzbof zzbof) {
        return (zzbu) new zzak(this, context, zzq, str, zzbof).zzd(context, false);
    }

    public final zzbu zze(Context context, zzq zzq, String str, zzbof zzbof) {
        return (zzbu) new zzam(this, context, zzq, str, zzbof).zzd(context, false);
    }

    @Nullable
    public final zzdj zzf(Context context, zzbof zzbof) {
        return (zzdj) new zzac(this, context, zzbof).zzd(context, false);
    }

    public final zzbfa zzh(Context context, FrameLayout frameLayout, FrameLayout frameLayout2) {
        return (zzbfa) new zzas(this, frameLayout, frameLayout2, context).zzd(context, false);
    }

    public final zzbfg zzi(View view, HashMap hashMap, HashMap hashMap2) {
        return (zzbfg) new zzau(this, view, hashMap, hashMap2).zzd(view.getContext(), false);
    }

    @RequiresApi
    public final zzbjs zzl(Context context, zzbof zzbof, OnH5AdsEventListener onH5AdsEventListener) {
        return (zzbjs) new zzai(this, context, zzbof, onH5AdsEventListener).zzd(context, false);
    }

    @Nullable
    public final zzbrv zzm(Context context, zzbof zzbof) {
        return (zzbrv) new zzag(this, context, zzbof).zzd(context, false);
    }

    @Nullable
    public final zzbsc zzo(Activity activity) {
        zzaa zzaa = new zzaa(this, activity);
        Intent intent = activity.getIntent();
        boolean z10 = false;
        if (!intent.hasExtra("com.google.android.gms.ads.internal.overlay.useClientJar")) {
            zzcaa.zzg("useClientJar flag not found in activity intent extras.");
        } else {
            z10 = intent.getBooleanExtra("com.google.android.gms.ads.internal.overlay.useClientJar", false);
        }
        return (zzbsc) zzaa.zzd(activity, z10);
    }

    public final zzbvw zzq(Context context, String str, zzbof zzbof) {
        return (zzbvw) new zzav(this, context, str, zzbof).zzd(context, false);
    }

    @Nullable
    public final zzbyr zzr(Context context, zzbof zzbof) {
        return (zzbyr) new zzae(this, context, zzbof).zzd(context, false);
    }
}
