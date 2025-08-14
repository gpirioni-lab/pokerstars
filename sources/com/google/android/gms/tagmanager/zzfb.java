package com.google.android.gms.tagmanager;

import android.os.Handler;
import android.os.Message;

final class zzfb implements Handler.Callback {
    final /* synthetic */ zzfd zza;

    zzfb(zzfd zzfd) {
        this.zza = zzfd;
    }

    public final boolean handleMessage(Message message) {
        if (message.what == 1 && zzfe.zza.equals(message.obj)) {
            this.zza.zza.zza();
            zzfd zzfd = this.zza;
            if (!zzfd.zza.zzm()) {
                zzfd.zzc(1800000);
            }
        }
        return true;
    }
}
