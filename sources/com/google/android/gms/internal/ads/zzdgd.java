package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import android.view.View;
import androidx.annotation.Nullable;

public final class zzdgd implements zzcwi, zzddf {
    private final zzbxn zza;
    private final Context zzb;
    private final zzbyf zzc;
    @Nullable
    private final View zzd;
    private String zze;
    private final zzaxo zzf;

    public zzdgd(zzbxn zzbxn, Context context, zzbyf zzbyf, @Nullable View view, zzaxo zzaxo) {
        this.zza = zzbxn;
        this.zzb = context;
        this.zzc = zzbyf;
        this.zzd = view;
        this.zzf = zzaxo;
    }

    public final void zza() {
        this.zza.zzb(false);
    }

    public final void zzb() {
    }

    public final void zzbw(zzbvd zzbvd, String str, String str2) {
        if (this.zzc.zzu(this.zzb)) {
            try {
                zzbyf zzbyf = this.zzc;
                Context context = this.zzb;
                zzbyf.zzo(context, zzbyf.zza(context), this.zza.zza(), zzbvd.zzc(), zzbvd.zzb());
            } catch (RemoteException e10) {
                zzcaa.zzk("Remote Exception to get reward item.", e10);
            }
        }
    }

    public final void zzc() {
        View view = this.zzd;
        if (!(view == null || this.zze == null)) {
            this.zzc.zzs(view.getContext(), this.zze);
        }
        this.zza.zzb(true);
    }

    public final void zze() {
    }

    public final void zzf() {
    }

    public final void zzk() {
    }

    public final void zzl() {
        String str;
        if (this.zzf != zzaxo.APP_OPEN) {
            String zzd2 = this.zzc.zzd(this.zzb);
            this.zze = zzd2;
            zzaxo zzaxo = this.zzf;
            String valueOf = String.valueOf(zzd2);
            if (zzaxo == zzaxo.REWARD_BASED_VIDEO_AD) {
                str = "/Rewarded";
            } else {
                str = "/Interstitial";
            }
            this.zze = valueOf.concat(str);
        }
    }
}
