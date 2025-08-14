package com.google.android.gms.internal.gtm;

import android.os.Handler;
import android.os.Looper;

public class zzgc extends Handler {
    private final Looper zza = Looper.getMainLooper();

    public zzgc() {
    }

    public zzgc(Looper looper) {
        super(looper);
    }

    public zzgc(Looper looper, Handler.Callback callback) {
        super(looper, callback);
    }
}
