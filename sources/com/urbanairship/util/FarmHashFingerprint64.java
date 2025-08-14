package com.urbanairship.util;

import androidx.annotation.NonNull;
import com.google.common.primitives.UnsignedBytes;
import java.nio.charset.StandardCharsets;
import org.bouncycastle.asn1.cmc.BodyPartID;

public final class FarmHashFingerprint64 {
    static long a(byte[] bArr, int i10, int i11) {
        if (i11 <= 32) {
            if (i11 <= 16) {
                return b(bArr, i10, i11);
            }
            return d(bArr, i10, i11);
        } else if (i11 <= 64) {
            return e(bArr, i10, i11);
        } else {
            return f(bArr, i10, i11);
        }
    }

    private static long b(byte[] bArr, int i10, int i11) {
        if (i11 >= 8) {
            long j10 = (((long) i11) * 2) - 7286425919675154353L;
            long h10 = h(bArr, i10) - 7286425919675154353L;
            long h11 = h(bArr, (i10 + i11) - 8);
            return c((Long.rotateRight(h11, 37) * j10) + h10, (Long.rotateRight(h10, 25) + h11) * j10, j10);
        } else if (i11 >= 4) {
            return c(((long) i11) + ((g(bArr, i10) & BodyPartID.bodyIdMax) << 3), g(bArr, (i10 + i11) - 4) & BodyPartID.bodyIdMax, ((long) (i11 * 2)) - 7286425919675154353L);
        } else if (i11 <= 0) {
            return -7286425919675154353L;
        } else {
            return i((((long) ((bArr[i10] & UnsignedBytes.MAX_VALUE) + ((bArr[(i11 >> 1) + i10] & UnsignedBytes.MAX_VALUE) << 8))) * -7286425919675154353L) ^ (((long) (i11 + ((bArr[i10 + (i11 - 1)] & UnsignedBytes.MAX_VALUE) << 2))) * -4348849565147123417L)) * -7286425919675154353L;
        }
    }

    private static long c(long j10, long j11, long j12) {
        long j13 = (j10 ^ j11) * j12;
        long j14 = ((j13 ^ (j13 >>> 47)) ^ j11) * j12;
        return (j14 ^ (j14 >>> 47)) * j12;
    }

    private static long d(byte[] bArr, int i10, int i11) {
        byte[] bArr2 = bArr;
        int i12 = i11;
        long j10 = (((long) i12) * 2) - 7286425919675154353L;
        long h10 = h(bArr, i10) * -5435081209227447693L;
        long h11 = h(bArr2, i10 + 8);
        int i13 = i10 + i12;
        long h12 = h(bArr2, i13 - 8) * j10;
        return c((h(bArr2, i13 - 16) * -7286425919675154353L) + Long.rotateRight(h10 + h11, 43) + Long.rotateRight(h12, 30), h12 + h10 + Long.rotateRight(h11 - 7286425919675154353L, 18), j10);
    }

    private static long e(byte[] bArr, int i10, int i11) {
        byte[] bArr2 = bArr;
        int i12 = i11;
        long j10 = (((long) i12) * 2) - 7286425919675154353L;
        long h10 = h(bArr, i10) * -7286425919675154353L;
        long h11 = h(bArr2, i10 + 8);
        int i13 = i10 + i12;
        long h12 = h(bArr2, i13 - 8) * j10;
        long rotateRight = Long.rotateRight(h10 + h11, 43) + Long.rotateRight(h12, 30) + (h(bArr2, i13 - 16) * -7286425919675154353L);
        long c10 = c(rotateRight, h12 + Long.rotateRight(h11 - 7286425919675154353L, 18) + h10, j10);
        long h13 = h(bArr2, i10 + 16) * j10;
        long h14 = h(bArr2, i10 + 24);
        long h15 = (rotateRight + h(bArr2, i13 - 32)) * j10;
        return c(((c10 + h(bArr2, i13 - 24)) * j10) + Long.rotateRight(h13 + h14, 43) + Long.rotateRight(h15, 30), h13 + Long.rotateRight(h14 + h10, 18) + h15, j10);
    }

