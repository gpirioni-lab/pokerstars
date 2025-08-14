package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.View;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;

public final class zzefq implements zzedn {
    private final Context zza;
    private final zzdom zzb;
    private final zzdfq zzc;
    private final zzfca zzd;
    private final Executor zze;
    private final zzcag zzf;
    private final zzbit zzg;
    private final boolean zzh = ((Boolean) zzba.zzc().zzb(zzbbr.zziy)).booleanValue();
    private final zzecs zzi;

    public zzefq(Context context, zzcag zzcag, zzfca zzfca, Executor executor, zzdfq zzdfq, zzdom zzdom, zzbit zzbit, zzecs zzecs) {
        this.zza = context;
        this.zzd = zzfca;
        this.zzc = zzdfq;
        this.zze = executor;
        this.zzf = zzcag;
        this.zzb = zzdom;
        this.zzg = zzbit;
        this.zzi = zzecs;
    }

    public final ListenableFuture zza(zzfbr zzfbr, zzfbe zzfbe) {
        zzdoq zzdoq = new zzdoq();
        ListenableFuture zzn = zzfye.zzn(zzfye.zzh((Object) null), new zzefl(this, zzfbe, zzfbr, zzdoq), this.zze);
        zzn.addListener(new zzefm(zzdoq), this.zze);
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
        zzdfq zzdfq = this.zzc;
        zzcst zzcst = new zzcst(zzfbr2, zzfbe2, (String) null);
        Context context = this.zza;
        zzcag zzcag = this.zzf;
        zzfca zzfca = this.zzd;
        boolean z10 = this.zzh;
        boolean z11 = z10;
        zzefp zzefp = r1;
        zzefp zzefp2 = new zzefp(context, zzcag, zzcas, zzfbe, zza2, zzfca, z11, this.zzg, this.zzi);
        zzdeq zze2 = zzdfq.zze(zzcst, new zzdet(zzefp, zza2));
        zzcas.zzc(zze2);
        zze2.zzc().zzo(new zzefn(zza2), zzcan.zzf);
        zzdol zzk = zze2.zzk();
        if (this.zzh) {
            zzbit = this.zzg;
        } else {
            zzbit = null;
        }
        zzk.zzi(zza2, true, zzbit);
        zze2.zzk();
        zzfbe zzfbe3 = zzfbe;
        zzfbk zzfbk = zzfbe3.zzt;
        return zzfye.zzm(zzdol.zzj(zza2, zzfbk.zzb, zzfbk.zza), new zzefo(this, zza2, zzfbe3, zze2), this.zze);
    }
}
