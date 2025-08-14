package com.google.android.gms.internal.ads;

import android.annotation.SuppressLint;
import android.content.Context;

public final class zzfpd {
    @SuppressLint({"RestrictedApi"})
    public static zzfpc zza(Context context) {
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        return new zzfpe(new zzfpk(context));
    }
}
