package com.google.android.gms.internal.gtm;

import com.google.common.base.Ascii;
import com.google.common.primitives.UnsignedBytes;
import java.io.IOException;

final class zztq {
    static int zza(byte[] bArr, int i10, zztp zztp) throws zzxu {
        int zzj = zzj(bArr, i10, zztp);
        int i11 = zztp.zza;
        if (i11 < 0) {
            throw zzxu.zzf();
        } else if (i11 > bArr.length - zzj) {
            throw zzxu.zzj();
        } else if (i11 == 0) {
            zztp.zzc = zzud.zzb;
            return zzj;
        } else {
            zztp.zzc = zzud.zzl(bArr, zzj, i11);
            return zzj + i11;
        }
    }

    static int zzb(byte[] bArr, int i10) {
        byte b10 = bArr[i10] & UnsignedBytes.MAX_VALUE;
        byte b11 = bArr[i10 + 1] & UnsignedBytes.MAX_VALUE;
        byte b12 = bArr[i10 + 2] & UnsignedBytes.MAX_VALUE;
        return ((bArr[i10 + 3] & UnsignedBytes.MAX_VALUE) << Ascii.CAN) | (b11 << 8) | b10 | (b12 << 16);
    }

    static int zzc(zzzh zzzh, byte[] bArr, int i10, int i11, int i12, zztp zztp) throws IOException {
        Object zze = zzzh.zze();
        int zzn = zzn(zze, zzzh, bArr, i10, i11, i12, zztp);
        zzzh.zzf(zze);
        zztp.zzc = zze;
        return zzn;
    }

    static int zzd(zzzh zzzh, byte[] bArr, int i10, int i11, zztp zztp) throws IOException {
        Object zze = zzzh.zze();
        int zzo = zzo(zze, zzzh, bArr, i10, i11, zztp);
        zzzh.zzf(zze);
        zztp.zzc = zze;
        return zzo;
    }

    static int zze(zzzh zzzh, int i10, byte[] bArr, int i11, int i12, zzxr zzxr, zztp zztp) throws IOException {
        int zzd = zzd(zzzh, bArr, i11, i12, zztp);
        zzxr.add(zztp.zzc);
        while (zzd < i12) {
            int zzj = zzj(bArr, zzd, zztp);
            if (i10 != zztp.zza) {
                break;
            }
            zzd = zzd(zzzh, bArr, zzj, i12, zztp);
            zzxr.add(zztp.zzc);
        }
        return zzd;
    }

    static int zzf(byte[] bArr, int i10, zzxr zzxr, zztp zztp) throws IOException {
        zzxk zzxk = (zzxk) zzxr;
        int zzj = zzj(bArr, i10, zztp);
        int i11 = zztp.zza + zzj;
        while (zzj < i11) {
            zzj = zzj(bArr, zzj, zztp);
            zzxk.zzh(zztp.zza);
        }
        if (zzj == i11) {
            return zzj;
        }
        throw zzxu.zzj();
    }

    static int zzg(byte[] bArr, int i10, zztp zztp) throws zzxu {
        int zzj = zzj(bArr, i10, zztp);
        int i11 = zztp.zza;
        if (i11 < 0) {
            throw zzxu.zzf();
        } else if (i11 == 0) {
            zztp.zzc = "";
            return zzj;
        } else {
            zztp.zzc = new String(bArr, zzj, i11, zzxs.zzb);
            return zzj + i11;
        }
    }

    static int zzh(byte[] bArr, int i10, zztp zztp) throws zzxu {
        int zzj = zzj(bArr, i10, zztp);
        int i11 = zztp.zza;
        if (i11 < 0) {
            throw zzxu.zzf();
        } else if (i11 == 0) {
            zztp.zzc = "";
            return zzj;
        } else {
            zztp.zzc = zzaan.zzd(bArr, zzj, i11);
            return zzj + i11;
        }
    }

