package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.Executor;

public final class zzeij implements zzedt {
    private final Context zza;
    /* access modifiers changed from: private */
    public final Executor zzb;
    private final zzdnv zzc;

    public zzeij(Context context, Executor executor, zzdnv zzdnv) {
        this.zza = context;
        this.zzb = executor;
        this.zzc = zzdnv;
    }

    /* access modifiers changed from: private */
    public static final void zze(zzfbr zzfbr, zzfbe zzfbe, zzedq zzedq) {
        try {
            ((zzfcw) zzedq.zzb).zzk(zzfbr.zza.zza.zzd, zzfbe.zzw.toString());
        } catch (Exception e10) {
            zzcaa.zzk("Fail to load ad from adapter ".concat(String.valueOf(zzedq.zza)), e10);
        }
    }

    public final /* bridge */ /* synthetic */ Object zza(zzfbr zzfbr, zzfbe zzfbe, zzedq zzedq) throws zzfcf, zzehf {
        zzdnr zze = this.zzc.zze(new zzcst(zzfbr, zzfbe, zzedq.zza), new zzdns(new zzeif(zzedq)));
        zze.zzd().zzo(new zzcns((zzfcw) zzedq.zzb), this.zzb);
        zzcxp zze2 = zze.zze();
        zzcwg zzb2 = zze.zzb();
        ((zzefk) zzedq.zzc).zzc(new zzeii(this, zze.zza(), zzb2, zze2, zze.zzg()));
        return zze.zzk();
    }

    public final void zzb(zzfbr zzfbr, zzfbe zzfbe, zzedq zzedq) throws zzfcf {
        if (!((zzfcw) zzedq.zzb).zzC()) {
            ((zzefk) zzedq.zzc).zzd(new zzeih(this, zzfbr, zzfbe, zzedq));
            ((zzfcw) zzedq.zzb).zzh(this.zza, zzfbr.zza.zza.zzd, (String) null, (zzbvo) zzedq.zzc, zzfbe.zzw.toString());
            return;
        }
        zze(zzfbr, zzfbe, zzedq);
    }
}
