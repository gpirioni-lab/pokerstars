package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.ads.internal.util.zze;
import com.google.android.gms.dynamic.ObjectWrapper;

public final class zzehr implements zzedt {
    private final Context zza;
    private final zzdnv zzb;

    public zzehr(Context context, zzdnv zzdnv) {
        this.zza = context;
        this.zzb = zzdnv;
    }

    public final /* bridge */ /* synthetic */ Object zza(zzfbr zzfbr, zzfbe zzfbe, zzedq zzedq) throws zzfcf, zzehf {
        zzefs zzefs = new zzefs(zzfbe, (zzbqc) zzedq.zzb, AdFormat.REWARDED);
        zzdnr zze = this.zzb.zze(new zzcst(zzfbr, zzfbe, zzedq.zza), new zzdns(zzefs));
        zzefs.zzb(zze.zzc());
        ((zzefj) zzedq.zzc).zzc(zze.zzn());
        return zze.zzk();
    }

    public final void zzb(zzfbr zzfbr, zzfbe zzfbe, zzedq zzedq) throws zzfcf {
        try {
            ((zzbqc) zzedq.zzb).zzq(zzfbe.zzaa);
            if (zzfbr.zza.zza.zzo.zza == 3) {
                ((zzbqc) zzedq.zzb).zzo(zzfbe.zzV, zzfbe.zzw.toString(), zzfbr.zza.zza.zzd, ObjectWrapper.wrap(this.zza), new zzehq(this, zzedq, (zzehp) null), (zzbol) zzedq.zzc);
            } else {
                ((zzbqc) zzedq.zzb).zzp(zzfbe.zzV, zzfbe.zzw.toString(), zzfbr.zza.zza.zzd, ObjectWrapper.wrap(this.zza), new zzehq(this, zzedq, (zzehp) null), (zzbol) zzedq.zzc);
            }
        } catch (RemoteException e10) {
            zze.zzb("Remote exception loading a rewarded RTB ad", e10);
        }
    }
}
