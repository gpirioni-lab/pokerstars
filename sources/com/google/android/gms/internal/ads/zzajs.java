package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.C;
import java.io.IOException;

final class zzajs {
    private final zzfi zza = new zzfi(0);
    private final zzfb zzb = new zzfb();
    private boolean zzc;
    private boolean zzd;
    private boolean zze;
    private long zzf = C.TIME_UNSET;
    private long zzg = C.TIME_UNSET;
    private long zzh = C.TIME_UNSET;

    zzajs(int i10) {
    }

    private final int zze(zzabc zzabc) {
        zzfb zzfb = this.zzb;
        byte[] bArr = zzfk.zzf;
        int length = bArr.length;
        zzfb.zzE(bArr, 0);
        this.zzc = true;
        zzabc.zzj();
        return 0;
    }

    public final int zza(zzabc zzabc, zzabx zzabx, int i10) throws IOException {
        if (i10 <= 0) {
            zze(zzabc);
            return 0;
        }
        boolean z10 = this.zze;
        long j10 = C.TIME_UNSET;
        if (!z10) {
            long zzd2 = zzabc.zzd();
            int min = (int) Math.min(112800, zzd2);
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
            int zzd3 = zzfb.zzd();
            int i11 = zzd3 - 188;
            while (true) {
                if (i11 < zzc2) {
                    break;
                }
                byte[] zzI = zzfb.zzI();
                int i12 = -4;
                int i13 = 0;
                while (true) {
                    if (i12 > 4) {
                        break;
                    }
                    int i14 = (i12 * 188) + i11;
                    if (i14 < zzc2 || i14 >= zzd3 || zzI[i14] != 71) {
                        i13 = 0;
                    } else {
                        i13++;
                        if (i13 == 5) {
                            long zzb2 = zzakc.zzb(zzfb, i11, i10);
                            if (zzb2 != C.TIME_UNSET) {
                                j10 = zzb2;
                                break;
                            }
                        }
                    }
                    i12++;
                }
                i11--;
            }
            this.zzg = j10;
            this.zze = true;
            return 0;
        } else if (this.zzg == C.TIME_UNSET) {
            zze(zzabc);
            return 0;
        } else if (!this.zzd) {
            int min2 = (int) Math.min(112800, zzabc.zzd());
            if (zzabc.zzf() != 0) {
                zzabx.zza = 0;
                return 1;
            }
            this.zzb.zzD(min2);
            zzabc.zzj();
            ((zzaar) zzabc).zzm(this.zzb.zzI(), 0, min2, false);
            zzfb zzfb2 = this.zzb;
            int zzc3 = zzfb2.zzc();
            int zzd4 = zzfb2.zzd();
            while (true) {
                if (zzc3 >= zzd4) {
                    break;
                }
                if (zzfb2.zzI()[zzc3] == 71) {
                    long zzb3 = zzakc.zzb(zzfb2, zzc3, i10);
                    if (zzb3 != C.TIME_UNSET) {
                        j10 = zzb3;
                        break;
                    }
                }
                zzc3++;
            }
            this.zzf = j10;
            this.zzd = true;
            return 0;
        } else {
            long j12 = this.zzf;
            if (j12 == C.TIME_UNSET) {
                zze(zzabc);
                return 0;
            }
            long zzb4 = this.zza.zzb(this.zzg) - this.zza.zzb(j12);
            this.zzh = zzb4;
            if (zzb4 < 0) {
                zzes.zzf("TsDurationReader", "Invalid duration: " + zzb4 + ". Using TIME_UNSET instead.");
                this.zzh = C.TIME_UNSET;
            }
            zze(zzabc);
            return 0;
        }
    }

    public final long zzb() {
        return this.zzh;
    }

    public final zzfi zzc() {
        return this.zza;
    }

    public final boolean zzd() {
        return this.zzc;
    }
}
