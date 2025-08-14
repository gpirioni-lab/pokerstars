package com.google.android.gms.internal.gtm;

import android.content.Context;
import androidx.annotation.VisibleForTesting;
import java.io.IOException;

@VisibleForTesting
public final class zzjc {
    private final Context zza;

    public zzjc(Context context) {
        this.zza = context;
    }

    public final String[] zza() throws IOException {
        return this.zza.getAssets().list("");
    }

    public final String[] zzb(String str) throws IOException {
        return this.zza.getAssets().list("containers");
    }
}
