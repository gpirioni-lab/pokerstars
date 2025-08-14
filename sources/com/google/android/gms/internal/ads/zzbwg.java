package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.rewarded.RewardItem;

public final class zzbwg implements RewardItem {
    private final zzbvt zza;

    public zzbwg(zzbvt zzbvt) {
        this.zza = zzbvt;
    }

    public final int getAmount() {
        zzbvt zzbvt = this.zza;
        if (zzbvt != null) {
            try {
                return zzbvt.zze();
            } catch (RemoteException e10) {
                zzcaa.zzk("Could not forward getAmount to RewardItem", e10);
            }
        }
        return 0;
    }

    @Nullable
    public final String getType() {
        zzbvt zzbvt = this.zza;
        if (zzbvt != null) {
            try {
                return zzbvt.zzf();
            } catch (RemoteException e10) {
                zzcaa.zzk("Could not forward getType to RewardItem", e10);
            }
        }
        return null;
    }
}
