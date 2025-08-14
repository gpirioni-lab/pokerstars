package com.google.android.gms.internal.ads;

import androidx.annotation.VisibleForTesting;
import com.google.android.exoplayer2.DefaultLoadControl;
import com.google.android.exoplayer2.source.dash.DashMediaSource;

public final class zzceg implements zzko {
    private final zzxu zzb = new zzxu(true, 65536);
    private long zzc = 15000000;
    private long zzd = 30000000;
    private long zze = 2500000;
    private long zzf = DashMediaSource.MIN_LIVE_DEFAULT_START_POSITION_US;
    private int zzg;
    private boolean zzh;

    zzceg() {
    }

    public final long zza() {
        return 0;
    }

    public final void zzb() {
        zzj(false);
    }

    public final void zzc() {
        zzj(true);
    }

    public final void zzd() {
        zzj(true);
    }

    public final /* synthetic */ void zze(zzcw zzcw, zzbw zzbw, zzln[] zzlnArr, zzvs zzvs, zzxf[] zzxfArr) {
        int i10;
        int i11 = 0;
        this.zzg = 0;
        while (true) {
            int length = zzlnArr.length;
            if (i11 < 2) {
                if (zzxfArr[i11] != null) {
                    int i12 = this.zzg;
                    if (zzlnArr[i11].zzb() != 1) {
                        i10 = DefaultLoadControl.DEFAULT_VIDEO_BUFFER_SIZE;
                    } else {
                        i10 = 13107200;
                    }
                    this.zzg = i12 + i10;
                }
                i11++;
            } else {
                this.zzb.zzf(this.zzg);
                return;
            }
        }
    }

    public final boolean zzf() {
        return false;
    }

    public final boolean zzg(long j10, long j11, float f10) {
        boolean z10 = true;
        char c10 = j11 > this.zzd ? 0 : j11 < this.zzc ? (char) 2 : 1;
        int zza = this.zzb.zza();
        int i10 = this.zzg;
        if (c10 != 2 && (c10 != 1 || !this.zzh || zza >= i10)) {
            z10 = false;
        }
        this.zzh = z10;
        return z10;
    }

    public final /* synthetic */ boolean zzh(zzcw zzcw, zzbw zzbw, long j10, float f10, boolean z10, long j11) {
        long j12 = z10 ? this.zzf : this.zze;
        return j12 <= 0 || j10 >= j12;
    }

    public final zzxu zzi() {
        return this.zzb;
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public final void zzj(boolean z10) {
        this.zzg = 0;
        this.zzh = false;
        if (z10) {
            this.zzb.zze();
        }
    }

    public final synchronized void zzk(int i10) {
        this.zze = ((long) i10) * 1000;
    }

    public final synchronized void zzl(int i10) {
        this.zzf = ((long) i10) * 1000;
    }

    public final synchronized void zzm(int i10) {
        this.zzd = ((long) i10) * 1000;
    }

    public final synchronized void zzn(int i10) {
        this.zzc = ((long) i10) * 1000;
    }
}
