package com.google.android.gms.internal.ads;

import com.google.android.gms.appset.AppSetIdInfo;
import com.google.common.util.concurrent.ListenableFuture;

public final /* synthetic */ class zzenl implements zzfxl {
    public static final /* synthetic */ zzenl zza = new zzenl();

    private /* synthetic */ zzenl() {
    }

    public final ListenableFuture zza(Object obj) {
        AppSetIdInfo appSetIdInfo = (AppSetIdInfo) obj;
        if (appSetIdInfo == null) {
            return zzfye.zzh(new zzeno((String) null, -1));
        }
        return zzfye.zzh(new zzeno(appSetIdInfo.getId(), appSetIdInfo.getScope()));
    }
}
