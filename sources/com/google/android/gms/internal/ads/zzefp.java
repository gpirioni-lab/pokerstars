package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.client.zza;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.google.android.gms.ads.internal.overlay.zzm;
import com.google.android.gms.ads.internal.overlay.zzo;
import com.google.android.gms.ads.internal.overlay.zzz;
import com.google.android.gms.ads.internal.util.zzs;
import com.google.android.gms.ads.internal.zzj;
import com.google.android.gms.ads.internal.zzt;
import com.google.common.util.concurrent.ListenableFuture;

final class zzefp implements zzdfy {
    private final Context zza;
    private final zzcag zzb;
    private final ListenableFuture zzc;
    private final zzfbe zzd;
    private final zzcfi zze;
    private final zzfca zzf;
    private final zzbit zzg;
    private final boolean zzh;
    private final zzecs zzi;

    zzefp(Context context, zzcag zzcag, ListenableFuture listenableFuture, zzfbe zzfbe, zzcfi zzcfi, zzfca zzfca, boolean z10, zzbit zzbit, zzecs zzecs) {
        this.zza = context;
        this.zzb = zzcag;
        this.zzc = listenableFuture;
        this.zzd = zzfbe;
        this.zze = zzcfi;
        this.zzf = zzfca;
        this.zzg = zzbit;
        this.zzh = z10;
        this.zzi = zzecs;
    }

    public final void zza(boolean z10, Context context, zzcwv zzcwv) {
        boolean z11;
        boolean z12;
        float f10;
        zzecs zzecs;
        zzdeq zzdeq = (zzdeq) zzfye.zzq(this.zzc);
        this.zze.zzan(true);
        if (this.zzh) {
            z11 = this.zzg.zze(false);
        } else {
            z11 = false;
        }
        zzt.zzp();
        boolean zzF = zzs.zzF(this.zza);
        boolean z13 = this.zzh;
        if (z13) {
            z12 = this.zzg.zzd();
        } else {
            z12 = false;
        }
        if (z13) {
            f10 = this.zzg.zza();
        } else {
            f10 = 0.0f;
        }
        zzj zzj = new zzj(z11, zzF, z12, f10, -1, z10, this.zzd.zzP, false);
        if (zzcwv != null) {
            zzcwv.zzf();
        }
        zzt.zzi();
        zzdfn zzh2 = zzdeq.zzh();
        zzcfi zzcfi = this.zze;
        zzfbe zzfbe = this.zzd;
        int i10 = zzfbe.zzR;
        zzcag zzcag = this.zzb;
        String str = zzfbe.zzC;
        zzfbk zzfbk = zzfbe.zzt;
        String str2 = zzfbk.zzb;
        String str3 = zzfbk.zza;
        String str4 = this.zzf.zzf;
        if (zzfbe.zzaj) {
            zzecs = this.zzi;
        } else {
            zzecs = null;
        }
        zzecs zzecs2 = zzecs;
        AdOverlayInfoParcel adOverlayInfoParcel = r4;
        AdOverlayInfoParcel adOverlayInfoParcel2 = new AdOverlayInfoParcel((zza) null, (zzo) zzh2, (zzz) null, zzcfi, i10, zzcag, str, zzj, str2, str3, str4, zzcwv, (zzbrv) zzecs2);
        zzm.zza(context, adOverlayInfoParcel, true);
    }
}
