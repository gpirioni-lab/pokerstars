package com.google.android.gms.internal.ads;

import android.os.Looper;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C;
import java.io.IOException;
import java.util.concurrent.ExecutorService;

public final class zzyh {
    public static final zzyb zza = new zzyb(0, C.TIME_UNSET, (zzya) null);
    public static final zzyb zzb = new zzyb(1, C.TIME_UNSET, (zzya) null);
    public static final zzyb zzc = new zzyb(2, C.TIME_UNSET, (zzya) null);
    public static final zzyb zzd = new zzyb(3, C.TIME_UNSET, (zzya) null);
    /* access modifiers changed from: private */
    public final ExecutorService zze = zzfk.zzB("ExoPlayer:Loader:ProgressiveMediaPeriod");
    /* access modifiers changed from: private */
    @Nullable
    public zzyc zzf;
    /* access modifiers changed from: private */
    @Nullable
    public IOException zzg;

    public zzyh(String str) {
    }

    public static zzyb zzb(boolean z10, long j10) {
        return new zzyb(z10 ? 1 : 0, j10, (zzya) null);
    }

    public final long zza(zzyd zzyd, zzxz zzxz, int i10) {
        Looper myLooper = Looper.myLooper();
        zzdy.zzb(myLooper);
        this.zzg = null;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        new zzyc(this, myLooper, zzyd, zzxz, i10, elapsedRealtime).zzc(0);
        return elapsedRealtime;
    }

    public final void zzg() {
        zzyc zzyc = this.zzf;
        zzdy.zzb(zzyc);
        zzyc.zza(false);
    }

    public final void zzh() {
        this.zzg = null;
    }

    public final void zzi(int i10) throws IOException {
        IOException iOException = this.zzg;
        if (iOException == null) {
            zzyc zzyc = this.zzf;
            if (zzyc != null) {
                zzyc.zzb(i10);
                return;
            }
            return;
        }
        throw iOException;
    }

    public final void zzj(@Nullable zzye zzye) {
        zzyc zzyc = this.zzf;
        if (zzyc != null) {
            zzyc.zza(true);
        }
        this.zze.execute(new zzyf(zzye));
        this.zze.shutdown();
    }

    public final boolean zzk() {
        return this.zzg != null;
    }

    public final boolean zzl() {
        return this.zzf != null;
    }
}
