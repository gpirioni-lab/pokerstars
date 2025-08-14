package com.google.android.gms.internal.ads;

import java.io.IOException;

public final class zzabk {
    public static int zza(zzfb zzfb, int i10) {
        switch (i10) {
            case 1:
                return 192;
            case 2:
            case 3:
            case 4:
            case 5:
                return 576 << (i10 - 2);
            case 6:
                return zzfb.zzl() + 1;
            case 7:
                return zzfb.zzp() + 1;
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                return 256 << (i10 - 8);
            default:
                return -1;
        }
    }

    public static long zzb(zzabc zzabc, zzabo zzabo) throws IOException {
        boolean z10;
        int i10;
        zzabc.zzj();
        zzaar zzaar = (zzaar) zzabc;
        zzaar.zzl(1, false);
        byte[] bArr = new byte[1];
        zzaar.zzm(bArr, 0, 1, false);
        byte b10 = bArr[0] & 1;
        if (1 != b10) {
            z10 = false;
        } else {
            z10 = true;
        }
        zzaar.zzl(2, false);
        if (1 != b10) {
            i10 = 6;
        } else {
            i10 = 7;
        }
        zzfb zzfb = new zzfb(i10);
        zzfb.zzF(zzabf.zza(zzabc, zzfb.zzI(), 0, i10));
        zzabc.zzj();
        zzabj zzabj = new zzabj();
        if (zzd(zzfb, zzabo, z10, zzabj)) {
            return zzabj.zza;
        }
        throw zzcd.zza((String) null, (Throwable) null);
    }

    public static boolean zzc(zzfb zzfb, zzabo zzabo, int i10, zzabj zzabj) {
        boolean z10;
        int zza;
        zzfb zzfb2 = zzfb;
        zzabo zzabo2 = zzabo;
        int zzc = zzfb.zzc();
        long zzt = zzfb.zzt();
        long j10 = zzt >>> 16;
        if (j10 != ((long) i10)) {
            return false;
        }
        if ((j10 & 1) == 1) {
            z10 = true;
        } else {
            z10 = false;
        }
        long j11 = zzt >> 12;
        long j12 = zzt >> 8;
        long j13 = zzt >> 4;
        long j14 = zzt >> 1;
        long j15 = zzt & 1;
        int i11 = (int) (j13 & 15);
        if (i11 <= 7) {
            if (i11 != zzabo2.zzg - 1) {
                return false;
            }
        } else if (i11 > 10 || zzabo2.zzg != 2) {
            return false;
        }
        int i12 = (int) (j14 & 7);
        if ((i12 != 0 && i12 != zzabo2.zzi) || j15 == 1 || !zzd(zzfb2, zzabo2, z10, zzabj) || (zza = zza(zzfb2, (int) (j11 & 15))) == -1 || zza > zzabo2.zzb) {
            return false;
        }
        int i13 = zzabo2.zze;
        int i14 = (int) (j12 & 15);
        if (i14 != 0) {
            if (i14 <= 11) {
                if (i14 != zzabo2.zzf) {
                    return false;
                }
            } else if (i14 == 12) {
                if (zzfb.zzl() * 1000 != i13) {
                    return false;
                }
            } else if (i14 > 14) {
                return false;
            } else {
                int zzp = zzfb.zzp();
                if (i14 == 14) {
                    zzp *= 10;
                }
                if (zzp != i13) {
                    return false;
                }
            }
        }
        if (zzfb.zzl() == zzfk.zze(zzfb.zzI(), zzc, zzfb.zzc() - 1, 0)) {
            return true;
        }
        return false;
    }

    private static boolean zzd(zzfb zzfb, zzabo zzabo, boolean z10, zzabj zzabj) {
        try {
            long zzv = zzfb.zzv();
            if (!z10) {
                zzv *= (long) zzabo.zzb;
            }
            zzabj.zza = zzv;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }
}
