package com.google.android.gms.internal.measurement;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import com.urbanairship.util.PendingIntentCompat;

public final class zzcc {
    public static final int zza;
    private static final int zzb;

    static {
        int i10;
        int i11 = Build.VERSION.SDK_INT;
        int i12 = 0;
        if (i11 >= 23) {
            i10 = 67108864;
        } else {
            i10 = 0;
        }
        zzb = i10;
        if (i11 >= 31) {
            i12 = PendingIntentCompat.FLAG_MUTABLE;
        }
        zza = i12;
    }

    public static PendingIntent zza(Context context, int i10, Intent intent, int i11) {
        return PendingIntent.getBroadcast(context, 0, intent, i11);
    }
}
