package com.google.android.gms.internal.gtm;

import android.content.Context;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.util.DefaultClock;
import java.util.HashMap;
import java.util.Map;

public final class zzrp {
    @VisibleForTesting
    final Map zza = new HashMap();
    private final Context zzb;
    private final zzse zzc;
    private final Clock zzd;
    private final Map zze;

    public zzrp(Context context) {
        HashMap hashMap = new HashMap();
        zzse zzse = new zzse(context);
        Clock instance = DefaultClock.getInstance();
        this.zzb = context;
        this.zzd = instance;
        this.zzc = zzse;
        this.zze = hashMap;
    }
}
