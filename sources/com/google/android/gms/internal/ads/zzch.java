package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Locale;

public final class zzch {
    public static final zzch zza = new zzch(1.0f, 1.0f);
    public static final zzn zzb = zzcg.zza;
    private static final String zze = Integer.toString(0, 36);
    private static final String zzf = Integer.toString(1, 36);
    public final float zzc;
    public final float zzd;
    private final int zzg;

    public zzch(float f10, float f11) {
        boolean z10;
        boolean z11 = true;
        if (f10 > 0.0f) {
            z10 = true;
        } else {
            z10 = false;
        }
        zzdy.zzd(z10);
        zzdy.zzd(f11 <= 0.0f ? false : z11);
        this.zzc = f10;
        this.zzd = f11;
        this.zzg = Math.round(f10 * 1000.0f);
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzch.class == obj.getClass()) {
            zzch zzch = (zzch) obj;
            return this.zzc == zzch.zzc && this.zzd == zzch.zzd;
        }
    }

    public final int hashCode() {
        return ((Float.floatToRawIntBits(this.zzc) + 527) * 31) + Float.floatToRawIntBits(this.zzd);
    }

    public final String toString() {
        return String.format(Locale.US, "PlaybackParameters(speed=%.2f, pitch=%.2f)", new Object[]{Float.valueOf(this.zzc), Float.valueOf(this.zzd)});
    }

    public final long zza(long j10) {
        return j10 * ((long) this.zzg);
    }
}
