package com.urbanairship.util;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;

public class PendingIntentCompat {
    public static final int FLAG_MUTABLE = 33554432;

    private PendingIntentCompat() {
    }

    private static int a(int i10) {
        return (Build.VERSION.SDK_INT < 23 || (33554432 & i10) != 0) ? i10 : i10 | 67108864;
    }

    public static PendingIntent getActivity(Context context, int i10, Intent intent, int i11) {
        return PendingIntent.getActivity(context, i10, intent, a(i11));
    }

    public static PendingIntent getBroadcast(Context context, int i10, Intent intent, int i11) {
        return PendingIntent.getBroadcast(context, i10, intent, a(i11));
    }

    public static PendingIntent getService(Context context, int i10, Intent intent, int i11) {
        return PendingIntent.getService(context, i10, intent, a(i11));
    }
}
