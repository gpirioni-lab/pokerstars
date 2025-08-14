package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.logging.Level;
import java.util.logging.Logger;

abstract class zzfxd extends zzfxj {
    private static final Logger zza = Logger.getLogger(zzfxd.class.getName());
    private zzfty zzb;
    private final boolean zzc;
    private final boolean zze;

    zzfxd(zzfty zzfty, boolean z10, boolean z11) {
        super(zzfty.size());
        this.zzb = zzfty;
        this.zzc = z10;
        this.zze = z11;
    }

    private final void zzG(int i10, Future future) {
        try {
            zzf(i10, zzfye.zzp(future));
        } catch (ExecutionException e10) {
            zzI(e10.getCause());
        } catch (Error | RuntimeException e11) {
            zzI(e11);
        }
    }

    /* access modifiers changed from: private */
    /* renamed from: zzH */
    public final void zzx(zzfty zzfty) {
        boolean z10;
        int zzA = zzA();
        int i10 = 0;
        if (zzA >= 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        zzfri.zzj(z10, "Less than 0 remaining futures");
        if (zzA == 0) {
            if (zzfty != null) {
                zzfwd zze2 = zzfty.iterator();
                while (zze2.hasNext()) {
                    Future future = (Future) zze2.next();
                    if (!future.isCancelled()) {
                        zzG(i10, future);
                    }
                    i10++;
                }
            }
            zzF();
            zzu();
            zzy(2);
        }
    }

    private final void zzI(Throwable th2) {
        th2.getClass();
        if (this.zzc && !zzd(th2) && zzK(zzC(), th2)) {
            zzJ(th2);
        } else if (th2 instanceof Error) {
            zzJ(th2);
        }
    }

    private static void zzJ(Throwable th2) {
        String str;
        if (true != (th2 instanceof Error)) {
            str = "Got more than one input Future failure. Logging failures after the first";
        } else {
            str = "Input Future failed with Error";
        }
        zza.logp(Level.SEVERE, "com.google.common.util.concurrent.AggregateFuture", "log", str, th2);
    }

    private static boolean zzK(Set set, Throwable th2) {
        while (th2 != null) {
            if (!set.add(th2)) {
                return false;
            }
            th2 = th2.getCause();
        }
        return true;
    }

    /* access modifiers changed from: protected */
    public final String zza() {
        zzfty zzfty = this.zzb;
        if (zzfty != null) {
            return "futures=".concat(zzfty.toString());
        }
        return super.zza();
    }

    /* access modifiers changed from: protected */
    public final void zzb() {
        zzfty zzfty = this.zzb;
        boolean z10 = true;
        zzy(1);
        boolean isCancelled = isCancelled();
        if (zzfty == null) {
            z10 = false;
        }
        if (z10 && isCancelled) {
            boolean zzt = zzt();
            zzfwd zze2 = zzfty.iterator();
            while (zze2.hasNext()) {
                ((Future) zze2.next()).cancel(zzt);
            }
        }
    }

    /* access modifiers changed from: package-private */
    public final void zze(Set set) {
        set.getClass();
        if (!isCancelled()) {
            Throwable zzl = zzl();
            zzl.getClass();
            zzK(set, zzl);
        }
    }

    /* access modifiers changed from: package-private */
    public abstract void zzf(int i10, Object obj);

    /* access modifiers changed from: package-private */
    public abstract void zzu();

    /* access modifiers changed from: package-private */
    public final void zzv() {
        zzfty zzfty;
        zzfty zzfty2 = this.zzb;
        zzfty2.getClass();
        if (zzfty2.isEmpty()) {
            zzu();
        } else if (this.zzc) {
            zzfwd zze2 = this.zzb.iterator();
            int i10 = 0;
            while (zze2.hasNext()) {
                ListenableFuture listenableFuture = (ListenableFuture) zze2.next();
                listenableFuture.addListener(new zzfxb(this, listenableFuture, i10), zzfxs.INSTANCE);
                i10++;
            }
        } else {
            if (this.zze) {
                zzfty = this.zzb;
            } else {
                zzfty = null;
            }
            zzfxc zzfxc = new zzfxc(this, zzfty);
            zzfwd zze3 = this.zzb.iterator();
            while (zze3.hasNext()) {
                ((ListenableFuture) zze3.next()).addListener(zzfxc, zzfxs.INSTANCE);
            }
        }
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzw(ListenableFuture listenableFuture, int i10) {
        try {
            if (listenableFuture.isCancelled()) {
                this.zzb = null;
                cancel(false);
            } else {
                zzG(i10, listenableFuture);
            }
        } finally {
            zzx((zzfty) null);
        }
    }

    /* access modifiers changed from: package-private */
    public void zzy(int i10) {
        this.zzb = null;
    }
}