    private static long f(byte[] bArr, int i10, int i11) {
        byte[] bArr2 = bArr;
        long j10 = (long) 81;
        long j11 = (j10 * -5435081209227447693L) + 113;
        long i12 = i((j11 * -7286425919675154353L) + 113) * -7286425919675154353L;
        long[] jArr = new long[2];
        long[] jArr2 = new long[2];
        long h10 = (j10 * -7286425919675154353L) + h(bArr, i10);
        int i13 = i11 - 1;
        int i14 = i10 + ((i13 / 64) * 64);
        int i15 = i13 & 63;
        int i16 = (i14 + i15) - 63;
        int i17 = i10;
        while (true) {
            long rotateRight = (Long.rotateRight(((h10 + j11) + jArr[0]) + h(bArr2, i17 + 8), 37) * -5435081209227447693L) ^ jArr2[1];
            long rotateRight2 = (Long.rotateRight(j11 + jArr[1] + h(bArr2, i17 + 48), 42) * -5435081209227447693L) + jArr[0] + h(bArr2, i17 + 40);
            long rotateRight3 = Long.rotateRight(i12 + jArr2[0], 33) * -5435081209227447693L;
            j(bArr, i17, jArr[1] * -5435081209227447693L, rotateRight + jArr2[0], jArr);
            j(bArr, i17 + 32, rotateRight3 + jArr2[1], rotateRight2 + h(bArr2, i17 + 16), jArr2);
            int i18 = i17 + 64;
            if (i18 == i14) {
                long j12 = -5435081209227447693L + ((rotateRight & 255) << 1);
                long j13 = jArr2[0] + ((long) i15);
                jArr2[0] = j13;
                long j14 = jArr[0] + j13;
                jArr[0] = j14;
                jArr2[0] = jArr2[0] + j14;
                long rotateRight4 = (Long.rotateRight(((rotateRight3 + rotateRight2) + jArr[0]) + h(bArr2, i16 + 8), 37) * j12) ^ (jArr2[1] * 9);
                long rotateRight5 = (Long.rotateRight(rotateRight2 + jArr[1] + h(bArr2, i16 + 48), 42) * j12) + (jArr[0] * 9) + h(bArr2, i16 + 40);
                long rotateRight6 = Long.rotateRight(rotateRight + jArr2[0], 33) * j12;
                byte[] bArr3 = bArr;
                j(bArr3, i16, jArr[1] * j12, rotateRight4 + jArr2[0], jArr);
                j(bArr3, i16 + 32, rotateRight6 + jArr2[1], rotateRight5 + h(bArr2, i16 + 16), jArr2);
                long j15 = j12;
                return c(c(jArr[0], jArr2[0], j15) + (i(rotateRight5) * -4348849565147123417L) + rotateRight4, c(jArr[1], jArr2[1], j15) + rotateRight6, j15);
            }
            i17 = i18;
            i12 = rotateRight;
            j11 = rotateRight2;
            h10 = rotateRight3;
        }
    }

    public static long fingerprint(@NonNull String str) {
        byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
        return a(bytes, 0, bytes.length);
    }

    static long g(byte[] bArr, int i10) {
        long j10 = 0;
        for (int i11 = 0; i11 < 4; i11++) {
            j10 |= (((long) bArr[i10 + i11]) & 255) << (i11 * 8);
        }
        return j10;
    }

    static long h(byte[] bArr, int i10) {
        long j10 = 0;
        for (int i11 = 0; i11 < 8; i11++) {
            j10 |= (((long) bArr[i10 + i11]) & 255) << (i11 * 8);
        }
        return j10;
    }

    private static long i(long j10) {
        return j10 ^ (j10 >>> 47);
    }

    private static void j(byte[] bArr, int i10, long j10, long j11, long[] jArr) {
        long h10 = h(bArr, i10);
        long h11 = h(bArr, i10 + 8);
        long h12 = h(bArr, i10 + 16);
        long h13 = h(bArr, i10 + 24);
        long j12 = j10 + h10;
        long j13 = h11 + j12 + h12;
        jArr[0] = j13 + h13;
        jArr[1] = Long.rotateRight(j11 + j12 + h13, 21) + Long.rotateRight(j13, 44) + j12;
    }
}
