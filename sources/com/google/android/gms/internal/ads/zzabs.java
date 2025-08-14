package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.io.EOFException;
import java.io.IOException;

public final class zzabs {
    private final zzfb zza = new zzfb(10);

    @Nullable
    public final zzbz zza(zzabc zzabc, @Nullable zzaep zzaep) throws IOException {
        zzbz zzbz = null;
        int i10 = 0;
        while (true) {
            try {
                ((zzaar) zzabc).zzm(this.zza.zzI(), 0, 10, false);
                this.zza.zzG(0);
                if (this.zza.zzn() != 4801587) {
                    break;
                }
                this.zza.zzH(3);
                int zzk = this.zza.zzk();
                int i11 = zzk + 10;
                if (zzbz == null) {
                    byte[] bArr = new byte[i11];
                    System.arraycopy(this.zza.zzI(), 0, bArr, 0, 10);
                    ((zzaar) zzabc).zzm(bArr, 10, zzk, false);
                    zzbz = zzaer.zza(bArr, i11, zzaep, new zzads());
                } else {
                    ((zzaar) zzabc).zzl(zzk, false);
                }
                i10 += i11;
            } catch (EOFException unused) {
            }
        }
        zzabc.zzj();
        ((zzaar) zzabc).zzl(i10, false);
        return zzbz;
    }
}
