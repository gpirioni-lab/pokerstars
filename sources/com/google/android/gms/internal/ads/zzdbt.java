package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.admanager.AppEventListener;
import com.google.android.gms.ads.internal.client.zza;
import com.google.android.gms.ads.internal.overlay.zzo;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.Executor;

public final class zzdbt {
    /* access modifiers changed from: private */
    public final Set zza = new HashSet();
    /* access modifiers changed from: private */
    public final Set zzb = new HashSet();
    /* access modifiers changed from: private */
    public final Set zzc = new HashSet();
    /* access modifiers changed from: private */
    public final Set zzd = new HashSet();
    /* access modifiers changed from: private */
    public final Set zze = new HashSet();
    /* access modifiers changed from: private */
    public final Set zzf = new HashSet();
    /* access modifiers changed from: private */
    public final Set zzg = new HashSet();
    /* access modifiers changed from: private */
    public final Set zzh = new HashSet();
    /* access modifiers changed from: private */
    public final Set zzi = new HashSet();
    /* access modifiers changed from: private */
    public final Set zzj = new HashSet();
    /* access modifiers changed from: private */
    public final Set zzk = new HashSet();
    /* access modifiers changed from: private */
    public final Set zzl = new HashSet();
    /* access modifiers changed from: private */
    public final Set zzm = new HashSet();
    /* access modifiers changed from: private */
    public final Set zzn = new HashSet();
    /* access modifiers changed from: private */
    public zzeys zzo;

    public final zzdbt zza(zza zza2, Executor executor) {
        this.zzc.add(new zzddo(zza2, executor));
        return this;
    }

    public final zzdbt zzb(zzcwl zzcwl, Executor executor) {
        this.zzi.add(new zzddo(zzcwl, executor));
        return this;
    }

    public final zzdbt zzc(zzcwy zzcwy, Executor executor) {
        this.zzl.add(new zzddo(zzcwy, executor));
        return this;
    }

    public final zzdbt zzd(zzcxc zzcxc, Executor executor) {
        this.zzf.add(new zzddo(zzcxc, executor));
        return this;
    }

    public final zzdbt zze(zzcwi zzcwi, Executor executor) {
        this.zze.add(new zzddo(zzcwi, executor));
        return this;
    }

    public final zzdbt zzf(zzcxw zzcxw, Executor executor) {
        this.zzh.add(new zzddo(zzcxw, executor));
        return this;
    }

    public final zzdbt zzg(zzcyh zzcyh, Executor executor) {
        this.zzg.add(new zzddo(zzcyh, executor));
        return this;
    }

    public final zzdbt zzh(zzo zzo2, Executor executor) {
        this.zzn.add(new zzddo(zzo2, executor));
        return this;
    }

    public final zzdbt zzi(zzcyt zzcyt, Executor executor) {
        this.zzm.add(new zzddo(zzcyt, executor));
        return this;
    }

    public final zzdbt zzj(zzczd zzczd, Executor executor) {
        this.zzb.add(new zzddo(zzczd, executor));
        return this;
    }

    public final zzdbt zzk(AppEventListener appEventListener, Executor executor) {
        this.zzk.add(new zzddo(appEventListener, executor));
        return this;
    }

    public final zzdbt zzl(zzddw zzddw, Executor executor) {
        this.zzd.add(new zzddo(zzddw, executor));
        return this;
    }

    public final zzdbt zzm(zzeys zzeys) {
        this.zzo = zzeys;
        return this;
    }

    public final zzdbv zzn() {
        return new zzdbv(this, (zzdbu) null);
    }
}
