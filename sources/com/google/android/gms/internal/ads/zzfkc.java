package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.IntentFilter;
import androidx.annotation.NonNull;

public final class zzfkc {
    /* access modifiers changed from: private */
    public static int zza = 2;

    public static void zza(@NonNull Context context) {
        context.registerReceiver(new zzfkb(), new IntentFilter("android.media.action.HDMI_AUDIO_PLUG"));
    }

    public static int zzb() {
        if (zzfjy.zza() != zzfiv.CTV) {
            return 2;
        }
        return zza;
    }
}
