package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;
import org.json.JSONObject;

public final /* synthetic */ class zzdzt implements zzfxl {
    public static final /* synthetic */ zzdzt zza = new zzdzt();

    private /* synthetic */ zzdzt() {
    }

    public final ListenableFuture zza(Object obj) {
        return zzfye.zzh(new ByteArrayInputStream(((JSONObject) obj).toString().getBytes(StandardCharsets.UTF_8)));
    }
}
