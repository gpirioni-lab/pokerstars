package com.google.android.gms.internal.ads;

final class zzqj implements zzpb {
    final /* synthetic */ zzqk zza;

    /* synthetic */ zzqj(zzqk zzqk, zzqi zzqi) {
        this.zza = zzqk;
    }

    public final void zza(Exception exc) {
        zzes.zzd("MediaCodecAudioRenderer", "Audio sink error", exc);
        this.zza.zzc.zzb(exc);
    }

    public final void zzb() {
        zzqk zzqk = this.zza;
        if (zzqk.zzm != null) {
            zzqk.zzm.zzb();
        }
    }
}
