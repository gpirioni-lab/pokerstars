package org.bouncycastle.pqc.crypto.saber;

import java.lang.reflect.Array;
import java.security.SecureRandom;
import org.bouncycastle.crypto.digests.SHA3Digest;
import org.bouncycastle.crypto.digests.SHAKEDigest;
import org.bouncycastle.util.Arrays;

class SABEREngine {
    public static final int SABER_EP = 10;
    public static final int SABER_EQ = 13;
    private static final int SABER_HASHBYTES = 32;
    private static final int SABER_KEYBYTES = 32;
    public static final int SABER_N = 256;
    private static final int SABER_NOISE_SEEDBYTES = 32;
    private static final int SABER_SEEDBYTES = 32;
    private final int SABER_BYTES_CCA_DEC;
    private final int SABER_ET;
    private final int SABER_INDCPA_PUBLICKEYBYTES;
    private final int SABER_INDCPA_SECRETKEYBYTES;
    private final int SABER_L;
    private final int SABER_MU;
    private final int SABER_POLYBYTES;
    private final int SABER_POLYCOINBYTES;
    private final int SABER_POLYCOMPRESSEDBYTES;
    private final int SABER_POLYVECBYTES;
    private final int SABER_POLYVECCOMPRESSEDBYTES;
    private final int SABER_PUBLICKEYBYTES;
    private final int SABER_SCALEBYTES_KEM;
    private final int SABER_SECRETKEYBYTES;
    private final int defaultKeySize;

    /* renamed from: h1  reason: collision with root package name */
    private final int f45205h1;

    /* renamed from: h2  reason: collision with root package name */
    private final int f45206h2;
    private final Poly poly;
    private final Utils utils;

    public SABEREngine(int i10, int i11) {
        this.defaultKeySize = i11;
        this.SABER_L = i10;
        int i12 = 3;
        if (i10 == 2) {
            this.SABER_MU = 10;
        } else if (i10 == 3) {
            this.SABER_MU = 8;
            this.SABER_ET = 4;
            this.SABER_POLYCOINBYTES = (this.SABER_MU * 256) / 8;
            this.SABER_POLYBYTES = 416;
            int i13 = i10 * 416;
            this.SABER_POLYVECBYTES = i13;
            this.SABER_POLYCOMPRESSEDBYTES = 320;
            int i14 = i10 * 320;
            this.SABER_POLYVECCOMPRESSEDBYTES = i14;
            int i15 = this.SABER_ET;
            int i16 = (i15 * 256) / 8;
            this.SABER_SCALEBYTES_KEM = i16;
            int i17 = i14 + 32;
            this.SABER_INDCPA_PUBLICKEYBYTES = i17;
            this.SABER_INDCPA_SECRETKEYBYTES = i13;
            this.SABER_PUBLICKEYBYTES = i17;
            this.SABER_SECRETKEYBYTES = i13 + i17 + 32 + 32;
            this.SABER_BYTES_CCA_DEC = i14 + i16;
            this.f45205h1 = 4;
            this.f45206h2 = (256 - (1 << ((10 - i15) - 1))) + 4;
            this.utils = new Utils(this);
            this.poly = new Poly(this);
        } else {
            i12 = 6;
            this.SABER_MU = 6;
        }
        this.SABER_ET = i12;
        this.SABER_POLYCOINBYTES = (this.SABER_MU * 256) / 8;
        this.SABER_POLYBYTES = 416;
        int i132 = i10 * 416;
        this.SABER_POLYVECBYTES = i132;
        this.SABER_POLYCOMPRESSEDBYTES = 320;
        int i142 = i10 * 320;
        this.SABER_POLYVECCOMPRESSEDBYTES = i142;
        int i152 = this.SABER_ET;
        int i162 = (i152 * 256) / 8;
        this.SABER_SCALEBYTES_KEM = i162;
        int i172 = i142 + 32;
        this.SABER_INDCPA_PUBLICKEYBYTES = i172;
        this.SABER_INDCPA_SECRETKEYBYTES = i132;
        this.SABER_PUBLICKEYBYTES = i172;
        this.SABER_SECRETKEYBYTES = i132 + i172 + 32 + 32;
        this.SABER_BYTES_CCA_DEC = i142 + i162;
        this.f45205h1 = 4;
        this.f45206h2 = (256 - (1 << ((10 - i152) - 1))) + 4;
        this.utils = new Utils(this);
        this.poly = new Poly(this);
    }

