package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.collection.a;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.overlay.zzo;
import com.google.android.gms.ads.internal.zzt;

public final class zzdfz implements zzcxw, zzo, zzcxc {
    @VisibleForTesting
    @Nullable
    zzfip zza;
    private final Context zzb;
    @Nullable
    private final zzcfi zzc;
    private final zzfbe zzd;
    private final zzcag zze;
    private final zzaxo zzf;

    public zzdfz(Context context, @Nullable zzcfi zzcfi, zzfbe zzfbe, zzcag zzcag, zzaxo zzaxo) {
        this.zzb = context;
        this.zzc = zzcfi;
        this.zzd = zzfbe;
        this.zze = zzcag;
        this.zzf = zzaxo;
    }

    public final void zzbL() {
    }

    public final void zzbo() {
    }

    public final void zzbu() {
    }

    public final void zzbv() {
        if (this.zza != null && this.zzc != null) {
            if (!((Boolean) zzba.zzc().zzb(zzbbr.zzeW)).booleanValue()) {
                this.zzc.zzd("onSdkImpression", new a());
            }
        }
    }

    public final void zzbx() {
    }

    public final void zzby(int i10) {
        this.zza = null;
    }

    public final void zzq() {
        if (this.zza != null && this.zzc != null) {
            if (((Boolean) zzba.zzc().zzb(zzbbr.zzeW)).booleanValue()) {
                this.zzc.zzd("onSdkImpression", new a());
            }
        }
    }

    public final void zzr() {
        zzedh zzedh;
        zzedi zzedi;
        zzedi zzedi2;
        zzaxo zzaxo = this.zzf;
        if ((zzaxo == zzaxo.REWARD_BASED_VIDEO_AD || zzaxo == zzaxo.INTERSTITIAL || zzaxo == zzaxo.APP_OPEN) && this.zzd.zzU && this.zzc != null && zzt.zzA().zzj(this.zzb)) {
            zzcag zzcag = this.zze;
            String str = zzcag.zzb + "." + zzcag.zzc;
            String zza2 = this.zzd.zzW.zza();
            if (this.zzd.zzW.zzb() == 1) {
                zzedh = zzedh.VIDEO;
                zzedi = zzedi.DEFINED_BY_JAVASCRIPT;
            } else {
                if (this.zzd.zzZ == 2) {
                    zzedi2 = zzedi.UNSPECIFIED;
                } else {
                    zzedi2 = zzedi.BEGIN_TO_RENDER;
                }
                zzedi = zzedi2;
                zzedh = zzedh.HTML_DISPLAY;
            }
            zzfip zza3 = zzt.zzA().zza(str, this.zzc.zzG(), "", "javascript", zza2, zzedi, zzedh, this.zzd.zzam);
            this.zza = zza3;
            if (zza3 != null) {
                zzt.zzA().zzh(this.zza, (View) this.zzc);
                this.zzc.zzap(this.zza);
                zzt.zzA().zzi(this.zza);
                this.zzc.zzd("onSdkLoaded", new a());
            }
        }
    }
}
