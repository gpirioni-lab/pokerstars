package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.HandlerThread;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.BaseGmsClient;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

@VisibleForTesting
final class zzfll implements BaseGmsClient.BaseConnectionCallbacks, BaseGmsClient.BaseOnConnectionFailedListener {
    @VisibleForTesting
    protected final zzfmj zza;
    private final String zzb;
    private final String zzc;
    private final LinkedBlockingQueue zzd;
    private final HandlerThread zze;
    private final zzflc zzf;
    private final long zzg = System.currentTimeMillis();
    private final int zzh;

    public zzfll(Context context, int i10, int i11, String str, String str2, String str3, zzflc zzflc) {
        this.zzb = str;
        this.zzh = i11;
        this.zzc = str2;
        this.zzf = zzflc;
        HandlerThread handlerThread = new HandlerThread("GassDGClient");
        this.zze = handlerThread;
        handlerThread.start();
        zzfmj zzfmj = new zzfmj(context, handlerThread.getLooper(), this, this, 19621000);
        this.zza = zzfmj;
        this.zzd = new LinkedBlockingQueue();
        zzfmj.checkAvailabilityAndConnect();
    }

    @VisibleForTesting
    static zzfmv zza() {
        return new zzfmv((byte[]) null, 1);
    }

    private final void zze(int i10, long j10, Exception exc) {
        this.zzf.zzc(i10, System.currentTimeMillis() - j10, exc);
    }

    public final void onConnected(Bundle bundle) {
        zzfmo zzd2 = zzd();
        if (zzd2 != null) {
            try {
                zzfmv zzf2 = zzd2.zzf(new zzfmt(1, this.zzh, this.zzb, this.zzc));
                zze(5011, this.zzg, (Exception) null);
                this.zzd.put(zzf2);
            } catch (Throwable th2) {
                zzc();
                this.zze.quit();
                throw th2;
            }
            zzc();
            this.zze.quit();
        }
    }

    public final void onConnectionFailed(ConnectionResult connectionResult) {
        try {
            zze(4012, this.zzg, (Exception) null);
            this.zzd.put(zza());
        } catch (InterruptedException unused) {
        }
    }

    public final void onConnectionSuspended(int i10) {
        try {
            zze(4011, this.zzg, (Exception) null);
            this.zzd.put(zza());
        } catch (InterruptedException unused) {
        }
    }

    public final zzfmv zzb(int i10) {
        zzfmv zzfmv;
        try {
            zzfmv = (zzfmv) this.zzd.poll(50000, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e10) {
            zze(2009, this.zzg, e10);
            zzfmv = null;
        }
        zze(3004, this.zzg, (Exception) null);
        if (zzfmv != null) {
            if (zzfmv.zzc == 7) {
                zzflc.zzg(3);
            } else {
                zzflc.zzg(2);
            }
        }
        if (zzfmv == null) {
            return zza();
        }
        return zzfmv;
    }

    public final void zzc() {
        zzfmj zzfmj = this.zza;
        if (zzfmj == null) {
            return;
        }
        if (zzfmj.isConnected() || this.zza.isConnecting()) {
            this.zza.disconnect();
        }
    }

    /* access modifiers changed from: protected */
    public final zzfmo zzd() {
        try {
            return this.zza.zzp();
        } catch (DeadObjectException | IllegalStateException unused) {
            return null;
        }
    }
}
