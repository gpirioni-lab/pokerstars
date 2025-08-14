package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

final class zzkw implements Runnable {
    private final /* synthetic */ zzo zza;
    private final /* synthetic */ boolean zzb;
    private final /* synthetic */ zznc zzc;
    private final /* synthetic */ zzkp zzd;

    zzkw(zzkp zzkp, zzo zzo, boolean z10, zznc zznc) {
        this.zzd = zzkp;
        this.zza = zzo;
        this.zzb = z10;
        this.zzc = zznc;
    }

    public final void run() {
        zznc zznc;
        zzfk zza2 = this.zzd.zzb;
        if (zza2 == null) {
            this.zzd.zzj().zzg().zza("Discarding data. Failed to set user property");
            return;
        }
        Preconditions.checkNotNull(this.zza);
        zzkp zzkp = this.zzd;
        if (this.zzb) {
            zznc = null;
        } else {
            zznc = this.zzc;
        }
        zzkp.zza(zza2, (AbstractSafeParcelable) zznc, this.zza);
        this.zzd.zzal();
    }
}
