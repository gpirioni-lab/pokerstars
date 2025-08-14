package com.google.android.gms.internal.ads;

import java.lang.reflect.InvocationTargetException;

public final class zzasu extends zzatm {
    private static volatile Long zzi;
    private static final Object zzj = new Object();

    public zzasu(zzary zzary, String str, String str2, zzanv zzanv, int i10, int i11) {
        super(zzary, "1eWk7vHD3Ee+FybzKEoWLH07Pvdxo5flYR768ntLvpJZNSFjE7xgNzi+al9tiZC4", "w5tjCRfZfXWJzckDvIkXwf5aGJEVejLzfxhnwyqJH5E=", zzanv, i10, 22);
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
            this.zze.zzy(zzi.longValue());
        }
    }
}
