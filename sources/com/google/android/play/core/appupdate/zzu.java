package com.google.android.play.core.appupdate;

import com.google.android.play.core.appupdate.AppUpdateOptions;

final class zzu extends AppUpdateOptions.Builder {
    private int zza;
    private boolean zzb;
    private byte zzc;

    zzu() {
    }

    public final AppUpdateOptions build() {
        if (this.zzc == 3) {
            return new zzw(this.zza, this.zzb, (zzv) null);
        }
        StringBuilder sb2 = new StringBuilder();
        if ((this.zzc & 1) == 0) {
            sb2.append(" appUpdateType");
        }
        if ((this.zzc & 2) == 0) {
            sb2.append(" allowAssetPackDeletion");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb2.toString()));
    }

    public final AppUpdateOptions.Builder setAllowAssetPackDeletion(boolean z10) {
        this.zzb = z10;
        this.zzc = (byte) (this.zzc | 2);
        return this;
    }

    public final AppUpdateOptions.Builder setAppUpdateType(int i10) {
        this.zza = i10;
        this.zzc = (byte) (this.zzc | 1);
        return this;
    }
}
