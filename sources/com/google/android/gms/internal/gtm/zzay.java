package com.google.android.gms.internal.gtm;

import android.text.TextUtils;
import com.google.android.gms.analytics.zzj;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.HashMap;

@ShowFirstParty
public final class zzay extends zzj {
    private String zza;
    private String zzb;
    private String zzc;
    private String zzd;
    private String zze;
    private String zzf;
    private String zzg;
    private String zzh;
    private String zzi;
    private String zzj;

    public final String toString() {
        HashMap hashMap = new HashMap();
        hashMap.put(AppMeasurementSdk.ConditionalUserProperty.NAME, this.zza);
        hashMap.put("source", this.zzb);
        hashMap.put("medium", this.zzc);
        hashMap.put("keyword", this.zzd);
        hashMap.put("content", this.zze);
        hashMap.put(TtmlNode.ATTR_ID, this.zzf);
        hashMap.put("adNetworkId", this.zzg);
        hashMap.put("gclid", this.zzh);
        hashMap.put("dclid", this.zzi);
        hashMap.put(FirebaseAnalytics.Param.ACLID, this.zzj);
        return zzj.zza(hashMap);
    }

    public final /* bridge */ /* synthetic */ void zzc(zzj zzj2) {
        zzay zzay = (zzay) zzj2;
        if (!TextUtils.isEmpty(this.zza)) {
            zzay.zza = this.zza;
        }
        if (!TextUtils.isEmpty(this.zzb)) {
            zzay.zzb = this.zzb;
        }
        if (!TextUtils.isEmpty(this.zzc)) {
            zzay.zzc = this.zzc;
        }
        if (!TextUtils.isEmpty(this.zzd)) {
            zzay.zzd = this.zzd;
        }
        if (!TextUtils.isEmpty(this.zze)) {
            zzay.zze = this.zze;
        }
        if (!TextUtils.isEmpty(this.zzf)) {
            zzay.zzf = this.zzf;
        }
        if (!TextUtils.isEmpty(this.zzg)) {
            zzay.zzg = this.zzg;
        }
        if (!TextUtils.isEmpty(this.zzh)) {
            zzay.zzh = this.zzh;
        }
        if (!TextUtils.isEmpty(this.zzi)) {
            zzay.zzi = this.zzi;
        }
        if (!TextUtils.isEmpty(this.zzj)) {
            zzay.zzj = this.zzj;
        }
    }

    public final String zzd() {
        return this.zzj;
    }

    public final String zze() {
        return this.zzg;
    }

    public final String zzf() {
        return this.zze;
    }

    public final String zzg() {
        return this.zzi;
    }

    public final String zzh() {
        return this.zzh;
    }

    public final String zzi() {
        return this.zzf;
    }

    public final String zzj() {
        return this.zzd;
    }

    public final String zzk() {
        return this.zzc;
    }

    public final String zzl() {
        return this.zza;
    }

    public final String zzm() {
        return this.zzb;
    }

    public final void zzn(String str) {
        this.zzj = str;
    }

    public final void zzo(String str) {
        this.zzg = str;
    }

    public final void zzp(String str) {
        this.zze = str;
    }

    public final void zzq(String str) {
        this.zzi = str;
    }

    public final void zzr(String str) {
        this.zzh = str;
    }

    public final void zzs(String str) {
        this.zzf = str;
    }

    public final void zzt(String str) {
        this.zzd = str;
    }

    public final void zzu(String str) {
        this.zzc = str;
    }

    public final void zzv(String str) {
        this.zza = str;
    }

    public final void zzw(String str) {
        this.zzb = str;
    }
}
