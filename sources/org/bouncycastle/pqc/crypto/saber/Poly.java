package org.bouncycastle.pqc.crypto.saber;

import com.google.android.exoplayer2.RendererCapabilities;
import com.google.common.primitives.UnsignedBytes;
import org.bouncycastle.crypto.digests.SHAKEDigest;

class Poly {
    private static final int KARATSUBA_N = 64;
    private static int SCHB_N = 16;
    private final int N_RES;
    private final int N_SB;
    private final int N_SB_RES;
    private final int SABER_L;
    private final int SABER_N;
    private final SABEREngine engine;
    private final Utils utils;

    public Poly(SABEREngine sABEREngine) {
        this.engine = sABEREngine;
        this.SABER_L = sABEREngine.getSABER_L();
        int saber_n = sABEREngine.getSABER_N();
        this.SABER_N = saber_n;
        this.N_RES = saber_n << 1;
        int i10 = saber_n >> 2;
        this.N_SB = i10;
        this.N_SB_RES = (i10 * 2) - 1;
        this.utils = sABEREngine.getUtils();
    }

    private short OVERFLOWING_MUL(int i10, int i11) {
        return (short) (i10 * i11);
    }

    private void cbd(short[] sArr, byte[] bArr, int i10) {
        byte[] bArr2 = bArr;
        int[] iArr = new int[4];
        if (this.engine.getSABER_MU() == 6) {
            for (int i11 = 0; i11 < this.SABER_N / 4; i11++) {
                int load_littleendian = (int) load_littleendian(bArr2, i10 + (i11 * 3), 3);
                int i12 = 0;
                for (int i13 = 0; i13 < 3; i13++) {
                    i12 += (load_littleendian >> i13) & 2396745;
                }
                iArr[0] = i12 & 7;
                iArr[1] = (i12 >>> 6) & 7;
                iArr[2] = (i12 >>> 12) & 7;
                iArr[3] = (i12 >>> 18) & 7;
                int i14 = i11 * 4;
                sArr[i14 + 0] = (short) (iArr[0] - ((i12 >>> 3) & 7));
                sArr[i14 + 1] = (short) (iArr[1] - ((i12 >>> 9) & 7));
                sArr[i14 + 2] = (short) (iArr[2] - ((i12 >>> 15) & 7));
                sArr[i14 + 3] = (short) (iArr[3] - (i12 >>> 21));
            }
            return;
        }
        char c10 = 15;
        if (this.engine.getSABER_MU() == 8) {
            for (int i15 = 0; i15 < this.SABER_N / 4; i15++) {
                int i16 = i15 * 4;
                int load_littleendian2 = (int) load_littleendian(bArr2, i10 + i16, 4);
                int i17 = 0;
                for (int i18 = 0; i18 < 4; i18++) {
                    i17 += (load_littleendian2 >>> i18) & 286331153;
                }
                iArr[0] = i17 & 15;
                iArr[1] = (i17 >>> 8) & 15;
                iArr[2] = (i17 >>> 16) & 15;
                iArr[3] = (i17 >>> 24) & 15;
                sArr[i16 + 0] = (short) (iArr[0] - ((i17 >>> 4) & 15));
                sArr[i16 + 1] = (short) (iArr[1] - ((i17 >>> 12) & 15));
                sArr[i16 + 2] = (short) (iArr[2] - ((i17 >>> 20) & 15));
                sArr[i16 + 3] = (short) (iArr[3] - (i17 >>> 28));
            }
            return;
        }
        char c11 = 10;
        if (this.engine.getSABER_MU() == 10) {
            int i19 = 0;
            while (i19 < this.SABER_N / 4) {
                long load_littleendian3 = load_littleendian(bArr2, i10 + (i19 * 5), 5);
                long j10 = 0;
                for (int i20 = 0; i20 < 5; i20++) {
                    j10 += (load_littleendian3 >>> i20) & 35468117025L;
                }
                iArr[0] = (int) (j10 & 31);
                iArr[1] = (int) ((j10 >>> c11) & 31);
                iArr[2] = (int) ((j10 >>> 20) & 31);
                iArr[3] = (int) ((j10 >>> 30) & 31);
                int i21 = i19 * 4;
                sArr[i21 + 0] = (short) (iArr[0] - ((int) ((j10 >>> 5) & 31)));
                sArr[i21 + 1] = (short) (iArr[1] - ((int) ((j10 >>> c10) & 31)));
                sArr[i21 + 2] = (short) (iArr[2] - ((int) ((j10 >>> 25) & 31)));
                sArr[i21 + 3] = (short) (iArr[3] - ((int) (j10 >>> 35)));
                i19++;
                c11 = 10;
                c10 = 15;
            }
        }
    }

