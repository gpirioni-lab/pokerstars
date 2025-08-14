package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import androidx.annotation.Nullable;
import java.util.Map;

public final class zzdmn implements zzbir {
    @Nullable
    private final zzbga zza;
    private final zzdnb zzb;
    private final zzgyn zzc;

    public zzdmn(zzdin zzdin, zzdic zzdic, zzdnb zzdnb, zzgyn zzgyn) {
        this.zza = zzdin.zzc(zzdic.zzA());
        this.zzb = zzdnb;
        this.zzc = zzgyn;
    }

    public final void zza(Object obj, Map map) {
        String str = (String) map.get("asset");
        try {
            this.zza.zze((zzbfq) this.zzc.zzb(), str);
        } catch (RemoteException e10) {
            zzcaa.zzk("Failed to call onCustomClick for asset " + str + ".", e10);
        }
    }

    public final void zzb() {
        if (this.zza != null) {
            this.zzb.zzi("/nativeAdCustomClick", this);
        }
    }
}
