package org.bouncycastle.pqc.crypto.cmce;

import com.google.common.primitives.SignedBytes;
import com.google.common.primitives.UnsignedBytes;
import java.lang.reflect.Array;
import java.security.SecureRandom;
import org.bouncycastle.asn1.cmc.BodyPartID;
import org.bouncycastle.crypto.digests.SHAKEDigest;
import org.bouncycastle.util.Arrays;

class CMCEEngine {
    private int COND_BYTES;
    private int GFBITS;
    private int GFMASK;
    private int IRR_BYTES;
    private int PK_NCOLS;
    private int PK_NROWS;
    private int PK_ROW_BYTES;
    private int SYND_BYTES;
    private int SYS_N;
    private int SYS_T;
    private BENES benes;
    private boolean countErrorIndices;
    private final int defaultKeySize;

    /* renamed from: gf  reason: collision with root package name */
    private GF f45121gf;
    private int[] poly;
    private boolean usePadding;
    private boolean usePivots;

    public CMCEEngine(int i10, int i11, int i12, int[] iArr, boolean z10, int i13) {
        BENES benes2;
        this.usePivots = z10;
        this.SYS_N = i11;
        this.SYS_T = i12;
        this.GFBITS = i10;
        this.poly = iArr;
        this.defaultKeySize = i13;
        this.IRR_BYTES = i12 * 2;
        boolean z11 = true;
        this.COND_BYTES = (1 << (i10 - 4)) * ((i10 * 2) - 1);
        int i14 = i12 * i10;
        this.PK_NROWS = i14;
        int i15 = i11 - i14;
        this.PK_NCOLS = i15;
        this.PK_ROW_BYTES = (i15 + 7) / 8;
        this.SYND_BYTES = (i14 + 7) / 8;
        this.GFMASK = (1 << i10) - 1;
        if (i10 == 12) {
            this.f45121gf = new GF12(i10);
            benes2 = new BENES12(this.SYS_N, this.SYS_T, this.GFBITS);
        } else {
            this.f45121gf = new GF13(i10);
            benes2 = new BENES13(this.SYS_N, this.SYS_T, this.GFBITS);
        }
        this.benes = benes2;
        this.usePadding = this.SYS_T % 8 != 0;
        this.countErrorIndices = (1 << this.GFBITS) <= this.SYS_N ? false : z11;
    }

    private void GF_mul(short[] sArr, short[] sArr2, short[] sArr3) {
        int i10;
        int i11;
        short[] sArr4 = new short[((this.SYS_T * 2) - 1)];
        for (int i12 = 0; i12 < (this.SYS_T * 2) - 1; i12++) {
            sArr4[i12] = 0;
        }
        int i13 = 0;
        while (true) {
            i10 = this.SYS_T;
            if (i13 >= i10) {
                break;
            }
            for (int i14 = 0; i14 < this.SYS_T; i14++) {
                int i15 = i13 + i14;
                sArr4[i15] = (short) (this.f45121gf.gf_mul(sArr2[i13], sArr3[i14]) ^ sArr4[i15]);
            }
            i13++;
        }
        int i16 = (i10 - 1) * 2;
        while (true) {
            i11 = this.SYS_T;
            if (i16 < i11) {
                break;
            }
            int i17 = 0;
            while (true) {
                int[] iArr = this.poly;
                if (i17 == iArr.length) {
                    break;
                }
                int i18 = iArr[i17];
                if (i18 == 0 && this.GFBITS == 12) {
                    int i19 = i16 - this.SYS_T;
                    sArr4[i19] = (short) (sArr4[i19] ^ this.f45121gf.gf_mul(sArr4[i16], 2));
                } else {
                    int i20 = (i16 - this.SYS_T) + i18;
                    sArr4[i20] = (short) (sArr4[i20] ^ sArr4[i16]);
                }
                i17++;
            }
            i16--;
        }
        System.arraycopy(sArr4, 0, sArr, 0, i11);
        for (int i21 = 0; i21 < this.SYS_T; i21++) {
            sArr[i21] = sArr4[i21];
        }
    }

    private void bm(short[] sArr, short[] sArr2) {
        int i10;
        int i11 = this.SYS_T;
        short[] sArr3 = new short[(i11 + 1)];
        short[] sArr4 = new short[(i11 + 1)];
        short[] sArr5 = new short[(i11 + 1)];
        int i12 = 0;
        for (int i13 = 0; i13 < this.SYS_T + 1; i13++) {
            sArr5[i13] = 0;
            sArr4[i13] = 0;
        }
        sArr4[0] = 1;
        sArr5[1] = 1;
        short s10 = 0;
        short s11 = 0;
        short s12 = 1;
        while (s10 < this.SYS_T * 2) {
            short s13 = 0;
            for (int i14 = 0; i14 <= min(s10, this.SYS_T); i14++) {
                s13 = (short) (s13 ^ this.f45121gf.gf_mul(sArr4[i14], sArr2[s10 - i14]));
            }
            short s14 = (short) (((short) (((short) (((short) (s13 - 1)) >> 15)) & 1)) - 1);
            short s15 = (short) (((short) (((short) (((short) (((short) (s10 - (s11 * 2))) >> 15)) & 1)) - 1)) & s14);
            for (int i15 = 0; i15 <= this.SYS_T; i15++) {
                sArr3[i15] = sArr4[i15];
            }
            short gf_frac = this.f45121gf.gf_frac(s12, s13);
            for (int i16 = 0; i16 <= this.SYS_T; i16++) {
                sArr4[i16] = (short) ((this.f45121gf.gf_mul(gf_frac, sArr5[i16]) & s14) ^ sArr4[i16]);
            }
            int i17 = ~s15;
            int i18 = s10 + 1;
            s11 = (short) (((i18 - s11) & s15) | (s11 & i17));
            int i19 = 0;
            while (true) {
                i10 = this.SYS_T;
                if (i19 > i10) {
                    break;
                }
                sArr5[i19] = (short) ((sArr5[i19] & i17) | (sArr3[i19] & s15));
                i19++;
            }
            s12 = (short) ((i17 & s12) | (s13 & s15));
            while (i10 >= 1) {
                sArr5[i10] = sArr5[i10 - 1];
                i10--;
            }
            i12 = 0;
            sArr5[0] = 0;
            s10 = (short) i18;
        }
        while (true) {
            int i20 = this.SYS_T;
            if (i12 <= i20) {
                sArr[i12] = sArr4[i20 - i12];
                i12++;
            } else {
                return;
            }
        }
    }

