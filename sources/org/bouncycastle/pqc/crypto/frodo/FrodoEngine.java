package org.bouncycastle.pqc.crypto.frodo;

import com.google.common.primitives.UnsignedBytes;
import com.pokerstars.mpbba.impl.components.BaseWebViewContainer;
import java.security.SecureRandom;
import org.bouncycastle.crypto.Xof;
import org.bouncycastle.util.Arrays;
import org.bouncycastle.util.Pack;

class FrodoEngine {
    private static final int len_chi = 16;
    private static final int len_chi_bytes = 2;
    private static final int len_seedA = 128;
    private static final int len_seedA_bytes = 16;
    private static final int len_z = 128;
    private static final int len_z_bytes = 16;
    private static final int mbar = 8;
    private static final int nbar = 8;
    private final int B;
    private final int D;
    private final short[] T_chi;
    private final Xof digest;
    private final FrodoMatrixGenerator gen;
    private final int len_ct_bytes;
    private final int len_k;
    private final int len_k_bytes;
    private final int len_mu;
    private final int len_mu_bytes;
    private final int len_pk_bytes;
    private final int len_pkh;
    private final int len_pkh_bytes;
    private final int len_s;
    private final int len_s_bytes;
    private final int len_seedSE;
    private final int len_seedSE_bytes;
    private final int len_sk_bytes;
    private final int len_ss;
    private final int len_ss_bytes;

    /* renamed from: n  reason: collision with root package name */
    private final int f45128n;

    /* renamed from: q  reason: collision with root package name */
    private final int f45129q;

    public FrodoEngine(int i10, int i11, int i12, short[] sArr, Xof xof, FrodoMatrixGenerator frodoMatrixGenerator) {
        this.f45128n = i10;
        this.D = i11;
        this.f45129q = 1 << i11;
        this.B = i12;
        int i13 = i12 * 8 * 8;
        this.len_mu = i13;
        this.len_seedSE = i13;
        this.len_s = i13;
        this.len_k = i13;
        this.len_pkh = i13;
        this.len_ss = i13;
        this.len_mu_bytes = i13 / 8;
        this.len_seedSE_bytes = i13 / 8;
        int i14 = i13 / 8;
        this.len_s_bytes = i14;
        this.len_k_bytes = i13 / 8;
        int i15 = i13 / 8;
        this.len_pkh_bytes = i15;
        this.len_ss_bytes = i13 / 8;
        int i16 = ((i11 * i10) * 8) / 8;
        this.len_ct_bytes = (((i11 * 8) * 8) / 8) + i16;
        int i17 = i16 + 16;
        this.len_pk_bytes = i17;
        this.len_sk_bytes = i14 + i17 + (i10 * 2 * 8) + i15;
        this.T_chi = sArr;
        this.digest = xof;
        this.gen = frodoMatrixGenerator;
    }

    private byte[] ctselect(byte[] bArr, byte[] bArr2, short s10) {
        byte[] bArr3 = new byte[bArr.length];
        for (int i10 = 0; i10 < bArr.length; i10++) {
            bArr3[i10] = (byte) (((~s10) & bArr[i10] & UnsignedBytes.MAX_VALUE) | (bArr2[i10] & s10 & UnsignedBytes.MAX_VALUE));
        }
        return bArr3;
    }

    private short ctverify(short[] sArr, short[] sArr2, short[] sArr3, short[] sArr4) {
        short s10 = 0;
        for (short s11 = 0; s11 < sArr.length; s11 = (short) (s11 + 1)) {
            s10 = (short) (s10 | (sArr[s11] ^ sArr3[s11]));
        }
        for (short s12 = 0; s12 < sArr2.length; s12 = (short) (s12 + 1)) {
            s10 = (short) ((sArr2[s12] ^ sArr4[s12]) | s10);
        }
        return s10 == 0 ? (short) 0 : -1;
    }

