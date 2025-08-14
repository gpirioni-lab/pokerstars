package com.google.android.gms.tagmanager;

import android.util.Log;
import com.google.android.gms.analytics.Logger;

final class zzfq implements Logger {
    zzfq() {
    }

    public final void error(Exception exc) {
        Log.e("GoogleTagManager", "", exc);
    }

    public final int getLogLevel() {
        int i10 = zzdg.zza;
        if (i10 == 2) {
            return 0;
        }
        if (i10 == 3 || i10 == 4) {
            return 1;
        }
        return i10 != 5 ? 3 : 2;
    }

    public final void info(String str) {
        zzdg.zzb.zzb(str);
    }

    public final void setLogLevel(int i10) {
        Log.w("GoogleTagManager", "GA uses GTM logger. Please use TagManager.setLogLevel(int) instead.");
    }

    public final void verbose(String str) {
        zzdg.zzb.zzd(str);
    }

    public final void warn(String str) {
        Log.w("GoogleTagManager", str);
    }

    public final void error(String str) {
        Log.e("GoogleTagManager", str);
    }
}