    static void cmov(byte[] bArr, byte[] bArr2, int i10, int i11, byte b10) {
        byte b11 = (byte) (-b10);
        for (int i12 = 0; i12 < i11; i12++) {
            byte b12 = bArr[i12];
            bArr[i12] = (byte) (b12 ^ ((bArr2[i12 + i10] ^ b12) & b11));
        }
    }

    private void indcpa_kem_dec(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        int i10 = this.SABER_L;
        int[] iArr = new int[2];
        iArr[1] = 256;
        iArr[0] = i10;
        short[][] sArr = (short[][]) Array.newInstance(Short.TYPE, iArr);
        int i11 = this.SABER_L;
        int[] iArr2 = new int[2];
        iArr2[1] = 256;
        iArr2[0] = i11;
        short[][] sArr2 = (short[][]) Array.newInstance(Short.TYPE, iArr2);
        short[] sArr3 = new short[256];
        short[] sArr4 = new short[256];
        this.utils.BS2POLVECq(bArr, 0, sArr);
        this.utils.BS2POLVECp(bArr2, sArr2);
        this.poly.InnerProd(sArr2, sArr, sArr3);
        this.utils.BS2POLT(bArr2, this.SABER_POLYVECCOMPRESSEDBYTES, sArr4);
        for (int i12 = 0; i12 < 256; i12++) {
            sArr3[i12] = (short) ((((sArr3[i12] + this.f45206h2) - (sArr4[i12] << (10 - this.SABER_ET))) & 65535) >> 9);
        }
        this.utils.POLmsg2BS(bArr3, sArr3);
    }

    private void indcpa_kem_enc(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) {
        byte[] bArr5 = bArr3;
        byte[] bArr6 = bArr4;
        int i10 = this.SABER_L;
        int[] iArr = new int[3];
        iArr[2] = 256;
        iArr[1] = i10;
        iArr[0] = i10;
        short[][][] sArr = (short[][][]) Array.newInstance(Short.TYPE, iArr);
        int i11 = this.SABER_L;
        int[] iArr2 = new int[2];
        iArr2[1] = 256;
        iArr2[0] = i11;
        short[][] sArr2 = (short[][]) Array.newInstance(Short.TYPE, iArr2);
        int i12 = this.SABER_L;
        int[] iArr3 = new int[2];
        iArr3[1] = 256;
        iArr3[0] = i12;
        short[][] sArr3 = (short[][]) Array.newInstance(Short.TYPE, iArr3);
        int i13 = this.SABER_L;
        int[] iArr4 = new int[2];
        iArr4[1] = 256;
        iArr4[0] = i13;
        short[][] sArr4 = (short[][]) Array.newInstance(Short.TYPE, iArr4);
        short[] sArr5 = new short[256];
        short[] sArr6 = new short[256];
        this.poly.GenMatrix(sArr, Arrays.copyOfRange(bArr5, this.SABER_POLYVECCOMPRESSEDBYTES, bArr5.length));
        this.poly.GenSecret(sArr2, bArr2);
        this.poly.MatrixVectorMul(sArr, sArr2, sArr3, 0);
        for (int i14 = 0; i14 < this.SABER_L; i14++) {
            for (int i15 = 0; i15 < 256; i15++) {
                short[] sArr7 = sArr3[i14];
                sArr7[i15] = (short) (((sArr7[i15] + this.f45205h1) & 65535) >>> 3);
            }
        }
        this.utils.POLVECp2BS(bArr6, sArr3);
        this.utils.BS2POLVECp(bArr5, sArr4);
        this.poly.InnerProd(sArr4, sArr2, sArr6);
        this.utils.BS2POLmsg(bArr, sArr5);
        for (int i16 = 0; i16 < 256; i16++) {
            sArr6[i16] = (short) ((((sArr6[i16] - (sArr5[i16] << 9)) + this.f45205h1) & 65535) >>> (10 - this.SABER_ET));
        }
        this.utils.POLT2BS(bArr6, this.SABER_POLYVECCOMPRESSEDBYTES, sArr6);
    }