    private byte[] decode(short[] sArr) {
        int i10 = this.B;
        short s10 = (short) ((1 << i10) - 1);
        short s11 = (short) ((1 << this.D) - 1);
        byte[] bArr = new byte[(i10 * 8)];
        int i11 = 0;
        for (int i12 = 0; i12 < 8; i12++) {
            long j10 = 0;
            for (int i13 = 0; i13 < 8; i13++) {
                int i14 = this.D;
                int i15 = this.B;
                j10 |= ((long) (((short) (((sArr[i11] & s11) + (1 << ((i14 - i15) - 1))) >> (i14 - i15))) & s10)) << (i15 * i13);
                i11++;
            }
            int i16 = 0;
            while (true) {
                int i17 = this.B;
                if (i16 >= i17) {
                    break;
                }
                bArr[(i17 * i12) + i16] = (byte) ((int) ((j10 >> (i16 * 8)) & 255));
                i16++;
            }
        }
        return bArr;
    }

    private short[] encode(byte[] bArr) {
        int i10;
        short[] sArr = new short[64];
        int i11 = 0;
        byte b10 = 1;
        for (int i12 = 0; i12 < 8; i12++) {
            for (int i13 = 0; i13 < 8; i13++) {
                int i14 = 0;
                int i15 = 0;
                while (true) {
                    i10 = this.B;
                    if (i14 >= i10) {
                        break;
                    }
                    if ((bArr[i11] & b10) == b10) {
                        i15 += 1 << i14;
                    }
                    b10 = (byte) (b10 << 1);
                    if (b10 == 0) {
                        i11++;
                        b10 = 1;
                    }
                    i14++;
                }
                sArr[(i12 * 8) + i13] = (short) (i15 * (this.f45129q / (1 << i10)));
            }
        }
        return sArr;
    }

    private short[] matrix_add(short[] sArr, short[] sArr2, int i10, int i11) {
        short[] sArr3 = new short[(i10 * i11)];
        for (int i12 = 0; i12 < i10; i12++) {
            for (int i13 = 0; i13 < i11; i13++) {
                int i14 = (i12 * i11) + i13;
                sArr3[i14] = (short) (((sArr[i14] & BaseWebViewContainer.GENERAL_ERROR_CODE) + (65535 & sArr2[i14])) % this.f45129q);
            }
        }
        return sArr3;
    }

    private short[] matrix_mul(short[] sArr, int i10, int i11, short[] sArr2, int i12, int i13) {
        short[] sArr3 = new short[(i10 * i13)];
        for (int i14 = 0; i14 < i10; i14++) {
            for (int i15 = 0; i15 < i13; i15++) {
                for (int i16 = 0; i16 < i11; i16++) {
                    int i17 = (i14 * i13) + i15;
                    sArr3[i17] = (short) (65535 & ((sArr3[i17] & BaseWebViewContainer.GENERAL_ERROR_CODE) + ((sArr[(i14 * i11) + i16] & BaseWebViewContainer.GENERAL_ERROR_CODE) * (sArr2[(i16 * i13) + i15] & BaseWebViewContainer.GENERAL_ERROR_CODE))));
                }
                int i18 = (i14 * i13) + i15;
                sArr3[i18] = (short) (65535 & ((sArr3[i18] & BaseWebViewContainer.GENERAL_ERROR_CODE) % this.f45129q));
            }
        }
        return sArr3;
    }

    private short[] matrix_sub(short[] sArr, short[] sArr2, int i10, int i11) {
        short[] sArr3 = new short[(i10 * i11)];
        for (int i12 = 0; i12 < i10; i12++) {
            for (int i13 = 0; i13 < i11; i13++) {
                int i14 = (i12 * i11) + i13;
                sArr3[i14] = (short) (((sArr[i14] - sArr2[i14]) & 65535) % this.f45129q);
            }
        }
        return sArr3;
    }

