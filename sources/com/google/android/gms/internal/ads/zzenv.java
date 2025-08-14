package com.google.android.gms.internal.ads;

import android.os.Build;
import android.os.Bundle;
import android.os.ext.SdkExtensions;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.zzt;

public final class zzenv implements zzesi {
    private final Integer zza;

    private zzenv(Integer num) {
        this.zza = num;
    }

    static /* bridge */ /* synthetic */ zzenv zzb() {
        if (!((Boolean) zzba.zzc().zzb(zzbbr.zzjo)).booleanValue()) {
            return new zzenv((Integer) null);
        }
        zzt.zzp();
        int i10 = 0;
        if (Build.VERSION.SDK_INT >= 30 && SdkExtensions.getExtensionVersion(30) > 3) {
            i10 = SdkExtensions.getExtensionVersion(PlaybackException.CUSTOM_ERROR_CODE_BASE);
        }
        return new zzenv(Integer.valueOf(i10));
    }

    public final /* bridge */ /* synthetic */ void zzj(Object obj) {
        Bundle bundle = (Bundle) obj;
        Integer num = this.zza;
        if (num != null) {
            bundle.putInt("aos", num.intValue());
        }
    }
}
