package com.google.android.gms.tagmanager;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.analytics.CampaignTrackingReceiver;

@VisibleForTesting
public final class InstallReferrerReceiver extends CampaignTrackingReceiver {
    /* access modifiers changed from: protected */
    public final void zza(@NonNull Context context, @NonNull String str) {
        zzcw.zzd(str);
        zzff.zza(context, "gtm_install_referrer", "referrer", str);
        zzcw.zzc(context, str);
    }
}
