package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.util.zzbb;
import com.google.android.gms.ads.internal.util.zze;
import com.google.android.gms.common.internal.Preconditions;

public final class zzbmt extends zzcaz {
    private final Object zza = new Object();
    private final zzbb zzb;
    private boolean zzc;
    private int zzd;

    public zzbmt(zzbb zzbb) {
        this.zzb = zzbb;
        this.zzc = false;
        this.zzd = 0;
    }

    public final zzbmo zza() {
        boolean z10;
        zzbmo zzbmo = new zzbmo(this);
        synchronized (this.zza) {
            zzi(new zzbmp(this, zzbmo), new zzbmq(this, zzbmo));
            if (this.zzd >= 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            Preconditions.checkState(z10);
            this.zzd++;
        }
        return zzbmo;
    }

    public final void zzb() {
        boolean z10;
        synchronized (this.zza) {
            if (this.zzd >= 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            Preconditions.checkState(z10);
            zze.zza("Releasing root reference. JS Engine will be destroyed once other references are released.");
            this.zzc = true;
            zzc();
        }
    }

    /* access modifiers changed from: protected */
    public final void zzc() {
        boolean z10;
        synchronized (this.zza) {
            if (this.zzd >= 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            Preconditions.checkState(z10);
            if (!this.zzc || this.zzd != 0) {
                zze.zza("There are still references to the engine. Not destroying.");
            } else {
                zze.zza("No reference is left (including root). Cleaning up engine.");
                zzi(new zzbms(this), new zzcav());
            }
        }
    }

    /* access modifiers changed from: protected */
    public final void zzd() {
        boolean z10;
        synchronized (this.zza) {
            if (this.zzd > 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            Preconditions.checkState(z10);
            zze.zza("Releasing 1 reference for JS Engine");
            this.zzd--;
            zzc();
        }
    }
}
