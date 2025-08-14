package com.google.android.gms.internal.gtm;

import android.util.Log;
import com.google.android.gms.analytics.Logger;

final class zzcw implements Logger {
    private int zza = 2;
    private boolean zzb;

    zzcw() {
    }

    public final void error(Exception exc) {
    }

    public final void error(String str) {
    }

    public final int getLogLevel() {
        return this.zza;
    }

    public final void info(String str) {
    }

    public final void setLogLevel(int i10) {
        this.zza = i10;
        if (!this.zzb) {
            zzev zzev = zzew.zzc;
            Log.i((String) zzev.zzb(), "Logger is deprecated. To enable debug logging, please run:\nadb shell setprop log.tag." + ((String) zzev.zzb()) + " DEBUG");
            this.zzb = true;
        }
    }

    public final void verbose(String str) {
    }

    public final void warn(String str) {
    }
}