    static void cbrecursion(byte[] bArr, long j10, long j11, short[] sArr, int i10, long j12, long j13, int[] iArr) {
        long j14;
        int i11 = i10;
        long j15 = j13;
        int[] iArr2 = iArr;
        long j16 = 1;
        if (j12 == 1) {
            int i12 = (int) (j10 >> 3);
            bArr[i12] = (byte) ((get_q_short(iArr2, i11) << ((int) (j10 & 7))) ^ bArr[i12]);
            return;
        }
        if (sArr != null) {
            for (long j17 = 0; j17 < j15; j17++) {
                int i13 = (int) j17;
                iArr2[i13] = sArr[(int) (j17 ^ 1)] | ((sArr[i13] ^ 1) << 16);
            }
        } else {
            for (long j18 = 0; j18 < j15; j18++) {
                long j19 = (long) i11;
                iArr2[(int) j18] = ((get_q_short(iArr2, (int) (j19 + j18)) ^ 1) << 16) | get_q_short(iArr2, (int) (j19 + (j18 ^ 1)));
            }
        }
        int i14 = (int) j15;
        int i15 = 0;
        sort32(iArr2, 0, i14);
        for (long j20 = 0; j20 < j15; j20++) {
            int i16 = (int) j20;
            int i17 = 65535 & iArr2[i16];
            if (j20 >= ((long) i17)) {
                i16 = i17;
            }
            iArr2[(int) (j15 + j20)] = (i17 << 16) | i16;
        }
        for (long j21 = 0; j21 < j15; j21++) {
            int i18 = (int) j21;
            iArr2[i18] = (int) (((long) (iArr2[i18] << 16)) | j21);
        }
        sort32(iArr2, 0, i14);
        long j22 = 0;
        while (j22 < j15) {
            int i19 = (int) j22;
            iArr2[i19] = (iArr2[i19] << 16) + (iArr2[(int) (j15 + j22)] >> 16);
            j22++;
            i15 = 0;
        }
        sort32(iArr2, i15, i14);
        long j23 = 0;
        if (j12 <= 10) {
            while (j23 < j15) {
                int i20 = (int) (j15 + j23);
                iArr2[i20] = ((iArr2[(int) j23] & 65535) << 10) | (iArr2[i20] & 1023);
                j23++;
            }
            long j24 = 1;
            while (j24 < j12 - j16) {
                for (long j25 = 0; j25 < j15; j25 += j16) {
                    iArr2[(int) j25] = (int) (((long) ((iArr2[(int) (j15 + j25)] & -1024) << 6)) | j25);
                }
                sort32(iArr2, 0, i14);
                for (long j26 = 0; j26 < j15; j26++) {
                    int i21 = (int) j26;
                    iArr2[i21] = iArr2[(int) (j15 + j26)] | (iArr2[i21] << 20);
                }
                sort32(iArr2, 0, i14);
                for (long j27 = 0; j27 < j15; j27++) {
                    int i22 = iArr2[(int) j27];
                    int i23 = 1048575 & i22;
                    int i24 = (int) (j15 + j27);
                    int i25 = (i22 & 1047552) | (iArr2[i24] & 1023);
                    if (i23 >= i25) {
                        i23 = i25;
                    }
                    iArr2[i24] = i23;
                }
                j24++;
                j16 = 1;
            }
            long j28 = j16;
            for (long j29 = 0; j29 < j15; j29 += j28) {
                int i26 = (int) (j15 + j29);
                iArr2[i26] = iArr2[i26] & 1023;
            }
        } else {
            while (j23 < j15) {
                int i27 = (int) (j15 + j23);
                iArr2[i27] = (iArr2[(int) j23] << 16) | (iArr2[i27] & 65535);
                j23++;
            }
            long j30 = 1;
            for (long j31 = 1; j30 < j12 - j31; j31 = 1) {
                for (long j32 = 0; j32 < j15; j32++) {
                    iArr2[(int) j32] = (int) (((long) (iArr2[(int) (j15 + j32)] & -65536)) | j32);
                }
                sort32(iArr2, 0, i14);
                for (long j33 = 0; j33 < j15; j33++) {
                    int i28 = (int) j33;
                    iArr2[i28] = (iArr2[i28] << 16) | (iArr2[(int) (j15 + j33)] & 65535);
                }
                if (j30 < j12 - 2) {
                    for (long j34 = 0; j34 < j15; j34++) {
                        int i29 = (int) (j15 + j34);
                        iArr2[i29] = (iArr2[(int) j34] & -65536) | (iArr2[i29] >> 16);
                    }
                    sort32(iArr2, i14, (int) (j15 * 2));
                    for (long j35 = 0; j35 < j15; j35++) {
                        int i30 = (int) (j15 + j35);
                        iArr2[i30] = (iArr2[i30] << 16) | (iArr2[(int) j35] & 65535);
                    }
                }
                sort32(iArr2, 0, i14);
                for (long j36 = 0; j36 < j15; j36++) {
                    int i31 = (int) (j15 + j36);
                    int i32 = iArr2[i31];
                    int i33 = (iArr2[(int) j36] & 65535) | (i32 & -65536);
                    if (i33 < i32) {
                        iArr2[i31] = i33;
                    }
                }
                j30++;
            }
            for (long j37 = 0; j37 < j15; j37++) {
                int i34 = (int) (j15 + j37);
                iArr2[i34] = iArr2[i34] & 65535;
            }
        }
        long j38 = 0;
        if (sArr != null) {
            while (j38 < j15) {
                int i35 = (int) j38;
                iArr2[i35] = (int) (((long) (sArr[i35] << 16)) + j38);
                j38++;
            }
        } else {
            while (j38 < j15) {
                iArr2[(int) j38] = (int) (((long) (get_q_short(iArr2, (int) (((long) i11) + j38)) << 16)) + j38);
                j38++;
            }
        }
        sort32(iArr2, 0, i14);
        long j39 = j10;
        long j40 = 0;
        while (true) {
            j14 = j15 / 2;
            if (j40 >= j14) {
                break;
            }
            long j41 = j40 * 2;
            long j42 = j15 + j41;
            int i36 = (int) j42;
            int i37 = iArr2[i36] & 1;
            int i38 = (int) (((long) i37) + j41);
            int i39 = i37;
            int i40 = (int) (j39 >> 3);
            bArr[i40] = (byte) (bArr[i40] ^ (i39 << ((int) (j39 & 7))));
            j39 += j11;
            iArr2[i36] = (iArr2[(int) j41] << 16) | i38;
            iArr2[(int) (j42 + 1)] = (iArr2[(int) (j41 + 1)] << 16) | (i38 ^ 1);
            j40++;
        }
        long j43 = j15 * 2;
        sort32(iArr2, i14, (int) j43);
        long j44 = j12 * 2;
        long j45 = j39 + ((j44 - 3) * j11 * j14);
        long j46 = 0;
        while (j46 < j14) {
            long j47 = j46 * 2;
            long j48 = j43;
            long j49 = j15 + j47;
            int i41 = iArr2[(int) j49];
            int i42 = i41 & 1;
            int i43 = (int) (((long) i42) + j47);
            int i44 = (int) (j45 >> 3);
            bArr[i44] = (byte) (bArr[i44] ^ (i42 << ((int) (j45 & 7))));
            j45 += j11;
            iArr2[(int) j47] = (i41 & 65535) | (i43 << 16);
            iArr2[(int) (j47 + 1)] = ((i43 ^ 1) << 16) | (iArr2[(int) (j49 + 1)] & 65535);
            j44 = j44;
            j43 = j48;
            j46++;
            j15 = j13;
        }
        sort32(iArr2, 0, i14);
        long j50 = j45 - (((j44 - 2) * j11) * j14);
        short[] sArr2 = new short[(i14 * 4)];
        long j51 = j43;
        for (long j52 = 0; j52 < j51; j52++) {
            long j53 = j52 * 2;
            int i45 = iArr2[(int) j52];
            sArr2[(int) (j53 + 0)] = (short) i45;
            sArr2[(int) (j53 + 1)] = (short) ((i45 & -65536) >> 16);
        }
        for (long j54 = 0; j54 < j14; j54++) {
            long j55 = j54 * 2;
            sArr2[(int) j54] = (short) ((iArr2[(int) j55] & 65535) >>> 1);
            sArr2[(int) (j54 + j14)] = (short) ((iArr2[(int) (j55 + 1)] & 65535) >>> 1);
        }
        for (long j56 = 0; j56 < j14; j56++) {
            long j57 = j56 * 2;
            iArr2[(int) (j13 + (j13 / 4) + j56)] = (sArr2[(int) (j57 + 1)] << 16) | sArr2[(int) j57];
        }
        long j58 = j13 + (j13 / 4);
        byte[] bArr2 = bArr;
        long j59 = j11 * 2;
        long j60 = j12 - 1;
        cbrecursion(bArr2, j50, j59, (short[]) null, ((int) j58) * 2, j60, j14, iArr);
        cbrecursion(bArr2, j50 + j11, j59, (short[]) null, (int) ((j58 * 2) + j14), j60, j14, iArr);
    }

