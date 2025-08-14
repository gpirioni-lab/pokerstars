package org.bouncycastle.pqc.crypto.cmce;

import org.bouncycastle.asn1.cmc.BodyPartID;

abstract class BENES {
    protected final int GFBITS;
    protected final int SYS_N;
    protected final int SYS_T;

    public BENES(int i10, int i11, int i12) {
        this.SYS_N = i10;
        this.SYS_T = i11;
        this.GFBITS = i12;
    }

    static void transpose_64x64(long[] jArr, long[] jArr2) {
        long[][] jArr3 = {new long[]{6148914691236517205L, -6148914691236517206L}, new long[]{3689348814741910323L, -3689348814741910324L}, new long[]{1085102592571150095L, -1085102592571150096L}, new long[]{71777214294589695L, -71777214294589696L}, new long[]{281470681808895L, -281470681808896L}, new long[]{BodyPartID.bodyIdMax, -4294967296L}};
        for (int i10 = 0; i10 < 64; i10++) {
            jArr[i10] = jArr2[i10];
        }
        for (int i11 = 5; i11 >= 0; i11--) {
            int i12 = 1 << i11;
            for (int i13 = 0; i13 < 64; i13 += i12 * 2) {
                for (int i14 = i13; i14 < i13 + i12; i14++) {
                    long j10 = jArr[i14];
                    long[] jArr4 = jArr3[i11];
                    long j11 = jArr4[0];
                    int i15 = i14 + i12;
                    long j12 = jArr[i15];
                    long j13 = jArr4[1];
                    jArr[i14 + 0] = ((j12 & j11) << i12) | (j10 & j11);
                    jArr[i15] = ((j10 & j13) >>> i12) | (j12 & j13);
                }
            }
        }
    }

    static void transpose_64x64(long[] jArr, long[] jArr2, int i10) {
        long[][] jArr3 = {new long[]{6148914691236517205L, -6148914691236517206L}, new long[]{3689348814741910323L, -3689348814741910324L}, new long[]{1085102592571150095L, -1085102592571150096L}, new long[]{71777214294589695L, -71777214294589696L}, new long[]{281470681808895L, -281470681808896L}, new long[]{BodyPartID.bodyIdMax, -4294967296L}};
        for (int i11 = 0; i11 < 64; i11++) {
            int i12 = i11 + i10;
            jArr[i12] = jArr2[i12];
        }
        for (int i13 = 5; i13 >= 0; i13--) {
            int i14 = 1 << i13;
            for (int i15 = 0; i15 < 64; i15 += i14 * 2) {
                for (int i16 = i15; i16 < i15 + i14; i16++) {
                    long j10 = jArr[i16 + i10];
                    long[] jArr4 = jArr3[i13];
                    long j11 = jArr4[0];
                    int i17 = i16 + i14 + i10;
                    long j12 = jArr[i17];
                    long j13 = jArr4[1];
                    jArr[i16 + 0 + i10] = ((j12 & j11) << i14) | (j10 & j11);
                    jArr[i17] = ((j10 & j13) >>> i14) | (j12 & j13);
                }
            }
        }
    }

    /* access modifiers changed from: protected */
    public abstract void support_gen(short[] sArr, byte[] bArr);
}
