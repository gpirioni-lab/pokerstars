package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

abstract class zzfxa extends zzfxu implements Runnable {
    public static final /* synthetic */ int zzc = 0;
    ListenableFuture zza;
    Object zzb;

    zzfxa(ListenableFuture listenableFuture, Object obj) {
        listenableFuture.getClass();
        this.zza = listenableFuture;
        this.zzb = obj;
    }

    public final void run() {
        boolean z10;
        ListenableFuture listenableFuture = this.zza;
        Object obj = this.zzb;
        boolean isCancelled = isCancelled();
        boolean z11 = true;
        if (listenableFuture == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        boolean z12 = isCancelled | z10;
        if (obj != null) {
            z11 = false;
        }
        if (!z12 && !z11) {
            this.zza = null;
            if (listenableFuture.isCancelled()) {
                zzs(listenableFuture);
                return;
            }
            try {
                try {
                    Object zze = zze(obj, zzfye.zzp(listenableFuture));
                    this.zzb = null;
                    zzf(zze);
                } catch (Throwable th2) {
                    this.zzb = null;
                    throw th2;
                }
            } catch (CancellationException unused) {
                cancel(false);
            } catch (ExecutionException e10) {
                zzd(e10.getCause());
            } catch (RuntimeException e11) {
                zzd(e11);
            } catch (Error e12) {
                zzd(e12);
            }
        }
    }

    /* access modifiers changed from: protected */
    public final String zza() {
        String str;
        ListenableFuture listenableFuture = this.zza;
        Object obj = this.zzb;
        String zza2 = super.zza();
        if (listenableFuture != null) {
            str = "inputFuture=[" + listenableFuture.toString() + "], ";
        } else {
            str = "";
        }
        if (obj != null) {
            return str + "function=[" + obj.toString() + "]";
        } else if (zza2 != null) {
            return str.concat(zza2);
        } else {
            return null;
        }
    }

    /* access modifiers changed from: protected */
    public final void zzb() {
        zzr(this.zza);
        this.zza = null;
        this.zzb = null;
    }

    /* access modifiers changed from: package-private */
    public abstract Object zze(Object obj, Object obj2) throws Exception;

    /* access modifiers changed from: package-private */
    public abstract void zzf(Object obj);
}
