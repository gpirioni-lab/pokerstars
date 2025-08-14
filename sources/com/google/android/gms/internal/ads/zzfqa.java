package com.google.android.gms.internal.ads;

import android.os.IBinder;

public final /* synthetic */ class zzfqa implements IBinder.DeathRecipient {
    public final /* synthetic */ zzfqi zza;

    public /* synthetic */ zzfqa(zzfqi zzfqi) {
        this.zza = zzfqi;
    }

    public final void binderDied() {
        zzfqi.zzj(this.zza);
    }
}
