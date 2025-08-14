package com.google.android.gms.internal.ads;

import java.lang.reflect.InvocationTargetException;

public final class zzass extends zzatm {
    private final zzarz zzi;

    public zzass(zzary zzary, String str, String str2, zzanv zzanv, int i10, int i11, zzarz zzarz) {
        super(zzary, "8UC+BMIoCN+KAKrN9TZmuJsGMmo3RUHS+FjVMSp9QfgjxjGZ10kqO/oSdOn5Rw29", "L3kn/AgbpZo67rOPPyFD0YaeqBdfOWuRWDM5lgBYp0M=", zzanv, i10, 85);
        this.zzi = zzarz;
    }

    /* access modifiers changed from: protected */
    public final void zza() throws IllegalAccessException, InvocationTargetException {
        long[] jArr = (long[]) this.zzf.invoke((Object) null, new Object[]{Long.valueOf(this.zzi.zzd()), Long.valueOf(this.zzi.zzh()), Long.valueOf(this.zzi.zzb()), Long.valueOf(this.zzi.zzf())});
        synchronized (this.zze) {
            this.zze.zzv(jArr[0]);
            this.zze.zzu(jArr[1]);
        }
    }
}
