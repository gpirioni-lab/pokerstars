package com.google.android.gms.internal.ads;

import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.view.Surface;
import androidx.annotation.Nullable;

public final class zzrr {
    public final zzrw zza;
    public final MediaFormat zzb;
    public final zzam zzc;
    @Nullable
    public final Surface zzd;
    @Nullable
    public final MediaCrypto zze = null;

    private zzrr(zzrw zzrw, MediaFormat mediaFormat, zzam zzam, @Nullable Surface surface, @Nullable MediaCrypto mediaCrypto, int i10) {
        this.zza = zzrw;
        this.zzb = mediaFormat;
        this.zzc = zzam;
        this.zzd = surface;
    }

    public static zzrr zza(zzrw zzrw, MediaFormat mediaFormat, zzam zzam, @Nullable MediaCrypto mediaCrypto) {
        return new zzrr(zzrw, mediaFormat, zzam, (Surface) null, (MediaCrypto) null, 0);
    }

    public static zzrr zzb(zzrw zzrw, MediaFormat mediaFormat, zzam zzam, @Nullable Surface surface, @Nullable MediaCrypto mediaCrypto) {
        return new zzrr(zzrw, mediaFormat, zzam, surface, (MediaCrypto) null, 0);
    }
}