    private void karatsuba_simple(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] iArr4 = new int[31];
        int[] iArr5 = new int[31];
        int[] iArr6 = new int[31];
        int[] iArr7 = new int[63];
        int i10 = 0;
        while (true) {
            if (i10 >= 16) {
                break;
            }
            int i11 = iArr[i10];
            int i12 = iArr[i10 + 16];
            int i13 = iArr[i10 + 32];
            int i14 = iArr[i10 + 48];
            int i15 = 0;
            for (int i16 = 16; i15 < i16; i16 = 16) {
                int i17 = iArr2[i15];
                int i18 = iArr2[i15 + 16];
                int i19 = i10 + i15;
                int i20 = i19 + 0;
                iArr3[i20] = iArr3[i20] + OVERFLOWING_MUL(i11, i17);
                int i21 = i19 + 32;
                iArr3[i21] = iArr3[i21] + OVERFLOWING_MUL(i12, i18);
                int i22 = i17 + i18;
                int i23 = i18;
                int i24 = i11;
                int[] iArr8 = iArr7;
                iArr4[i19] = (int) (((long) iArr4[i19]) + (((long) i22) * ((long) (i11 + i12))));
                int i25 = iArr2[i15 + 32];
                int i26 = iArr2[i15 + 48];
                int i27 = i19 + 64;
                iArr3[i27] = iArr3[i27] + OVERFLOWING_MUL(i25, i13);
                int i28 = i19 + 96;
                iArr3[i28] = iArr3[i28] + OVERFLOWING_MUL(i26, i14);
                iArr6[i19] = iArr6[i19] + OVERFLOWING_MUL(i13 + i14, i25 + i26);
                int i29 = i17 + i25;
                int i30 = i24 + i13;
                iArr8[i20] = iArr8[i20] + OVERFLOWING_MUL(i29, i30);
                int i31 = i23 + i26;
                int i32 = i12 + i14;
                iArr8[i21] = iArr8[i21] + OVERFLOWING_MUL(i31, i32);
                iArr5[i19] = iArr5[i19] + OVERFLOWING_MUL(i29 + i31, i30 + i32);
                i15++;
                i11 = i24;
                i10 = i10;
                iArr7 = iArr8;
            }
            int[] iArr9 = iArr7;
            i10++;
        }
        int[] iArr10 = iArr7;
        for (int i33 = 0; i33 < 31; i33++) {
            int i34 = i33 + 0;
            int i35 = i33 + 32;
            iArr5[i33] = (iArr5[i33] - iArr10[i34]) - iArr10[i35];
            iArr4[i33] = (iArr4[i33] - iArr3[i34]) - iArr3[i35];
            iArr6[i33] = (iArr6[i33] - iArr3[i33 + 64]) - iArr3[i33 + 96];
        }
        for (int i36 = 0; i36 < 31; i36++) {
            int i37 = i36 + 16;
            iArr10[i37] = iArr10[i37] + iArr5[i36];
            iArr3[i37] = iArr3[i37] + iArr4[i36];
            int i38 = i36 + 80;
            iArr3[i38] = iArr3[i38] + iArr6[i36];
        }
        for (int i39 = 0; i39 < 63; i39++) {
            iArr10[i39] = (iArr10[i39] - iArr3[i39]) - iArr3[i39 + 64];
        }
        for (int i40 = 0; i40 < 63; i40++) {
            int i41 = i40 + 32;
            iArr3[i41] = iArr3[i41] + iArr10[i40];
        }
    }

    private long load_littleendian(byte[] bArr, int i10, int i11) {
        long j10 = (long) (bArr[i10 + 0] & UnsignedBytes.MAX_VALUE);
        for (int i12 = 1; i12 < i11; i12++) {
            j10 |= ((long) (bArr[i10 + i12] & UnsignedBytes.MAX_VALUE)) << (i12 * 8);
        }
        return j10;
    }

    private void poly_mul_acc(short[] sArr, short[] sArr2, short[] sArr3) {
        short[] sArr4 = new short[(this.SABER_N * 2)];
        toom_cook_4way(sArr, sArr2, sArr4);
        int i10 = this.SABER_N;
        while (true) {
            int i11 = this.SABER_N;
            if (i10 < i11 * 2) {
                int i12 = i10 - i11;
                sArr3[i12] = (short) (sArr3[i12] + (sArr4[i10 - i11] - sArr4[i10]));
                i10++;
            } else {
                return;
            }
        }
    }

    private void toom_cook_4way(short[] sArr, short[] sArr2, short[] sArr3) {
        int i10 = this.N_SB;
        int[] iArr = new int[i10];
        int[] iArr2 = new int[i10];
        int[] iArr3 = new int[i10];
        int[] iArr4 = new int[i10];
        int[] iArr5 = new int[i10];
        int[] iArr6 = new int[i10];
        int[] iArr7 = new int[i10];
        int[] iArr8 = new int[i10];
        int[] iArr9 = new int[i10];
        int[] iArr10 = new int[i10];
        int[] iArr11 = new int[i10];
        int[] iArr12 = new int[i10];
        int[] iArr13 = new int[i10];
        int[] iArr14 = new int[i10];
        int i11 = this.N_SB_RES;
        int[] iArr15 = iArr8;
        int[] iArr16 = new int[i11];
        int[] iArr17 = new int[i11];
        int[] iArr18 = new int[i11];
        int[] iArr19 = new int[i11];
        int[] iArr20 = new int[i11];
        int[] iArr21 = new int[i11];
        int[] iArr22 = new int[i11];
        int i12 = 0;
        while (true) {
            int i13 = this.N_SB;
            if (i12 >= i13) {
                break;
            }
            short s10 = sArr[i12];
            short s11 = sArr[i12 + i13];
            short s12 = sArr[i12 + (i13 * 2)];
            short s13 = sArr[(i13 * 3) + i12];
            int[] iArr23 = iArr14;
            int i14 = (short) (s10 + s12);
            int[] iArr24 = iArr9;
            int i15 = (short) (s11 + s13);
            iArr3[i12] = (short) (i14 + i15);
            iArr4[i12] = (short) (i14 - i15);
            int i16 = (short) (((s10 << 2) + s12) << 1);
            int i17 = (short) ((s11 << 2) + s13);
            iArr5[i12] = (short) (i16 + i17);
            iArr6[i12] = (short) (i16 - i17);
            iArr2[i12] = (short) ((s13 << 3) + (s12 << 2) + (s11 << 1) + s10);
            iArr7[i12] = s10;
            iArr[i12] = s13;
            i12++;
            iArr14 = iArr23;
            iArr9 = iArr24;
            iArr13 = iArr13;
        }
        int[] iArr25 = iArr14;
        int[] iArr26 = iArr9;
        int[] iArr27 = iArr13;
        int i18 = 0;
        while (true) {
            int i19 = this.N_SB;
            if (i18 >= i19) {
                break;
            }
            short s14 = sArr2[i18];
            short s15 = sArr2[i18 + i19];
            short s16 = sArr2[(i19 * 2) + i18];
            short s17 = sArr2[(i19 * 3) + i18];
            int i20 = s14 + s16;
            int i21 = s15 + s17;
            iArr10[i18] = i20 + i21;
            iArr11[i18] = i20 - i21;
            int i22 = ((s14 << 2) + s16) << 1;
            int i23 = (s15 << 2) + s17;
            iArr12[i18] = i22 + i23;
            iArr27[i18] = i22 - i23;
            iArr26[i18] = (s17 << 3) + (s16 << 2) + (s15 << 1) + s14;
            iArr25[i18] = s14;
            iArr15[i18] = s17;
            i18++;
        }
        int[] iArr28 = iArr16;
        karatsuba_simple(iArr, iArr15, iArr28);
        int[] iArr29 = iArr17;
        karatsuba_simple(iArr2, iArr26, iArr29);
        int[] iArr30 = iArr18;
        karatsuba_simple(iArr3, iArr10, iArr30);
        int[] iArr31 = iArr19;
        karatsuba_simple(iArr4, iArr11, iArr31);
        int[] iArr32 = iArr20;
        karatsuba_simple(iArr5, iArr12, iArr32);
        int[] iArr33 = iArr21;
        karatsuba_simple(iArr6, iArr27, iArr33);
        int[] iArr34 = iArr22;
        karatsuba_simple(iArr7, iArr25, iArr34);
        for (int i24 = 0; i24 < this.N_SB_RES; i24++) {
            int i25 = iArr28[i24];
            int i26 = iArr29[i24];
            int i27 = iArr30[i24];
            int i28 = iArr31[i24];
            int i29 = iArr32[i24];
            int i30 = iArr33[i24];
            int i31 = iArr34[i24];
            int i32 = i30 - i29;
            int i33 = ((i28 & 65535) - (i27 & 65535)) >>> 1;
            int i34 = i27 + i33;
            int i35 = ((i26 + i29) - (i34 << 6)) - i34;
            int i36 = (i34 - i31) - i25;
            int i37 = i35 + (i36 * 45);
            int i38 = (((((((i29 - i25) - (i31 << 6)) << 1) + i32) & 65535) - (i36 << 3)) * 43691) >> 3;
            int i39 = i32 + i37;
            int i40 = (((i37 & 65535) + ((i33 & 65535) << 4)) * 36409) >> 1;
            int i41 = ((((i40 & 65535) * 30) - (i39 & 65535)) * 61167) >> 2;
            int i42 = i36 - i38;
            int i43 = i40 - i41;
            sArr3[i24] = (short) (sArr3[i24] + (i31 & 65535));
            int i44 = i24 + 64;
            sArr3[i44] = (short) (sArr3[i44] + (i41 & 65535));
            int i45 = i24 + 128;
            sArr3[i45] = (short) (sArr3[i45] + (i38 & 65535));
            int i46 = i24 + 192;
            sArr3[i46] = (short) (sArr3[i46] + ((-(i33 + i40)) & 65535));
            int i47 = i24 + 256;
            sArr3[i47] = (short) (sArr3[i47] + (i42 & 65535));
            int i48 = i24 + 320;
            sArr3[i48] = (short) (sArr3[i48] + (i43 & 65535));
            int i49 = i24 + RendererCapabilities.MODE_SUPPORT_MASK;
            sArr3[i49] = (short) (sArr3[i49] + (i25 & 65535));
        }
    }

    public void GenMatrix(short[][][] sArr, byte[] bArr) {
        int saber_polyvecbytes = this.SABER_L * this.engine.getSABER_POLYVECBYTES();
        byte[] bArr2 = new byte[saber_polyvecbytes];
        SHAKEDigest sHAKEDigest = new SHAKEDigest(128);
        sHAKEDigest.update(bArr, 0, this.engine.getSABER_SEEDBYTES());
        sHAKEDigest.doFinal(bArr2, 0, saber_polyvecbytes);
        for (int i10 = 0; i10 < this.SABER_L; i10++) {
            this.utils.BS2POLVECq(bArr2, this.engine.getSABER_POLYVECBYTES() * i10, sArr[i10]);
        }
    }

    public void GenSecret(short[][] sArr, byte[] bArr) {
        int saber_polycoinbytes = this.SABER_L * this.engine.getSABER_POLYCOINBYTES();
        byte[] bArr2 = new byte[saber_polycoinbytes];
        SHAKEDigest sHAKEDigest = new SHAKEDigest(128);
        sHAKEDigest.update(bArr, 0, this.engine.getSABER_NOISE_SEEDBYTES());
        sHAKEDigest.doFinal(bArr2, 0, saber_polycoinbytes);
        for (int i10 = 0; i10 < this.SABER_L; i10++) {
            cbd(sArr[i10], bArr2, this.engine.getSABER_POLYCOINBYTES() * i10);
        }
    }

    public void InnerProd(short[][] sArr, short[][] sArr2, short[] sArr3) {
        for (int i10 = 0; i10 < this.SABER_L; i10++) {
            poly_mul_acc(sArr[i10], sArr2[i10], sArr3);
        }
    }

    public void MatrixVectorMul(short[][][] sArr, short[][] sArr2, short[][] sArr3, int i10) {
        for (int i11 = 0; i11 < this.SABER_L; i11++) {
            for (int i12 = 0; i12 < this.SABER_L; i12++) {
                if (i10 == 1) {
                    poly_mul_acc(sArr[i12][i11], sArr2[i12], sArr3[i11]);
                } else {
                    poly_mul_acc(sArr[i11][i12], sArr2[i12], sArr3[i11]);
                }
            }
        }
    }
}
