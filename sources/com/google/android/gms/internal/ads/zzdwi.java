package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.regex.Pattern;

public final class zzdwi implements zzdxg {
    /* access modifiers changed from: private */
    public static final Pattern zza = Pattern.compile("Received error HTTP response code: (.*)");
    private final zzdvi zzb;
    private final zzfyo zzc;
    private final zzfca zzd;
    private final ScheduledExecutorService zze;
    /* access modifiers changed from: private */
    public final zzebe zzf;
    private final zzfhr zzg;
    private final Context zzh;

    zzdwi(Context context, zzfca zzfca, zzdvi zzdvi, zzfyo zzfyo, ScheduledExecutorService scheduledExecutorService, zzebe zzebe, zzfhr zzfhr) {
        this.zzh = context;
        this.zzd = zzfca;
        this.zzb = zzdvi;
        this.zzc = zzfyo;
        this.zze = scheduledExecutorService;
        this.zzf = zzebe;
        this.zzg = zzfhr;
    }

    public final ListenableFuture zzb(zzbun zzbun) {
        ListenableFuture zzb2 = this.zzb.zzb(zzbun);
        zzfhg zza2 = zzfhf.zza(this.zzh, 11);
        zzfhq.zzd(zzb2, zza2);
        ListenableFuture zzn = zzfye.zzn(zzb2, new zzdwf(this), this.zzc);
        if (((Boolean) zzba.zzc().zzb(zzbbr.zzfq)).booleanValue()) {
            zzn = zzfye.zzf(zzfye.zzo(zzn, (long) ((Integer) zzba.zzc().zzb(zzbbr.zzfr)).intValue(), TimeUnit.SECONDS, this.zze), TimeoutException.class, zzdwg.zza, zzcan.zzf);
        }
        zzfhq.zza(zzn, this.zzg, zza2);
        zzfye.zzr(zzn, new zzdwh(this), zzcan.zzf);
        return zzn;
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ ListenableFuture zzc(InputStream inputStream) throws Exception {
        return zzfye.zzh(new zzfbr(new zzfbo(this.zzd), zzfbq.zza(new InputStreamReader(inputStream))));
    }
}