    private static void controlbitsfrompermutation(byte[] bArr, short[] sArr, long j10, long j11) {
        byte[] bArr2 = bArr;
        long j12 = j11;
        long j13 = 2;
        int[] iArr = new int[((int) (j12 * 2))];
        int i10 = (int) j12;
        short[] sArr2 = new short[i10];
        while (true) {
            short s10 = 0;
            for (int i11 = 0; ((long) i11) < (((((j10 * j13) - 1) * j12) / j13) + 7) / 8; i11++) {
                bArr2[i11] = 0;
            }
            int i12 = i10;
            short[] sArr3 = sArr2;
            int[] iArr2 = iArr;
            cbrecursion(bArr, 0, 1, sArr, 0, j10, j11, iArr);
            for (int i13 = 0; ((long) i13) < j12; i13++) {
                sArr3[i13] = (short) i13;
            }
            short[] sArr4 = sArr3;
            int i14 = 0;
            for (int i15 = 0; ((long) i15) < j10; i15++) {
                layer(sArr4, bArr2, i14, i15, i12);
                i14 = (int) (((long) i14) + (j12 >> 4));
            }
            for (int i16 = (int) (j10 - 2); i16 >= 0; i16--) {
                layer(sArr4, bArr2, i14, i16, i12);
                i14 = (int) (((long) i14) + (j12 >> 4));
            }
            int i17 = 0;
            while (((long) i17) < j12) {
                i17++;
                s10 = (short) (s10 | (sArr[i17] ^ sArr4[i17]));
            }
            if (s10 != 0) {
                sArr2 = sArr4;
                i10 = i12;
                iArr = iArr2;
                j13 = 2;
            } else {
                return;
            }
        }
    }

    private static int ctz(long j10) {
        int i10 = 0;
        int i11 = 0;
        for (int i12 = 0; i12 < 64; i12++) {
            int i13 = (int) ((j10 >> i12) & 1);
            i11 |= i13;
            i10 += (i11 ^ 1) & (i13 ^ 1);
        }
        return i10;
    }

    private int decrypt(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        int i10;
        int i11;
        int i12 = this.SYS_T;
        short[] sArr = new short[(i12 + 1)];
        int i13 = this.SYS_N;
        short[] sArr2 = new short[i13];
        short[] sArr3 = new short[(i12 * 2)];
        short[] sArr4 = new short[(i12 * 2)];
        short[] sArr5 = new short[(i12 + 1)];
        short[] sArr6 = new short[i13];
        byte[] bArr4 = new byte[(i13 / 8)];
        int i14 = 0;
        while (true) {
            i10 = this.SYND_BYTES;
            if (i14 >= i10) {
                break;
            }
            bArr4[i14] = bArr3[i14];
            i14++;
        }
        while (i10 < this.SYS_N / 8) {
            bArr4[i10] = 0;
            i10++;
        }
        int i15 = 0;
        while (true) {
            i11 = this.SYS_T;
            if (i15 >= i11) {
                break;
            }
            sArr[i15] = Utils.load_gf(bArr2, (i15 * 2) + 40, this.GFMASK);
            i15++;
        }
        sArr[i11] = 1;
        this.benes.support_gen(sArr2, bArr2);
        synd(sArr3, sArr, sArr2, bArr4);
        bm(sArr5, sArr3);
        root(sArr6, sArr5, sArr2);
        for (int i16 = 0; i16 < this.SYS_N / 8; i16++) {
            bArr[i16] = 0;
        }
        int i17 = 0;
        for (int i18 = 0; i18 < this.SYS_N; i18++) {
            short gf_iszero = (short) (this.f45121gf.gf_iszero(sArr6[i18]) & 1);
            int i19 = i18 / 8;
            bArr[i19] = (byte) (bArr[i19] | (gf_iszero << (i18 % 8)));
            i17 += gf_iszero;
        }
        synd(sArr4, sArr, sArr2, bArr);
        short s10 = this.SYS_T ^ i17;
        for (int i20 = 0; i20 < this.SYS_T * 2; i20++) {
            s10 |= sArr3[i20] ^ sArr4[i20];
        }
        return (((s10 - 1) >> 15) & 1) ^ 1;
    }

    private void encrypt(byte[] bArr, byte[] bArr2, byte[] bArr3, SecureRandom secureRandom) {
        generate_error_vector(bArr3, secureRandom);
        syndrome(bArr, bArr2, bArr3);
    }

    private short eval(short[] sArr, short s10) {
        int i10 = this.SYS_T;
        short s11 = sArr[i10];
        for (int i11 = i10 - 1; i11 >= 0; i11--) {
            s11 = this.f45121gf.gf_add(this.f45121gf.gf_mul(s11, s10), sArr[i11]);
        }
        return s11;
    }