    private short[] matrix_transpose(short[] sArr, int i10, int i11) {
        short[] sArr2 = new short[(i10 * i11)];
        for (int i12 = 0; i12 < i11; i12++) {
            for (int i13 = 0; i13 < i10; i13++) {
                sArr2[(i12 * i10) + i13] = sArr[(i13 * i11) + i12];
            }
        }
        return sArr2;
    }

    private byte[] pack(short[] sArr) {
        short[] sArr2 = sArr;
        int length = sArr2.length;
        int i10 = (this.D * length) / 8;
        byte[] bArr = new byte[i10];
        short s10 = 0;
        short s11 = 0;
        byte b10 = 0;
        short s12 = 0;
        while (s10 < i10 && (s11 < length || (s11 == length && b10 > 0))) {
            byte b11 = 0;
            while (b11 < 8) {
                int i11 = 8 - b11;
                int min = Math.min(i11, b10);
                int i12 = b10 - min;
                bArr[s10] = (byte) (bArr[s10] + (((byte) (((short) ((1 << min) - 1)) & (s12 >> i12))) << (i11 - min)));
                b11 = (byte) (b11 + min);
                b10 = (byte) i12;
                if (b10 == 0) {
                    if (s11 >= length) {
                        break;
                    }
                    short s13 = sArr2[s11];
                    s11 = (short) (s11 + 1);
                    s12 = s13;
                    b10 = (byte) this.D;
                }
            }
            if (b11 == 8) {
                s10 = (short) (s10 + 1);
            }
        }
        return bArr;
    }

    private short sample(short s10) {
        short s11 = s10 & BaseWebViewContainer.GENERAL_ERROR_CODE;
        short s12 = (short) (s11 >>> 1);
        int i10 = 0;
        short s13 = 0;
        while (true) {
            short[] sArr = this.T_chi;
            if (i10 >= sArr.length) {
                break;
            }
            if (s12 > sArr[i10]) {
                s13 = (short) (s13 + 1);
            }
            i10++;
        }
        return s11 % 2 == 1 ? (short) ((s13 * -1) & 65535) : s13;
    }

    private short[] sample_matrix(short[] sArr, int i10, int i11, int i12) {
        short[] sArr2 = new short[(i11 * i12)];
        for (int i13 = 0; i13 < i11; i13++) {
            for (int i14 = 0; i14 < i12; i14++) {
                int i15 = (i13 * i12) + i14;
                sArr2[i15] = sample(sArr[i15 + i10]);
            }
        }
        return sArr2;
    }

    private short[] unpack(byte[] bArr, int i10, int i11) {
        byte[] bArr2 = bArr;
        int i12 = i10 * i11;
        short[] sArr = new short[i12];
        short s10 = 0;
        short s11 = 0;
        byte b10 = 0;
        byte b11 = 0;
        while (s10 < i12 && (s11 < bArr2.length || (s11 == bArr2.length && b10 > 0))) {
            byte b12 = 0;
            while (true) {
                int i13 = this.D;
                if (b12 >= i13) {
                    break;
                }
                int min = Math.min(i13 - b12, b10);
                short s12 = (short) (((1 << min) - 1) & 65535);
                sArr[s10] = (short) (((sArr[s10] & BaseWebViewContainer.GENERAL_ERROR_CODE) + ((((byte) ((((b11 & UnsignedBytes.MAX_VALUE) >>> ((b10 & UnsignedBytes.MAX_VALUE) - min)) & (s12 & BaseWebViewContainer.GENERAL_ERROR_CODE)) & 255)) & UnsignedBytes.MAX_VALUE) << ((this.D - (b12 & UnsignedBytes.MAX_VALUE)) - min))) & 65535);
                b12 = (byte) (b12 + min);
                byte b13 = (byte) (b10 - min);
                byte b14 = (byte) ((~(s12 << b13)) & b11);
                if (b13 == 0) {
                    if (s11 >= bArr2.length) {
                        b11 = b14;
                        b10 = b13;
                        break;
                    }
                    byte b15 = bArr2[s11];
                    b10 = 8;
                    s11 = (short) (s11 + 1);
                    b11 = b15;
                } else {
                    b11 = b14;
                    b10 = b13;
                }
            }
            if (b12 == this.D) {
                s10 = (short) (s10 + 1);
            }
        }
        return sArr;
    }