    private void indcpa_kem_keypair(byte[] bArr, byte[] bArr2, SecureRandom secureRandom) {
        int i10 = this.SABER_L;
        int[] iArr = new int[3];
        iArr[2] = 256;
        iArr[1] = i10;
        iArr[0] = i10;
        short[][][] sArr = (short[][][]) Array.newInstance(Short.TYPE, iArr);
        int i11 = this.SABER_L;
        int[] iArr2 = new int[2];
        iArr2[1] = 256;
        iArr2[0] = i11;
        short[][] sArr2 = (short[][]) Array.newInstance(Short.TYPE, iArr2);
        int i12 = this.SABER_L;
        int[] iArr3 = new int[2];
        iArr3[1] = 256;
        iArr3[0] = i12;
        short[][] sArr3 = (short[][]) Array.newInstance(Short.TYPE, iArr3);
        byte[] bArr3 = new byte[32];
        byte[] bArr4 = new byte[32];
        secureRandom.nextBytes(bArr3);
        SHAKEDigest sHAKEDigest = new SHAKEDigest(128);
        sHAKEDigest.update(bArr3, 0, 32);
        sHAKEDigest.doFinal(bArr3, 0, 32);
        secureRandom.nextBytes(bArr4);
        this.poly.GenMatrix(sArr, bArr3);
        this.poly.GenSecret(sArr2, bArr4);
        this.poly.MatrixVectorMul(sArr, sArr2, sArr3, 1);
        for (int i13 = 0; i13 < this.SABER_L; i13++) {
            for (int i14 = 0; i14 < 256; i14++) {
                short[] sArr4 = sArr3[i13];
                sArr4[i14] = (short) (((sArr4[i14] + this.f45205h1) & 65535) >>> 3);
            }
        }
        this.utils.POLVECq2BS(bArr2, sArr2);
        this.utils.POLVECp2BS(bArr, sArr3);
        System.arraycopy(bArr3, 0, bArr, this.SABER_POLYVECCOMPRESSEDBYTES, 32);
    }

    static int verify(byte[] bArr, byte[] bArr2, int i10) {
        long j10 = 0;
        for (int i11 = 0; i11 < i10; i11++) {
            j10 |= (long) (bArr[i11] ^ bArr2[i11]);
        }
        return (int) ((-j10) >>> 63);
    }

    public int crypto_kem_dec(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        byte[] bArr4 = new byte[this.SABER_BYTES_CCA_DEC];
        byte[] bArr5 = new byte[64];
        byte[] bArr6 = new byte[64];
        byte[] copyOfRange = Arrays.copyOfRange(bArr3, this.SABER_INDCPA_SECRETKEYBYTES, bArr3.length);
        indcpa_kem_dec(bArr3, bArr2, bArr5);
        for (int i10 = 0; i10 < 32; i10++) {
            bArr5[i10 + 32] = bArr3[(this.SABER_SECRETKEYBYTES - 64) + i10];
        }
        SHA3Digest sHA3Digest = new SHA3Digest(256);
        SHA3Digest sHA3Digest2 = new SHA3Digest(512);
        sHA3Digest2.update(bArr5, 0, 64);
        sHA3Digest2.doFinal(bArr6, 0);
        indcpa_kem_enc(bArr5, Arrays.copyOfRange(bArr6, 32, 64), copyOfRange, bArr4);
        int verify = verify(bArr2, bArr4, this.SABER_BYTES_CCA_DEC);
        sHA3Digest.update(bArr2, 0, this.SABER_BYTES_CCA_DEC);
        sHA3Digest.doFinal(bArr6, 32);
        cmov(bArr6, bArr3, this.SABER_SECRETKEYBYTES - 32, 32, (byte) verify);
        byte[] bArr7 = new byte[32];
        sHA3Digest.update(bArr6, 0, 64);
        sHA3Digest.doFinal(bArr7, 0);
        System.arraycopy(bArr7, 0, bArr, 0, this.defaultKeySize / 8);
        return 0;
    }

