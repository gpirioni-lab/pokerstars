package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.View;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;

public final class zzeid implements zzedn {
    private final Context zza;
    private final zzdom zzb;
    private final zzdnv zzc;
    private final zzfca zzd;
    private final Executor zze;
    private final zzcag zzf;
    private final zzbit zzg;
    private final boolean zzh = ((Boolean) zzba.zzc().zzb(zzbbr.zziy)).booleanValue();
    private final zzecs zzi;

    public zzeid(Context context, zzcag zzcag, zzfca zzfca, Executor executor, zzdnv zzdnv, zzdom zzdom, zzbit zzbit, zzecs zzecs) {
        this.zza = context;
        this.zzd = zzfca;
        this.zzc = zzdnv;
        this.zze = executor;
        this.zzf = zzcag;
        this.zzb = zzdom;
        this.zzg = zzbit;
        this.zzi = zzecs;
    }

    public final ListenableFuture zza(zzfbr zzfbr, zzfbe zzfbe) {
        zzdoq zzdoq = new zzdoq();
        ListenableFuture zzn = zzfye.zzn(zzfye.zzh((Object) null), new zzehw(this, zzfbe, zzfbr, zzdoq), this.zze);
        zzn.addListener(new zzehx(zzdoq), this.zze);
        return zzn;
    }

    public final boolean zzb(zzfbr zzfbr, zzfbe zzfbe) {
        zzfbk zzfbk = zzfbe.zzt;
        return (zzfbk == null || zzfbk.zza == null) ? false : true;
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ ListenableFuture zzc(zzfbe zzfbe, zzfbr zzfbr, zzdoq zzdoq, Object obj) throws Exception {
        zzbit zzbit;
        zzfbe zzfbe2 = zzfbe;
        zzfbr zzfbr2 = zzfbr;
        zzcfi zza2 = this.zzb.zza(this.zzd.zze, zzfbe2, zzfbr2.zzb.zzb);
        zza2.zzZ(zzfbe2.zzX);
        zzdoq.zza(this.zza, (View) zza2);
        zzcas zzcas = new zzcas();
        zzdnv zzdnv = this.zzc;
        zzcst zzcst = new zzcst(zzfbr2, zzfbe2, (String) null);
        zzeic zzeic = r1;
        zzeic zzeic2 = new zzeic(this.zza, this.zzb, this.zzd, this.zzf, zzfbe, zzcas, zza2, this.zzg, this.zzh, this.zzi);
        zzdnr zze2 = zzdnv.zze(zzcst, new zzdns(zzeic, zza2));
        zzcas.zzc(zze2);
        zzbji.zzb(zza2, zze2.zzg());
        zze2.zzc().zzo(new zzehy(zza2), zzcan.zzf);
        zzdol zzl = zze2.zzl();
        if (this.zzh) {
            zzbit = this.zzg;
        } else {
            zzbit = null;
        }
        zzl.zzi(zza2, true, zzbit);
        zze2.zzl();
        zzfbe zzfbe3 = zzfbe;
        zzfbk zzfbk = zzfbe3.zzt;
        return zzfye.zzm(zzdol.zzj(zza2, zzfbk.zzb, zzfbk.zza), new zzehz(this, zza2, zzfbe3, zze2), this.zze);
    }
}
