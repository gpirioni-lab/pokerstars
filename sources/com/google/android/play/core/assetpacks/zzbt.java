package com.google.android.play.core.assetpacks;

import androidx.annotation.Nullable;
import com.google.android.play.core.internal.zzci;
import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Arrays;
import java.util.zip.ZipException;

final class zzbt {
    @Nullable
    static AssetLocation zza(String str, String str2) throws IOException {
        boolean z10;
        boolean z11;
        zzbs zzbs;
        Long l10;
        int i10;
        String str3 = str;
        String str4 = str2;
        if (str3 != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        zzci.zzb(z10, "Attempted to get file location from a null apk path.");
        if (str4 != null) {
            z11 = true;
        } else {
            z11 = false;
        }
        zzci.zzb(z11, String.format("Attempted to get file location in apk %s with a null file path.", new Object[]{str3}));
        RandomAccessFile randomAccessFile = new RandomAccessFile(str3, "r");
        byte[] bArr = new byte[22];
        randomAccessFile.seek(randomAccessFile.length() - 22);
        randomAccessFile.readFully(bArr);
        if (zzbr.zzb(bArr, 0) == 1347093766) {
            zzbs = zzb(bArr);
        } else {
            zzbs = null;
        }
        byte b10 = 5;
        if (zzbs == null) {
            long length = randomAccessFile.length() - 22;
            long j10 = -65536 + length;
            if (j10 < 0) {
                j10 = 0;
            }
            int min = (int) Math.min(1024, randomAccessFile.length());
            byte[] bArr2 = new byte[min];
            byte[] bArr3 = new byte[22];
            loop0:
            while (true) {
                long max = Math.max(3 + (length - ((long) min)), j10);
                randomAccessFile.seek(max);
                randomAccessFile.readFully(bArr2);
                for (int i11 = min - 4; i11 >= 0; i11 -= 4) {
                    byte b11 = bArr2[i11];
                    if (b11 == b10) {
                        i10 = 2;
                    } else if (b11 == 6) {
                        i10 = 3;
                    } else if (b11 == 75) {
                        i10 = 1;
                    } else if (b11 != 80) {
                        i10 = -1;
                    } else {
                        i10 = 0;
                    }
                    if (i10 >= 0 && i11 >= i10 && zzbr.zzb(bArr2, i11 - i10) == 1347093766) {
                        randomAccessFile.seek((max + ((long) i11)) - ((long) i10));
                        randomAccessFile.readFully(bArr3);
                        zzbs = zzb(bArr3);
                        break loop0;
                    }
                    b10 = 5;
                }
                if (max != j10) {
                    length = max;
                } else {
                    throw new ZipException(String.format("End Of Central Directory signature not found in APK %s", new Object[]{str3}));
                }
            }
        }
        long j11 = zzbs.zza;
        byte[] bytes = str4.getBytes(WebComponentsConstants.UTF_8);
        byte[] bArr4 = new byte[46];
        byte[] bArr5 = new byte[str2.length()];
        int i12 = 0;
        while (true) {
            if (i12 >= zzbs.zzb) {
                l10 = null;
                break;
            }
            randomAccessFile.seek(j11);
            randomAccessFile.readFully(bArr4);
            int zzb = zzbr.zzb(bArr4, 0);
            if (zzb == 1347092738) {
                randomAccessFile.seek(j11 + 28);
                int zza = zzbr.zza(bArr4, 28);
                if (zza == str2.length()) {
                    randomAccessFile.seek(46 + j11);
                    randomAccessFile.read(bArr5);
                    if (Arrays.equals(bArr5, bytes)) {
                        l10 = Long.valueOf(zzbr.zzc(bArr4, 42));
                        break;
                    }
                }
                j11 += (long) (zza + 46 + zzbr.zza(bArr4, 30) + zzbr.zza(bArr4, 32));
                i12++;
            } else {
                throw new ZipException(String.format("Missing central directory file header signature when looking for file %s in APK %s. Read %d entries out of %d. Found %d instead of the header signature %d.", new Object[]{str4, str3, Integer.valueOf(i12), Integer.valueOf(zzbs.zzb), Integer.valueOf(zzb), 1347092738}));
            }
        }
        if (l10 == null) {
            return null;
        }
        long longValue = l10.longValue();
        byte[] bArr6 = new byte[8];
        randomAccessFile.seek(22 + longValue);
        randomAccessFile.readFully(bArr6);
        return new zzbl(str, longValue + 30 + ((long) zzbr.zza(bArr6, 4)) + ((long) zzbr.zza(bArr6, 6)), zzbr.zzc(bArr6, 0));
    }

    private static zzbs zzb(byte[] bArr) {
        int zza = zzbr.zza(bArr, 10);
        return new zzbs(zzbr.zzc(bArr, 16), zzbr.zzc(bArr, 12), zza);
    }
}
