package com.google.android.gms.internal.ads;

import android.util.Base64;
import androidx.privacysandbox.ads.adservices.topics.c;
import androidx.privacysandbox.ads.adservices.topics.e;
import com.google.common.util.concurrent.ListenableFuture;

public final /* synthetic */ class zzesw implements zzfxl {
    public static final /* synthetic */ zzesw zza = new zzesw();

    private /* synthetic */ zzesw() {
    }

    public final ListenableFuture zza(Object obj) {
        zzgvi zza2 = zzgvj.zza();
        for (e next : ((c) obj).a()) {
            zzgvg zza3 = zzgvh.zza();
            zza3.zzc(next.c());
            zza3.zza(next.a());
            zza3.zzb(next.b());
            zza2.zza((zzgvh) zza3.zzal());
        }
        return zzfye.zzh(new zzeta(Base64.encodeToString(((zzgvj) zza2.zzal()).zzax(), 1), 1, (zzesz) null));
    }
}
