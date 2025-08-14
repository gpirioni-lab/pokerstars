package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public final class zzfye extends zzfyg {
    /* JADX WARNING: type inference failed for: r3v0, types: [java.util.Collection, java.lang.Iterable] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.google.android.gms.internal.ads.zzfyd zza(java.lang.Iterable r3) {
        /*
            com.google.android.gms.internal.ads.zzfyd r0 = new com.google.android.gms.internal.ads.zzfyd
            com.google.android.gms.internal.ads.zzfud r3 = com.google.android.gms.internal.ads.zzfud.zzj(r3)
            r1 = 0
            r2 = 0
            r0.<init>(r1, r3, r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzfye.zza(java.lang.Iterable):com.google.android.gms.internal.ads.zzfyd");
    }

    /* JADX WARNING: type inference failed for: r3v0, types: [java.util.Collection, java.lang.Object, java.lang.Iterable] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.google.android.gms.internal.ads.zzfyd zzb(java.lang.Iterable r3) {
        /*
            com.google.android.gms.internal.ads.zzfyd r0 = new com.google.android.gms.internal.ads.zzfyd
            int r1 = com.google.android.gms.internal.ads.zzfud.zzd
            r3.getClass()
            r1 = 1
            com.google.android.gms.internal.ads.zzfud r3 = com.google.android.gms.internal.ads.zzfud.zzj(r3)
            r2 = 0
            r0.<init>(r1, r3, r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzfye.zzb(java.lang.Iterable):com.google.android.gms.internal.ads.zzfyd");
    }

    @SafeVarargs
    public static zzfyd zzc(ListenableFuture... listenableFutureArr) {
        return new zzfyd(true, zzfud.zzk(listenableFutureArr), (zzfyc) null);
    }

    /* JADX WARNING: type inference failed for: r2v0, types: [java.util.Collection, java.lang.Iterable] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.google.common.util.concurrent.ListenableFuture zzd(java.lang.Iterable r2) {
        /*
            com.google.android.gms.internal.ads.zzfxm r0 = new com.google.android.gms.internal.ads.zzfxm
            com.google.android.gms.internal.ads.zzfud r2 = com.google.android.gms.internal.ads.zzfud.zzj(r2)
            r1 = 1
            r0.<init>(r2, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzfye.zzd(java.lang.Iterable):com.google.common.util.concurrent.ListenableFuture");
    }

    public static ListenableFuture zze(ListenableFuture listenableFuture, Class cls, zzfqw zzfqw, Executor executor) {
        zzfwp zzfwp = new zzfwp(listenableFuture, cls, zzfqw);
        listenableFuture.addListener(zzfwp, zzfyu.zzc(executor, zzfwp));
        return zzfwp;
    }

    public static ListenableFuture zzf(ListenableFuture listenableFuture, Class cls, zzfxl zzfxl, Executor executor) {
        zzfwo zzfwo = new zzfwo(listenableFuture, cls, zzfxl);
        listenableFuture.addListener(zzfwo, zzfyu.zzc(executor, zzfwo));
        return zzfwo;
    }

    public static ListenableFuture zzg(Throwable th2) {
        th2.getClass();
        return new zzfyh(th2);
    }

    public static ListenableFuture zzh(Object obj) {
        if (obj == null) {
            return zzfyi.zza;
        }
        return new zzfyi(obj);
    }

    public static ListenableFuture zzi() {
        return zzfyi.zza;
    }

    public static ListenableFuture zzj(Callable callable, Executor executor) {
        zzfzd zzfzd = new zzfzd(callable);
        executor.execute(zzfzd);
        return zzfzd;
    }

    public static ListenableFuture zzk(zzfxk zzfxk, Executor executor) {
        zzfzd zzfzd = new zzfzd(zzfxk);
        executor.execute(zzfzd);
        return zzfzd;
    }

    @SafeVarargs
    public static ListenableFuture zzl(ListenableFuture... listenableFutureArr) {
        return new zzfxm(zzfud.zzk(listenableFutureArr), false);
    }

    public static ListenableFuture zzm(ListenableFuture listenableFuture, zzfqw zzfqw, Executor executor) {
        zzfwz zzfwz = new zzfwz(listenableFuture, zzfqw);
        listenableFuture.addListener(zzfwz, zzfyu.zzc(executor, zzfwz));
        return zzfwz;
    }

    public static ListenableFuture zzn(ListenableFuture listenableFuture, zzfxl zzfxl, Executor executor) {
        int i10 = zzfxa.zzc;
        executor.getClass();
        zzfwy zzfwy = new zzfwy(listenableFuture, zzfxl);
        listenableFuture.addListener(zzfwy, zzfyu.zzc(executor, zzfwy));
        return zzfwy;
    }

    public static ListenableFuture zzo(ListenableFuture listenableFuture, long j10, TimeUnit timeUnit, ScheduledExecutorService scheduledExecutorService) {
        if (listenableFuture.isDone()) {
            return listenableFuture;
        }
        return zzfza.zzf(listenableFuture, j10, timeUnit, scheduledExecutorService);
    }

    public static Object zzp(Future future) throws ExecutionException {
        if (future.isDone()) {
            return zzfzf.zza(future);
        }
        throw new IllegalStateException(zzfrx.zzb("Future was expected to be done: %s", future));
    }

    public static Object zzq(Future future) {
        try {
            return zzfzf.zza(future);
        } catch (ExecutionException e10) {
            Throwable cause = e10.getCause();
            if (cause instanceof Error) {
                throw new zzfxt((Error) cause);
            }
            throw new zzfze(cause);
        }
    }

    public static void zzr(ListenableFuture listenableFuture, zzfya zzfya, Executor executor) {
        zzfya.getClass();
        listenableFuture.addListener(new zzfyb(listenableFuture, zzfya), executor);
    }
}
