package com.google.android.play.core.splitcompat;

import java.io.File;
import java.io.IOException;

final class zzf implements zzk {
    final /* synthetic */ zzg zza;

    zzf(zzg zzg) {
        this.zza = zzg;
    }

    public final void zza(zzl zzl, File file, boolean z10) throws IOException {
        this.zza.zzb.add(file);
        if (!z10) {
            this.zza.zzc.set(false);
        }
    }
}