    /* JADX WARNING: Removed duplicated region for block: B:47:0x000a A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void generate_error_vector(byte[] r11, java.security.SecureRandom r12) {
        /*
            r10 = this;
            int r0 = r10.SYS_T
            int r1 = r0 * 2
            short[] r1 = new short[r1]
            short[] r2 = new short[r0]
            byte[] r0 = new byte[r0]
        L_0x000a:
            boolean r3 = r10.countErrorIndices
            r4 = 0
            if (r3 == 0) goto L_0x0047
            int r3 = r10.SYS_T
            int r3 = r3 * 4
            byte[] r3 = new byte[r3]
            r12.nextBytes(r3)
            r5 = 0
        L_0x0019:
            int r6 = r10.SYS_T
            int r6 = r6 * 2
            if (r5 >= r6) goto L_0x002c
            int r6 = r5 * 2
            int r7 = r10.GFMASK
            short r6 = org.bouncycastle.pqc.crypto.cmce.Utils.load_gf(r3, r6, r7)
            r1[r5] = r6
            int r5 = r5 + 1
            goto L_0x0019
        L_0x002c:
            r3 = 0
            r5 = 0
        L_0x002e:
            int r6 = r10.SYS_T
            int r7 = r6 * 2
            if (r3 >= r7) goto L_0x0044
            if (r5 >= r6) goto L_0x0044
            short r6 = r1[r3]
            int r7 = r10.SYS_N
            if (r6 >= r7) goto L_0x0041
            int r7 = r5 + 1
            r2[r5] = r6
            r5 = r7
        L_0x0041:
            int r3 = r3 + 1
            goto L_0x002e
        L_0x0044:
            if (r5 >= r6) goto L_0x0062
            goto L_0x000a
        L_0x0047:
            int r3 = r10.SYS_T
            int r3 = r3 * 2
            byte[] r3 = new byte[r3]
            r12.nextBytes(r3)
            r5 = 0
        L_0x0051:
            int r6 = r10.SYS_T
            if (r5 >= r6) goto L_0x0062
            int r6 = r5 * 2
            int r7 = r10.GFMASK
            short r6 = org.bouncycastle.pqc.crypto.cmce.Utils.load_gf(r3, r6, r7)
            r2[r5] = r6
            int r5 = r5 + 1
            goto L_0x0051
        L_0x0062:
            r3 = 1
            r5 = 1
            r6 = 0
        L_0x0065:
            int r7 = r10.SYS_T
            if (r5 >= r7) goto L_0x007c
            if (r6 == r3) goto L_0x007c
            r7 = 0
        L_0x006c:
            if (r7 >= r5) goto L_0x0079
            short r8 = r2[r5]
            short r9 = r2[r7]
            if (r8 != r9) goto L_0x0076
            r6 = 1
            goto L_0x0079
        L_0x0076:
            int r7 = r7 + 1
            goto L_0x006c
        L_0x0079:
            int r5 = r5 + 1
            goto L_0x0065
        L_0x007c:
            if (r6 != 0) goto L_0x000a
            r12 = 0
        L_0x007f:
            int r1 = r10.SYS_T
            if (r12 >= r1) goto L_0x008f
            short r1 = r2[r12]
            r1 = r1 & 7
            int r1 = r3 << r1
            byte r1 = (byte) r1
            r0[r12] = r1
            int r12 = r12 + 1
            goto L_0x007f
        L_0x008f:
            r12 = 0
        L_0x0090:
            int r1 = r10.SYS_N
            int r1 = r1 / 8
            if (r12 >= r1) goto L_0x00ba
            r11[r12] = r4
            r1 = 0
        L_0x0099:
            int r3 = r10.SYS_T
            if (r1 >= r3) goto L_0x00b6
            short r3 = r2[r1]
            int r3 = r3 >> 3
            short r3 = (short) r3
            byte r3 = same_mask32(r12, r3)
            short r3 = (short) r3
            r3 = r3 & 255(0xff, float:3.57E-43)
            short r3 = (short) r3
            byte r5 = r11[r12]
            byte r6 = r0[r1]
            r3 = r3 & r6
            r3 = r3 | r5
            byte r3 = (byte) r3
            r11[r12] = r3
            int r1 = r1 + 1
            goto L_0x0099
        L_0x00b6:
            int r12 = r12 + 1
            short r12 = (short) r12
            goto L_0x0090
        L_0x00ba:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.pqc.crypto.cmce.CMCEEngine.generate_error_vector(byte[], java.security.SecureRandom):void");
    }

    private int generate_irr_poly(short[] sArr) {
        int i10 = this.SYS_T;
        int[] iArr = new int[2];
        iArr[1] = i10;
        iArr[0] = i10 + 1;
        short[][] sArr2 = (short[][]) Array.newInstance(Short.TYPE, iArr);
        sArr2[0][0] = 1;
        for (int i11 = 1; i11 < this.SYS_T; i11++) {
            sArr2[0][i11] = 0;
        }
        for (int i12 = 0; i12 < this.SYS_T; i12++) {
            sArr2[1][i12] = sArr[i12];
        }
        for (int i13 = 2; i13 <= this.SYS_T; i13++) {
            GF_mul(sArr2[i13], sArr2[i13 - 1], sArr);
        }
        int i14 = 0;
        while (i14 < this.SYS_T) {
            int i15 = i14 + 1;
            for (int i16 = i15; i16 < this.SYS_T; i16++) {
                short gf_iszero = this.f45121gf.gf_iszero(sArr2[i14][i14]);
                for (int i17 = i14; i17 < this.SYS_T + 1; i17++) {
                    short[] sArr3 = sArr2[i17];
                    sArr3[i14] = (short) (sArr3[i14] ^ (sArr3[i16] & gf_iszero));
                }
            }
            short s10 = sArr2[i14][i14];
            if (s10 == 0) {
                return -1;
            }
            short gf_inv = this.f45121gf.gf_inv(s10);
            for (int i18 = i14; i18 < this.SYS_T + 1; i18++) {
                short[] sArr4 = sArr2[i18];
                sArr4[i14] = this.f45121gf.gf_mul(sArr4[i14], gf_inv);
            }
            for (int i19 = 0; i19 < this.SYS_T; i19++) {
                if (i19 != i14) {
                    short s11 = sArr2[i14][i19];
                    for (int i20 = i14; i20 < this.SYS_T + 1; i20++) {
                        short[] sArr5 = sArr2[i20];
                        sArr5[i19] = (short) (sArr5[i19] ^ this.f45121gf.gf_mul(sArr5[i14], s11));
                    }
                }
            }
            i14 = i15;
        }
        int i21 = 0;
        while (true) {
            int i22 = this.SYS_T;
            if (i21 >= i22) {
                return 0;
            }
            sArr[i21] = sArr2[i22][i21];
            i21++;
        }
    }

    static short get_q_short(int[] iArr, int i10) {
        int i11 = i10 / 2;
        return (short) (i10 % 2 == 0 ? iArr[i11] : (iArr[i11] & -65536) >> 16);
    }

    private static void layer(short[] sArr, byte[] bArr, int i10, int i11, int i12) {
        int i13 = 1 << i11;
        int i14 = 0;
        for (int i15 = 0; i15 < i12; i15 += i13 * 2) {
            for (int i16 = 0; i16 < i13; i16++) {
                int i17 = i15 + i16;
                short s10 = sArr[i17];
                int i18 = i17 + i13;
                short s11 = (sArr[i18] ^ s10) & (-((bArr[(i14 >> 3) + i10] >> (i14 & 7)) & 1));
                sArr[i17] = (short) (s10 ^ s11);
                sArr[i18] = (short) (sArr[i18] ^ s11);
                i14++;
            }
        }
    }

    private static int min(short s10, int i10) {
        return s10 < i10 ? s10 : i10;
    }

    private int mov_columns(byte[][] bArr, short[] sArr, long[] jArr) {
        long j10;
        byte[] bArr2;
        long[] jArr2 = new long[64];
        int i10 = 32;
        long[] jArr3 = new long[32];
        byte[] bArr3 = new byte[9];
        int i11 = this.PK_NROWS - 32;
        int i12 = i11 / 8;
        int i13 = i11 % 8;
        if (this.usePadding) {
            for (int i14 = 0; i14 < 32; i14++) {
                for (int i15 = 0; i15 < 9; i15++) {
                    bArr3[i15] = bArr[i11 + i14][i12 + i15];
                }
                int i16 = 0;
                while (i16 < 8) {
                    int i17 = i16 + 1;
                    bArr3[i16] = (byte) (((bArr3[i16] & UnsignedBytes.MAX_VALUE) >> i13) | (bArr3[i17] << (8 - i13)));
                    i16 = i17;
                }
                jArr2[i14] = Utils.load8(bArr3, 0);
            }
        } else {
            for (int i18 = 0; i18 < 32; i18++) {
                jArr2[i18] = Utils.load8(bArr[i11 + i18], i12);
            }
        }
        long j11 = 0;
        jArr[0] = 0;
        int i19 = 0;
        while (i19 < 32) {
            long j12 = jArr2[i19];
            int i20 = i19 + 1;
            for (int i21 = i20; i21 < 32; i21++) {
                j12 |= jArr2[i21];
            }
            if (j12 == j11) {
                return -1;
            }
            int ctz = ctz(j12);
            long j13 = (long) ctz;
            jArr3[i19] = j13;
            jArr[0] = jArr[0] | (1 << ((int) j13));
            for (int i22 = i20; i22 < 32; i22++) {
                long j14 = jArr2[i19];
                jArr2[i19] = j14 ^ (jArr2[i22] & (((j14 >> ctz) & 1) - 1));
            }
            int i23 = i20;
            while (i23 < 32) {
                long j15 = jArr2[i23];
                jArr2[i23] = j15 ^ (jArr2[i19] & (-((j15 >> ctz) & 1)));
                i23++;
                bArr3 = bArr3;
            }
            i19 = i20;
            j11 = 0;
        }
        byte[] bArr4 = bArr3;
        int i24 = 0;
        while (i24 < 32) {
            int i25 = i24 + 1;
            for (int i26 = i25; i26 < 64; i26++) {
                int i27 = i11 + i24;
                int i28 = i11 + i26;
                int i29 = i28;
                long same_mask64 = same_mask64((short) i26, (short) ((int) jArr3[i24])) & ((long) (sArr[i27] ^ sArr[i28]));
                sArr[i27] = (short) ((int) (((long) sArr[i27]) ^ same_mask64));
                sArr[i29] = (short) ((int) (((long) sArr[i29]) ^ same_mask64));
            }
            i24 = i25;
        }
        int i30 = 0;
        while (i30 < this.PK_NROWS) {
            if (this.usePadding) {
                for (int i31 = 0; i31 < 9; i31++) {
                    bArr4[i31] = bArr[i30][i12 + i31];
                }
                int i32 = 0;
                while (i32 < 8) {
                    int i33 = i32 + 1;
                    bArr4[i32] = (byte) (((bArr4[i32] & UnsignedBytes.MAX_VALUE) >> i13) | (bArr4[i33] << (8 - i13)));
                    i32 = i33;
                }
                bArr2 = bArr4;
                j10 = Utils.load8(bArr2, 0);
            } else {
                bArr2 = bArr4;
                j10 = Utils.load8(bArr[i30], i12);
            }
            int i34 = 0;
            while (i34 < i10) {
                long j16 = jArr3[i34];
                long j17 = ((j10 >> i34) ^ (j10 >> ((int) j16))) & 1;
                j10 = (j10 ^ (j17 << ((int) j16))) ^ (j17 << i34);
                i34++;
                i10 = 32;
            }
            if (this.usePadding) {
                Utils.store8(bArr2, 0, j10);
                byte[] bArr5 = bArr[i30];
                int i35 = i12 + 8;
                int i36 = 8 - i13;
                bArr5[i35] = (byte) ((((bArr5[i35] & UnsignedBytes.MAX_VALUE) >>> i13) << i13) | ((bArr2[7] & UnsignedBytes.MAX_VALUE) >>> i36));
                bArr5[i12 + 0] = (byte) (((bArr2[0] & UnsignedBytes.MAX_VALUE) << i13) | (((bArr5[i12] & UnsignedBytes.MAX_VALUE) << i36) >>> i36));
                for (int i37 = 7; i37 >= 1; i37--) {
                    bArr[i30][i12 + i37] = (byte) (((bArr2[i37] & UnsignedBytes.MAX_VALUE) << i13) | ((bArr2[i37 - 1] & UnsignedBytes.MAX_VALUE) >>> i36));
                }
            } else {
                Utils.store8(bArr[i30], i12, j10);
            }
            i30++;
            bArr4 = bArr2;
            i10 = 32;
        }
        return 0;
    }

    private int pk_gen(byte[] bArr, byte[] bArr2, int[] iArr, short[] sArr, long[] jArr) {
        int i10;
        int i11;
        short[] sArr2 = sArr;
        int i12 = this.SYS_T;
        short[] sArr3 = new short[(i12 + 1)];
        sArr3[i12] = 1;
        for (int i13 = 0; i13 < this.SYS_T; i13++) {
            sArr3[i13] = Utils.load_gf(bArr2, (i13 * 2) + 40, this.GFMASK);
        }
        int i14 = 1 << this.GFBITS;
        long[] jArr2 = new long[i14];
        for (int i15 = 0; i15 < (1 << this.GFBITS); i15++) {
            long j10 = (long) iArr[i15];
            jArr2[i15] = j10;
            long j11 = j10 << 31;
            jArr2[i15] = j11;
            long j12 = j11 | ((long) i15);
            jArr2[i15] = j12;
            jArr2[i15] = j12 & Long.MAX_VALUE;
        }
        sort64(jArr2, 0, i14);
        for (int i16 = 1; i16 < (1 << this.GFBITS); i16++) {
            if ((jArr2[i16 - 1] >> 31) == (jArr2[i16] >> 31)) {
                return -1;
            }
        }
        short[] sArr4 = new short[this.SYS_N];
        for (int i17 = 0; i17 < (1 << this.GFBITS); i17++) {
            sArr2[i17] = (short) ((int) (jArr2[i17] & ((long) this.GFMASK)));
        }
        int i18 = 0;
        while (true) {
            i10 = this.SYS_N;
            if (i18 >= i10) {
                break;
            }
            sArr4[i18] = Utils.bitrev(sArr2[i18], this.GFBITS);
            i18++;
        }
        short[] sArr5 = new short[i10];
        root(sArr5, sArr3, sArr4);
        int i19 = 0;
        while (true) {
            i11 = this.SYS_N;
            if (i19 >= i11) {
                break;
            }
            sArr5[i19] = this.f45121gf.gf_inv(sArr5[i19]);
            i19++;
        }
        int i20 = this.PK_NROWS;
        int[] iArr2 = new int[2];
        iArr2[1] = i11 / 8;
        iArr2[0] = i20;
        byte[][] bArr3 = (byte[][]) Array.newInstance(Byte.TYPE, iArr2);
        for (int i21 = 0; i21 < this.PK_NROWS; i21++) {
            for (int i22 = 0; i22 < this.SYS_N / 8; i22++) {
                bArr3[i21][i22] = 0;
            }
        }
        for (int i23 = 0; i23 < this.SYS_T; i23++) {
            for (int i24 = 0; i24 < this.SYS_N; i24 += 8) {
                int i25 = 0;
                while (true) {
                    int i26 = this.GFBITS;
                    if (i25 >= i26) {
                        break;
                    }
                    bArr3[(i26 * i23) + i25][i24 / 8] = (byte) (((byte) (((byte) (((byte) (((byte) (((byte) (((byte) (((byte) (((byte) (((byte) (((byte) (((byte) (((byte) (((byte) (((byte) ((sArr5[i24 + 7] >>> i25) & 1)) << 1)) | ((sArr5[i24 + 6] >>> i25) & 1))) << 1)) | ((sArr5[i24 + 5] >>> i25) & 1))) << 1)) | ((sArr5[i24 + 4] >>> i25) & 1))) << 1)) | ((sArr5[i24 + 3] >>> i25) & 1))) << 1)) | ((sArr5[i24 + 2] >>> i25) & 1))) << 1)) | ((sArr5[i24 + 1] >>> i25) & 1))) << 1)) | ((sArr5[i24 + 0] >>> i25) & 1));
                    i25++;
                }
            }
            for (int i27 = 0; i27 < this.SYS_N; i27++) {
                sArr5[i27] = this.f45121gf.gf_mul(sArr5[i27], sArr4[i27]);
            }
        }
        int i28 = 0;
        while (true) {
            int i29 = this.PK_NROWS;
            if (i28 < (i29 + 7) / 8) {
                for (int i30 = 0; i30 < 8; i30++) {
                    int i31 = (i28 * 8) + i30;
                    int i32 = this.PK_NROWS;
                    if (i31 >= i32) {
                        continue;
                        break;
                    }
                    if (!this.usePivots || i31 != i32 - 32) {
                        long[] jArr3 = jArr;
                    } else if (mov_columns(bArr3, sArr2, jArr) != 0) {
                        return -1;
                    }
                    for (int i33 = i31 + 1; i33 < this.PK_NROWS; i33++) {
                        byte b10 = (byte) (-((byte) (((byte) (((byte) (bArr3[i31][i28] ^ bArr3[i33][i28])) >> i30)) & 1)));
                        for (int i34 = 0; i34 < this.SYS_N / 8; i34++) {
                            byte[] bArr4 = bArr3[i31];
                            bArr4[i34] = (byte) (bArr4[i34] ^ (bArr3[i33][i34] & b10));
                        }
                    }
                    if (((bArr3[i31][i28] >> i30) & 1) == 0) {
                        return -1;
                    }
                    for (int i35 = 0; i35 < this.PK_NROWS; i35++) {
                        if (i35 != i31) {
                            byte b11 = (byte) (-((byte) (((byte) (bArr3[i35][i28] >> i30)) & 1)));
                            for (int i36 = 0; i36 < this.SYS_N / 8; i36++) {
                                byte[] bArr5 = bArr3[i35];
                                bArr5[i36] = (byte) (bArr5[i36] ^ (bArr3[i31][i36] & b11));
                            }
                        }
                    }
                }
                long[] jArr4 = jArr;
                i28++;
            } else {
                if (bArr != null) {
                    if (this.usePadding) {
                        int i37 = i29 % 8;
                        int i38 = 0;
                        int i39 = 0;
                        while (true) {
                            int i40 = this.PK_NROWS;
                            if (i38 >= i40) {
                                break;
                            }
                            int i41 = (i40 - 1) / 8;
                            while (i41 < (this.SYS_N / 8) - 1) {
                                byte[] bArr6 = bArr3[i38];
                                i41++;
                                bArr[i39] = (byte) ((bArr6[i41] << (8 - i37)) | ((bArr6[i41] & UnsignedBytes.MAX_VALUE) >>> i37));
                                i39++;
                            }
                            bArr[i39] = (byte) ((bArr3[i38][i41] & UnsignedBytes.MAX_VALUE) >>> i37);
                            i38++;
                            i39++;
                        }
                    } else {
                        for (int i42 = 0; i42 < this.PK_NROWS; i42++) {
                            int i43 = 0;
                            int i44 = 0;
                            while (true) {
                                int i45 = this.SYS_N;
                                int i46 = this.PK_NROWS;
                                if (i43 >= ((i45 - i46) + 7) / 8) {
                                    break;
                                }
                                bArr[((((i45 - i46) + 7) / 8) * i42) + i44] = bArr3[i42][(i46 / 8) + i43];
                                i44++;
                                i43++;
                            }
                        }
                    }
                }
                return 0;
            }
        }
    }

    private void root(short[] sArr, short[] sArr2, short[] sArr3) {
        for (int i10 = 0; i10 < this.SYS_N; i10++) {
            sArr[i10] = eval(sArr2, sArr3[i10]);
        }
    }

    private static byte same_mask32(short s10, short s11) {
        return (byte) ((-(((s10 ^ s11) - 1) >>> 31)) & 255);
    }

    private static long same_mask64(short s10, short s11) {
        return -((((long) (s10 ^ s11)) - 1) >>> 63);
    }

    private static void sort32(int[] iArr, int i10, int i11) {
        int i12 = i11 - i10;
        if (i12 >= 2) {
            int i13 = 1;
            while (i13 < i12 - i13) {
                i13 += i13;
            }
            for (int i14 = i13; i14 > 0; i14 >>>= 1) {
                int i15 = 0;
                for (int i16 = 0; i16 < i12 - i14; i16++) {
                    if ((i16 & i14) == 0) {
                        int i17 = i10 + i16;
                        int i18 = i17 + i14;
                        int i19 = iArr[i18];
                        int i20 = iArr[i17];
                        int i21 = i19 ^ i20;
                        int i22 = i19 - i20;
                        int i23 = ((((i19 ^ i22) & i21) ^ i22) >> 31) & i21;
                        iArr[i17] = i20 ^ i23;
                        iArr[i18] = iArr[i18] ^ i23;
                    }
                }
                for (int i24 = i13; i24 > i14; i24 >>>= 1) {
                    while (i15 < i12 - i24) {
                        if ((i15 & i14) == 0) {
                            int i25 = i10 + i15;
                            int i26 = i25 + i14;
                            int i27 = iArr[i26];
                            for (int i28 = i24; i28 > i14; i28 >>>= 1) {
                                int i29 = i25 + i28;
                                int i30 = iArr[i29];
                                int i31 = i30 ^ i27;
                                int i32 = i30 - i27;
                                int i33 = i31 & ((i32 ^ ((i32 ^ i30) & i31)) >> 31);
                                i27 ^= i33;
                                iArr[i29] = i30 ^ i33;
                            }
                            iArr[i26] = i27;
                        }
                        i15++;
                    }
                }
            }
        }
    }

    private static void sort64(long[] jArr, int i10, int i11) {
        int i12 = i11 - i10;
        if (i12 >= 2) {
            int i13 = 1;
            while (i13 < i12 - i13) {
                i13 += i13;
            }
            for (int i14 = i13; i14 > 0; i14 >>>= 1) {
                int i15 = 0;
                for (int i16 = 0; i16 < i12 - i14; i16++) {
                    if ((i16 & i14) == 0) {
                        int i17 = i10 + i16;
                        int i18 = i17 + i14;
                        long j10 = jArr[i18];
                        long j11 = jArr[i17];
                        long j12 = (j10 ^ j11) & (-((j10 - j11) >>> 63));
                        jArr[i17] = j11 ^ j12;
                        jArr[i18] = jArr[i18] ^ j12;
                    }
                }
                for (int i19 = i13; i19 > i14; i19 >>>= 1) {
                    while (i15 < i12 - i19) {
                        if ((i15 & i14) == 0) {
                            int i20 = i10 + i15;
                            int i21 = i20 + i14;
                            long j13 = jArr[i21];
                            for (int i22 = i19; i22 > i14; i22 >>>= 1) {
                                int i23 = i20 + i22;
                                long j14 = jArr[i23];
                                long j15 = (-((j14 - j13) >>> 63)) & (j13 ^ j14);
                                j13 ^= j15;
                                jArr[i23] = j14 ^ j15;
                            }
                            jArr[i21] = j13;
                        }
                        i15++;
                    }
                }
            }
        }
    }

    private void synd(short[] sArr, short[] sArr2, short[] sArr3, byte[] bArr) {
        for (int i10 = 0; i10 < this.SYS_T * 2; i10++) {
            sArr[i10] = 0;
        }
        for (int i11 = 0; i11 < this.SYS_N; i11++) {
            short s10 = (short) ((bArr[i11 / 8] >> (i11 % 8)) & 1);
            short eval = eval(sArr2, sArr3[i11]);
            GF gf2 = this.f45121gf;
            short gf_inv = gf2.gf_inv(gf2.gf_mul(eval, eval));
            for (int i12 = 0; i12 < this.SYS_T * 2; i12++) {
                GF gf3 = this.f45121gf;
                sArr[i12] = gf3.gf_add(sArr[i12], gf3.gf_mul(gf_inv, s10));
                gf_inv = this.f45121gf.gf_mul(gf_inv, sArr3[i11]);
            }
        }
    }

    private void syndrome(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        short[] sArr = new short[(this.SYS_N / 8)];
        int i10 = this.PK_NROWS % 8;
        for (int i11 = 0; i11 < this.SYND_BYTES; i11++) {
            bArr[i11] = 0;
        }
        int i12 = 0;
        for (int i13 = 0; i13 < this.PK_NROWS; i13++) {
            for (int i14 = 0; i14 < this.SYS_N / 8; i14++) {
                sArr[i14] = 0;
            }
            int i15 = 0;
            while (true) {
                int i16 = this.PK_ROW_BYTES;
                if (i15 >= i16) {
                    break;
                }
                sArr[((this.SYS_N / 8) - i16) + i15] = (short) bArr2[i12 + i15];
                i15++;
            }
            if (this.usePadding) {
                for (int i17 = (this.SYS_N / 8) - 1; i17 >= (this.SYS_N / 8) - this.PK_ROW_BYTES; i17--) {
                    sArr[i17] = (short) ((((sArr[i17] & 255) << i10) | ((sArr[i17 - 1] & 255) >>> (8 - i10))) & 255);
                }
            }
            int i18 = i13 / 8;
            int i19 = i13 % 8;
            sArr[i18] = (short) (sArr[i18] | (1 << i19));
            byte b10 = 0;
            for (int i20 = 0; i20 < this.SYS_N / 8; i20++) {
                b10 = (byte) (b10 ^ (sArr[i20] & bArr3[i20]));
            }
            byte b11 = (byte) ((b10 >>> 4) ^ b10);
            byte b12 = (byte) (b11 ^ (b11 >>> 2));
            bArr[i18] = (byte) ((((byte) (1 & ((byte) (b12 ^ (b12 >>> 1))))) << i19) | bArr[i18]);
            i12 += this.PK_ROW_BYTES;
        }
    }

    /* access modifiers changed from: package-private */
    public int check_c_padding(byte[] bArr) {
        return ((byte) ((((byte) (((byte) ((bArr[this.SYND_BYTES - 1] & UnsignedBytes.MAX_VALUE) >>> (this.PK_NROWS % 8))) - 1)) & UnsignedBytes.MAX_VALUE) >>> 7)) - 1;
    }

