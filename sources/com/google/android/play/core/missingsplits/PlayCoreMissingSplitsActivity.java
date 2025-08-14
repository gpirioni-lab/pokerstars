package com.google.android.play.core.missingsplits;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.ActivityNotFoundException;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.google.android.play.core.internal.zzag;
import com.google.android.play.core.internal.zzch;

public class PlayCoreMissingSplitsActivity extends Activity implements DialogInterface.OnClickListener {
    private final String zza() {
        return getApplicationInfo().loadLabel(getPackageManager()).toString();
    }

    private final void zzb(String str) {
        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 66);
        sb2.append("market://details?id=");
        sb2.append(str);
        sb2.append("&referrer=utm_source%3Dplay.core.missingsplits");
        try {
            startActivity(new Intent("android.intent.action.VIEW").setData(Uri.parse(sb2.toString())).setPackage("com.android.vending"));
        } catch (ActivityNotFoundException e10) {
            new zzag(getClass().getName()).zzc(e10, "Couldn't start missing splits activity for %s", str);
        }
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        if (i10 == -1) {
            zzb(getPackageName());
        }
        finish();
    }

    /* access modifiers changed from: protected */
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        AlertDialog.Builder neutralButton = new AlertDialog.Builder(this).setTitle("Installation failed").setCancelable(false).setNeutralButton("Close", this);
        if (zzch.zzb(this)) {
            String zza = zza();
            StringBuilder sb2 = new StringBuilder(String.valueOf(zza).length() + 91);
            sb2.append("The app ");
            sb2.append(zza);
            sb2.append(" is missing required components and must be reinstalled from the Google Play Store.");
            neutralButton.setMessage(sb2.toString()).setPositiveButton("Reinstall", this);
        } else {
            String zza2 = zza();
            StringBuilder sb3 = new StringBuilder(String.valueOf(zza2).length() + 87);
            sb3.append("The app ");
            sb3.append(zza2);
            sb3.append(" is missing required components and must be reinstalled from an official store.");
            neutralButton.setMessage(sb3.toString());
        }
        neutralButton.create().show();
    }
}
