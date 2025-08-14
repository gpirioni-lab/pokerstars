package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.Executor;

public final class zzeec implements zzedt {
    private final Context zza;
    private final zzcpq zzb;
    private final Executor zzc;

    zzeec(Context context, zzcpq zzcpq, Executor executor) {
        this.zza = context;
        this.zzb = zzcpq;
        this.zzc = executor;
    }

    public final /* bridge */ /* synthetic */ Object zza(zzfbr zzfbr, zzfbe zzfbe, zzedq zzedq) throws zzfcf, zzehf {
        zzcpn zza2 = this.zzb.zza(new zzcst(zzfbr, zzfbe, zzedq.zza), new zzdet(new zzeeb(zzedq), (zzcfi) null), new zzcpo(zzfbe.zzab));
        zza2.zzd().zzo(new zzcns((zzfcw) zzedq.zzb), this.zzc);
        ((zzefj) zzedq.zzc).zzc(zza2.zzj());
        return zza2.zza();
    }

    public final void zzb(zzfbr zzfbr, zzfbe zzfbe, zzedq zzedq) throws zzfcf {
        ((zzfcw) zzedq.zzb).zzl(this.zza, zzfbr.zza.zza.zzd, zzfbe.zzw.toString(), (zzbol) zzedq.zzc);
    }
}
