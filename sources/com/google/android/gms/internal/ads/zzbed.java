package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;

public final class zzbed {
    private final Context zza;

    public zzbed(Context context) {
        this.zza = context;
    }

    public final void zza(zzbtm zzbtm) {
        try {
            ((zzbee) zzcae.zzb(this.zza, "com.google.android.gms.ads.flags.FlagRetrieverSupplierProxy", zzbec.zza)).zze(zzbtm);
        } catch (zzcad e10) {
            zzcaa.zzj("Could not load com.google.android.gms.ads.flags.FlagRetrieverSupplierProxy:".concat(String.valueOf(e10.getMessage())));
        } catch (RemoteException e11) {
            zzcaa.zzj("Error calling setFlagsAccessedBeforeInitializedListener: ".concat(String.valueOf(e11.getMessage())));
        }
    }
}
