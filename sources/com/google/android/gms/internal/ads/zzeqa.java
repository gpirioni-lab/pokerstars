package com.google.android.gms.internal.ads;

import android.os.Bundle;

public final class zzeqa implements zzesi {
    public final zzfbd zza;

    public zzeqa(zzfbd zzfbd) {
        this.zza = zzfbd;
    }

    public final /* bridge */ /* synthetic */ void zzj(Object obj) {
        Bundle bundle = (Bundle) obj;
        zzfbd zzfbd = this.zza;
        if (zzfbd != null) {
            bundle.putBoolean("render_in_browser", zzfbd.zzd());
            bundle.putBoolean("disable_ml", this.zza.zzc());
        }
    }
}