    public int crypto_kem_enc(byte[] bArr, byte[] bArr2, byte[] bArr3, SecureRandom secureRandom) {
        byte[] bArr4 = new byte[64];
        byte[] bArr5 = new byte[64];
        byte[] bArr6 = new byte[32];
        secureRandom.nextBytes(bArr6);
        SHA3Digest sHA3Digest = new SHA3Digest(256);
        SHA3Digest sHA3Digest2 = new SHA3Digest(512);
        sHA3Digest.update(bArr6, 0, 32);
        sHA3Digest.doFinal(bArr6, 0);
        System.arraycopy(bArr6, 0, bArr5, 0, 32);
        sHA3Digest.update(bArr3, 0, this.SABER_INDCPA_PUBLICKEYBYTES);
        sHA3Digest.doFinal(bArr5, 32);
        sHA3Digest2.update(bArr5, 0, 64);
        sHA3Digest2.doFinal(bArr4, 0);
        indcpa_kem_enc(bArr5, Arrays.copyOfRange(bArr4, 32, 64), bArr3, bArr);
        sHA3Digest.update(bArr, 0, this.SABER_BYTES_CCA_DEC);
        sHA3Digest.doFinal(bArr4, 32);
        byte[] bArr7 = new byte[32];
        sHA3Digest.update(bArr4, 0, 64);
        sHA3Digest.doFinal(bArr7, 0);
        System.arraycopy(bArr7, 0, bArr2, 0, this.defaultKeySize / 8);
        return 0;
    }

    public int crypto_kem_keypair(byte[] bArr, byte[] bArr2, SecureRandom secureRandom) {
        indcpa_kem_keypair(bArr, bArr2, secureRandom);
        for (int i10 = 0; i10 < this.SABER_INDCPA_PUBLICKEYBYTES; i10++) {
            bArr2[this.SABER_INDCPA_SECRETKEYBYTES + i10] = bArr[i10];
        }
        SHA3Digest sHA3Digest = new SHA3Digest(256);
        sHA3Digest.update(bArr, 0, this.SABER_INDCPA_PUBLICKEYBYTES);
        sHA3Digest.doFinal(bArr2, this.SABER_SECRETKEYBYTES - 64);
        byte[] bArr3 = new byte[32];
        secureRandom.nextBytes(bArr3);
        System.arraycopy(bArr3, 0, bArr2, this.SABER_SECRETKEYBYTES - 32, 32);
        return 0;
    }

    public int getCipherTextSize() {
        return this.SABER_BYTES_CCA_DEC;
    }

    public int getPrivateKeySize() {
        return this.SABER_SECRETKEYBYTES;
    }

    public int getPublicKeySize() {
        return this.SABER_PUBLICKEYBYTES;
    }

    public int getSABER_EP() {
        return 10;
    }

    public int getSABER_ET() {
        return this.SABER_ET;
    }

    public int getSABER_KEYBYTES() {
        return 32;
    }

    public int getSABER_L() {
        return this.SABER_L;
    }

    public int getSABER_MU() {
        return this.SABER_MU;
    }

    public int getSABER_N() {
        return 256;
    }

    public int getSABER_NOISE_SEEDBYTES() {
        return 32;
    }

    public int getSABER_POLYBYTES() {
        return this.SABER_POLYBYTES;
    }

    public int getSABER_POLYCOINBYTES() {
        return this.SABER_POLYCOINBYTES;
    }

    public int getSABER_POLYVECBYTES() {
        return this.SABER_POLYVECBYTES;
    }

    public int getSABER_SEEDBYTES() {
        return 32;
    }

    public int getSessionKeySize() {
        return this.defaultKeySize / 8;
    }

    public Utils getUtils() {
        return this.utils;
    }
}
