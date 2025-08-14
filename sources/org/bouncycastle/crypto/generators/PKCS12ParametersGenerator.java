package org.bouncycastle.crypto.generators;

import com.google.common.primitives.UnsignedBytes;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.ExtendedDigest;
import org.bouncycastle.crypto.PBEParametersGenerator;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.crypto.params.ParametersWithIV;

public class PKCS12ParametersGenerator extends PBEParametersGenerator {
    public static final int IV_MATERIAL = 2;
    public static final int KEY_MATERIAL = 1;
    public static final int MAC_MATERIAL = 3;
    private Digest digest;

    /* renamed from: u  reason: collision with root package name */
    private int f44830u;

    /* renamed from: v  reason: collision with root package name */
    private int f44831v;

    public PKCS12ParametersGenerator(Digest digest2) {
        this.digest = digest2;
        if (digest2 instanceof ExtendedDigest) {
            this.f44830u = digest2.getDigestSize();
            this.f44831v = ((ExtendedDigest) digest2).getByteLength();
            return;
        }
        throw new IllegalArgumentException("Digest " + digest2.getAlgorithmName() + " unsupported");
    }

    private void adjust(byte[] bArr, int i10, byte[] bArr2) {
        int i11 = (bArr2[bArr2.length - 1] & UnsignedBytes.MAX_VALUE) + (bArr[(bArr2.length + i10) - 1] & UnsignedBytes.MAX_VALUE) + 1;
        bArr[(bArr2.length + i10) - 1] = (byte) i11;
        int i12 = i11 >>> 8;
        for (int length = bArr2.length - 2; length >= 0; length--) {
            int i13 = i10 + length;
            int i14 = i12 + (bArr2[length] & UnsignedBytes.MAX_VALUE) + (bArr[i13] & UnsignedBytes.MAX_VALUE);
            bArr[i13] = (byte) i14;
            i12 = i14 >>> 8;
        }
    }

    private byte[] generateDerivedKey(int i10, int i11) {
        byte[] bArr;
        byte[] bArr2;
        int i12 = i11;
        int i13 = this.f44831v;
        byte[] bArr3 = new byte[i13];
        byte[] bArr4 = new byte[i12];
        int i14 = 0;
        for (int i15 = 0; i15 != i13; i15++) {
            bArr3[i15] = (byte) i10;
        }
        byte[] bArr5 = this.salt;
        if (bArr5 == null || bArr5.length == 0) {
            bArr = new byte[0];
        } else {
            int i16 = this.f44831v;
            int length = i16 * (((bArr5.length + i16) - 1) / i16);
            bArr = new byte[length];
            for (int i17 = 0; i17 != length; i17++) {
                byte[] bArr6 = this.salt;
                bArr[i17] = bArr6[i17 % bArr6.length];
            }
        }
        byte[] bArr7 = this.password;
        if (bArr7 == null || bArr7.length == 0) {
            bArr2 = new byte[0];
        } else {
            int i18 = this.f44831v;
            int length2 = i18 * (((bArr7.length + i18) - 1) / i18);
            bArr2 = new byte[length2];
            for (int i19 = 0; i19 != length2; i19++) {
                byte[] bArr8 = this.password;
                bArr2[i19] = bArr8[i19 % bArr8.length];
            }
        }
        int length3 = bArr.length + bArr2.length;
        byte[] bArr9 = new byte[length3];
        System.arraycopy(bArr, 0, bArr9, 0, bArr.length);
        System.arraycopy(bArr2, 0, bArr9, bArr.length, bArr2.length);
        int i20 = this.f44831v;
        byte[] bArr10 = new byte[i20];
        int i21 = this.f44830u;
        int i22 = ((i12 + i21) - 1) / i21;
        byte[] bArr11 = new byte[i21];
        int i23 = 1;
        while (i23 <= i22) {
            this.digest.update(bArr3, i14, i13);
            this.digest.update(bArr9, i14, length3);
            this.digest.doFinal(bArr11, i14);
            for (int i24 = 1; i24 < this.iterationCount; i24++) {
                this.digest.update(bArr11, i14, i21);
                this.digest.doFinal(bArr11, i14);
            }
            for (int i25 = 0; i25 != i20; i25++) {
                bArr10[i25] = bArr11[i25 % i21];
            }
            int i26 = 0;
            while (true) {
                int i27 = this.f44831v;
                if (i26 == length3 / i27) {
                    break;
                }
                adjust(bArr9, i27 * i26, bArr10);
                i26++;
            }
            if (i23 == i22) {
                int i28 = i23 - 1;
                int i29 = this.f44830u;
                System.arraycopy(bArr11, 0, bArr4, i28 * i29, i12 - (i28 * i29));
            } else {
                System.arraycopy(bArr11, 0, bArr4, (i23 - 1) * this.f44830u, i21);
            }
            i23++;
            i14 = 0;
        }
        return bArr4;
    }

    public CipherParameters generateDerivedMacParameters(int i10) {
        int i11 = i10 / 8;
        return new KeyParameter(generateDerivedKey(3, i11), 0, i11);
    }

    public CipherParameters generateDerivedParameters(int i10) {
        int i11 = i10 / 8;
        return new KeyParameter(generateDerivedKey(1, i11), 0, i11);
    }

    public CipherParameters generateDerivedParameters(int i10, int i11) {
        int i12 = i10 / 8;
        int i13 = i11 / 8;
        byte[] generateDerivedKey = generateDerivedKey(1, i12);
        return new ParametersWithIV(new KeyParameter(generateDerivedKey, 0, i12), generateDerivedKey(2, i13), 0, i13);
    }
}
