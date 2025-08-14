package com.google.android.gms.internal.ads;

import java.lang.reflect.InvocationTargetException;

public final class zzath extends zzatm {
    private static volatile Long zzi;
    private static final Object zzj = new Object();

    public zzath(zzary zzary, String str, String str2, zzanv zzanv, int i10, int i11) {
        super(zzary, "pfTqFlR1an7kDUBzP8CmJZynZFAzKap0OWhefexY5E+9LoDEPq/g9ouqCw4/+GOX", "y+BEEb1lYOUGwTehZ9VIg/2gibmtEOjDZzKXHhs5BV0=", zzanv, i10, 33);
    }

    /* access modifiers changed from: protected */
    public final void zza() throws IllegalAccessException, InvocationTargetException {
        if (zzi == null) {
            synchronized (zzj) {
                if (zzi == null) {
                    zzi = (Long) this.zzf.invoke((Object) null, new Object[0]);
                }
            }
        }
        synchronized (this.zze) {
            this.zze.zzV(zzi.longValue());
        }
    }
}
