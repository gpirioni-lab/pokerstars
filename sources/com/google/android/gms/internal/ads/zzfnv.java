package com.google.android.gms.internal.ads;

import java.net.URL;
import java.net.URLConnection;

public final /* synthetic */ class zzfnv implements zzfny {
    public final /* synthetic */ URL zza;

    public /* synthetic */ zzfnv(URL url) {
        this.zza = url;
    }

    public final URLConnection zza() {
        return this.zza.openConnection();
    }
}
