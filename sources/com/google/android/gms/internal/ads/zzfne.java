package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;

public final class zzfne {
    @VisibleForTesting
    final zzfnh zza;
    @VisibleForTesting
    final boolean zzb;

    private zzfne(zzfnh zzfnh) {
        this.zza = zzfnh;
        this.zzb = zzfnh != null;
    }

    public static zzfne zzb(Context context, String str, String str2) {
        zzfnh zzfnh;
        try {
            IBinder instantiate = DynamiteModule.load(context, DynamiteModule.PREFER_REMOTE, ModuleDescriptor.MODULE_ID).instantiate("com.google.android.gms.gass.internal.clearcut.GassDynamiteClearcutLogger");
            if (instantiate == null) {
                zzfnh = null;
            } else {
                IInterface queryLocalInterface = instantiate.queryLocalInterface("com.google.android.gms.gass.internal.clearcut.IGassClearcut");
                if (queryLocalInterface instanceof zzfnh) {
                    zzfnh = (zzfnh) queryLocalInterface;
                } else {
                    zzfnh = new zzfnf(instantiate);
                }
            }
            try {
                zzfnh.zze(ObjectWrapper.wrap(context), str, (String) null);
                Log.i("GASS", "GassClearcutLogger Initialized.");
                return new zzfne(zzfnh);
            } catch (RemoteException | zzfmg | NullPointerException | SecurityException unused) {
                Log.d("GASS", "Cannot dynamite load clearcut");
                return new zzfne(new zzfni());
            }
        } catch (Exception e10) {
            throw new zzfmg(e10);
        } catch (Exception e11) {
            throw new zzfmg(e11);
        }
    }

    public static zzfne zzc() {
        zzfni zzfni = new zzfni();
        Log.d("GASS", "Clearcut logging disabled");
        return new zzfne(zzfni);
    }

    public final zzfnd zza(byte[] bArr) {
        return new zzfnd(this, bArr, (zzfnc) null);
    }
}
