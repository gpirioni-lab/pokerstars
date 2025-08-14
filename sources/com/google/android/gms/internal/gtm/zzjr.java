package com.google.android.gms.internal.gtm;

import com.google.android.gms.analytics.Logger;

final class zzjr implements Logger {
    zzjr() {
    }

    public final void error(Exception exc) {
        zzho.zzb("", exc);
    }

    public final int getLogLevel() {
        return 3;
    }

    public final void info(String str) {
        zzho.zzc(str);
    }

    public final void setLogLevel(int i10) {
        zzho.zze("GA uses GTM logger. Please use TagManager.setLogLevel(int) instead.");
    }

    public final void verbose(String str) {
        zzho.zzd(str);
    }

    public final void warn(String str) {
        zzho.zze(str);
    }

    public final void error(String str) {
        zzho.zza(str);
    }
}
