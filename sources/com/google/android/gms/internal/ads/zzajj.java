package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.C;
import com.google.common.base.Ascii;
import com.google.common.primitives.UnsignedBytes;
import java.io.IOException;

final class zzajj {
    private final zzfi zza = new zzfi(0);
    private final zzfb zzb = new zzfb();
    private boolean zzc;
    private boolean zzd;
    private boolean zze;
    private long zzf = C.TIME_UNSET;
    private long zzg = C.TIME_UNSET;
    private long zzh = C.TIME_UNSET;

    zzajj() {
    }

    public static long zzc(zzfb zzfb) {
        zzfb zzfb2 = zzfb;
        int zzc2 = zzfb.zzc();
        if (zzfb.zza() < 9) {
            return C.TIME_UNSET;
        }
        byte[] bArr = new byte[9];
        zzfb2.zzC(bArr, 0, 9);
        zzfb2.zzG(zzc2);
        byte b10 = bArr[0];
        if ((b10 & 196) == 68) {
            byte b11 = bArr[2];
            if ((b11 & 4) == 4) {
                byte b12 = bArr[4];
                if ((b12 & 4) == 4 && (bArr[5] & 1) == 1 && (bArr[8] & 3) == 3) {
                    long j10 = (long) b10;
                    long j11 = (long) bArr[1];
                    long j12 = (long) b11;
                    long j13 = 255 & ((long) bArr[3]);
                    return ((j12 & 3) << 13) | ((j10 & 3) << 28) | (((56 & j10) >> 3) << 30) | ((j11 & 255) << 20) | (((j12 & 248) >> 3) << 15) | (j13 << 5) | ((((long) b12) & 248) >> 3);
                }
            }
        }
        return C.TIME_UNSET;
    }

    private final int zzf(zzabc zzabc) {
        zzfb zzfb = this.zzb;
        byte[] bArr = zzfk.zzf;
        int length = bArr.length;
        zzfb.zzE(bArr, 0);
        this.zzc = true;
        zzabc.zzj();
        return 0;
    }

    private static final int zzg(byte[] bArr, int i10) {
        return (bArr[i10 + 3] & UnsignedBytes.MAX_VALUE) | ((bArr[i10] & UnsignedBytes.MAX_VALUE) << Ascii.CAN) | ((bArr[i10 + 1] & UnsignedBytes.MAX_VALUE) << 16) | ((bArr[i10 + 2] & UnsignedBytes.MAX_VALUE) << 8);
    }

    public final int zza(zzabc zzabc, zzabx zzabx) throws IOException {
        boolean z10 = this.zze;
        long j10 = C.TIME_UNSET;
        if (!z10) {
            long zzd2 = zzabc.zzd();
            int min = (int) Math.min(20000, zzd2);
            long j11 = zzd2 - ((long) min);
            if (zzabc.zzf() != j11) {
                zzabx.zza = j11;
                return 1;
            }
            this.zzb.zzD(min);
            zzabc.zzj();
            ((zzaar) zzabc).zzm(this.zzb.zzI(), 0, min, false);
            zzfb zzfb = this.zzb;
            int zzc2 = zzfb.zzc();
            int zzd3 = zzfb.zzd() - 4;
            while (true) {
                if (zzd3 < zzc2) {
                    break;
                }
                if (zzg(zzfb.zzI(), zzd3) == 442) {
                    zzfb.zzG(zzd3 + 4);
                    long zzc3 = zzc(zzfb);
                    if (zzc3 != C.TIME_UNSET) {
                        j10 = zzc3;
                        break;
                    }
                }
                zzd3--;
            }
            this.zzg = j10;
            this.zze = true;
            return 0;
        } else if (this.zzg == C.TIME_UNSET) {
            zzf(zzabc);
            return 0;
        } else if (!this.zzd) {
            int min2 = (int) Math.min(20000, zzabc.zzd());
            if (zzabc.zzf() != 0) {
                zzabx.zza = 0;
                return 1;
            }
            this.zzb.zzD(min2);
            zzabc.zzj();
            ((zzaar) zzabc).zzm(this.zzb.zzI(), 0, min2, false);
            zzfb zzfb2 = this.zzb;
            int zzc4 = zzfb2.zzc();
            int zzd4 = zzfb2.zzd();
            while (true) {
                if (zzc4 >= zzd4 - 3) {
                    break;
                }
                if (zzg(zzfb2.zzI(), zzc4) == 442) {
                    zzfb2.zzG(zzc4 + 4);
                    long zzc5 = zzc(zzfb2);
                    if (zzc5 != C.TIME_UNSET) {
                        j10 = zzc5;
                        break;
                    }
                }
                zzc4++;
            }
            this.zzf = j10;
            this.zzd = true;
            return 0;
        } else {
            long j12 = this.zzf;
            if (j12 == C.TIME_UNSET) {
                zzf(zzabc);
                return 0;
            }
            long zzb2 = this.zza.zzb(this.zzg) - this.zza.zzb(j12);
            this.zzh = zzb2;
            if (zzb2 < 0) {
                zzes.zzf("PsDurationReader", "Invalid duration: " + zzb2 + ". Using TIME_UNSET instead.");
                this.zzh = C.TIME_UNSET;
            }
            zzf(zzabc);
            return 0;
        }
    }

    public final long zzb() {
        return this.zzh;
    }

    public final zzfi zzd() {
        return this.zza;
    }

    public final boolean zze() {
        return this.zzc;
    }
}
