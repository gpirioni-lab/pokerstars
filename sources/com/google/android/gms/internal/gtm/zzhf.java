package com.google.android.gms.internal.gtm;

import android.content.Context;
import androidx.annotation.Nullable;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.util.DefaultClock;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;

final class zzhf extends Thread implements zzhd {
    private static zzhf zza;
    private final LinkedBlockingQueue zzb = new LinkedBlockingQueue();
    private volatile boolean zzc = false;
    private volatile boolean zzd = false;
    /* access modifiers changed from: private */
    public volatile zzhg zze;
    /* access modifiers changed from: private */
    public final Context zzf;
    private final Clock zzg = DefaultClock.getInstance();

    private zzhf(Context context) {
        super("GAThread");
        if (context != null) {
            this.zzf = context.getApplicationContext();
        } else {
            this.zzf = null;
        }
        start();
    }

    static zzhf zzd(Context context) {
        if (zza == null) {
            zza = new zzhf(context);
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
                    zzho.zzc(e10.toString());
                } catch (Exception e11) {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    PrintStream printStream = new PrintStream(byteArrayOutputStream);
                    e11.printStackTrace(printStream);
                    printStream.flush();
                    zzho.zza("Error on Google TagManager Thread: ".concat(new String(byteArrayOutputStream.toByteArray())));
                    zzho.zza("Google TagManager is shutting down.");
                    this.zzc = true;
                }
            }
        }
    }

    public final void zza(Runnable runnable) {
        this.zzb.add(runnable);
    }

    public final void zzb(String str, @Nullable String str2, @Nullable String str3, @Nullable Map map, @Nullable String str4) {
        this.zzb.add(new zzhe(this, this, this.zzg.currentTimeMillis(), str, str2, str3, map, str4));
    }
}
