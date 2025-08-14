package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.dynamic.ObjectWrapper;

public final class zzegn implements zzedt {
    private final Context zza;
    private final zzdgm zzb;
    /* access modifiers changed from: private */
    public zzbou zzc;
    private final zzcag zzd;

    public zzegn(Context context, zzdgm zzdgm, zzcag zzcag) {
        this.zza = context;
        this.zzb = zzdgm;
        this.zzd = zzcag;
    }

    public final /* bridge */ /* synthetic */ Object zza(zzfbr zzfbr, zzfbe zzfbe, zzedq zzedq) throws zzfcf, zzehf {
        if (zzfbr.zza.zza.zzg.contains(Integer.toString(6))) {
            zzdic zzt = zzdic.zzt(this.zzc);
            if (zzfbr.zza.zza.zzg.contains(Integer.toString(zzt.zzc()))) {
                zzdie zze = this.zzb.zze(new zzcst(zzfbr, zzfbe, zzedq.zza), new zzdio(zzt), new zzdkf((zzbor) null, (zzboq) null, this.zzc));
                ((zzefj) zzedq.zzc).zzc(zze.zzi());
                return zze.zza();
            }
            throw new zzehf(1, "No corresponding native ad listener");
        }
        throw new zzehf(2, "Unified must be used for RTB.");
    }

    public final void zzb(zzfbr zzfbr, zzfbe zzfbe, zzedq zzedq) throws zzfcf {
        try {
            ((zzbqc) zzedq.zzb).zzq(zzfbe.zzaa);
            if (this.zzd.zzc < ((Integer) zzba.zzc().zzb(zzbbr.zzbE)).intValue()) {
                ((zzbqc) zzedq.zzb).zzm(zzfbe.zzV, zzfbe.zzw.toString(), zzfbr.zza.zza.zzd, ObjectWrapper.wrap(this.zza), new zzegm(this, zzedq, (zzegl) null), (zzbol) zzedq.zzc);
            } else {
                ((zzbqc) zzedq.zzb).zzn(zzfbe.zzV, zzfbe.zzw.toString(), zzfbr.zza.zza.zzd, ObjectWrapper.wrap(this.zza), new zzegm(this, zzedq, (zzegl) null), (zzbol) zzedq.zzc, zzfbr.zza.zza.zzi);
            }
        } catch (RemoteException e10) {
            throw new zzfcf(e10);
        }
    }
}