    /* access modifiers changed from: package-private */
    public int check_pk_padding(byte[] bArr) {
        byte b10 = 0;
        for (int i10 = 0; i10 < this.PK_NROWS; i10++) {
            int i11 = this.PK_ROW_BYTES;
            b10 = (byte) (b10 | bArr[((i10 * i11) + i11) - 1]);
        }
        return ((byte) ((((byte) (((byte) ((b10 & UnsignedBytes.MAX_VALUE) >>> (this.PK_NCOLS % 8))) - 1)) & UnsignedBytes.MAX_VALUE) >>> 7)) - 1;
    }

    public byte[] decompress_private_key(byte[] bArr) {
        int i10;
        byte[] bArr2 = bArr;
        byte[] bArr3 = new byte[getPrivateKeySize()];
        System.arraycopy(bArr2, 0, bArr3, 0, bArr2.length);
        int i11 = (this.SYS_N / 8) + ((1 << this.GFBITS) * 4) + this.IRR_BYTES + 32;
        byte[] bArr4 = new byte[i11];
        SHAKEDigest sHAKEDigest = new SHAKEDigest(256);
        sHAKEDigest.update(SignedBytes.MAX_POWER_OF_TWO);
        sHAKEDigest.update(bArr2, 0, 32);
        sHAKEDigest.doFinal(bArr4, 0, i11);
        if (bArr2.length <= 40) {
            short[] sArr = new short[this.SYS_T];
            int i12 = this.IRR_BYTES;
            byte[] bArr5 = new byte[i12];
            int i13 = (i11 - 32) - i12;
            for (int i14 = 0; i14 < this.SYS_T; i14++) {
                sArr[i14] = Utils.load_gf(bArr4, (i14 * 2) + i13, this.GFMASK);
            }
            generate_irr_poly(sArr);
            for (int i15 = 0; i15 < this.SYS_T; i15++) {
                Utils.store_gf(bArr5, i15 * 2, sArr[i15]);
            }
            System.arraycopy(bArr5, 0, bArr3, 40, this.IRR_BYTES);
        }
        int length = bArr2.length;
        int i16 = this.IRR_BYTES;
        if (length <= i16 + 40) {
            int i17 = this.GFBITS;
            int[] iArr = new int[(1 << i17)];
            short[] sArr2 = new short[(1 << i17)];
            int i18 = ((i11 - 32) - i16) - ((1 << i17) * 4);
            int i19 = 0;
            while (true) {
                i10 = this.GFBITS;
                if (i19 >= (1 << i10)) {
                    break;
                }
                iArr[i19] = Utils.load4(bArr4, (i19 * 4) + i18);
                i19++;
            }
            if (this.usePivots) {
                pk_gen((byte[]) null, bArr3, iArr, sArr2, new long[]{0});
            } else {
                int i20 = 1 << i10;
                long[] jArr = new long[i20];
                for (int i21 = 0; i21 < (1 << this.GFBITS); i21++) {
                    long j10 = (long) iArr[i21];
                    jArr[i21] = j10;
                    long j11 = j10 << 31;
                    jArr[i21] = j11;
                    long j12 = ((long) i21) | j11;
                    jArr[i21] = j12;
                    jArr[i21] = j12 & Long.MAX_VALUE;
                }
                sort64(jArr, 0, i20);
                for (int i22 = 0; i22 < (1 << this.GFBITS); i22++) {
                    sArr2[i22] = (short) ((int) (jArr[i22] & ((long) this.GFMASK)));
                }
            }
            int i23 = this.COND_BYTES;
            byte[] bArr6 = new byte[i23];
            int i24 = this.GFBITS;
            controlbitsfrompermutation(bArr6, sArr2, (long) i24, (long) (1 << i24));
            System.arraycopy(bArr6, 0, bArr3, this.IRR_BYTES + 40, i23);
        }
        int privateKeySize = getPrivateKeySize();
        int i25 = this.SYS_N;
        System.arraycopy(bArr4, 0, bArr3, privateKeySize - (i25 / 8), i25 / 8);
        return bArr3;
    }

