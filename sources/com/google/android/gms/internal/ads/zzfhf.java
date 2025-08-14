package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.client.zzl;

public final /* synthetic */ class zzfhf {
    public static zzfhg zza(Context context, int i10) {
        boolean z10;
        if (zzfhu.zza()) {
            int i11 = i10 - 2;
            if (i11 != 20 && i11 != 21) {
                switch (i11) {
                    case 2:
                    case 3:
                    case 6:
                    case 7:
                    case 8:
                        z10 = ((Boolean) zzbdd.zzc.zze()).booleanValue();
                        break;
                    case 4:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        z10 = ((Boolean) zzbdd.zzd.zze()).booleanValue();
                        break;
                    case 5:
                        z10 = ((Boolean) zzbdd.zzb.zze()).booleanValue();
                        break;
                }
            } else {
                z10 = ((Boolean) zzbdd.zze.zze()).booleanValue();
            }
            if (z10) {
                return new zzfhi(context, i10);
            }
        }
        return new zzfid();
    }

    public static zzfhg zzb(Context context, int i10, int i11, zzl zzl) {
        zzfhg zza = zza(context, i10);
        if (!(zza instanceof zzfhi)) {
            return zza;
        }
        zza.zzh();
        zza.zzm(i11);
        if (zzfhq.zze(zzl.zzp)) {
            zza.zze(zzl.zzp);
        }
        return zza;
    }
}
