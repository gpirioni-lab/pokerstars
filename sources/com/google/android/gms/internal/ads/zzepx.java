package com.google.android.gms.internal.ads;

import android.os.Bundle;
import com.sumsub.sentry.Device;

public final class zzepx implements zzesi {
    public final Bundle zza;

    public zzepx(Bundle bundle) {
        this.zza = bundle;
    }

    public final /* bridge */ /* synthetic */ void zzj(Object obj) {
        Bundle bundle = (Bundle) obj;
        Bundle zza2 = zzfcm.zza(bundle, Device.F);
        zza2.putBundle("android_mem_info", this.zza);
        bundle.putBundle(Device.F, zza2);
    }
}
