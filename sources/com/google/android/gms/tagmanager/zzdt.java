package com.google.android.gms.tagmanager;

import androidx.annotation.VisibleForTesting;

@VisibleForTesting
final class zzdt implements zzfh {
    final /* synthetic */ zzdv zza;

    zzdt(zzdv zzdv) {
        this.zza = zzdv;
    }

    public final void zza(zzbz zzbz) {
        long zza2 = zzbz.zza();
        if (zza2 == 0) {
            zzdv.zzi(this.zza, zzbz.zzb(), this.zza.zzg.currentTimeMillis());
        } else if (zza2 + 14400000 < this.zza.zzg.currentTimeMillis()) {
            this.zza.zzl(zzbz.zzb());
            long zzb = zzbz.zzb();
            zzdg.zzb.zzd("Giving up on failed hitId: " + zzb);
        }
    }
}
