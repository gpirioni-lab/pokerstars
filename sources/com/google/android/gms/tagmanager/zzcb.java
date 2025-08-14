package com.google.android.gms.tagmanager;

import android.content.Context;
import android.util.Log;
import androidx.annotation.VisibleForTesting;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.concurrent.LinkedBlockingQueue;

final class zzcb extends Thread {
    private static zzcb zza;
    private final LinkedBlockingQueue zzb = new LinkedBlockingQueue();
    private volatile boolean zzc = false;
    private volatile boolean zzd = false;
    /* access modifiers changed from: private */
    public volatile zzcc zze;
    /* access modifiers changed from: private */
    public final Context zzf;

    private zzcb(Context context) {
        super("GAThread");
        if (context != null) {
            this.zzf = context.getApplicationContext();
        } else {
            this.zzf = null;
        }
        start();
    }

    static zzcb zzb(Context context) {
        if (zza == null) {
            zza = new zzcb(context);
        }
        return zza;
    }

    public final void run() {
        while (true) {
            try {
                Runnable runnable = (Runnable) this.zzb.take();
                if (!this.zzc) {
                    runnable.run();
                }
            } catch (InterruptedException e10) {
                try {
                    zzdg.zzb.zzb(e10.toString());
                } catch (Exception e11) {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    PrintStream printStream = new PrintStream(byteArrayOutputStream);
                    e11.printStackTrace(printStream);
                    printStream.flush();
                    Log.e("GoogleTagManager", "Error on Google TagManager Thread: ".concat(new String(byteArrayOutputStream.toByteArray())));
                    Log.e("GoogleTagManager", "Google TagManager is shutting down.");
                    this.zzc = true;
                }
            }
        }
    }

    public final void zze(Runnable runnable) {
        this.zzb.add(runnable);
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public final void zzf(String str, long j10) {
        this.zzb.add(new zzca(this, this, j10, str));
    }
}
