package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.zzt;
import java.io.IOException;
import java.util.Map;

final class zzbid implements zzbir {
    zzbid() {
    }

    public final /* bridge */ /* synthetic */ void zza(Object obj, Map map) {
        zzcfi zzcfi = (zzcfi) obj;
        try {
            zzfoi.zzj(zzcfi.getContext()).zzk();
            zzfoj.zzi(zzcfi.getContext()).zzj();
        } catch (IOException e10) {
            zzt.zzo().zzu(e10, "DefaultGmsgHandlers.ResetPaid");
        }
    }
}
