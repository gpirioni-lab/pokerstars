package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzfws;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.logging.Level;
import java.util.logging.Logger;

abstract class zzfxj extends zzfws.zzi {
    private static final zzfxf zzbb;
    private static final Logger zzbc = Logger.getLogger(zzfxj.class.getName());
    /* access modifiers changed from: private */
    public volatile int remaining;
    /* access modifiers changed from: private */
    public volatile Set<Throwable> seenExceptions = null;

    static {
        Throwable th2;
        zzfxf zzfxf;
        try {
            zzfxf = new zzfxg(AtomicReferenceFieldUpdater.newUpdater(zzfxj.class, Set.class, "seenExceptions"), AtomicIntegerFieldUpdater.newUpdater(zzfxj.class, "remaining"));
            th2 = null;
        } catch (Error | RuntimeException e10) {
            th2 = e10;
            zzfxf = new zzfxi((zzfxh) null);
        }
        zzbb = zzfxf;
        if (th2 != null) {
            zzbc.logp(Level.SEVERE, "com.google.common.util.concurrent.AggregateFutureState", "<clinit>", "SafeAtomicHelper is broken!", th2);
        }
    }

    zzfxj(int i10) {
        this.remaining = i10;
    }

    /* access modifiers changed from: package-private */
    public final int zzA() {
        return zzbb.zza(this);
    }

    /* access modifiers changed from: package-private */
    public final Set zzC() {
        Set<Throwable> set = this.seenExceptions;
        if (set != null) {
            return set;
        }
        Set newSetFromMap = Collections.newSetFromMap(new ConcurrentHashMap());
        zze(newSetFromMap);
        zzbb.zzb(this, (Set) null, newSetFromMap);
        Set<Throwable> set2 = this.seenExceptions;
        set2.getClass();
        return set2;
    }

    /* access modifiers changed from: package-private */
    public final void zzF() {
        this.seenExceptions = null;
    }

    /* access modifiers changed from: package-private */
    public abstract void zze(Set set);
}
