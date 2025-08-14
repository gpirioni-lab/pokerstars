package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.ads.internal.client.zzdq;
import com.google.android.gms.ads.internal.client.zzq;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

public final class zzcrk extends zzcqc {
    private final zzbgn zzc;
    private final Runnable zzd;
    private final Executor zze;

    public zzcrk(zzcsd zzcsd, zzbgn zzbgn, Runnable runnable, Executor executor) {
        super(zzcsd);
        this.zzc = zzbgn;
        this.zzd = runnable;
        this.zze = executor;
    }

    static /* synthetic */ void zzi(AtomicReference atomicReference) {
        Runnable runnable = (Runnable) atomicReference.getAndSet((Object) null);
        if (runnable != null) {
            runnable.run();
        }
    }

    public final int zza() {
        return 0;
    }

    public final View zzc() {
        return null;
    }

    public final zzdq zzd() {
        return null;
    }

    public final zzfbf zze() {
        return null;
    }

    public final zzfbf zzf() {
        return null;
    }

    public final void zzg() {
    }

    public final void zzh(ViewGroup viewGroup, zzq zzq) {
    }

    public final void zzj() {
        this.zze.execute(new zzcrj(this, new zzcri(new AtomicReference(this.zzd))));
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzk(Runnable runnable) {
        try {
            if (!this.zzc.zzb(ObjectWrapper.wrap(runnable))) {
                zzi(((zzcri) runnable).zza);
            }
        } catch (RemoteException unused) {
            zzi(((zzcri) runnable).zza);
        }
    }
}
