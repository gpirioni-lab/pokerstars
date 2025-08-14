package com.google.android.gms.internal.ads;

import androidx.annotation.NonNull;
import com.google.android.gms.ads.internal.client.zzdg;
import com.google.android.gms.ads.internal.client.zze;
import com.google.android.gms.ads.internal.client.zzs;
import com.google.android.gms.ads.rewarded.OnAdMetadataChangedListener;
import java.util.concurrent.atomic.AtomicReference;

public final class zzfah implements OnAdMetadataChangedListener, zzcxw, zzcwl, zzcwi, zzcwy, zzcyt, zzeys, zzddw {
    private final zzfdj zza;
    private final AtomicReference zzb = new AtomicReference();
    private final AtomicReference zzc = new AtomicReference();
    private final AtomicReference zzd = new AtomicReference();
    private final AtomicReference zze = new AtomicReference();
    private final AtomicReference zzf = new AtomicReference();
    private final AtomicReference zzg = new AtomicReference();
    private final AtomicReference zzh = new AtomicReference();

    public zzfah(zzfdj zzfdj) {
        this.zza = zzfdj;
    }

    public final void onAdMetadataChanged() {
        zzeyj.zza(this.zzb, zzfab.zza);
    }

    public final void zza() {
        this.zza.zza();
        zzeyj.zza(this.zzd, zzezt.zza);
        zzeyj.zza(this.zze, zzezu.zza);
    }

    public final void zzb() {
        zzeyj.zza(this.zze, zzfac.zza);
    }

    public final void zzbF(zze zze2) {
        int i10 = zze2.zza;
        zzeyj.zza(this.zzc, new zzezn(zze2));
        zzeyj.zza(this.zzc, new zzezo(i10));
        zzeyj.zza(this.zze, new zzezp(i10));
    }

    public final void zzbK() {
        zzeyj.zza(this.zzd, zzezl.zza);
    }

    public final void zzbw(zzbvd zzbvd, String str, String str2) {
        zzeyj.zza(this.zzd, new zzfad(zzbvd));
        zzeyj.zza(this.zzf, new zzfae(zzbvd, str, str2));
        zzeyj.zza(this.zze, new zzfaf(zzbvd));
        zzeyj.zza(this.zzg, new zzfag(zzbvd, str, str2));
    }

    public final void zzc() {
        zzeyj.zza(this.zzd, zzezv.zza);
        zzeyj.zza(this.zze, zzezx.zza);
        zzeyj.zza(this.zzd, zzezy.zza);
    }

    public final void zze() {
        zzeyj.zza(this.zze, zzezs.zza);
    }

    public final void zzf() {
        zzeyj.zza(this.zze, zzezw.zza);
    }

    public final void zzg(OnAdMetadataChangedListener onAdMetadataChangedListener) {
        this.zzb.set(onAdMetadataChangedListener);
    }

    public final void zzh(@NonNull zzs zzs) {
        zzeyj.zza(this.zzh, new zzezm(zzs));
    }

    public final void zzi(zzdg zzdg) {
        this.zzh.set(zzdg);
    }

    public final void zzj(zzbvz zzbvz) {
        this.zzd.set(zzbvz);
    }

    public final void zzk(zzbwd zzbwd) {
        this.zzc.set(zzbwd);
    }

    public final void zzl(zzeys zzeys) {
        throw null;
    }

    @Deprecated
    public final void zzm(zzbvj zzbvj) {
        this.zze.set(zzbvj);
    }

    @Deprecated
    public final void zzn(zzbve zzbve) {
        this.zzg.set(zzbve);
    }

    public final void zzo(zzbwe zzbwe) {
        this.zzf.set(zzbwe);
    }

    public final void zzp(zze zze2) {
        zzeyj.zza(this.zzd, new zzezq(zze2));
        zzeyj.zza(this.zzd, new zzezr(zze2));
    }

    public final void zzr() {
        zzeyj.zza(this.zzc, zzezz.zza);
        zzeyj.zza(this.zze, zzfaa.zza);
    }

    public final void zzs() {
    }
}