    public int getCipherTextSize() {
        return this.len_ct_bytes;
    }

    public int getPrivateKeySize() {
        return this.len_sk_bytes;
    }

    public int getPublicKeySize() {
        return this.len_pk_bytes;
    }

    public int getSessionKeySize() {
        return this.len_ss_bytes;
    }

    public void kem_dec(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        byte[] bArr4 = bArr2;
        byte[] bArr5 = bArr3;
        int i10 = (((this.f45128n * 8) * this.D) / 8) + 0;
        byte[] copyOfRange = Arrays.copyOfRange(bArr4, 0, i10);
        byte[] copyOfRange2 = Arrays.copyOfRange(bArr4, i10, ((this.D * 64) / 8) + i10);
        int i11 = this.len_s_bytes + 0;
        byte[] copyOfRange3 = Arrays.copyOfRange(bArr5, 0, i11);
        int i12 = i11 + 16;
        byte[] copyOfRange4 = Arrays.copyOfRange(bArr5, i11, i12);
        int i13 = (((this.D * this.f45128n) * 8) / 8) + i12;
        byte[] copyOfRange5 = Arrays.copyOfRange(bArr5, i12, i13);
        int i14 = (((this.f45128n * 8) * 16) / 8) + i13;
        byte[] copyOfRange6 = Arrays.copyOfRange(bArr5, i13, i14);
        short[] sArr = new short[(this.f45128n * 8)];
        for (int i15 = 0; i15 < 8; i15++) {
            int i16 = 0;
            while (true) {
                int i17 = this.f45128n;
                if (i16 >= i17) {
                    break;
                }
                sArr[(i15 * i17) + i16] = Pack.littleEndianToShort(copyOfRange6, (i17 * i15 * 2) + (i16 * 2));
                i16++;
            }
        }
        short[] matrix_transpose = matrix_transpose(sArr, 8, this.f45128n);
        byte[] copyOfRange7 = Arrays.copyOfRange(bArr5, i14, this.len_pkh_bytes + i14);
        short[] unpack = unpack(copyOfRange, 8, this.f45128n);
        short[] unpack2 = unpack(copyOfRange2, 8, 8);
        int i18 = this.f45128n;
        short[] sArr2 = unpack2;
        short[] sArr3 = unpack;
        byte[] decode = decode(matrix_sub(sArr2, matrix_mul(unpack, 8, i18, matrix_transpose, i18, 8), 8, 8));
        byte[] bArr6 = new byte[(this.len_seedSE_bytes + this.len_k_bytes)];
        this.digest.update(copyOfRange7, 0, this.len_pkh_bytes);
        this.digest.update(decode, 0, this.len_mu_bytes);
        this.digest.doFinal(bArr6, 0, this.len_seedSE_bytes + this.len_k_bytes);
        int i19 = this.len_seedSE_bytes;
        byte[] copyOfRange8 = Arrays.copyOfRange(bArr6, i19, this.len_k_bytes + i19);
        int i20 = ((this.f45128n * 16) + 64) * 2;
        byte[] bArr7 = new byte[i20];
        this.digest.update((byte) -106);
        this.digest.update(bArr6, 0, this.len_seedSE_bytes);
        this.digest.doFinal(bArr7, 0, i20);
        int i21 = (this.f45128n * 16) + 64;
        short[] sArr4 = new short[i21];
        for (int i22 = 0; i22 < i21; i22++) {
            sArr4[i22] = Pack.littleEndianToShort(bArr7, i22 * 2);
        }
        short[] sample_matrix = sample_matrix(sArr4, 0, 8, this.f45128n);
        int i23 = this.f45128n;
        short[] sample_matrix2 = sample_matrix(sArr4, i23 * 8, 8, i23);
        short[] genMatrix = this.gen.genMatrix(copyOfRange4);
        int i24 = this.f45128n;
        int i25 = i24;
        short[] sArr5 = sample_matrix2;
        short[] sArr6 = genMatrix;
        byte[] bArr8 = decode;
        short[] matrix_add = matrix_add(matrix_mul(sample_matrix, 8, i24, sArr6, i25, i25), sArr5, 8, this.f45128n);
        short[] sample_matrix3 = sample_matrix(sArr4, this.f45128n * 16, 8, 8);
        short[] unpack3 = unpack(copyOfRange5, this.f45128n, 8);
        int i26 = this.f45128n;
        byte[] ctselect = ctselect(copyOfRange8, copyOfRange3, ctverify(sArr3, sArr2, matrix_add, matrix_add(matrix_add(matrix_mul(sample_matrix, 8, i26, unpack3, i26, 8), sample_matrix3, 8, 8), encode(bArr8), 8, 8)));
        this.digest.update(copyOfRange, 0, copyOfRange.length);
        this.digest.update(copyOfRange2, 0, copyOfRange2.length);
        this.digest.update(ctselect, 0, ctselect.length);
        this.digest.doFinal(bArr, 0, this.len_ss_bytes);
    }

