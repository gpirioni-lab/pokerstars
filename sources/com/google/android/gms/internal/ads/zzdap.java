package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.admanager.AppEventListener;
import com.google.android.gms.ads.internal.client.zza;
import com.google.android.gms.ads.internal.client.zze;
import com.google.android.gms.ads.internal.client.zzs;
import com.google.android.gms.ads.internal.overlay.zzo;
import com.google.android.gms.ads.rewarded.OnAdMetadataChangedListener;

public final class zzdap implements AppEventListener, OnAdMetadataChangedListener, zzcwi, zza, zzcyt, zzcxc, zzcyh, zzo, zzcwy, zzddw {
    private final zzdan zza = new zzdan(this, (zzdam) null);
    /* access modifiers changed from: private */
    public zzekx zzb;
    /* access modifiers changed from: private */
    public zzelb zzc;
    /* access modifiers changed from: private */
    public zzexc zzd;
    /* access modifiers changed from: private */
    public zzfah zze;

    private static void zzn(Object obj, zzdao zzdao) {
        if (obj != null) {
            zzdao.zza(obj);
        }
    }

    public final void onAdClicked() {
        zzn(this.zzb, zzdad.zza);
        zzn(this.zzc, zzdae.zza);
    }

    public final void onAdMetadataChanged() {
        zzn(this.zze, zzczw.zza);
    }

    public final void onAppEvent(String str, String str2) {
        zzn(this.zzb, new zzczf(str, str2));
    }

    public final void zza() {
        zzn(this.zzb, zzczx.zza);
        zzn(this.zze, zzczy.zza);
    }

    public final void zzb() {
        zzn(this.zzb, zzdaa.zza);
        zzn(this.zze, zzdaf.zza);
    }

    public final void zzbK() {
        zzn(this.zzb, zzczs.zza);
        zzn(this.zzc, zzczt.zza);
        zzn(this.zze, zzczu.zza);
        zzn(this.zzd, zzczv.zza);
    }

    public final void zzbL() {
        zzn(this.zzd, zzdab.zza);
    }

    public final void zzbo() {
        zzn(this.zzd, zzczi.zza);
    }

    public final void zzbu() {
        zzn(this.zzd, zzczl.zza);
    }

    public final void zzbv() {
        zzn(this.zzd, zzdaj.zza);
    }

    public final void zzbw(zzbvd zzbvd, String str, String str2) {
        zzn(this.zzb, new zzczo(zzbvd, str, str2));
        zzn(this.zze, new zzczq(zzbvd, str, str2));
    }

    public final void zzbx() {
        zzn(this.zzd, zzcze.zza);
    }

    public final void zzby(int i10) {
        zzn(this.zzd, new zzczz(i10));
    }

    public final void zzc() {
        zzn(this.zzb, zzdak.zza);
        zzn(this.zze, zzdal.zza);
    }

    public final void zze() {
        zzn(this.zzb, zzczg.zza);
        zzn(this.zze, zzczh.zza);
    }

    public final void zzf() {
        zzn(this.zzb, zzczj.zza);
        zzn(this.zze, zzczk.zza);
    }

    public final void zzg() {
        zzn(this.zzd, zzczr.zza);
    }

    public final void zzh(zzs zzs) {
        zzn(this.zzb, new zzdag(zzs));
        zzn(this.zze, new zzdah(zzs));
        zzn(this.zzd, new zzdai(zzs));
    }

    public final zzdan zzi() {
        return this.zza;
    }

    public final void zzp(zze zze2) {
        zzn(this.zze, new zzczm(zze2));
        zzn(this.zzb, new zzczn(zze2));
    }

    public final void zzq() {
        zzn(this.zzb, zzczp.zza);
    }

    public final void zzs() {
        zzn(this.zzb, zzdac.zza);
    }
}
