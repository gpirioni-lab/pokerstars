package com.google.android.gms.internal.ads;

import android.media.MediaPlayer;

final class zzcbf implements Runnable {
    final /* synthetic */ MediaPlayer zza;
    final /* synthetic */ zzcbn zzb;

    zzcbf(zzcbn zzcbn, MediaPlayer mediaPlayer) {
        this.zzb = zzcbn;
        this.zza = mediaPlayer;
    }

    public final void run() {
        zzcbn.zzl(this.zzb, this.zza);
        zzcbn zzcbn = this.zzb;
        if (zzcbn.zzq != null) {
            zzcbn.zzq.zzf();
        }
    }
}
