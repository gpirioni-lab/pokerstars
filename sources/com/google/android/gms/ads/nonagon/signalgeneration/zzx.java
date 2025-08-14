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
import java.util.ArrayList;
import java.util.Iterator;

final class zzx implements zzfya {
    final /* synthetic */ zzbsr zza;
    final /* synthetic */ boolean zzb;
    final /* synthetic */ zzaa zzc;

    zzx(zzaa zzaa, zzbsr zzbsr, boolean z10) {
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
        ArrayList arrayList = (ArrayList) obj;
        try {
            this.zza.zzf(arrayList);
            if (this.zzc.zzt || this.zzb) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Uri uri = (Uri) it.next();
                    if (this.zzc.zzO(uri)) {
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