    public void kem_enc(byte[] bArr, byte[] bArr2, byte[] bArr3, SecureRandom secureRandom) {
        byte[] bArr4 = bArr3;
        byte[] copyOfRange = Arrays.copyOfRange(bArr4, 0, 16);
        byte[] copyOfRange2 = Arrays.copyOfRange(bArr4, 16, this.len_pk_bytes);
        byte[] bArr5 = new byte[this.len_mu_bytes];
        secureRandom.nextBytes(bArr5);
        byte[] bArr6 = new byte[this.len_pkh_bytes];
        this.digest.update(bArr4, 0, this.len_pk_bytes);
        this.digest.doFinal(bArr6, 0, this.len_pkh_bytes);
        byte[] bArr7 = new byte[(this.len_seedSE + this.len_k)];
        this.digest.update(bArr6, 0, this.len_pkh_bytes);
        this.digest.update(bArr5, 0, this.len_mu_bytes);
        this.digest.doFinal(bArr7, 0, this.len_seedSE_bytes + this.len_k_bytes);
        byte[] copyOfRange3 = Arrays.copyOfRange(bArr7, 0, this.len_seedSE_bytes);
        int i10 = this.len_seedSE_bytes;
        byte[] copyOfRange4 = Arrays.copyOfRange(bArr7, i10, this.len_k_bytes + i10);
        int i11 = ((this.f45128n * 16) + 64) * 2;
        byte[] bArr8 = new byte[i11];
        this.digest.update((byte) -106);
        this.digest.update(copyOfRange3, 0, copyOfRange3.length);
        this.digest.doFinal(bArr8, 0, i11);
        int i12 = i11 / 2;
        short[] sArr = new short[i12];
        for (int i13 = 0; i13 < i12; i13++) {
            sArr[i13] = Pack.littleEndianToShort(bArr8, i13 * 2);
        }
        short[] sample_matrix = sample_matrix(sArr, 0, 8, this.f45128n);
        int i14 = this.f45128n;
        short[] sample_matrix2 = sample_matrix(sArr, i14 * 8, 8, i14);
        short[] genMatrix = this.gen.genMatrix(copyOfRange);
        int i15 = this.f45128n;
        byte[] pack = pack(matrix_add(matrix_mul(sample_matrix, 8, i15, genMatrix, i15, i15), sample_matrix2, 8, this.f45128n));
        short[] sample_matrix3 = sample_matrix(sArr, this.f45128n * 16, 8, 8);
        short[] unpack = unpack(copyOfRange2, this.f45128n, 8);
        int i16 = this.f45128n;
        byte[] pack2 = pack(matrix_add(matrix_add(matrix_mul(sample_matrix, 8, i16, unpack, i16, 8), sample_matrix3, 8, 8), encode(bArr5), 8, 8));
        System.arraycopy(Arrays.concatenate(pack, pack2), 0, bArr, 0, this.len_ct_bytes);
        this.digest.update(pack, 0, pack.length);
        this.digest.update(pack2, 0, pack2.length);
        this.digest.update(copyOfRange4, 0, this.len_k_bytes);
        this.digest.doFinal(bArr2, 0, this.len_s_bytes);
    }

