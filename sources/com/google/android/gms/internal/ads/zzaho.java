package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.google.common.base.Ascii;
import com.google.common.primitives.UnsignedBytes;
import java.util.Arrays;

final class zzaho extends zzahy {
    @Nullable
    private zzabo zza;
    @Nullable
    private zzahn zzb;

    zzaho() {
    }

    private static boolean zzd(byte[] bArr) {
        return bArr[0] == -1;
    }

    /* access modifiers changed from: protected */
    public final long zza(zzfb zzfb) {
        if (!zzd(zzfb.zzI())) {
            return -1;
        }
        int i10 = (zzfb.zzI()[2] & UnsignedBytes.MAX_VALUE) >> 4;
        if (i10 != 6) {
            if (i10 == 7) {
                i10 = 7;
            }
            int zza2 = zzabk.zza(zzfb, i10);
            zzfb.zzG(0);
            return (long) zza2;
        }
        zzfb.zzH(4);
        zzfb.zzv();
        int zza22 = zzabk.zza(zzfb, i10);
        zzfb.zzG(0);
        return (long) zza22;
    }

    /* access modifiers changed from: protected */
    public final void zzb(boolean z10) {
        super.zzb(z10);
        if (z10) {
            this.zza = null;
            this.zzb = null;
        }
    }

    /* access modifiers changed from: protected */
    public final boolean zzc(zzfb zzfb, long j10, zzahv zzahv) {
        byte[] zzI = zzfb.zzI();
        zzabo zzabo = this.zza;
        if (zzabo == null) {
            zzabo zzabo2 = new zzabo(zzI, 17);
            this.zza = zzabo2;
            zzahv.zza = zzabo2.zzc(Arrays.copyOfRange(zzI, 9, zzfb.zzd()), (zzbz) null);
            return true;
        } else if ((zzI[0] & Ascii.DEL) == 3) {
            zzabn zzb2 = zzabl.zzb(zzfb);
            zzabo zzf = zzabo.zzf(zzb2);
            this.zza = zzf;
            this.zzb = new zzahn(zzf, zzb2);
            return true;
        } else if (!zzd(zzI)) {
            return true;
        } else {
            zzahn zzahn = this.zzb;
            if (zzahn != null) {
                zzahn.zza(j10);
                zzahv.zzb = this.zzb;
            }
            zzahv.zza.getClass();
            return false;
        }
    }
}
