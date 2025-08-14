package com.google.android.gms.internal.gtm;

import android.content.Context;
import android.content.pm.PackageManager;
import com.google.android.gms.common.internal.Preconditions;

public final class zzns implements zzjw {
    private final Context zza;

    public zzns(Context context) {
        this.zza = (Context) Preconditions.checkNotNull(context);
    }

    public final zzqz zzd(zzie zzie, zzqz... zzqzArr) {
        boolean z10;
        boolean z11 = true;
        if (zzqzArr != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        Preconditions.checkArgument(z10);
        if (zzqzArr.length != 0) {
            z11 = false;
        }
        Preconditions.checkArgument(z11);
        try {
            return new zzrk(this.zza.getPackageManager().getPackageInfo(this.zza.getPackageName(), 0).versionName);
        } catch (PackageManager.NameNotFoundException e10) {
            String packageName = this.zza.getPackageName();
            String obj = e10.toString();
            zzho.zza("Package name " + packageName + " not found. " + obj);
            return zzrd.zze;
        }
    }
}
