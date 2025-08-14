package com.google.android.gms.ads.nonagon.signalgeneration;

import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.internal.ads.zzbbr;
import com.google.android.gms.internal.ads.zzcvn;
import com.google.android.gms.internal.ads.zzffy;
import com.google.android.gms.internal.ads.zzfge;
import com.google.android.gms.internal.ads.zzgyt;
import com.google.android.gms.internal.ads.zzgzg;
import java.util.concurrent.TimeUnit;

public final class zzai implements zzgyt {
    private final zzgzg zza;
    private final zzgzg zzb;
    private final zzgzg zzc;

    public zzai(zzgzg zzgzg, zzgzg zzgzg2, zzgzg zzgzg3) {
        this.zza = zzgzg;
        this.zzb = zzgzg2;
        this.zzc = zzgzg3;
    }

    public final /* bridge */ /* synthetic */ Object zzb() {
        return ((zzfge) this.zza.zzb()).zzb(zzffy.GENERATE_SIGNALS, ((zzcvn) this.zzc).zzb().zzc()).zzf(((zzal) this.zzb).zzb()).zzi((long) ((Integer) zzba.zzc().zzb(zzbbr.zzfr)).intValue(), TimeUnit.SECONDS).zza();
    }
}
