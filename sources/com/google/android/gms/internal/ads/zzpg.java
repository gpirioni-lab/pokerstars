package com.google.android.gms.internal.ads;

import android.annotation.TargetApi;
import android.media.AudioTrack;
import androidx.annotation.Nullable;
import com.urbanairship.remotedata.RemoteData;

final class zzpg {
    @Nullable
    private final zzpf zza;
    private int zzb;
    private long zzc;
    private long zzd;
    private long zze;
    private long zzf;

    public zzpg(AudioTrack audioTrack) {
        int i10 = zzfk.zza;
        this.zza = new zzpf(audioTrack);
        zzh(0);
    }

    private final void zzh(int i10) {
        this.zzb = i10;
        long j10 = RemoteData.DEFAULT_FOREGROUND_REFRESH_INTERVAL_MS;
        if (i10 == 0) {
            this.zze = 0;
            this.zzf = -1;
            this.zzc = System.nanoTime() / 1000;
        } else if (i10 != 1) {
            j10 = (i10 == 2 || i10 == 3) ? 10000000 : 500000;
        } else {
            this.zzd = RemoteData.DEFAULT_FOREGROUND_REFRESH_INTERVAL_MS;
            return;
        }
        this.zzd = j10;
    }

    @TargetApi(19)
    public final long zza() {
        return this.zza.zza();
    }

    @TargetApi(19)
    public final long zzb() {
        return this.zza.zzb();
    }

    public final void zzc() {
        if (this.zzb == 4) {
            zzh(0);
        }
    }

    public final void zzd() {
        zzh(4);
    }

    public final void zze() {
        zzh(0);
    }

    public final boolean zzf() {
        return this.zzb == 2;
    }

    @TargetApi(19)
    public final boolean zzg(long j10) {
        zzpf zzpf = this.zza;
        if (j10 - this.zze < this.zzd) {
            return false;
        }
        this.zze = j10;
        boolean zzc2 = zzpf.zzc();
        int i10 = this.zzb;
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 == 3) {
                        if (!zzc2) {
                            return false;
                        }
                        zzh(0);
                        return true;
                    }
                } else if (zzc2) {
                    return true;
                } else {
                    zzh(0);
                    return false;
                }
            } else if (!zzc2) {
                zzh(0);
            } else if (this.zza.zza() > this.zzf) {
                zzh(2);
                return true;
            }
        } else if (zzc2) {
            if (this.zza.zzb() < this.zzc) {
                return false;
            }
            this.zzf = this.zza.zza();
            zzh(1);
            return true;
        } else if (j10 - this.zzc > 500000) {
            zzh(3);
            return false;
        }
        return zzc2;
    }
}
