package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.util.zzbu;
import java.util.concurrent.Executor;

public final class zzefu implements zzedt {
    private final Context zza;
    private final zzdfq zzb;
    private final zzcag zzc;
    private final Executor zzd;

    public zzefu(Context context, zzcag zzcag, zzdfq zzdfq, Executor executor) {
        this.zza = context;
        this.zzc = zzcag;
        this.zzb = zzdfq;
        this.zzd = executor;
    }

    public final /* bridge */ /* synthetic */ Object zza(zzfbr zzfbr, zzfbe zzfbe, zzedq zzedq) throws zzfcf, zzehf {
        zzdeq zze = this.zzb.zze(new zzcst(zzfbr, zzfbe, zzedq.zza), new zzdet(new zzeft(this, zzedq), (zzcfi) null));
        zze.zzd().zzo(new zzcns((zzfcw) zzedq.zzb), this.zzd);
        ((zzefj) zzedq.zzc).zzc(zze.zzj());
        return zze.zzg();
    }

    public final void zzb(zzfbr zzfbr, zzfbe zzfbe, zzedq zzedq) throws zzfcf {
        ((zzfcw) zzedq.zzb).zzo(this.zza, zzfbr.zza.zza.zzd, zzfbe.zzw.toString(), zzbu.zzl(zzfbe.zzt), (zzbol) zzedq.zzc);
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzc(zzedq zzedq, boolean z10, Context context, zzcwv zzcwv) throws zzdfx {
        try {
            ((zzfcw) zzedq.zzb).zzv(z10);
            if (this.zzc.zzc < ((Integer) zzba.zzc().zzb(zzbbr.zzaF)).intValue()) {
                ((zzfcw) zzedq.zzb).zzx();
            } else {
                ((zzfcw) zzedq.zzb).zzy(context);
            }
        } catch (zzfcf e10) {
            zzcaa.zzi("Cannot show interstitial.");
            throw new zzdfx(e10.getCause());
        }
    }
}
