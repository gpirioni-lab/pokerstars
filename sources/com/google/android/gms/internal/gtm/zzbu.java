package com.google.android.gms.internal.gtm;

public abstract class zzbu extends zzbt {
    private boolean zza;

    protected zzbu(zzbx zzbx) {
        super(zzbx);
    }

    /* access modifiers changed from: protected */
    public final void zzV() {
        if (!zzX()) {
            throw new IllegalStateException("Not initialized");
        }
    }

    public final void zzW() {
        zzd();
        this.zza = true;
    }

    public final boolean zzX() {
        return this.zza;
    }

    /* access modifiers changed from: protected */
    public abstract void zzd();
}
