package com.google.android.gms.tagmanager;

import android.os.Handler;
import android.os.Message;
import com.google.android.gms.internal.gtm.zzgc;

final class zzfd implements zzfa {
    final /* synthetic */ zzfe zza;
    private final Handler zzb;

    /* synthetic */ zzfd(zzfe zzfe, zzfc zzfc) {
        this.zza = zzfe;
        this.zzb = new zzgc(zzfe.zzc.getMainLooper(), new zzfb(this));
    }

    private final Message zzd() {
        return this.zzb.obtainMessage(1, zzfe.zza);
    }

    public final void zza() {
        this.zzb.removeMessages(1, zzfe.zza);
    }

    public final void zzb() {
        this.zzb.removeMessages(1, zzfe.zza);
        this.zzb.sendMessage(zzd());
    }

    public final void zzc(long j10) {
        this.zzb.removeMessages(1, zzfe.zza);
        this.zzb.sendMessageDelayed(zzd(), 1800000);
    }
}
