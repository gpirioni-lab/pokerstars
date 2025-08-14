package com.google.android.gms.internal.gtm;

import android.content.DialogInterface;
import android.content.Intent;

final class zzht implements DialogInterface.OnClickListener {
    final /* synthetic */ zzhu zza;

    zzht(zzhu zzhu) {
        this.zza = zzhu;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        String packageName = this.zza.zza.getPackageName();
        Intent launchIntentForPackage = this.zza.zza.getPackageManager().getLaunchIntentForPackage(packageName);
        if (launchIntentForPackage != null) {
            zzho.zzc("Invoke the launch activity for package name: ".concat(String.valueOf(packageName)));
            this.zza.zza.startActivity(launchIntentForPackage);
            return;
        }
        zzho.zze("No launch activity found for package name: ".concat(String.valueOf(packageName)));
    }
}
