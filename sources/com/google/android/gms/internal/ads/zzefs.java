package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.dynamic.ObjectWrapper;

final class zzefs implements zzdfy {
    private final zzfbe zza;
    private final zzbqc zzb;
    private final AdFormat zzc;
    @Nullable
    private zzcxa zzd = null;

    zzefs(zzfbe zzfbe, zzbqc zzbqc, AdFormat adFormat) {
        this.zza = zzfbe;
        this.zzb = zzbqc;
        this.zzc = adFormat;
    }

    public final void zza(boolean z10, Context context, zzcwv zzcwv) throws zzdfx {
        boolean z11;
        try {
            AdFormat adFormat = AdFormat.BANNER;
            int ordinal = this.zzc.ordinal();
            if (ordinal == 1) {
                z11 = this.zzb.zzs(ObjectWrapper.wrap(context));
            } else if (ordinal != 2) {
                if (ordinal == 6) {
                    z11 = this.zzb.zzr(ObjectWrapper.wrap(context));
                }
                throw new zzdfx("Adapter failed to show.");
            } else {
                z11 = this.zzb.zzt(ObjectWrapper.wrap(context));
            }
            if (z11) {
                if (this.zzd != null) {
                    if (!((Boolean) zzba.zzc().zzb(zzbbr.zzbt)).booleanValue() && this.zza.zzZ == 2) {
                        this.zzd.zza();
                        return;
                    }
                    return;
                }
                return;
            }
            throw new zzdfx("Adapter failed to show.");
        } catch (Throwable th2) {
            throw new zzdfx(th2);
        }
    }

    public final void zzb(zzcxa zzcxa) {
        this.zzd = zzcxa;
    }
}
