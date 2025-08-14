package com.google.android.gms.internal.ads;

import java.lang.reflect.InvocationTargetException;

public final class zzaso extends zzatm {
    private static volatile Long zzi;
    private static final Object zzj = new Object();

    public zzaso(zzary zzary, String str, String str2, zzanv zzanv, int i10, int i11) {
        super(zzary, "ttuIHg/yfWDxJlotLoMLf9WBnVTbWFFKY03C8KHR8FAhIQHccw4LaDLJatYkpo23", "xLOAO7msIR4UFUyldUn5stL2wwbLdISu2CSlTLg4f6Q=", zzanv, i10, 44);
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
            this.zze.zzo(zzi.longValue());
        }
    }
}
