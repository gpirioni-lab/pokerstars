package com.google.android.gms.internal.ads;

import android.media.AudioTrack;

public final /* synthetic */ class zzpn implements Runnable {
    public final /* synthetic */ AudioTrack zza;
    public final /* synthetic */ zzeb zzb;

    public /* synthetic */ zzpn(AudioTrack audioTrack, zzeb zzeb) {
        this.zza = audioTrack;
        this.zzb = zzeb;
    }

    public final void run() {
        zzqe.zzE(this.zza, this.zzb);
    }
}
