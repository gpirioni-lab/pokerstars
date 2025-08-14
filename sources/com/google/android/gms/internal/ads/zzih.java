package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.DefaultLoadControl;

public final class zzih implements zzko {
    private final zzxu zzb;
    private final long zzc = zzfk.zzp(50000);
    private final long zzd = zzfk.zzp(50000);
    private final long zze = zzfk.zzp(2500);
    private final long zzf = zzfk.zzp(5000);
    private final long zzg = zzfk.zzp(0);
    private int zzh = 13107200;
    private boolean zzi;

    public zzih() {
        zzxu zzxu = new zzxu(true, 65536);
        zzj(DefaultLoadControl.DEFAULT_BUFFER_FOR_PLAYBACK_MS, 0, "bufferForPlaybackMs", SessionDescription.SUPPORTED_SDP_VERSION);
        zzj(5000, 0, "bufferForPlaybackAfterRebufferMs", SessionDescription.SUPPORTED_SDP_VERSION);
        zzj(50000, DefaultLoadControl.DEFAULT_BUFFER_FOR_PLAYBACK_MS, "minBufferMs", "bufferForPlaybackMs");
        zzj(50000, 5000, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
        zzj(50000, 50000, "maxBufferMs", "minBufferMs");
        zzj(0, 0, "backBufferDurationMs", SessionDescription.SUPPORTED_SDP_VERSION);
        this.zzb = zzxu;
    }

    private static void zzj(int i10, int i11, String str, String str2) {
        zzdy.zze(i10 >= i11, str + " cannot be less than " + str2);
    }

    private final void zzk(boolean z10) {
        this.zzh = 13107200;
        this.zzi = false;
        if (z10) {
            this.zzb.zze();
        }
    }

    public final long zza() {
        return this.zzg;
    }

    public final void zzb() {
        zzk(false);
    }

    public final void zzc() {
        zzk(true);
    }

    public final void zzd() {
        zzk(true);
    }

    public final void zze(zzcw zzcw, zzbw zzbw, zzln[] zzlnArr, zzvs zzvs, zzxf[] zzxfArr) {
        int i10 = 0;
        int i11 = 0;
        while (true) {
            int length = zzlnArr.length;
            int i12 = 13107200;
            if (i10 < 2) {
                if (zzxfArr[i10] != null) {
                    if (zzlnArr[i10].zzb() != 1) {
                        i12 = DefaultLoadControl.DEFAULT_VIDEO_BUFFER_SIZE;
                    }
                    i11 += i12;
                }
                i10++;
            } else {
                int max = Math.max(13107200, i11);
                this.zzh = max;
                this.zzb.zzf(max);
                return;
            }
        }
    }

    public final boolean zzf() {
        return false;
    }

    public final boolean zzg(long j10, long j11, float f10) {
        int zza = this.zzb.zza();
        int i10 = (f10 > 1.0f ? 1 : (f10 == 1.0f ? 0 : -1));
        int i11 = this.zzh;
        long j12 = this.zzc;
        if (i10 > 0) {
            j12 = Math.min(zzfk.zzn(j12, f10), this.zzd);
        }
        boolean z10 = false;
        if (j11 < Math.max(j12, 500000)) {
            if (zza < i11) {
                z10 = true;
            }
            this.zzi = z10;
            if (!z10 && j11 < 500000) {
                zzes.zzf("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
            }
        } else if (j11 >= this.zzd || zza >= i11) {
            this.zzi = false;
        }
        return this.zzi;
    }

    public final boolean zzh(zzcw zzcw, zzbw zzbw, long j10, float f10, boolean z10, long j11) {
        long j12;
        long zzo = zzfk.zzo(j10, f10);
        if (z10) {
            j12 = this.zzf;
        } else {
            j12 = this.zze;
        }
        if (j11 != C.TIME_UNSET) {
            j12 = Math.min(j11 / 2, j12);
        }
        if (j12 <= 0 || zzo >= j12 || this.zzb.zza() >= this.zzh) {
            return true;
        }
        return false;
    }

    public final zzxu zzi() {
        return this.zzb;
    }
}
