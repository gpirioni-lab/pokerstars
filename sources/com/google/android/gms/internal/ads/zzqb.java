package com.google.android.gms.internal.ads;

import android.media.AudioTrack;
import android.media.AudioTrack$StreamEventCallback;

final class zzqb extends AudioTrack$StreamEventCallback {
    final /* synthetic */ zzqe zza;
    final /* synthetic */ zzqc zzb;

    zzqb(zzqc zzqc, zzqe zzqe) {
        this.zzb = zzqc;
        this.zza = zzqe;
    }

    public final void onDataRequest(AudioTrack audioTrack, int i10) {
        if (audioTrack.equals(this.zzb.zza.zzt)) {
            zzqe zzqe = this.zzb.zza;
            if (zzqe.zzp != null && zzqe.zzQ) {
                zzqe.zzp.zzb();
            }
        }
    }

    public final void onTearDown(AudioTrack audioTrack) {
        if (audioTrack.equals(this.zzb.zza.zzt)) {
            zzqe zzqe = this.zzb.zza;
            if (zzqe.zzp != null && zzqe.zzQ) {
                zzqe.zzp.zzb();
            }
        }
    }
}
