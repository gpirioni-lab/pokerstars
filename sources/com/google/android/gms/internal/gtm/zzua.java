package com.google.android.gms.internal.gtm;

import java.io.IOException;
import java.nio.charset.Charset;

class zzua extends zztz {
    protected final byte[] zza;

    zzua(byte[] bArr) {
        bArr.getClass();
        this.zza = bArr;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzud) || zzd() != ((zzud) obj).zzd()) {
            return false;
        }
        if (zzd() == 0) {
            return true;
        }
        if (!(obj instanceof zzua)) {
            return obj.equals(this);
        }
        zzua zzua = (zzua) obj;
        int zzk = zzk();
        int zzk2 = zzua.zzk();
        if (zzk != 0 && zzk2 != 0 && zzk != zzk2) {
            return false;
        }
        int zzd = zzd();
        if (zzd > zzua.zzd()) {
            int zzd2 = zzd();
            throw new IllegalArgumentException("Length too large: " + zzd + zzd2);
        } else if (zzd <= zzua.zzd()) {
            byte[] bArr = this.zza;
            byte[] bArr2 = zzua.zza;
            zzua.zzc();
            int i10 = 0;
            int i11 = 0;
            while (i10 < zzd) {
                if (bArr[i10] != bArr2[i11]) {
                    return false;
                }
                i10++;
                i11++;
            }
            return true;
        } else {
            int zzd3 = zzua.zzd();
            throw new IllegalArgumentException("Ran off end of other: 0, " + zzd + ", " + zzd3);
        }
    }

    public byte zza(int i10) {
        return this.zza[i10];
    }

    /* access modifiers changed from: package-private */
    public byte zzb(int i10) {
        return this.zza[i10];
    }

    /* access modifiers changed from: protected */
    public int zzc() {
        return 0;
    }

    public int zzd() {
        return this.zza.length;
    }

    /* access modifiers changed from: protected */
    public final int zze(int i10, int i11, int i12) {
        return zzxs.zzb(i10, this.zza, 0, i12);
    }

    public final zzud zzf(int i10, int i11) {
        int zzj = zzud.zzj(0, i11, zzd());
        if (zzj == 0) {
            return zzud.zzb;
        }
        return new zztx(this.zza, 0, zzj);
    }

    /* access modifiers changed from: protected */
    public final String zzg(Charset charset) {
        return new String(this.zza, 0, zzd(), charset);
    }

    /* access modifiers changed from: package-private */
    public final void zzh(zztt zztt) throws IOException {
        zztt.zza(this.zza, 0, zzd());
    }

    public final boolean zzi() {
        return zzaan.zzf(this.zza, 0, zzd());
    }
}
