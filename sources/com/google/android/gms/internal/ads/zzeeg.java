package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.ads.internal.util.zze;
import com.google.android.gms.dynamic.ObjectWrapper;

public final class zzeeg implements zzedt {
    private final Context zza;
    private final zzcpq zzb;

    zzeeg(Context context, zzcpq zzcpq) {
        this.zza = context;
        this.zzb = zzcpq;
    }

    public final /* bridge */ /* synthetic */ Object zza(zzfbr zzfbr, zzfbe zzfbe, zzedq zzedq) throws zzfcf, zzehf {
        zzefs zzefs = new zzefs(zzfbe, (zzbqc) zzedq.zzb, AdFormat.APP_OPEN_AD);
        zzcpn zza2 = this.zzb.zza(new zzcst(zzfbr, zzfbe, zzedq.zza), new zzdet(zzefs, (zzcfi) null), new zzcpo(zzfbe.zzab));
        zzefs.zzb(zza2.zzc());
        ((zzefj) zzedq.zzc).zzc(zza2.zzi());
        return zza2.zza();
    }

    public final void zzb(zzfbr zzfbr, zzfbe zzfbe, zzedq zzedq) throws zzfcf {
        try {
            ((zzbqc) zzedq.zzb).zzq(zzfbe.zzaa);
            ((zzbqc) zzedq.zzb).zzi(zzfbe.zzV, zzfbe.zzw.toString(), zzfbr.zza.zza.zzd, ObjectWrapper.wrap(this.zza), new zzeef(zzedq, (zzeee) null), (zzbol) zzedq.zzc);
        } catch (RemoteException e10) {
            zze.zzb("Remote exception loading an app open RTB ad", e10);
            throw new zzfcf(e10);
        }
    }
}
