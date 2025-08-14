package com.google.android.gms.internal.ads;

import androidx.privacysandbox.ads.adservices.topics.c;
import com.google.android.gms.ads.internal.zzt;
import com.google.common.util.concurrent.ListenableFuture;

public final /* synthetic */ class zzcna implements zzfxl {
    public static final /* synthetic */ zzcna zza = new zzcna();

    private /* synthetic */ zzcna() {
    }

    public final ListenableFuture zza(Object obj) {
        zzt.zzo().zzu((Throwable) obj, "GetTopicsApiWithRecordObservationActionHandler");
        return zzfye.zzh(new c(zzfud.zzl()));
    }
}
