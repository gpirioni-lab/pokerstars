package com.google.android.gms.ads.nonagon.signalgeneration;

import android.net.Uri;
import android.os.RemoteException;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.internal.ads.zzbbr;
import com.google.android.gms.internal.ads.zzbsr;
import com.google.android.gms.internal.ads.zzcaa;
import com.google.android.gms.internal.ads.zzfhr;
import com.google.android.gms.internal.ads.zzfya;
import java.util.List;

final class zzy implements zzfya {
    final /* synthetic */ zzbsr zza;
    final /* synthetic */ boolean zzb;
    final /* synthetic */ zzaa zzc;

    zzy(zzaa zzaa, zzbsr zzbsr, boolean z10) {
        this.zzc = zzaa;
        this.zza = zzbsr;
        this.zzb = z10;
    }

    public final void zza(Throwable th2) {
        try {
            zzbsr zzbsr = this.zza;
            String message = th2.getMessage();
            zzbsr.zze("Internal error: " + message);
        } catch (RemoteException e10) {
            zzcaa.zzh("", e10);
        }
    }

    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        List<Uri> list = (List) obj;
        try {
            zzaa.zzF(this.zzc, list);
            this.zza.zzf(list);
            if (this.zzc.zzu || this.zzb) {
                for (Uri uri : list) {
                    if (this.zzc.zzN(uri)) {
                        zzaa zzaa = this.zzc;
                        this.zzc.zzs.zzc(zzaa.zzW(uri, zzaa.zzC, IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE).toString(), (zzfhr) null);
                    } else {
                        if (((Boolean) zzba.zzc().zzb(zzbbr.zzhp)).booleanValue()) {
                            this.zzc.zzs.zzc(uri.toString(), (zzfhr) null);
                        }
                    }
                }
            }
        } catch (RemoteException e10) {
            zzcaa.zzh("", e10);
        }
    }
}
