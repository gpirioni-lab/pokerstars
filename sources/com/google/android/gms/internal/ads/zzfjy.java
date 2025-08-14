package com.google.android.gms.internal.ads;

import android.app.UiModeManager;
import android.content.Context;

public final class zzfjy {
    private static UiModeManager zza;

    public static zzfiv zza() {
        int currentModeType = zza.getCurrentModeType();
        if (currentModeType == 1) {
            return zzfiv.MOBILE;
        }
        if (currentModeType != 4) {
            return zzfiv.OTHER;
        }
        return zzfiv.CTV;
    }

    public static void zzb(Context context) {
        if (context != null) {
            zza = (UiModeManager) context.getSystemService("uimode");
        }
    }
}
