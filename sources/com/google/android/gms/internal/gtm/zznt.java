package com.google.android.gms.internal.gtm;

import android.content.Context;
import android.telephony.TelephonyManager;
import com.google.android.gms.common.internal.Preconditions;

public final class zznt implements zzjw {
    private final Context zza;

    public zznt(Context context) {
        this.zza = (Context) Preconditions.checkNotNull(context);
    }

    public final zzqz zzd(zzie zzie, zzqz... zzqzArr) {
        boolean z10;
        String networkOperatorName;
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
        TelephonyManager telephonyManager = (TelephonyManager) this.zza.getSystemService("phone");
        zzrd zzrd = zzrd.zze;
        if (telephonyManager == null || (networkOperatorName = telephonyManager.getNetworkOperatorName()) == null) {
            return zzrd;
        }
        return new zzrk(networkOperatorName);
    }
}
