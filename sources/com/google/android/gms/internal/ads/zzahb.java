package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.MimeTypes;

final class zzahb {
    public final zzahg zza;
    public final zzahj zzb;
    public final zzace zzc;
    @Nullable
    public final zzacf zzd;
    public int zze;

    public zzahb(zzahg zzahg, zzahj zzahj, zzace zzace) {
        zzacf zzacf;
        this.zza = zzahg;
        this.zzb = zzahj;
        this.zzc = zzace;
        if (MimeTypes.AUDIO_TRUEHD.equals(zzahg.zzf.zzm)) {
            zzacf = new zzacf();
        } else {
            zzacf = null;
        }
        this.zzd = zzacf;
    }
}
