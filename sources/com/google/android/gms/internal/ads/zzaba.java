package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.io.EOFException;
import java.io.IOException;

public final class zzaba implements zzace {
    private final byte[] zza = new byte[4096];

    public final /* synthetic */ int zze(zzt zzt, int i10, boolean z10) {
        return zzacc.zza(this, zzt, i10, z10);
    }

    public final int zzf(zzt zzt, int i10, boolean z10, int i11) throws IOException {
        int zza2 = zzt.zza(this.zza, 0, Math.min(4096, i10));
        if (zza2 != -1) {
            return zza2;
        }
        if (z10) {
            return -1;
        }
        throw new EOFException();
    }

    public final void zzk(zzam zzam) {
    }

    public final /* synthetic */ void zzq(zzfb zzfb, int i10) {
        zzacc.zzb(this, zzfb, i10);
    }

    public final void zzr(zzfb zzfb, int i10, int i11) {
        zzfb.zzH(i10);
    }

    public final void zzs(long j10, int i10, int i11, int i12, @Nullable zzacd zzacd) {
    }
}
