package com.google.android.gms.internal.ads;

import com.google.common.primitives.UnsignedBytes;
import java.io.IOException;

final class zzafv {
    private final zzfb zza = new zzfb(8);
    private int zzb;

    private final long zzb(zzabc zzabc) throws IOException {
        zzaar zzaar = (zzaar) zzabc;
        int i10 = 0;
        zzaar.zzm(this.zza.zzI(), 0, 1, false);
        byte b10 = this.zza.zzI()[0] & UnsignedBytes.MAX_VALUE;
        if (b10 == 0) {
            return Long.MIN_VALUE;
        }
        int i11 = 128;
        int i12 = 0;
        while ((b10 & i11) == 0) {
            i11 >>= 1;
            i12++;
        }
        int i13 = b10 & (~i11);
        zzaar.zzm(this.zza.zzI(), 1, i12, false);
        while (i10 < i12) {
            i10++;
            i13 = (this.zza.zzI()[i10] & UnsignedBytes.MAX_VALUE) + (i13 << 8);
        }
        this.zzb += i12 + 1;
        return (long) i13;
    }

    public final boolean zza(zzabc zzabc) throws IOException {
        long zzb2;
        int i10;
        long zzd = zzabc.zzd();
        long j10 = 1024;
        int i11 = (zzd > -1 ? 1 : (zzd == -1 ? 0 : -1));
        if (i11 != 0 && zzd <= 1024) {
            j10 = zzd;
        }
        zzaar zzaar = (zzaar) zzabc;
        zzaar.zzm(this.zza.zzI(), 0, 4, false);
        long zzt = this.zza.zzt();
        this.zzb = 4;
        while (zzt != 440786851) {
            int i12 = (int) j10;
            int i13 = this.zzb + 1;
            this.zzb = i13;
            if (i13 == i12) {
                return false;
            }
            zzaar.zzm(this.zza.zzI(), 0, 1, false);
            zzt = ((zzt << 8) & -256) | ((long) (this.zza.zzI()[0] & UnsignedBytes.MAX_VALUE));
        }
        long zzb3 = zzb(zzabc);
        long j11 = (long) this.zzb;
        if (zzb3 != Long.MIN_VALUE && (i11 == 0 || j11 + zzb3 < zzd)) {
            while (true) {
                int i14 = (((long) this.zzb) > (j11 + zzb3) ? 1 : (((long) this.zzb) == (j11 + zzb3) ? 0 : -1));
                if (i14 < 0) {
                    if (zzb(zzabc) == Long.MIN_VALUE || zzb2 < 0) {
                        return false;
                    }
                    if (i10 != 0) {
                        int zzb4 = (int) (zzb2 = zzb(zzabc));
                        zzaar.zzl(zzb4, false);
                        this.zzb += zzb4;
                    }
                } else if (i14 == 0) {
                    return true;
                }
            }
        }
        return false;
    }
}
