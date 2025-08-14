package com.google.android.gms.internal.ads;

import java.lang.reflect.InvocationTargetException;

public final class zzasz extends zzatm {
    private static volatile String zzi;
    private static final Object zzj = new Object();

    public zzasz(zzary zzary, String str, String str2, zzanv zzanv, int i10, int i11) {
        super(zzary, "hMVcCX1S6+m7rVEDNdCHhVgXRFILMOQ9RgLSmTdPHeNgAU8CbmBsymKBuqLQcQaU", "3PwoDnm3HnsskB+3ZnJHoZ7BzV0InxUqaAwJBlSwKFs=", zzanv, i10, 1);
    }

    /* access modifiers changed from: protected */
    public final void zza() throws IllegalAccessException, InvocationTargetException {
        this.zze.zzB("E");
        if (zzi == null) {
            synchronized (zzj) {
                if (zzi == null) {
                    zzi = (String) this.zzf.invoke((Object) null, new Object[0]);
                }
            }
        }
        synchronized (this.zze) {
            this.zze.zzB(zzi);
        }
    }
}
