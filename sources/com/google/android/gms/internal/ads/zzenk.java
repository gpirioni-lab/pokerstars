package com.google.android.gms.internal.ads;

import com.google.android.gms.appset.AppSetIdInfo;

public final /* synthetic */ class zzenk implements zzfqw {
    public static final /* synthetic */ zzenk zza = new zzenk();

    private /* synthetic */ zzenk() {
    }

    public final Object apply(Object obj) {
        AppSetIdInfo appSetIdInfo = (AppSetIdInfo) obj;
        return new zzeno(appSetIdInfo.getId(), appSetIdInfo.getScope());
    }
}
