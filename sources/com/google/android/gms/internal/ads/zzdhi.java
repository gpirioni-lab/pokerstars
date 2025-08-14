package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.zzt;
import java.util.UUID;
import org.json.JSONObject;

public final class zzdhi implements zzgyt {
    private final zzgzg zza;
    private final zzgzg zzb;

    public zzdhi(zzgzg zzgzg, zzgzg zzgzg2) {
        this.zza = zzgzg;
        this.zzb = zzgzg2;
    }

    public final /* bridge */ /* synthetic */ Object zzb() {
        zzcag zza2 = ((zzchv) this.zza).zza();
        zzt.zzp();
        return new zzaub(UUID.randomUUID().toString(), zza2, "native", new JSONObject(), false, true);
    }
}
