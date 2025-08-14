package com.google.android.gms.internal.ads;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.os.Trace;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C;
import java.io.IOException;
import java.util.concurrent.ExecutorService;

@SuppressLint({"HandlerLeak"})
final class zzyc extends Handler implements Runnable {
    final /* synthetic */ zzyh zza;
    private final zzyd zzb;
    private final long zzc;
    @Nullable
    private zzxz zzd;
    @Nullable
    private IOException zze;
    private int zzf;
    @Nullable
    private Thread zzg;
    private boolean zzh;
    private volatile boolean zzi;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public zzyc(zzyh zzyh, Looper looper, zzyd zzyd, zzxz zzxz, int i10, long j10) {
        super(looper);
        this.zza = zzyh;
        this.zzb = zzyd;
        this.zzd = zzxz;
        this.zzc = j10;
    }

    private final void zzd() {
        this.zze = null;
        zzyh zzyh = this.zza;
        ExecutorService zzd2 = zzyh.zze;
        zzyc zzc2 = zzyh.zzf;
        zzc2.getClass();
        zzd2.execute(zzc2);
    }

    public final void handleMessage(Message message) {
        long j10;
        if (!this.zzi) {
            int i10 = message.what;
            if (i10 == 0) {
                zzd();
            } else if (i10 != 3) {
                this.zza.zzf = null;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                long j11 = elapsedRealtime - this.zzc;
                zzxz zzxz = this.zzd;
                zzxz.getClass();
                if (this.zzh) {
                    zzxz.zzI(this.zzb, elapsedRealtime, j11, false);
                    return;
                }
                int i11 = message.what;
                if (i11 == 1) {
                    try {
                        zzxz.zzJ(this.zzb, elapsedRealtime, j11);
                    } catch (RuntimeException e10) {
                        zzes.zzd("LoadTask", "Unexpected exception handling load completed", e10);
                        this.zza.zzg = new zzyg(e10);
                    }
                } else if (i11 == 2) {
                    IOException iOException = (IOException) message.obj;
                    this.zze = iOException;
                    int i12 = this.zzf + 1;
                    this.zzf = i12;
                    zzyb zzt = zzxz.zzt(this.zzb, elapsedRealtime, j11, iOException, i12);
                    if (zzt.zza == 3) {
                        this.zza.zzg = this.zze;
                    } else if (zzt.zza != 2) {
                        if (zzt.zza == 1) {
                            this.zzf = 1;
                        }
                        if (zzt.zzb != C.TIME_UNSET) {
                            j10 = zzt.zzb;
                        } else {
                            j10 = (long) Math.min((this.zzf - 1) * 1000, 5000);
                        }
                        zzc(j10);
                    }
                }
            } else {
                throw ((Error) message.obj);
            }
        }
    }

    public final void run() {
        boolean z10;
        try {
            synchronized (this) {
                z10 = !this.zzh;
                this.zzg = Thread.currentThread();
            }
            if (z10) {
                int i10 = zzfk.zza;
                Trace.beginSection("load:" + this.zzb.getClass().getSimpleName());
                this.zzb.zzh();
                Trace.endSection();
            }
            synchronized (this) {
                this.zzg = null;
                Thread.interrupted();
            }
            if (!this.zzi) {
                sendEmptyMessage(1);
            }
        } catch (IOException e10) {
            if (!this.zzi) {
                obtainMessage(2, e10).sendToTarget();
            }
        } catch (Exception e11) {
            if (!this.zzi) {
                zzes.zzd("LoadTask", "Unexpected exception loading stream", e11);
                obtainMessage(2, new zzyg(e11)).sendToTarget();
            }
        } catch (OutOfMemoryError e12) {
            if (!this.zzi) {
                zzes.zzd("LoadTask", "OutOfMemory error loading stream", e12);
                obtainMessage(2, new zzyg(e12)).sendToTarget();
            }
        } catch (Error e13) {
            if (!this.zzi) {
                zzes.zzd("LoadTask", "Unexpected error loading stream", e13);
                obtainMessage(3, e13).sendToTarget();
            }
            throw e13;
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    public final void zza(boolean z10) {
        this.zzi = z10;
        this.zze = null;
        if (hasMessages(0)) {
            this.zzh = true;
            removeMessages(0);
            if (!z10) {
                sendEmptyMessage(1);
            }
        } else {
            synchronized (this) {
                this.zzh = true;
                this.zzb.zzg();
                Thread thread = this.zzg;
                if (thread != null) {
                    thread.interrupt();
                }
            }
        }
        if (z10) {
            this.zza.zzf = null;
            long elapsedRealtime = SystemClock.elapsedRealtime();
            zzxz zzxz = this.zzd;
            zzxz.getClass();
            zzxz.zzI(this.zzb, elapsedRealtime, elapsedRealtime - this.zzc, true);
            this.zzd = null;
        }
    }

    public final void zzb(int i10) throws IOException {
        IOException iOException = this.zze;
        if (iOException != null && this.zzf > i10) {
            throw iOException;
        }
    }

    public final void zzc(long j10) {
        boolean z10;
        if (this.zza.zzf == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        zzdy.zzf(z10);
        this.zza.zzf = this;
        if (j10 > 0) {
            sendEmptyMessageDelayed(0, j10);
        } else {
            zzd();
        }
    }
}
