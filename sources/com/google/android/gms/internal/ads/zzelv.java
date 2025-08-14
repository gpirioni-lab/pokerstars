package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.core.content.a;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.common.util.concurrent.ListenableFuture;

public final class zzelv implements zzesj {
    private final Context zza;

    zzelv(Context context) {
        this.zza = context;
    }

    public final int zza() {
        return 2;
    }

    public final ListenableFuture zzb() {
        boolean z10;
        if (!((Boolean) zzba.zzc().zzb(zzbbr.zzcF)).booleanValue()) {
            return zzfye.zzh((Object) null);
        }
        if (a.checkSelfPermission(this.zza, "com.google.android.gms.permission.AD_ID") == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        return zzfye.zzh(new zzelw(z10));
    }
}