    public byte[] generate_public_key_from_private_key(byte[] bArr) {
        byte[] bArr2 = new byte[getPublicKeySize()];
        int i10 = this.GFBITS;
        short[] sArr = new short[(1 << i10)];
        long[] jArr = {0};
        int[] iArr = new int[(1 << i10)];
        int i11 = (this.SYS_N / 8) + ((1 << i10) * 4);
        byte[] bArr3 = new byte[i11];
        int i12 = ((i11 - 32) - this.IRR_BYTES) - ((1 << i10) * 4);
        SHAKEDigest sHAKEDigest = new SHAKEDigest(256);
        sHAKEDigest.update(SignedBytes.MAX_POWER_OF_TWO);
        sHAKEDigest.update(bArr, 0, 32);
        sHAKEDigest.doFinal(bArr3, 0, i11);
        for (int i13 = 0; i13 < (1 << this.GFBITS); i13++) {
            iArr[i13] = Utils.load4(bArr3, (i13 * 4) + i12);
        }
        pk_gen(bArr2, bArr, iArr, sArr, jArr);
        return bArr2;
    }

    public int getCipherTextSize() {
        return this.SYND_BYTES + 32;
    }

    public int getCondBytes() {
        return this.COND_BYTES;
    }

    public int getDefaultSessionKeySize() {
        return this.defaultKeySize;
    }

