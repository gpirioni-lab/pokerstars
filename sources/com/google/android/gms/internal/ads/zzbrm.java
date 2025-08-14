package com.google.android.gms.internal.ads;

final class zzbrm extends zzbfz {
    final /* synthetic */ zzbrp zza;

    /* synthetic */ zzbrm(zzbrp zzbrp, zzbrl zzbrl) {
        this.zza = zzbrp;
    }

    public final void zze(zzbfq zzbfq, String str) {
        zzbrp zzbrp = this.zza;
        if (zzbrp.zzb != null) {
            zzbrp.zzb.onCustomClick(zzbrp.zzf(zzbfq), str);
        }
    }
}
