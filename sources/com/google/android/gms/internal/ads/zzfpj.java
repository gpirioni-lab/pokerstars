package com.google.android.gms.internal.ads;

import android.os.Bundle;

final class zzfpj extends zzfpv {
    final /* synthetic */ zzfpk zza;
    private final zzfpp zzb;

    zzfpj(zzfpk zzfpk, zzfpp zzfpp) {
        this.zza = zzfpk;
        this.zzb = zzfpp;
    }

    public final void zzb(Bundle bundle) {
        int i10 = bundle.getInt("statusCode", 8150);
        String string = bundle.getString("sessionToken");
        zzfpn zzc = zzfpo.zzc();
        zzc.zzb(i10);
        if (string != null) {
            zzc.zza(string);
        }
        this.zzb.zza(zzc.zzc());
        if (i10 == 8157) {
            this.zza.zzc();
        }
    }
}