    public int getIrrBytes() {
        return this.IRR_BYTES;
    }

    public int getPrivateKeySize() {
        return this.COND_BYTES + this.IRR_BYTES + (this.SYS_N / 8) + 40;
    }

    public int getPublicKeySize() {
        if (!this.usePadding) {
            return (this.PK_NROWS * this.PK_NCOLS) / 8;
        }
        int i10 = this.PK_NROWS;
        return i10 * ((this.SYS_N / 8) - ((i10 - 1) / 8));
    }

    public int kem_dec(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        byte[] bArr4 = bArr;
        byte[] bArr5 = bArr2;
        byte[] bArr6 = bArr3;
        byte[] bArr7 = new byte[32];
        int i10 = this.SYS_N / 8;
        byte[] bArr8 = new byte[i10];
        int check_c_padding = this.usePadding ? check_c_padding(bArr5) : 0;
        byte decrypt = (byte) decrypt(bArr8, bArr6, bArr5);
        SHAKEDigest sHAKEDigest = new SHAKEDigest(256);
        sHAKEDigest.update((byte) 2);
        sHAKEDigest.update(bArr8, 0, i10);
        sHAKEDigest.doFinal(bArr7, 0, 32);
        byte b10 = 0;
        for (int i11 = 0; i11 < 32; i11++) {
            b10 = (byte) (b10 | (bArr7[i11] ^ bArr5[this.SYND_BYTES + i11]));
        }
        short s10 = (short) (((short) (((short) (((short) (decrypt | b10)) - 1)) >> 8)) & 255);
        int i12 = (this.SYS_N / 8) + 1 + this.SYND_BYTES + 32;
        byte[] bArr9 = new byte[i12];
        bArr9[0] = (byte) (s10 & 1);
        int i13 = 0;
        while (i13 < this.SYS_N / 8) {
            int i14 = i13 + 1;
            bArr9[i14] = (byte) ((bArr6[i13 + 40 + this.IRR_BYTES + this.COND_BYTES] & (~s10)) | (bArr8[i13] & s10));
            i13 = i14;
        }
        for (int i15 = 0; i15 < this.SYND_BYTES + 32; i15++) {
            bArr9[(this.SYS_N / 8) + 1 + i15] = bArr5[i15];
        }
        SHAKEDigest sHAKEDigest2 = new SHAKEDigest(256);
        sHAKEDigest2.update(bArr9, 0, i12);
        sHAKEDigest2.doFinal(bArr4, 0, bArr4.length);
        if (!this.usePadding) {
            return 0;
        }
        byte b11 = (byte) check_c_padding;
        for (int i16 = 0; i16 < bArr4.length; i16++) {
            bArr4[i16] = (byte) (bArr4[i16] | b11);
        }
        return check_c_padding;
    }

