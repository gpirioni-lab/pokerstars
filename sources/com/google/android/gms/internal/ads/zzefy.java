package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.ads.internal.util.zze;
import com.google.android.gms.dynamic.ObjectWrapper;

public final class zzefy implements zzedt {
    private final Context zza;
    private final zzdfq zzb;

    public zzefy(Context context, zzdfq zzdfq) {
        this.zza = context;
        this.zzb = zzdfq;
    }

    public final /* bridge */ /* synthetic */ Object zza(zzfbr zzfbr, zzfbe zzfbe, zzedq zzedq) throws zzfcf, zzehf {
        zzefs zzefs = new zzefs(zzfbe, (zzbqc) zzedq.zzb, AdFormat.INTERSTITIAL);
        zzdeq zze = this.zzb.zze(new zzcst(zzfbr, zzfbe, zzedq.zza), new zzdet(zzefs, (zzcfi) null));
        zzefs.zzb(zze.zzc());
        ((zzefj) zzedq.zzc).zzc(zze.zzi());
        return zze.zzg();
    }

    public final void zzb(zzfbr zzfbr, zzfbe zzfbe, zzedq zzedq) throws zzfcf {
        try {
            ((zzbqc) zzedq.zzb).zzq(zzfbe.zzaa);
            ((zzbqc) zzedq.zzb).zzl(zzfbe.zzV, zzfbe.zzw.toString(), zzfbr.zza.zza.zzd, ObjectWrapper.wrap(this.zza), new zzefx(this, zzedq, (zzefw) null), (zzbol) zzedq.zzc);
        } catch (RemoteException e10) {
            zze.zzb("Remote exception loading a interstitial RTB ad", e10);
            throw new zzfcf(e10);
        }
    }
}
