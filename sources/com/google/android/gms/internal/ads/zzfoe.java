package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

public class zzfoe extends Handler {
    private final Looper zza = Looper.getMainLooper();

    public zzfoe() {
    }

    public final void dispatchMessage(Message message) {
        zza(message);
    }

    /* access modifiers changed from: protected */
    public void zza(Message message) {
        super.dispatchMessage(message);
    }

    public zzfoe(Looper looper) {
        super(looper);
    }
}
