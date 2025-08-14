package com.google.android.gms.internal.ads;

public final class zzbmo extends zzcaz {
    private final Object zza = new Object();
    /* access modifiers changed from: private */
    public final zzbmt zzb;
    private boolean zzc;

    public zzbmo(zzbmt zzbmt) {
        this.zzb = zzbmt;
    }

    public final void zzb() {
        synchronized (this.zza) {
            if (!this.zzc) {
                this.zzc = true;
                zzi(new zzbml(this), new zzcav());
                zzi(new zzbmm(this), new zzbmn(this));
            }
        }
    }
}
