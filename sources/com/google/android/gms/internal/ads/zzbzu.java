package com.google.android.gms.internal.ads;

import android.util.JsonWriter;
import java.util.Map;

public final /* synthetic */ class zzbzu implements zzbzy {
    public final /* synthetic */ int zza;
    public final /* synthetic */ Map zzb;

    public /* synthetic */ zzbzu(int i10, Map map) {
        this.zza = i10;
        this.zzb = map;
    }

    public final void zza(JsonWriter jsonWriter) {
        zzbzz.zzb(this.zza, this.zzb, jsonWriter);
    }
}
