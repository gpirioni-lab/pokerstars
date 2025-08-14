package com.google.android.gms.measurement.internal;

import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzcl;
import java.lang.Thread;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;

final class zzhd<V> extends FutureTask<V> implements Comparable<zzhd<V>> {
    final boolean zza;
    private final long zzb;
    private final String zzc;
    private final /* synthetic */ zzgy zzd;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    zzhd(zzgy zzgy, Runnable runnable, boolean z10, String str) {
        super(zzcl.zza().zza(runnable), (Object) null);
        this.zzd = zzgy;
        Preconditions.checkNotNull(str);
        long andIncrement = zzgy.zza.getAndIncrement();
        this.zzb = andIncrement;
        this.zzc = str;
        this.zza = z10;
        if (andIncrement == Long.MAX_VALUE) {
            zzgy.zzj().zzg().zza("Tasks index overflow");
        }
    }

    public final /* synthetic */ int compareTo(@NonNull Object obj) {
        zzhd zzhd = (zzhd) obj;
        boolean z10 = this.zza;
        if (z10 == zzhd.zza) {
            long j10 = this.zzb;
            long j11 = zzhd.zzb;
            if (j10 < j11) {
                return -1;
            }
            if (j10 > j11) {
                return 1;
            }
            this.zzd.zzj().zzm().zza("Two tasks share the same index. index", Long.valueOf(this.zzb));
            return 0;
        } else if (z10) {
            return -1;
        } else {
            return 1;
        }
    }

    /* access modifiers changed from: protected */
    public final void setException(Throwable th2) {
        Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler;
        this.zzd.zzj().zzg().zza(this.zzc, th2);
        if ((th2 instanceof zzhb) && (defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler()) != null) {
            defaultUncaughtExceptionHandler.uncaughtException(Thread.currentThread(), th2);
        }
        super.setException(th2);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    zzhd(zzgy zzgy, Callable<V> callable, boolean z10, String str) {
        super(zzcl.zza().zza(callable));
        this.zzd = zzgy;
        Preconditions.checkNotNull(str);
        long andIncrement = zzgy.zza.getAndIncrement();
        this.zzb = andIncrement;
        this.zzc = str;
        this.zza = z10;
        if (andIncrement == Long.MAX_VALUE) {
            zzgy.zzj().zzg().zza("Tasks index overflow");
        }
    }
}
