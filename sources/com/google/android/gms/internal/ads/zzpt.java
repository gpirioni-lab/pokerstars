package com.google.android.gms.internal.ads;

import android.media.AudioTrack;
import android.media.AudioTrack$Builder;

final class zzpt {
    public final zzam zza;
    public final int zzb;
    public final int zzc;
    public final int zzd;
    public final int zze;
    public final int zzf;
    public final int zzg;
    public final int zzh;
    public final zzdo zzi;
    public final boolean zzj = false;
    public final boolean zzk = false;

    public zzpt(zzam zzam, int i10, int i11, int i12, int i13, int i14, int i15, int i16, zzdo zzdo, boolean z10, boolean z11) {
        this.zza = zzam;
        this.zzb = i10;
        this.zzc = i11;
        this.zzd = i12;
        this.zze = i13;
        this.zzf = i14;
        this.zzg = i15;
        this.zzh = i16;
        this.zzi = zzdo;
    }

    public final long zza(long j10) {
        return (j10 * 1000000) / ((long) this.zze);
    }

    public final AudioTrack zzb(boolean z10, zzk zzk2, int i10) throws zzpa {
        AudioTrack audioTrack;
        boolean z11;
        try {
            int i11 = zzfk.zza;
            if (i11 >= 29) {
                AudioTrack$Builder sessionId = new AudioTrack$Builder().setAudioAttributes(zzk2.zza().zza).setAudioFormat(zzfk.zzt(this.zze, this.zzf, this.zzg)).setTransferMode(1).setBufferSizeInBytes(this.zzh).setSessionId(i10);
                if (this.zzc == 1) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                audioTrack = sessionId.setOffloadedPlayback(z11).build();
            } else if (i11 < 21) {
                int i12 = zzk2.zzc;
                if (i10 == 0) {
                    audioTrack = new AudioTrack(3, this.zze, this.zzf, this.zzg, this.zzh, 1);
                } else {
                    audioTrack = new AudioTrack(3, this.zze, this.zzf, this.zzg, this.zzh, 1, i10);
                }
            } else {
                audioTrack = new AudioTrack(zzk2.zza().zza, zzfk.zzt(this.zze, this.zzf, this.zzg), this.zzh, 1, i10);
            }
            int state = audioTrack.getState();
            if (state == 1) {
                return audioTrack;
            }
            try {
                audioTrack.release();
            } catch (Exception unused) {
            }
            throw new zzpa(state, this.zze, this.zzf, this.zzh, this.zza, zzc(), (Exception) null);
        } catch (IllegalArgumentException | UnsupportedOperationException e10) {
            throw new zzpa(0, this.zze, this.zzf, this.zzh, this.zza, zzc(), e10);
        }
    }

    public final boolean zzc() {
        return this.zzc == 1;
    }
}
