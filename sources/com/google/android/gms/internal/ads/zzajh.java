package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.C;
import java.io.IOException;

final class zzajh implements zzaam {
    private final zzfi zza;
    private final zzfb zzb = new zzfb();

    /* synthetic */ zzajh(zzfi zzfi, zzajg zzajg) {
        this.zza = zzfi;
    }

    public final zzaal zza(zzabc zzabc, long j10) throws IOException {
        int zzh;
        long j11;
        long zzf = zzabc.zzf();
        int min = (int) Math.min(20000, zzabc.zzd() - zzf);
        this.zzb.zzD(min);
        ((zzaar) zzabc).zzm(this.zzb.zzI(), 0, min, false);
        zzfb zzfb = this.zzb;
        int i10 = -1;
        long j12 = -9223372036854775807L;
        int i11 = -1;
        while (zzfb.zza() >= 4) {
            if (zzaji.zzh(zzfb.zzI(), zzfb.zzc()) != 442) {
                zzfb.zzH(1);
            } else {
                zzfb.zzH(4);
                long zzc = zzajj.zzc(zzfb);
                if (zzc != C.TIME_UNSET) {
                    long zzb2 = this.zza.zzb(zzc);
                    if (zzb2 > j10) {
                        if (j12 == C.TIME_UNSET) {
                            return zzaal.zzd(zzb2, zzf);
                        }
                        j11 = (long) i11;
                    } else if (100000 + zzb2 > j10) {
                        j11 = (long) zzfb.zzc();
                    } else {
                        i11 = zzfb.zzc();
                        j12 = zzb2;
                    }
                    return zzaal.zze(zzf + j11);
                }
                int zzd = zzfb.zzd();
                if (zzfb.zza() >= 10) {
                    zzfb.zzH(9);
                    int zzl = zzfb.zzl() & 7;
                    if (zzfb.zza() >= zzl) {
                        zzfb.zzH(zzl);
                        if (zzfb.zza() >= 4) {
                            if (zzaji.zzh(zzfb.zzI(), zzfb.zzc()) == 443) {
                                zzfb.zzH(4);
                                int zzp = zzfb.zzp();
                                if (zzfb.zza() < zzp) {
                                    zzfb.zzG(zzd);
                                } else {
                                    zzfb.zzH(zzp);
                                }
                            }
                            while (true) {
                                if (zzfb.zza() < 4 || (zzh = zzaji.zzh(zzfb.zzI(), zzfb.zzc())) == 442 || zzh == 441 || (zzh >>> 8) != 1) {
                                    break;
                                }
                                zzfb.zzH(4);
                                if (zzfb.zza() < 2) {
                                    zzfb.zzG(zzd);
                                    break;
                                }
                                zzfb.zzG(Math.min(zzfb.zzd(), zzfb.zzc() + zzfb.zzp()));
                            }
                        } else {
                            zzfb.zzG(zzd);
                        }
                    } else {
                        zzfb.zzG(zzd);
                    }
                } else {
                    zzfb.zzG(zzd);
                }
                i10 = zzfb.zzc();
            }
        }
        if (j12 != C.TIME_UNSET) {
            return zzaal.zzf(j12, zzf + ((long) i10));
        }
        return zzaal.zza;
    }

    public final void zzb() {
        zzfb zzfb = this.zzb;
        byte[] bArr = zzfk.zzf;
        int length = bArr.length;
        zzfb.zzE(bArr, 0);
    }
}
