package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

final class zzrj extends Handler {
    final /* synthetic */ zzrl zza;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    zzrj(zzrl zzrl, Looper looper) {
        super(looper);
        this.zza = zzrl;
    }

    public final void handleMessage(Message message) {
        zzrl.zza(this.zza, message);
    }
}
