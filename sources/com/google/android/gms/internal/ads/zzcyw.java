package com.google.android.gms.internal.ads;

import java.lang.ref.WeakReference;

final class zzcyw implements Runnable {
    private final WeakReference zza;

    /* synthetic */ zzcyw(zzcyx zzcyx, zzcyv zzcyv) {
        this.zza = new WeakReference(zzcyx);
    }

    public final void run() {
        zzcyx zzcyx = (zzcyx) this.zza.get();
        if (zzcyx != null) {
            zzcyx.zzt(zzcyu.zza);
        }
    }
}