    static int zzi(int i10, byte[] bArr, int i11, int i12, zzzz zzzz, zztp zztp) throws zzxu {
        if ((i10 >>> 3) != 0) {
            int i13 = i10 & 7;
            if (i13 == 0) {
                int zzm = zzm(bArr, i11, zztp);
                zzzz.zzj(i10, Long.valueOf(zztp.zzb));
                return zzm;
            } else if (i13 == 1) {
                zzzz.zzj(i10, Long.valueOf(zzq(bArr, i11)));
                return i11 + 8;
            } else if (i13 == 2) {
                int zzj = zzj(bArr, i11, zztp);
                int i14 = zztp.zza;
                if (i14 < 0) {
                    throw zzxu.zzf();
                } else if (i14 <= bArr.length - zzj) {
                    if (i14 == 0) {
                        zzzz.zzj(i10, zzud.zzb);
                    } else {
                        zzzz.zzj(i10, zzud.zzl(bArr, zzj, i14));
                    }
                    return zzj + i14;
                } else {
                    throw zzxu.zzj();
                }
            } else if (i13 == 3) {
                int i15 = (i10 & -8) | 4;
                zzzz zzf = zzzz.zzf();
                int i16 = 0;
                while (true) {
                    if (i11 >= i12) {
                        break;
                    }
                    int zzj2 = zzj(bArr, i11, zztp);
                    int i17 = zztp.zza;
                    i16 = i17;
                    if (i17 == i15) {
                        i11 = zzj2;
                        break;
                    }
                    int zzi = zzi(i16, bArr, zzj2, i12, zzf, zztp);
                    i16 = i17;
                    i11 = zzi;
                }
                if (i11 > i12 || i16 != i15) {
                    throw zzxu.zzg();
                }
                zzzz.zzj(i10, zzf);
                return i11;
            } else if (i13 == 5) {
                zzzz.zzj(i10, Integer.valueOf(zzb(bArr, i11)));
                return i11 + 4;
            } else {
                throw zzxu.zzc();
            }
        } else {
            throw zzxu.zzc();
        }
    }

    static int zzj(byte[] bArr, int i10, zztp zztp) {
        int i11 = i10 + 1;
        byte b10 = bArr[i10];
        if (b10 < 0) {
            return zzk(b10, bArr, i11, zztp);
        }
        zztp.zza = b10;
        return i11;
    }

    static int zzk(int i10, byte[] bArr, int i11, zztp zztp) {
        byte b10 = bArr[i11];
        int i12 = i11 + 1;
        int i13 = i10 & 127;
        if (b10 >= 0) {
            zztp.zza = i13 | (b10 << 7);
            return i12;
        }
        int i14 = i13 | ((b10 & Ascii.DEL) << 7);
        int i15 = i12 + 1;
        byte b11 = bArr[i12];
        if (b11 >= 0) {
            zztp.zza = i14 | (b11 << 14);
            return i15;
        }
        int i16 = i14 | ((b11 & Ascii.DEL) << 14);
        int i17 = i15 + 1;
        byte b12 = bArr[i15];
        if (b12 >= 0) {
            zztp.zza = i16 | (b12 << Ascii.NAK);
            return i17;
        }
        int i18 = i16 | ((b12 & Ascii.DEL) << Ascii.NAK);
        int i19 = i17 + 1;
        byte b13 = bArr[i17];
        if (b13 >= 0) {
            zztp.zza = i18 | (b13 << 28);
            return i19;
        }
        int i20 = i18 | ((b13 & Ascii.DEL) << 28);
        while (true) {
            int i21 = i19 + 1;
            if (bArr[i19] < 0) {
                i19 = i21;
            } else {
                zztp.zza = i20;
                return i21;
            }
        }
    }

    static int zzl(int i10, byte[] bArr, int i11, int i12, zzxr zzxr, zztp zztp) {
        zzxk zzxk = (zzxk) zzxr;
        int zzj = zzj(bArr, i11, zztp);
        zzxk.zzh(zztp.zza);
        while (zzj < i12) {
            int zzj2 = zzj(bArr, zzj, zztp);
            if (i10 != zztp.zza) {
                break;
            }
            zzj = zzj(bArr, zzj2, zztp);
            zzxk.zzh(zztp.zza);
        }
        return zzj;
    }

