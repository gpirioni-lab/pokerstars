package org.bouncycastle.pqc.crypto.frodo;

import org.bouncycastle.crypto.BufferedBlockCipher;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.digests.SHAKEDigest;
import org.bouncycastle.crypto.engines.AESEngine;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.util.Arrays;
import org.bouncycastle.util.Exceptions;
import org.bouncycastle.util.Pack;

abstract class FrodoMatrixGenerator {

    /* renamed from: n  reason: collision with root package name */
    int f45131n;

    /* renamed from: q  reason: collision with root package name */
    int f45132q;

    static class Aes128MatrixGenerator extends FrodoMatrixGenerator {
        BufferedBlockCipher cipher = new BufferedBlockCipher(new AESEngine());

        public Aes128MatrixGenerator(int i10, int i11) {
            super(i10, i11);
        }

        /* access modifiers changed from: package-private */
        public void aes128(byte[] bArr, byte[] bArr2, byte[] bArr3) {
            try {
                this.cipher.init(true, new KeyParameter(bArr2));
                this.cipher.doFinal(bArr, this.cipher.processBytes(bArr3, 0, bArr3.length, bArr, 0));
            } catch (InvalidCipherTextException e10) {
                throw Exceptions.illegalStateException(e10.toString(), e10);
            }
        }

        /* access modifiers changed from: package-private */
        public short[] genMatrix(byte[] bArr) {
            int i10 = this.f45131n;
            short[] sArr = new short[(i10 * i10)];
            byte[] bArr2 = new byte[16];
            byte[] bArr3 = new byte[16];
            for (int i11 = 0; i11 < this.f45131n; i11++) {
                for (int i12 = 0; i12 < this.f45131n; i12 += 8) {
                    System.arraycopy(Pack.shortToLittleEndian((short) (i11 & 65535)), 0, bArr2, 0, 2);
                    System.arraycopy(Pack.shortToLittleEndian((short) (65535 & i12)), 0, bArr2, 2, 2);
                    aes128(bArr3, bArr, bArr2);
                    for (int i13 = 0; i13 < 8; i13++) {
                        sArr[(this.f45131n * i11) + i12 + i13] = (short) (Pack.littleEndianToShort(bArr3, i13 * 2) % this.f45132q);
                    }
                }
            }
            return sArr;
        }
    }

    static class Shake128MatrixGenerator extends FrodoMatrixGenerator {
        public Shake128MatrixGenerator(int i10, int i11) {
            super(i10, i11);
        }

        /* access modifiers changed from: package-private */
        public short[] genMatrix(byte[] bArr) {
            int i10 = this.f45131n;
            short[] sArr = new short[(i10 * i10)];
            int i11 = (i10 * 16) / 8;
            byte[] bArr2 = new byte[i11];
            for (short s10 = 0; s10 < this.f45131n; s10 = (short) (s10 + 1)) {
                byte[] concatenate = Arrays.concatenate(Pack.shortToLittleEndian(s10), bArr);
                SHAKEDigest sHAKEDigest = new SHAKEDigest(128);
                sHAKEDigest.update(concatenate, 0, concatenate.length);
                sHAKEDigest.doFinal(bArr2, 0, i11);
                short s11 = 0;
                while (true) {
                    int i12 = this.f45131n;
                    if (s11 >= i12) {
                        break;
                    }
                    sArr[(i12 * s10) + s11] = (short) (Pack.littleEndianToShort(bArr2, s11 * 2) % this.f45132q);
                    s11 = (short) (s11 + 1);
                }
            }
            return sArr;
        }
    }

    public FrodoMatrixGenerator(int i10, int i11) {
        this.f45131n = i10;
        this.f45132q = i11;
    }

    /* access modifiers changed from: package-private */
    public abstract short[] genMatrix(byte[] bArr);
}
