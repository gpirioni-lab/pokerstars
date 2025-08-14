package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import android.view.View;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.ExecutionException;

public final class zzeey implements zzedt {
    private final Context zza;
    private final zzcqz zzb;
    /* access modifiers changed from: private */
    public View zzc;
    /* access modifiers changed from: private */
    public zzboo zzd;

    public zzeey(Context context, zzcqz zzcqz) {
        this.zza = context;
        this.zzb = zzcqz;
    }

    public final /* bridge */ /* synthetic */ Object zza(zzfbr zzfbr, zzfbe zzfbe, zzedq zzedq) throws zzfcf, zzehf {
        View view;
        if (!((Boolean) zzba.zzc().zzb(zzbbr.zzhx)).booleanValue() || !zzfbe.zzah) {
            view = this.zzc;
        } else {
            try {
                view = (View) ObjectWrapper.unwrap(this.zzd.zze());
                boolean zzf = this.zzd.zzf();
                if (view == null) {
                    throw new zzfcf(new Exception("BannerRtbAdapterWrapper interscrollerView should not be null"));
                } else if (zzf) {
                    try {
                        view = (View) zzfye.zzn(zzfye.zzh((Object) null), new zzeeu(this, view, zzfbe), zzcan.zze).get();
                    } catch (InterruptedException | ExecutionException e10) {
                        throw new zzfcf(e10);
                    }
                }
            } catch (RemoteException e11) {
                throw new zzfcf(e11);
            }
        }
        zzcqd zza2 = this.zzb.zza(new zzcst(zzfbr, zzfbe, zzedq.zza), new zzcqj(view, (zzcfi) null, new zzeev(zzedq), (zzfbf) zzfbe.zzv.get(0)));
        zza2.zzg().zza(view);
        ((zzefj) zzedq.zzc).zzc(zza2.zzi());
        return zza2.zza();
    }

    public final void zzb(zzfbr zzfbr, zzfbe zzfbe, zzedq zzedq) throws zzfcf {
        try {
            ((zzbqc) zzedq.zzb).zzq(zzfbe.zzaa);
            if (!((Boolean) zzba.zzc().zzb(zzbbr.zzhx)).booleanValue() || !zzfbe.zzah) {
                ((zzbqc) zzedq.zzb).zzj(zzfbe.zzV, zzfbe.zzw.toString(), zzfbr.zza.zza.zzd, ObjectWrapper.wrap(this.zza), new zzeex(this, zzedq, (zzeew) null), (zzbol) zzedq.zzc, zzfbr.zza.zza.zze);
            } else {
                ((zzbqc) zzedq.zzb).zzk(zzfbe.zzV, zzfbe.zzw.toString(), zzfbr.zza.zza.zzd, ObjectWrapper.wrap(this.zza), new zzeex(this, zzedq, (zzeew) null), (zzbol) zzedq.zzc, zzfbr.zza.zza.zze);
            }
        } catch (RemoteException e10) {
            throw new zzfcf(e10);
        }
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ ListenableFuture zzc(View view, zzfbe zzfbe, Object obj) throws Exception {
        return zzfye.zzh(zzcrq.zza(this.zza, view, zzfbe));
    }
}
