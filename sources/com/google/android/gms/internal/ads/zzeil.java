package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.client.zzba;
import org.json.JSONObject;

public final class zzeil implements zzedp {
    private final zzejp zza;
    private final zzdpc zzb;

    zzeil(zzejp zzejp, zzdpc zzdpc) {
        this.zza = zzejp;
        this.zzb = zzdpc;
    }

    @Nullable
    public final zzedq zza(String str, JSONObject jSONObject) throws zzfcf {
        zzbqc zzbqc;
        if (((Boolean) zzba.zzc().zzb(zzbbr.zzbB)).booleanValue()) {
            try {
                zzbqc = this.zzb.zzb(str);
            } catch (RemoteException e10) {
                zzcaa.zzh("Coundn't create RTB adapter: ", e10);
                zzbqc = null;
            }
        } else {
            zzbqc = this.zza.zza(str);
        }
        if (zzbqc == null) {
            return null;
        }
        return new zzedq(zzbqc, new zzefj(), str);
    }
}
