package com.google.android.gms.internal.ads;

import android.util.JsonWriter;

public final /* synthetic */ class zzbzv implements zzbzy {
    public final /* synthetic */ String zza;

    public /* synthetic */ zzbzv(String str) {
        this.zza = str;
    }

    public final void zza(JsonWriter jsonWriter) {
        String str = this.zza;
        int i10 = zzbzz.zza;
        jsonWriter.name("params").beginObject();
        if (str != null) {
            jsonWriter.name("error_description").value(str);
        }
        jsonWriter.endObject();
    }
}