    public int kem_enc(byte[] bArr, byte[] bArr2, byte[] bArr3, SecureRandom secureRandom) {
        int i10 = this.SYS_N / 8;
        byte[] bArr4 = new byte[i10];
        int check_pk_padding = this.usePadding ? check_pk_padding(bArr3) : 0;
        encrypt(bArr, bArr3, bArr4, secureRandom);
        SHAKEDigest sHAKEDigest = new SHAKEDigest(256);
        sHAKEDigest.update((byte) 2);
        sHAKEDigest.update(bArr4, 0, i10);
        sHAKEDigest.doFinal(bArr, this.SYND_BYTES, 32);
        sHAKEDigest.update((byte) 1);
        sHAKEDigest.update(bArr4, 0, i10);
        sHAKEDigest.update(bArr, 0, bArr.length);
        sHAKEDigest.doFinal(bArr2, 0, bArr2.length);
        if (!this.usePadding) {
            return 0;
        }
        byte b10 = (byte) (((byte) check_pk_padding) ^ UnsignedBytes.MAX_VALUE);
        for (int i11 = 0; i11 < this.SYND_BYTES + 32; i11++) {
            bArr[i11] = (byte) (bArr[i11] & b10);
        }
        for (int i12 = 0; i12 < 32; i12++) {
            bArr2[i12] = (byte) (bArr2[i12] & b10);
        }
        return check_pk_padding;
    }

    public void kem_keypair(byte[] bArr, byte[] bArr2, SecureRandom secureRandom) {
        byte[] bArr3;
        int i10;
        int i11;
        short[] sArr;
        int i12;
        long j10;
        byte[] bArr4 = bArr2;
        int i13 = 32;
        byte[] bArr5 = new byte[32];
        byte[] bArr6 = {SignedBytes.MAX_POWER_OF_TWO};
        secureRandom.nextBytes(bArr5);
        int i14 = (this.SYS_N / 8) + ((1 << this.GFBITS) * 4) + (this.SYS_T * 2) + 32;
        byte[] bArr7 = new byte[i14];
        long[] jArr = {0};
        SHAKEDigest sHAKEDigest = new SHAKEDigest(256);
        byte[] bArr8 = bArr5;
        while (true) {
            sHAKEDigest.update(bArr6, 0, 1);
            sHAKEDigest.update(bArr5, 0, bArr5.length);
            sHAKEDigest.doFinal(bArr7, 0, i14);
            int i15 = i14 - 32;
            byte[] copyOfRange = Arrays.copyOfRange(bArr7, i15, i15 + 32);
            System.arraycopy(bArr8, 0, bArr4, 0, i13);
            byte[] copyOfRange2 = Arrays.copyOfRange(copyOfRange, 0, i13);
            int i16 = this.SYS_T;
            short[] sArr2 = new short[i16];
            int i17 = i15 - (i16 * 2);
            for (int i18 = 0; i18 < this.SYS_T; i18++) {
                sArr2[i18] = Utils.load_gf(bArr7, (i18 * 2) + i17, this.GFMASK);
            }
            if (generate_irr_poly(sArr2) != -1) {
                for (int i19 = 0; i19 < this.SYS_T; i19++) {
                    Utils.store_gf(bArr4, 40 + (i19 * 2), sArr2[i19]);
                }
                int i20 = this.GFBITS;
                int[] iArr = new int[(1 << i20)];
                i10 = i17 - ((1 << i20) * 4);
                int i21 = 0;
                while (true) {
                    i11 = this.GFBITS;
                    if (i21 >= (1 << i11)) {
                        break;
                    }
                    iArr[i21] = Utils.load4(bArr7, i10 + (i21 * 4));
                    i21++;
                }
                short[] sArr3 = new short[(1 << i11)];
                sArr = sArr3;
                bArr3 = copyOfRange;
                if (pk_gen(bArr, bArr2, iArr, sArr3, jArr) != -1) {
                    break;
                }
            } else {
                bArr3 = copyOfRange;
            }
            bArr8 = copyOfRange2;
            bArr5 = bArr3;
            i13 = 32;
        }
        int i22 = this.COND_BYTES;
        byte[] bArr9 = new byte[i22];
        int i23 = this.GFBITS;
        controlbitsfrompermutation(bArr9, sArr, (long) i23, (long) (1 << i23));
        System.arraycopy(bArr9, 0, bArr4, this.IRR_BYTES + 40, i22);
        int i24 = this.SYS_N;
        System.arraycopy(bArr7, i10 - (i24 / 8), bArr4, bArr4.length - (i24 / 8), i24 / 8);
        if (!this.usePivots) {
            j10 = BodyPartID.bodyIdMax;
            i12 = 32;
        } else {
            i12 = 32;
            j10 = jArr[0];
        }
        Utils.store8(bArr4, i12, j10);
    }
}
