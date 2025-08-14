package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.C;

public final class zzaao {
    public static void zza(long j10, zzfb zzfb, zzace[] zzaceArr) {
        int i10;
        boolean z10;
        while (true) {
            boolean z11 = true;
            if (zzfb.zza() > 1) {
                int zzc = zzc(zzfb);
                int zzc2 = zzc(zzfb);
                int zzc3 = zzfb.zzc() + zzc2;
                if (zzc2 == -1 || zzc2 > zzfb.zza()) {
                    zzes.zzf("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                    zzc3 = zzfb.zzd();
                } else if (zzc == 4 && zzc2 >= 8) {
                    int zzl = zzfb.zzl();
                    int zzp = zzfb.zzp();
                    if (zzp == 49) {
                        i10 = zzfb.zzf();
                        zzp = 49;
                    } else {
                        i10 = 0;
                    }
                    int zzl2 = zzfb.zzl();
                    if (zzp == 47) {
                        zzfb.zzH(1);
                        zzp = 47;
                    }
                    if (zzl == 181 && ((zzp == 49 || zzp == 47) && zzl2 == 3)) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (zzp == 49) {
                        if (i10 != 1195456820) {
                            z11 = false;
                        }
                        z10 &= z11;
                    }
                    if (z10) {
                        zzb(j10, zzfb, zzaceArr);
                    }
                }
                zzfb.zzG(zzc3);
            } else {
                return;
            }
        }
    }

    public static void zzb(long j10, zzfb zzfb, zzace[] zzaceArr) {
        int zzl = zzfb.zzl();
        if ((zzl & 64) != 0) {
            int i10 = zzl & 31;
            zzfb.zzH(1);
            int zzc = zzfb.zzc();
            for (zzace zzace : zzaceArr) {
                int i11 = i10 * 3;
                zzfb.zzG(zzc);
                zzace.zzq(zzfb, i11);
                if (j10 != C.TIME_UNSET) {
                    zzace.zzs(j10, 1, i11, 0, (zzacd) null);
                }
            }
        }
    }

    private static int zzc(zzfb zzfb) {
        int i10 = 0;
        while (zzfb.zza() != 0) {
            int zzl = zzfb.zzl();
            i10 += zzl;
            if (zzl != 255) {
                return i10;
            }
        }
        return -1;
    }
}
