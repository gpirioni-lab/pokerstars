package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.Executor;

public final class zzehn implements zzedt {
    private final Context zza;
    private final Executor zzb;
    private final zzdnv zzc;

    public zzehn(Context context, Executor executor, zzdnv zzdnv) {
        this.zza = context;
        this.zzb = executor;
        this.zzc = zzdnv;
    }

    public final /* bridge */ /* synthetic */ Object zza(zzfbr zzfbr, zzfbe zzfbe, zzedq zzedq) throws zzfcf, zzehf {
        zzdnr zze = this.zzc.zze(new zzcst(zzfbr, zzfbe, zzedq.zza), new zzdns(new zzehm(zzedq)));
        zze.zzd().zzo(new zzcns((zzfcw) zzedq.zzb), this.zzb);
        ((zzefj) zzedq.zzc).zzc(zze.zzm());
        return zze.zzk();
    }

    public final void zzb(zzfbr zzfbr, zzfbe zzfbe, zzedq zzedq) throws zzfcf {
        try {
            zzfca zzfca = zzfbr.zza.zza;
            if (zzfca.zzo.zza == 3) {
                ((zzfcw) zzedq.zzb).zzr(this.zza, zzfca.zzd, zzfbe.zzw.toString(), (zzbol) zzedq.zzc);
            } else {
                ((zzfcw) zzedq.zzb).zzq(this.zza, zzfca.zzd, zzfbe.zzw.toString(), (zzbol) zzedq.zzc);
            }
        } catch (Exception e10) {
            zzcaa.zzk("Fail to load ad from adapter ".concat(String.valueOf(zzedq.zza)), e10);
        }
    }
}
