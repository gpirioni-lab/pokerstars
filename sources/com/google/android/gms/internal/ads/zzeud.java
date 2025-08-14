package com.google.android.gms.internal.ads;

import com.google.android.gms.appset.AppSetIdInfo;
import com.google.common.util.concurrent.ListenableFuture;

public final /* synthetic */ class zzeud implements zzfxl {
    public static final /* synthetic */ zzeud zza = new zzeud();

    private /* synthetic */ zzeud() {
    }

    public final ListenableFuture zza(Object obj) {
        AppSetIdInfo appSetIdInfo = (AppSetIdInfo) obj;
        if (appSetIdInfo == null) {
            return zzfye.zzh(new zzeug((String) null, -1));
        }
        return zzfye.zzh(new zzeug(appSetIdInfo.getId(), appSetIdInfo.getScope()));
    }
}
