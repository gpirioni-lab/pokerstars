package com.google.android.gms.internal.ads;

import android.app.AppOpsManager$OnOpActiveChangedListener;

final class zzasg implements AppOpsManager$OnOpActiveChangedListener {
    final /* synthetic */ zzash zza;

    zzasg(zzash zzash) {
        this.zza = zzash;
    }

    public final void onOpActiveChanged(String str, int i10, String str2, boolean z10) {
        if (z10) {
            this.zza.zzb = System.currentTimeMillis();
            this.zza.zze = true;
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        zzash zzash = this.zza;
        if (zzash.zzc > 0 && currentTimeMillis >= zzash.zzc) {
            zzash.zzd = currentTimeMillis - zzash.zzc;
        }
        this.zza.zze = false;
    }
}
