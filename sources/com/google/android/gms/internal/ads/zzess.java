package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.text.TextUtils;
import com.sumsub.sentry.Device;

public final class zzess implements zzesi {
    public final String zza;
    public final int zzb;
    public final int zzc;
    public final int zzd;
    public final boolean zze;
    public final int zzf;

    public zzess(String str, int i10, int i11, int i12, boolean z10, int i13) {
        this.zza = str;
        this.zzb = i10;
        this.zzc = i11;
        this.zzd = i12;
        this.zze = z10;
        this.zzf = i13;
    }

    public final /* bridge */ /* synthetic */ void zzj(Object obj) {
        Bundle bundle = (Bundle) obj;
        String str = this.zza;
        boolean z10 = true;
        zzfcm.zzf(bundle, "carrier", str, !TextUtils.isEmpty(str));
        int i10 = this.zzb;
        if (i10 == -2) {
            z10 = false;
        }
        zzfcm.zze(bundle, "cnt", i10, z10);
        bundle.putInt("gnt", this.zzc);
        bundle.putInt("pt", this.zzd);
        Bundle zza2 = zzfcm.zza(bundle, Device.F);
        bundle.putBundle(Device.F, zza2);
        Bundle zza3 = zzfcm.zza(zza2, "network");
        zza2.putBundle("network", zza3);
        zza3.putInt("active_network_state", this.zzf);
        zza3.putBoolean("active_network_metered", this.zze);
    }
}
