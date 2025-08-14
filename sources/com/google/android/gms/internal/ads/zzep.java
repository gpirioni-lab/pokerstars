package com.google.android.gms.internal.ads;

import android.os.Looper;
import android.os.Message;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

public final class zzep {
    private final zzdz zza;
    private final zzej zzb;
    private final zzen zzc;
    private final CopyOnWriteArraySet zzd;
    private final ArrayDeque zze;
    private final ArrayDeque zzf;
    private final Object zzg;
    private boolean zzh;
    private boolean zzi;

    public zzep(Looper looper, zzdz zzdz, zzen zzen) {
        this(new CopyOnWriteArraySet(), looper, zzdz, zzen, true);
    }

    public static /* synthetic */ boolean zzg(zzep zzep, Message message) {
        Iterator it = zzep.zzd.iterator();
        while (it.hasNext()) {
            ((zzeo) it.next()).zzb(zzep.zzc);
            if (zzep.zzb.zzg(0)) {
                return true;
            }
        }
        return true;
    }

    private final void zzh() {
        if (this.zzi) {
            zzdy.zzf(Thread.currentThread() == this.zzb.zza().getThread());
        }
    }

    public final zzep zza(Looper looper, zzen zzen) {
        return new zzep(this.zzd, looper, this.zza, zzen, this.zzi);
    }

    public final void zzb(Object obj) {
        synchronized (this.zzg) {
            if (!this.zzh) {
                this.zzd.add(new zzeo(obj));
            }
        }
    }

    public final void zzc() {
        zzh();
        if (!this.zzf.isEmpty()) {
            if (!this.zzb.zzg(0)) {
                zzej zzej = this.zzb;
                zzej.zzk(zzej.zzb(0));
            }
            boolean z10 = !this.zze.isEmpty();
            this.zze.addAll(this.zzf);
            this.zzf.clear();
            if (!z10) {
                while (!this.zze.isEmpty()) {
                    ((Runnable) this.zze.peekFirst()).run();
                    this.zze.removeFirst();
                }
            }
        }
    }

    public final void zzd(int i10, zzem zzem) {
        zzh();
        this.zzf.add(new zzel(new CopyOnWriteArraySet(this.zzd), i10, zzem));
    }

    public final void zze() {
        zzh();
        synchronized (this.zzg) {
            this.zzh = true;
        }
        Iterator it = this.zzd.iterator();
        while (it.hasNext()) {
            ((zzeo) it.next()).zzc(this.zzc);
        }
        this.zzd.clear();
    }

    public final void zzf(Object obj) {
        zzh();
        Iterator it = this.zzd.iterator();
        while (it.hasNext()) {
            zzeo zzeo = (zzeo) it.next();
            if (zzeo.zza.equals(obj)) {
                zzeo.zzc(this.zzc);
                this.zzd.remove(zzeo);
            }
        }
    }

    private zzep(CopyOnWriteArraySet copyOnWriteArraySet, Looper looper, zzdz zzdz, zzen zzen, boolean z10) {
        this.zza = zzdz;
        this.zzd = copyOnWriteArraySet;
        this.zzc = zzen;
        this.zzg = new Object();
        this.zze = new ArrayDeque();
        this.zzf = new ArrayDeque();
        this.zzb = zzdz.zzb(looper, new zzek(this));
        this.zzi = z10;
    }
}
