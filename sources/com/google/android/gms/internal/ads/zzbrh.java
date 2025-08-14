package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.RemoteException;
import com.google.android.gms.ads.nativead.NativeAd;
import java.util.ArrayList;
import java.util.List;

public final class zzbrh extends NativeAd.AdChoicesInfo {
    private final List zza = new ArrayList();
    private String zzb;

    public zzbrh(zzbeo zzbeo) {
        zzbew zzbew;
        try {
            this.zzb = zzbeo.zzg();
        } catch (RemoteException e10) {
            zzcaa.zzh("", e10);
            this.zzb = "";
        }
        try {
            for (Object next : zzbeo.zzh()) {
                if (next instanceof IBinder) {
                    zzbew = zzbev.zzg((IBinder) next);
                } else {
                    zzbew = null;
                }
                if (zzbew != null) {
                    this.zza.add(new zzbrj(zzbew));
                }
            }
        } catch (RemoteException e11) {
            zzcaa.zzh("", e11);
        }
    }

    public final List<NativeAd.Image> getImages() {
        return this.zza;
    }

    public final CharSequence getText() {
        return this.zzb;
    }
}
