package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.View;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.client.zzfl;
import com.google.android.gms.ads.internal.client.zzq;
import com.google.android.gms.ads.internal.util.zzas;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;

public final class zzeeo implements zzedn {
    private final zzcqz zza;
    private final Context zzb;
    private final zzdom zzc;
    private final zzfca zzd;
    private final Executor zze;
    private final zzfqw zzf;

    public zzeeo(zzcqz zzcqz, Context context, Executor executor, zzdom zzdom, zzfca zzfca, zzfqw zzfqw) {
        this.zzb = context;
        this.zza = zzcqz;
        this.zze = executor;
        this.zzc = zzdom;
        this.zzd = zzfca;
        this.zzf = zzfqw;
    }

    public final ListenableFuture zza(zzfbr zzfbr, zzfbe zzfbe) {
        return zzfye.zzn(zzfye.zzh((Object) null), new zzeei(this, zzfbr, zzfbe), this.zze);
    }

    public final boolean zzb(zzfbr zzfbr, zzfbe zzfbe) {
        zzfbk zzfbk = zzfbe.zzt;
        return (zzfbk == null || zzfbk.zza == null) ? false : true;
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ ListenableFuture zzc(zzfbr zzfbr, zzfbe zzfbe, Object obj) throws Exception {
        View view;
        zzq zza2 = zzfce.zza(this.zzb, zzfbe.zzv);
        zzcfi zza3 = this.zzc.zza(zza2, zzfbe, zzfbr.zzb.zzb);
        zza3.zzZ(zzfbe.zzX);
        if (!((Boolean) zzba.zzc().zzb(zzbbr.zzhx)).booleanValue() || !zzfbe.zzah) {
            view = new zzdop(this.zzb, (View) zza3, (zzas) this.zzf.apply(zzfbe));
        } else {
            view = zzcrq.zza(this.zzb, (View) zza3, zzfbe);
        }
        zzcqd zza4 = this.zza.zza(new zzcst(zzfbr, zzfbe, (String) null), new zzcqj(view, zza3, new zzeej(zza3), zzfce.zzb(zza2)));
        zza4.zzh().zzi(zza3, false, (zzbit) null);
        zzcxa zzc2 = zza4.zzc();
        zzeek zzeek = new zzeek(zza3);
        zzfyo zzfyo = zzcan.zzf;
        zzc2.zzo(zzeek, zzfyo);
        zza4.zzh();
        zzfbk zzfbk = zzfbe.zzt;
        ListenableFuture zzj = zzdol.zzj(zza3, zzfbk.zzb, zzfbk.zza);
        if (zzfbe.zzN) {
            zzj.addListener(new zzeel(zza3), this.zze);
        }
        zzj.addListener(new zzeem(this, zza3), this.zze);
        return zzfye.zzm(zzj, new zzeen(zza4), zzfyo);
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzd(zzcfi zzcfi) {
        zzcfi.zzY();
        zzcge zzq = zzcfi.zzq();
        zzfl zzfl = this.zzd.zza;
        if (zzfl != null && zzq != null) {
            zzq.zzs(zzfl);
        }
    }
}
