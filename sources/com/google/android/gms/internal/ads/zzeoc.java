package com.google.android.gms.internal.ads;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.firebase.analytics.FirebaseAnalytics;

public final class zzeoc implements zzesj {
    private final zzfyo zza;
    private final Context zzb;

    zzeoc(zzfyo zzfyo, Context context) {
        this.zza = zzfyo;
        this.zzb = context;
    }

    public final int zza() {
        return 14;
    }

    @SuppressLint({"UnprotectedReceiver"})
    public final ListenableFuture zzb() {
        return this.zza.zzb(new zzeob(this));
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ zzeod zzc() throws Exception {
        Intent intent;
        double d10;
        IntentFilter intentFilter = new IntentFilter("android.intent.action.BATTERY_CHANGED");
        if (!((Boolean) zzba.zzc().zzb(zzbbr.zzjT)).booleanValue() || Build.VERSION.SDK_INT < 33) {
            intent = this.zzb.registerReceiver((BroadcastReceiver) null, intentFilter);
        } else {
            intent = this.zzb.registerReceiver((BroadcastReceiver) null, intentFilter, 4);
        }
        boolean z10 = false;
        if (intent != null) {
            int intExtra = intent.getIntExtra("status", -1);
            double intExtra2 = (double) intent.getIntExtra(FirebaseAnalytics.Param.LEVEL, -1);
            double intExtra3 = (double) intent.getIntExtra("scale", -1);
            if (intExtra == 2 || intExtra == 5) {
                z10 = true;
            }
            d10 = intExtra2 / intExtra3;
        } else {
            d10 = -1.0d;
        }
        return new zzeod(d10, z10);
    }
}
