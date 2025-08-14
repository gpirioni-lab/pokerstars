package com.google.android.gms.ads.internal.util;

import android.annotation.TargetApi;
import android.app.Activity;
import android.content.res.Configuration;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.ads.internal.client.zzay;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.zzt;
import com.google.android.gms.internal.ads.zzbbr;
import com.google.android.gms.internal.ads.zzbzt;

@TargetApi(24)
public class zzu extends zzt {
    @VisibleForTesting
    static final boolean zzf(int i10, int i11, int i12) {
        return Math.abs(i10 - i11) <= i12;
    }

    public final boolean zze(Activity activity, Configuration configuration) {
        int i10;
        if (!((Boolean) zzba.zzc().zzb(zzbbr.zzeG)).booleanValue()) {
            return false;
        }
        if (((Boolean) zzba.zzc().zzb(zzbbr.zzeI)).booleanValue()) {
            return activity.isInMultiWindowMode();
        }
        zzay.zzb();
        int zzx = zzbzt.zzx(activity, configuration.screenHeightDp);
        int zzx2 = zzbzt.zzx(activity, configuration.screenWidthDp);
        zzt.zzp();
        DisplayMetrics zzq = zzs.zzq((WindowManager) activity.getApplicationContext().getSystemService("window"));
        int i11 = zzq.heightPixels;
        int i12 = zzq.widthPixels;
        int identifier = activity.getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            i10 = activity.getResources().getDimensionPixelSize(identifier);
        } else {
            i10 = 0;
        }
        int round = ((int) Math.round(((double) activity.getResources().getDisplayMetrics().density) + 0.5d)) * ((Integer) zzba.zzc().zzb(zzbbr.zzeE)).intValue();
        if (!zzf(i11, zzx + i10, round) || !zzf(i12, zzx2, round)) {
            return true;
        }
        return false;
    }
}
