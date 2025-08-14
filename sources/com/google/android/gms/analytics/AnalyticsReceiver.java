package com.google.android.gms.analytics;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.annotation.NonNull;
import com.google.android.gms.internal.gtm.zzfk;

public final class AnalyticsReceiver extends BroadcastReceiver {
    private zzfk zza;

    public void onReceive(@NonNull Context context, @NonNull Intent intent) {
        if (this.zza == null) {
            this.zza = new zzfk();
        }
        zzfk.zzb(context, intent);
    }
}
