package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.dynamic.ObjectWrapper;

public final /* synthetic */ class zzbxv implements zzbye {
    public final /* synthetic */ Context zza;
    public final /* synthetic */ String zzb;

    public /* synthetic */ zzbxv(Context context, String str) {
        this.zza = context;
        this.zzb = str;
    }

    public final void zza(zzcgz zzcgz) {
        Context context = this.zza;
        zzcgz.zzs(ObjectWrapper.wrap(context), this.zzb, context.getPackageName());
    }
}
