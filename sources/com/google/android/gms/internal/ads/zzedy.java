package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.View;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;

public final class zzedy implements zzedn {
    private final zzcpq zza;
    private final Context zzb;
    private final zzdom zzc;
    private final zzfca zzd;
    private final Executor zze;
    private final zzcag zzf;
    private final zzbit zzg;
    private final boolean zzh = ((Boolean) zzba.zzc().zzb(zzbbr.zziy)).booleanValue();
    private final zzecs zzi;

    public zzedy(zzcpq zzcpq, Context context, Executor executor, zzdom zzdom, zzfca zzfca, zzcag zzcag, zzbit zzbit, zzecs zzecs) {
        this.zzb = context;
        this.zza = zzcpq;
        this.zze = executor;
        this.zzc = zzdom;
        this.zzd = zzfca;
        this.zzf = zzcag;
        this.zzg = zzbit;
        this.zzi = zzecs;
    }

    public final ListenableFuture zza(zzfbr zzfbr, zzfbe zzfbe) {
        zzdoq zzdoq = new zzdoq();
        ListenableFuture zzn = zzfye.zzn(zzfye.zzh((Object) null), new zzedw(this, zzfbe, zzfbr, zzdoq), this.zze);
        zzn.addListener(new zzedx(zzdoq), this.zze);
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
        zzcfi zza2 = this.zzc.zza(this.zzd.zze, zzfbe2, zzfbr2.zzb.zzb);
        zza2.zzZ(zzfbe2.zzX);
        zzdoq.zza(this.zzb, (View) zza2);
        zzcas zzcas = new zzcas();
        zzcpq zzcpq = this.zza;
        zzcst zzcst = new zzcst(zzfbr2, zzfbe2, (String) null);
        zzcag zzcag = this.zzf;
        zzfca zzfca = this.zzd;
        boolean z10 = this.zzh;
        zzbit zzbit2 = this.zzg;
        zzbit zzbit3 = zzbit2;
        zzeea zzeea = r1;
        zzcas zzcas2 = zzcas;
        zzeea zzeea2 = new zzeea(zzcag, zzcas, zzfbe, zza2, zzfca, z10, zzbit3, this.zzi);
        zzcpn zza3 = zzcpq.zza(zzcst, new zzdet(zzeea, zza2), new zzcpo(zzfbe2.zzab));
        zzdol zzh2 = zza3.zzh();
        if (this.zzh) {
            zzbit = this.zzg;
        } else {
            zzbit = null;
        }
        zzh2.zzi(zza2, false, zzbit);
        zzcas2.zzc(zza3);
        zza3.zzc().zzo(new zzedu(zza2), zzcan.zzf);
        zza3.zzh();
        zzfbk zzfbk = zzfbe2.zzt;
        return zzfye.zzm(zzdol.zzj(zza2, zzfbk.zzb, zzfbk.zza), new zzedv(this, zza2, zzfbe2, zza3), this.zze);
    }
}
