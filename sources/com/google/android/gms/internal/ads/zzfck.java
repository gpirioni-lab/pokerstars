package com.google.android.gms.internal.ads;

import androidx.annotation.VisibleForTesting;
import com.google.android.gms.ads.internal.client.zzay;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.zzt;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Iterator;
import java.util.List;

public final class zzfck {
    private final zzfbe zza;
    private final zzfbi zzb;
    private final zzech zzc;
    private final zzfik zzd;
    private final zzfhr zze;
    private final zzcob zzf;

    @VisibleForTesting
    public zzfck(zzech zzech, zzfik zzfik, zzfbe zzfbe, zzfbi zzfbi, zzcob zzcob, zzfhr zzfhr) {
        this.zza = zzfbe;
        this.zzb = zzfbi;
        this.zzc = zzech;
        this.zzd = zzfik;
        this.zzf = zzcob;
        this.zze = zzfhr;
    }

    public final void zza(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            zzb((String) it.next(), 2);
        }
    }

    public final void zzb(String str, int i10) {
        if (!this.zza.zzaj) {
            this.zzd.zzc(str, this.zze);
            return;
        }
        this.zzc.zzd(new zzecj(zzt.zzB().currentTimeMillis(), this.zzb.zzb, str, i10));
    }

    public final void zzc(List list, int i10) {
        ListenableFuture listenableFuture;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (((Boolean) zzba.zzc().zzb(zzbbr.zzjo)).booleanValue()) {
                listenableFuture = this.zzf.zzc(str, zzay.zze());
            } else {
                listenableFuture = zzfye.zzh(str);
            }
            zzfye.zzr(listenableFuture, new zzfcj(this, i10), zzcan.zza);
        }
    }
}