    static int zzm(byte[] bArr, int i10, zztp zztp) {
        long j10 = (long) bArr[i10];
        int i11 = i10 + 1;
        if (j10 >= 0) {
            zztp.zzb = j10;
            return i11;
        }
        int i12 = i11 + 1;
        byte b10 = bArr[i11];
        long j11 = (j10 & 127) | (((long) (b10 & Ascii.DEL)) << 7);
        int i13 = 7;
        while (b10 < 0) {
            int i14 = i12 + 1;
            byte b11 = bArr[i12];
            i13 += 7;
            j11 |= ((long) (b11 & Ascii.DEL)) << i13;
            byte b12 = b11;
            i12 = i14;
            b10 = b12;
        }
        zztp.zzb = j11;
        return i12;
    }

    static int zzn(Object obj, zzzh zzzh, byte[] bArr, int i10, int i11, int i12, zztp zztp) throws IOException {
        int zzc = ((zzyx) zzzh).zzc(obj, bArr, i10, i11, i12, zztp);
        zztp.zzc = obj;
        return zzc;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v2, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v0, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v5, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v6, resolved type: byte} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    static int zzo(java.lang.Object r6, com.google.android.gms.internal.gtm.zzzh r7, byte[] r8, int r9, int r10, com.google.android.gms.internal.gtm.zztp r11) throws java.io.IOException {
        /*
            int r0 = r9 + 1
            byte r9 = r8[r9]
            if (r9 >= 0) goto L_0x000c
            int r0 = zzk(r9, r8, r0, r11)
            int r9 = r11.zza
        L_0x000c:
            r3 = r0
            if (r9 < 0) goto L_0x001e
            int r10 = r10 - r3
            if (r9 > r10) goto L_0x001e
            int r9 = r9 + r3
            r0 = r7
            r1 = r6
            r2 = r8
            r4 = r9
            r5 = r11
            r0.zzi(r1, r2, r3, r4, r5)
            r11.zzc = r6
            return r9
        L_0x001e:
            com.google.android.gms.internal.gtm.zzxu r6 = com.google.android.gms.internal.gtm.zzxu.zzj()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.gtm.zztq.zzo(java.lang.Object, com.google.android.gms.internal.gtm.zzzh, byte[], int, int, com.google.android.gms.internal.gtm.zztp):int");
    }

    static int zzp(int i10, byte[] bArr, int i11, int i12, zztp zztp) throws zzxu {
        if ((i10 >>> 3) != 0) {
            int i13 = i10 & 7;
            if (i13 == 0) {
                return zzm(bArr, i11, zztp);
            }
            if (i13 == 1) {
                return i11 + 8;
            }
            if (i13 == 2) {
                return zzj(bArr, i11, zztp) + zztp.zza;
            }
            if (i13 == 3) {
                int i14 = (i10 & -8) | 4;
                int i15 = 0;
                while (i11 < i12) {
                    i11 = zzj(bArr, i11, zztp);
                    i15 = zztp.zza;
                    if (i15 == i14) {
                        break;
                    }
                    i11 = zzp(i15, bArr, i11, i12, zztp);
                }
                if (i11 <= i12 && i15 == i14) {
                    return i11;
                }
                throw zzxu.zzg();
            } else if (i13 == 5) {
                return i11 + 4;
            } else {
                throw zzxu.zzc();
            }
        } else {
            throw zzxu.zzc();
        }
    }

    static long zzq(byte[] bArr, int i10) {
        return (((long) bArr[i10]) & 255) | ((((long) bArr[i10 + 1]) & 255) << 8) | ((((long) bArr[i10 + 2]) & 255) << 16) | ((((long) bArr[i10 + 3]) & 255) << 24) | ((((long) bArr[i10 + 4]) & 255) << 32) | ((((long) bArr[i10 + 5]) & 255) << 40) | ((((long) bArr[i10 + 6]) & 255) << 48) | ((((long) bArr[i10 + 7]) & 255) << 56);
    }
}
