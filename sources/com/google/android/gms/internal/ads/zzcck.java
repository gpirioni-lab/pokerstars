package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.client.zzay;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.util.zzbc;
import com.google.android.gms.ads.internal.util.zzbd;
import com.google.android.gms.ads.internal.util.zzbf;
import com.google.android.gms.ads.internal.util.zze;
import com.google.android.gms.ads.internal.util.zzk;
import com.google.android.gms.ads.internal.util.zzs;
import com.google.android.gms.ads.internal.zzt;
import com.sumsub.sentry.Device;
import java.util.concurrent.TimeUnit;

public final class zzcck {
    private final Context zza;
    private final String zzb;
    private final zzcag zzc;
    @Nullable
    private final zzbcg zzd;
    @Nullable
    private final zzbcj zze;
    private final zzbf zzf;
    private final long[] zzg;
    private final String[] zzh;
    private boolean zzi = false;
    private boolean zzj = false;
    private boolean zzk = false;
    private boolean zzl = false;
    private boolean zzm;
    private zzcbp zzn;
    private boolean zzo;
    private boolean zzp;
    private long zzq = -1;

    public zzcck(Context context, zzcag zzcag, String str, @Nullable zzbcj zzbcj, @Nullable zzbcg zzbcg) {
        zzbd zzbd = new zzbd();
        zzbd zzbd2 = zzbd;
        zzbd2.zza("min_1", Double.MIN_VALUE, 1.0d);
        zzbd2.zza("1_5", 1.0d, 5.0d);
        zzbd2.zza("5_10", 5.0d, 10.0d);
        zzbd2.zza("10_20", 10.0d, 20.0d);
        zzbd2.zza("20_30", 20.0d, 30.0d);
        zzbd2.zza("30_max", 30.0d, Double.MAX_VALUE);
        this.zzf = zzbd.zzb();
        this.zza = context;
        this.zzc = zzcag;
        this.zzb = str;
        this.zze = zzbcj;
        this.zzd = zzbcg;
        String str2 = (String) zzba.zzc().zzb(zzbbr.zzA);
        if (str2 == null) {
            this.zzh = new String[0];
            this.zzg = new long[0];
            return;
        }
        String[] split = TextUtils.split(str2, ",");
        int length = split.length;
        this.zzh = new String[length];
        this.zzg = new long[length];
        for (int i10 = 0; i10 < split.length; i10++) {
            try {
                this.zzg[i10] = Long.parseLong(split[i10]);
            } catch (NumberFormatException e10) {
                zzcaa.zzk("Unable to parse frame hash target time number.", e10);
                this.zzg[i10] = -1;
            }
        }
    }

    public final void zza(zzcbp zzcbp) {
        zzbcb.zza(this.zze, this.zzd, "vpc2");
        this.zzi = true;
        this.zze.zzd("vpn", zzcbp.zzj());
        this.zzn = zzcbp;
    }

    public final void zzb() {
        if (this.zzi && !this.zzj) {
            zzbcb.zza(this.zze, this.zzd, "vfr2");
            this.zzj = true;
        }
    }

    public final void zzc() {
        this.zzm = true;
        if (this.zzj && !this.zzk) {
            zzbcb.zza(this.zze, this.zzd, "vfp2");
            this.zzk = true;
        }
    }

    public final void zzd() {
        if (((Boolean) zzbdy.zza.zze()).booleanValue() && !this.zzo) {
            Bundle bundle = new Bundle();
            bundle.putString(SessionDescription.ATTR_TYPE, "native-player-metrics");
            bundle.putString("request", this.zzb);
            bundle.putString("player", this.zzn.zzj());
            for (zzbc zzbc : this.zzf.zza()) {
                String valueOf = String.valueOf(zzbc.zza);
                bundle.putString("fps_c_".concat(valueOf), Integer.toString(zzbc.zze));
                String valueOf2 = String.valueOf(zzbc.zza);
                bundle.putString("fps_p_".concat(valueOf2), Double.toString(zzbc.zzd));
            }
            int i10 = 0;
            while (true) {
                long[] jArr = this.zzg;
                if (i10 < jArr.length) {
                    String str = this.zzh[i10];
                    if (str != null) {
                        bundle.putString("fh_".concat(Long.valueOf(jArr[i10]).toString()), str);
                    }
                    i10++;
                } else {
                    zzt.zzp();
                    Context context = this.zza;
                    String str2 = this.zzc.zza;
                    zzt.zzp();
                    bundle.putString(Device.F, zzs.zzp());
                    zzbbj zzbbj = zzbbr.zza;
                    bundle.putString("eids", TextUtils.join(",", zzba.zza().zza()));
                    zzay.zzb();
                    zzbzt.zzw(context, str2, "gmob-apps", bundle, true, new zzk(context, str2));
                    this.zzo = true;
                    return;
                }
            }
        }
    }

    public final void zze() {
        this.zzm = false;
    }

    public final void zzf(zzcbp zzcbp) {
        long j10;
        if (this.zzk && !this.zzl) {
            if (zze.zzc() && !this.zzl) {
                zze.zza("VideoMetricsMixin first frame");
            }
            zzbcb.zza(this.zze, this.zzd, "vff2");
            this.zzl = true;
        }
        long nanoTime = zzt.zzB().nanoTime();
        if (this.zzm && this.zzp && this.zzq != -1) {
            this.zzf.zzb(((double) TimeUnit.SECONDS.toNanos(1)) / ((double) (nanoTime - this.zzq)));
        }
        this.zzp = this.zzm;
        this.zzq = nanoTime;
        long longValue = ((Long) zzba.zzc().zzb(zzbbr.zzB)).longValue();
        long zza2 = (long) zzcbp.zza();
        int i10 = 0;
        while (true) {
            String[] strArr = this.zzh;
            if (i10 >= strArr.length) {
                return;
            }
            if (strArr[i10] == null && longValue > Math.abs(zza2 - this.zzg[i10])) {
                String[] strArr2 = this.zzh;
                int i11 = 8;
                Bitmap bitmap = zzcbp.getBitmap(8, 8);
                long j11 = 63;
                long j12 = 0;
                int i12 = 0;
                while (i12 < i11) {
                    int i13 = 0;
                    while (i13 < i11) {
                        int pixel = bitmap.getPixel(i13, i12);
                        if (Color.blue(pixel) + Color.red(pixel) + Color.green(pixel) > 128) {
                            j10 = 1;
                        } else {
                            j10 = 0;
                        }
                        j12 |= j10 << ((int) j11);
                        j11--;
                        i13++;
                        i11 = 8;
                    }
                    i12++;
                    i11 = 8;
                }
                strArr2[i10] = String.format("%016X", new Object[]{Long.valueOf(j12)});
                return;
            }
            zzcbp zzcbp2 = zzcbp;
            i10++;
        }
    }
}
