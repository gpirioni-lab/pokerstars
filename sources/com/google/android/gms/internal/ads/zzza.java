package com.google.android.gms.internal.ads;

import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import androidx.annotation.Nullable;

final class zzza extends HandlerThread implements Handler.Callback {
    private zzee zza;
    private Handler zzb;
    @Nullable
    private Error zzc;
    @Nullable
    private RuntimeException zzd;
    @Nullable
    private zzzc zze;

    public zzza() {
        super("ExoPlayer:PlaceholderSurface");
    }

    public final boolean handleMessage(Message message) {
        boolean z10;
        int i10 = message.what;
        if (i10 == 1) {
            try {
                int i11 = message.arg1;
                zzee zzee = this.zza;
                zzee.getClass();
                zzee.zzb(i11);
                SurfaceTexture zza2 = this.zza.zza();
                if (i11 != 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                this.zze = new zzzc(this, zza2, z10, (zzzb) null);
                synchronized (this) {
                    notify();
                }
            } catch (RuntimeException e10) {
                zzes.zzd("PlaceholderSurface", "Failed to initialize placeholder surface", e10);
                this.zzd = e10;
                synchronized (this) {
                    notify();
                }
            } catch (zzeg e11) {
                zzes.zzd("PlaceholderSurface", "Failed to initialize placeholder surface", e11);
                this.zzd = new IllegalStateException(e11);
                synchronized (this) {
                    notify();
                }
            } catch (Error e12) {
                try {
                    zzes.zzd("PlaceholderSurface", "Failed to initialize placeholder surface", e12);
                    this.zzc = e12;
                    synchronized (this) {
                        notify();
                    }
                } catch (Throwable th2) {
                    synchronized (this) {
                        notify();
                        throw th2;
                    }
                }
            }
            return true;
        } else if (i10 != 2) {
            return true;
        } else {
            try {
                zzee zzee2 = this.zza;
                zzee2.getClass();
                zzee2.zzc();
            } catch (Throwable th3) {
                quit();
                throw th3;
            }
            quit();
            return true;
        }
    }

    public final zzzc zza(int i10) {
        boolean z10;
        start();
        this.zzb = new Handler(getLooper(), this);
        this.zza = new zzee(this.zzb, (zzed) null);
        synchronized (this) {
            z10 = false;
            this.zzb.obtainMessage(1, i10, 0).sendToTarget();
            while (this.zze == null && this.zzd == null && this.zzc == null) {
                try {
                    wait();
                } catch (InterruptedException unused) {
                    z10 = true;
                }
            }
        }
        if (z10) {
            Thread.currentThread().interrupt();
        }
        RuntimeException runtimeException = this.zzd;
        if (runtimeException == null) {
            Error error = this.zzc;
            if (error == null) {
                zzzc zzzc = this.zze;
                zzzc.getClass();
                return zzzc;
            }
            throw error;
        }
        throw runtimeException;
    }

    public final void zzb() {
        Handler handler = this.zzb;
        handler.getClass();
        handler.sendEmptyMessage(2);
    }
}
