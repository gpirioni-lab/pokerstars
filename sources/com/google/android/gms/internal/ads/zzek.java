package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.Message;

public final /* synthetic */ class zzek implements Handler.Callback {
    public final /* synthetic */ zzep zza;

    public /* synthetic */ zzek(zzep zzep) {
        this.zza = zzep;
    }

    public final boolean handleMessage(Message message) {
        zzep.zzg(this.zza, message);
        return true;
    }
}
