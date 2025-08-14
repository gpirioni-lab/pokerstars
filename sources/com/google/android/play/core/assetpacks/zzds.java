package com.google.android.play.core.assetpacks;

import androidx.annotation.Nullable;
import java.util.Arrays;

final class zzds {
    private byte[] zza = new byte[4096];
    private int zzb;
    private long zzc;
    private long zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private boolean zzh;
    @Nullable
    private String zzi;

    public zzds() {
        zzd();
    }

    private final int zze(int i10, byte[] bArr, int i11, int i12) {
        int i13 = this.zzb;
        if (i13 >= i10) {
            return 0;
        }
        int min = Math.min(i12, i10 - i13);
        System.arraycopy(bArr, i11, this.zza, this.zzb, min);
        int i14 = this.zzb + min;
        this.zzb = i14;
        if (i14 < i10) {
            return -1;
        }
        return min;
    }

    public final int zza() {
        return this.zzf;
    }

    public final int zzb(byte[] bArr, int i10, int i11) {
        int zze2 = zze(30, bArr, i10, i11);
        if (zze2 == -1) {
            return -1;
        }
        if (this.zzc == -1) {
            long zzc2 = zzbr.zzc(this.zza, 0);
            this.zzc = zzc2;
            if (zzc2 == 67324752) {
                this.zzh = false;
                this.zzd = zzbr.zzc(this.zza, 18);
                this.zzg = zzbr.zza(this.zza, 8);
                this.zze = zzbr.zza(this.zza, 26);
                int zza2 = this.zze + 30 + zzbr.zza(this.zza, 28);
                this.zzf = zza2;
                int length = this.zza.length;
                if (length < zza2) {
                    do {
                        length += length;
                    } while (length < zza2);
                    this.zza = Arrays.copyOf(this.zza, length);
                }
            } else {
                this.zzh = true;
            }
        }
        int zze3 = zze(this.zzf, bArr, i10 + zze2, i11 - zze2);
        if (zze3 == -1) {
            return -1;
        }
        int i12 = zze2 + zze3;
        if (!this.zzh && this.zzi == null) {
            this.zzi = new String(this.zza, 30, this.zze);
        }
        return i12;
    }

    public final zzet zzc() {
        int i10 = this.zzb;
        int i11 = this.zzf;
        if (i10 < i11) {
            return new zzbq(this.zzi, this.zzd, this.zzg, true, this.zzh, Arrays.copyOf(this.zza, i10));
        }
        zzbq zzbq = new zzbq(this.zzi, this.zzd, this.zzg, false, this.zzh, Arrays.copyOf(this.zza, i11));
        zzd();
        return zzbq;
    }

    public final void zzd() {
        this.zzb = 0;
        this.zze = -1;
        this.zzc = -1;
        this.zzh = false;
        this.zzf = 30;
        this.zzd = -1;
        this.zzg = -1;
        this.zzi = null;
    }
}
