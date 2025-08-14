package com.google.android.gms.tagmanager;

final class zzab {
    final /* synthetic */ boolean zza;
    final /* synthetic */ zzak zzb;
    private Long zzc;

    zzab(zzak zzak, boolean z10) {
        this.zzb = zzak;
        this.zza = z10;
    }

    public final boolean zza(Container container) {
        if (this.zza) {
            long lastRefreshTime = container.getLastRefreshTime();
            if (this.zzc == null) {
                this.zzc = Long.valueOf(this.zzb.zzi.zza());
            }
            if (lastRefreshTime + this.zzc.longValue() >= this.zzb.zza.currentTimeMillis()) {
                return true;
            }
            return false;
        } else if (!container.isDefault()) {
            return true;
        } else {
            return false;
        }
    }
}
