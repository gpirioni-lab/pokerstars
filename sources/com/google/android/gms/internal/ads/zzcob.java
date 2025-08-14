package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.Uri;
import android.view.InputEvent;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.util.zzg;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Random;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public final class zzcob {
    /* access modifiers changed from: private */
    public final Context zza;
    private final zzg zzb;
    private final zzedj zzc;
    private final zzdor zzd;
    /* access modifiers changed from: private */
    public final zzfyo zze;
    private final Executor zzf;
    private final ScheduledExecutorService zzg;
    /* access modifiers changed from: private */
    public zzbth zzh;

    zzcob(Context context, zzg zzg2, zzedj zzedj, zzdor zzdor, zzfyo zzfyo, zzfyo zzfyo2, ScheduledExecutorService scheduledExecutorService) {
        this.zza = context;
        this.zzb = zzg2;
        this.zzc = zzedj;
        this.zzd = zzdor;
        this.zze = zzfyo;
        this.zzf = zzfyo2;
        this.zzg = scheduledExecutorService;
    }

    private final ListenableFuture zzj(String str, InputEvent inputEvent, Random random) {
        Uri.Builder buildUpon = Uri.parse(str).buildUpon();
        if (!str.contains((CharSequence) zzba.zzc().zzb(zzbbr.zzjp)) || this.zzb.zzQ()) {
            return zzfye.zzh(str);
        }
        long nextInt = (long) random.nextInt(Integer.MAX_VALUE);
        buildUpon.appendQueryParameter((String) zzba.zzc().zzb(zzbbr.zzjq), String.valueOf(nextInt));
        if (inputEvent == null) {
            buildUpon.appendQueryParameter((String) zzba.zzc().zzb(zzbbr.zzjr), "11");
            return zzfye.zzh(buildUpon.toString());
        }
        return zzfye.zzf(zzfye.zzn(zzfxv.zzu(this.zzc.zza()), new zzcnu(this, buildUpon, str, inputEvent), this.zzf), Throwable.class, new zzcnv(this, buildUpon), this.zze);
    }

    public final ListenableFuture zzc(String str, Random random) {
        return zzfye.zzf(zzj(str, this.zzd.zza(), random), Throwable.class, new zzcnw(str), this.zze);
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ ListenableFuture zzd(Uri.Builder builder, String str, InputEvent inputEvent, Integer num) throws Exception {
        int intValue = num.intValue();
        zzedj zzedj = this.zzc;
        if (intValue == 1) {
            Uri.Builder buildUpon = builder.build().buildUpon();
            buildUpon.appendQueryParameter((String) zzba.zzc().zzb(zzbbr.zzjs), IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
            buildUpon.appendQueryParameter((String) zzba.zzc().zzb(zzbbr.zzjr), "12");
            if (str.contains((CharSequence) zzba.zzc().zzb(zzbbr.zzjt))) {
                buildUpon.authority((String) zzba.zzc().zzb(zzbbr.zzju));
            }
            return zzfye.zzn(zzfxv.zzu(zzedj.zzb(buildUpon.build(), inputEvent)), new zzcnx(builder), this.zzf);
        }
        builder.appendQueryParameter((String) zzba.zzc().zzb(zzbbr.zzjr), "10");
        return zzfye.zzh(builder.toString());
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ ListenableFuture zze(Uri.Builder builder, Throwable th2) throws Exception {
        this.zze.zza(new zzcnt(this, th2));
        builder.appendQueryParameter((String) zzba.zzc().zzb(zzbbr.zzjr), "9");
        return zzfye.zzh(builder.toString());
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzh(Throwable th2) {
        zzbth zza2 = zzbtf.zza(this.zza);
        this.zzh = zza2;
        zza2.zzf(th2, "AttributionReporting");
    }

    public final void zzi(String str, zzfik zzfik, Random random) {
        zzfye.zzr(zzfye.zzo(zzj(str, this.zzd.zza(), random), (long) ((Integer) zzba.zzc().zzb(zzbbr.zzjv)).intValue(), TimeUnit.MILLISECONDS, this.zzg), new zzcoa(this, zzfik, str), this.zze);
    }
}
