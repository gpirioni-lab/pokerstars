package com.google.android.gms.internal.ads;

import java.lang.reflect.InvocationTargetException;

public final class zzatg extends zzatm {
    private final zzasf zzi;
    private long zzj;

    public zzatg(zzary zzary, String str, String str2, zzanv zzanv, int i10, int i11, zzasf zzasf) {
        super(zzary, "nIX5dAPvXYWFIvHlyxyLt0TnZ91UnAjFxZwf2qcoWSGcs+p5B5p88VCOzepPfMpE", "qUEdP6yfmpdCkPVqoE8EyrX/MPjGh4YKRo5g3kOeMoc=", zzanv, i10, 53);
        this.zzi = zzasf;
        if (zzasf != null) {
            this.zzj = zzasf.zza();
        }
    }

    /* access modifiers changed from: protected */
    public final void zza() throws IllegalAccessException, InvocationTargetException {
        if (this.zzi != null) {
            this.zze.zzP(((Long) this.zzf.invoke((Object) null, new Object[]{Long.valueOf(this.zzj)})).longValue());
        }
    }
}
