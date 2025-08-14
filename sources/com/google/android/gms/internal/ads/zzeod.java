package com.google.android.gms.internal.ads;

import android.os.Bundle;
import com.sumsub.sentry.Device;

public final class zzeod implements zzesi {
    public final double zza;
    public final boolean zzb;

    public zzeod(double d10, boolean z10) {
        this.zza = d10;
        this.zzb = z10;
    }

    public final /* bridge */ /* synthetic */ void zzj(Object obj) {
        Bundle bundle = (Bundle) obj;
        Bundle zza2 = zzfcm.zza(bundle, Device.F);
        bundle.putBundle(Device.F, zza2);
        Bundle zza3 = zzfcm.zza(zza2, "battery");
        zza2.putBundle("battery", zza3);
        zza3.putBoolean("is_charging", this.zzb);
        zza3.putDouble("battery_level", this.zza);
    }
}
