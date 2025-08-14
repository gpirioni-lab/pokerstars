package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.client.zzay;
import com.google.common.util.concurrent.ListenableFuture;

public final class zzbza {
    public final ListenableFuture zza(Context context, int i10) {
        zzcas zzcas = new zzcas();
        zzay.zzb();
        if (zzbzt.zzt(context)) {
            zzcan.zza.execute(new zzbyz(this, context, zzcas));
        }
        return zzcas;
    }
}
