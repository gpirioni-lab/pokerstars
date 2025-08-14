package com.google.android.gms.ads.internal.util;

import android.content.Context;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.common.util.ClientLibraryUtils;
import com.google.android.gms.internal.ads.zzakx;
import com.google.android.gms.internal.ads.zzals;
import com.google.android.gms.internal.ads.zzamd;
import com.google.android.gms.internal.ads.zzamv;
import com.google.android.gms.internal.ads.zzbbr;
import com.google.android.gms.internal.ads.zzbzz;
import com.google.android.gms.internal.ads.zzcaa;
import com.google.android.gms.internal.ads.zzcas;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.firebase.perf.FirebasePerformance;
import java.util.Map;

public final class zzbo {
    @Deprecated
    public static final zzbj zza = new zzbg();
    private static zzals zzb;
    private static final Object zzc = new Object();

    public zzbo(Context context) {
        zzals zzals;
        context = context.getApplicationContext() != null ? context.getApplicationContext() : context;
        synchronized (zzc) {
            if (zzb == null) {
                zzbbr.zza(context);
                if (!ClientLibraryUtils.isPackageSide()) {
                    if (((Boolean) zzba.zzc().zzb(zzbbr.zzem)).booleanValue()) {
                        zzals = zzax.zzb(context);
                        zzb = zzals;
                    }
                }
                zzals = zzamv.zza(context, (zzamd) null);
                zzb = zzals;
            }
        }
    }

    public final ListenableFuture zza(String str) {
        zzcas zzcas = new zzcas();
        zzb.zza(new zzbn(str, (Map) null, zzcas));
        return zzcas;
    }

    public final ListenableFuture zzb(int i10, String str, @Nullable Map map, @Nullable byte[] bArr) {
        String str2 = str;
        zzbl zzbl = new zzbl((zzbk) null);
        zzbh zzbh = new zzbh(this, str2, zzbl);
        zzbzz zzbzz = new zzbzz((String) null);
        zzbi zzbi = new zzbi(this, i10, str, zzbl, zzbh, bArr, map, zzbzz);
        if (zzbzz.zzk()) {
            try {
                zzbzz.zzd(str2, FirebasePerformance.HttpMethod.GET, zzbi.zzl(), zzbi.zzx());
            } catch (zzakx e10) {
                zzcaa.zzj(e10.getMessage());
            }
        }
        zzb.zza(zzbi);
        return zzbl;
    }
}
