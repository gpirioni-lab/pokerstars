package com.google.android.gms.internal.ads;

import android.app.Activity;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.overlay.zzl;

final class zzebx extends zzect {
    private Activity zza;
    private zzl zzb;
    private String zzc;
    private String zzd;

    zzebx() {
    }

    public final zzect zza(Activity activity) {
        if (activity != null) {
            this.zza = activity;
            return this;
        }
        throw new NullPointerException("Null activity");
    }

    public final zzect zzb(@Nullable zzl zzl) {
        this.zzb = zzl;
        return this;
    }

    public final zzect zzc(@Nullable String str) {
        this.zzc = str;
        return this;
    }

    public final zzect zzd(@Nullable String str) {
        this.zzd = str;
        return this;
    }

    public final zzecu zze() {
        Activity activity = this.zza;
        if (activity != null) {
            return new zzebz(activity, this.zzb, this.zzc, this.zzd, (zzeby) null);
        }
        throw new IllegalStateException("Missing required properties: activity");
    }
}