    public void kem_keypair(byte[] bArr, byte[] bArr2, SecureRandom secureRandom) {
        byte[] bArr3 = bArr;
        byte[] bArr4 = bArr2;
        byte[] bArr5 = new byte[(this.len_s_bytes + this.len_seedSE_bytes + 16)];
        secureRandom.nextBytes(bArr5);
        byte[] copyOfRange = Arrays.copyOfRange(bArr5, 0, this.len_s_bytes);
        int i10 = this.len_s_bytes;
        byte[] copyOfRange2 = Arrays.copyOfRange(bArr5, i10, this.len_seedSE_bytes + i10);
        int i11 = this.len_s_bytes;
        int i12 = this.len_seedSE_bytes;
        byte[] copyOfRange3 = Arrays.copyOfRange(bArr5, i11 + i12, i11 + i12 + 16);
        byte[] bArr6 = new byte[16];
        this.digest.update(copyOfRange3, 0, copyOfRange3.length);
        this.digest.doFinal(bArr6, 0, 16);
        short[] genMatrix = this.gen.genMatrix(bArr6);
        int i13 = this.f45128n * 2 * 8 * 2;
        byte[] bArr7 = new byte[i13];
        this.digest.update((byte) 95);
        this.digest.update(copyOfRange2, 0, copyOfRange2.length);
        this.digest.doFinal(bArr7, 0, i13);
        int i14 = this.f45128n * 2 * 8;
        short[] sArr = new short[i14];
        for (int i15 = 0; i15 < i14; i15++) {
            sArr[i15] = Pack.littleEndianToShort(bArr7, i15 * 2);
        }
        short[] sample_matrix = sample_matrix(sArr, 0, 8, this.f45128n);
        short[] matrix_transpose = matrix_transpose(sample_matrix, 8, this.f45128n);
        int i16 = this.f45128n;
        short[] sample_matrix2 = sample_matrix(sArr, i16 * 8, i16, 8);
        int i17 = this.f45128n;
        System.arraycopy(Arrays.concatenate(bArr6, pack(matrix_add(matrix_mul(genMatrix, i17, i17, matrix_transpose, i17, 8), sample_matrix2, this.f45128n, 8))), 0, bArr3, 0, this.len_pk_bytes);
        int i18 = this.len_pkh_bytes;
        byte[] bArr8 = new byte[i18];
        this.digest.update(bArr3, 0, bArr3.length);
        this.digest.doFinal(bArr8, 0, i18);
        System.arraycopy(Arrays.concatenate(copyOfRange, bArr3), 0, bArr4, 0, this.len_s_bytes + this.len_pk_bytes);
        for (int i19 = 0; i19 < 8; i19++) {
            int i20 = 0;
            while (true) {
                int i21 = this.f45128n;
                if (i20 >= i21) {
                    break;
                }
                System.arraycopy(Pack.shortToLittleEndian(sample_matrix[(i21 * i19) + i20]), 0, bArr4, this.len_s_bytes + this.len_pk_bytes + (this.f45128n * i19 * 2) + (i20 * 2), 2);
                i20++;
            }
        }
        int i22 = this.len_sk_bytes;
        int i23 = this.len_pkh_bytes;
        System.arraycopy(bArr8, 0, bArr4, i22 - i23, i23);
    }
}
