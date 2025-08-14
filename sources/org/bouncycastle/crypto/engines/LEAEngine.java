package org.bouncycastle.crypto.engines;

import java.lang.reflect.Array;
import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.OutputLengthException;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.util.Pack;

public class LEAEngine implements BlockCipher {
    private static final int BASEROUNDS = 16;
    private static final int BLOCKSIZE = 16;
    private static final int[] DELTA = {-1007687205, 1147300610, 2044886154, 2027892972, 1902027934, -947529206, -531697110, -440137385};
    private static final int KEY0 = 0;
    private static final int KEY1 = 1;
    private static final int KEY2 = 2;
    private static final int KEY3 = 3;
    private static final int KEY4 = 4;
    private static final int KEY5 = 5;
    private static final int MASK128 = 3;
    private static final int MASK256 = 7;
    private static final int NUMWORDS = 4;
    private static final int NUMWORDS128 = 4;
    private static final int NUMWORDS192 = 6;
    private static final int NUMWORDS256 = 8;
    private static final int ROT1 = 1;
    private static final int ROT11 = 11;
    private static final int ROT13 = 13;
    private static final int ROT17 = 17;
    private static final int ROT3 = 3;
    private static final int ROT5 = 5;
    private static final int ROT6 = 6;
    private static final int ROT9 = 9;
    private boolean forEncryption;
    private final int[] theBlock = new int[4];
    private int[][] theRoundKeys;
    private int theRounds;

    private static int bufLength(byte[] bArr) {
        if (bArr == null) {
            return 0;
        }
        return bArr.length;
    }

    private static void checkBuffer(byte[] bArr, int i10, boolean z10) {
        int bufLength = bufLength(bArr);
        int i11 = i10 + 16;
        if ((i10 < 0 || i11 < 0) || i11 > bufLength) {
            throw (z10 ? new OutputLengthException("Output buffer too short.") : new DataLengthException("Input buffer too short."));
        }
    }

    private int decryptBlock(byte[] bArr, int i10, byte[] bArr2, int i11) {
        Pack.littleEndianToInt(bArr, i10, this.theBlock, 0, 4);
        for (int i12 = this.theRounds - 1; i12 >= 0; i12--) {
            decryptRound(i12);
        }
        Pack.intToLittleEndian(this.theBlock, bArr2, i11);
        return 16;
    }

    private void decryptRound(int i10) {
        int[] iArr = this.theRoundKeys[i10];
        int i11 = i10 % 4;
        int rightIndex = rightIndex(i11);
        int[] iArr2 = this.theBlock;
        iArr2[rightIndex] = iArr[1] ^ (ror32(iArr2[rightIndex], 9) - (this.theBlock[i11] ^ iArr[0]));
        int rightIndex2 = rightIndex(rightIndex);
        int[] iArr3 = this.theBlock;
        iArr3[rightIndex2] = (rol32(iArr3[rightIndex2], 5) - (this.theBlock[rightIndex] ^ iArr[2])) ^ iArr[3];
        int rightIndex3 = rightIndex(rightIndex2);
        int[] iArr4 = this.theBlock;
        iArr4[rightIndex3] = iArr[5] ^ (rol32(iArr4[rightIndex3], 3) - (this.theBlock[rightIndex2] ^ iArr[4]));
    }

    private int encryptBlock(byte[] bArr, int i10, byte[] bArr2, int i11) {
        Pack.littleEndianToInt(bArr, i10, this.theBlock, 0, 4);
        for (int i12 = 0; i12 < this.theRounds; i12++) {
            encryptRound(i12);
        }
        Pack.intToLittleEndian(this.theBlock, bArr2, i11);
        return 16;
    }

    private void encryptRound(int i10) {
        int[] iArr = this.theRoundKeys[i10];
        int i11 = (i10 + 3) % 4;
        int leftIndex = leftIndex(i11);
        int[] iArr2 = this.theBlock;
        iArr2[i11] = ror32((iArr[4] ^ iArr2[leftIndex]) + (iArr2[i11] ^ iArr[5]), 3);
        int leftIndex2 = leftIndex(leftIndex);
        int[] iArr3 = this.theBlock;
        iArr3[leftIndex] = ror32((iArr3[leftIndex2] ^ iArr[2]) + (iArr[3] ^ iArr3[leftIndex]), 5);
        int leftIndex3 = leftIndex(leftIndex2);
        int[] iArr4 = this.theBlock;
        iArr4[leftIndex2] = rol32((iArr4[leftIndex3] ^ iArr[0]) + (iArr[1] ^ iArr4[leftIndex2]), 9);
    }

    private void generate128RoundKeys(int[] iArr) {
        for (int i10 = 0; i10 < this.theRounds; i10++) {
            int rol32 = rol32(DELTA[i10 & 3], i10);
            iArr[0] = rol32(iArr[0] + rol32, 1);
            iArr[1] = rol32(iArr[1] + rol32(rol32, 1), 3);
            iArr[2] = rol32(iArr[2] + rol32(rol32, 2), 6);
            iArr[3] = rol32(iArr[3] + rol32(rol32, 3), 11);
            int[] iArr2 = this.theRoundKeys[i10];
            iArr2[0] = iArr[0];
            iArr2[1] = iArr[1];
            iArr2[2] = iArr[2];
            int i11 = iArr[1];
            iArr2[3] = i11;
            iArr2[4] = iArr[3];
            iArr2[5] = i11;
        }
    }

    private void generate192RoundKeys(int[] iArr) {
        for (int i10 = 0; i10 < this.theRounds; i10++) {
            int rol32 = rol32(DELTA[i10 % 6], i10);
            iArr[0] = rol32(iArr[0] + rol32(rol32, 0), 1);
            iArr[1] = rol32(iArr[1] + rol32(rol32, 1), 3);
            iArr[2] = rol32(iArr[2] + rol32(rol32, 2), 6);
            iArr[3] = rol32(iArr[3] + rol32(rol32, 3), 11);
            iArr[4] = rol32(iArr[4] + rol32(rol32, 4), 13);
            iArr[5] = rol32(iArr[5] + rol32(rol32, 5), 17);
            System.arraycopy(iArr, 0, this.theRoundKeys[i10], 0, 6);
        }
    }

    private void generate256RoundKeys(int[] iArr) {
        int i10 = 0;
        for (int i11 = 0; i11 < this.theRounds; i11++) {
            int rol32 = rol32(DELTA[i11 & 7], i11);
            int[] iArr2 = this.theRoundKeys[i11];
            int i12 = i10 & 7;
            int rol322 = rol32(iArr[i12] + rol32, 1);
            iArr2[0] = rol322;
            int i13 = i10 + 1;
            iArr[i12] = rol322;
            int i14 = i13 & 7;
            int rol323 = rol32(iArr[i14] + rol32(rol32, 1), 3);
            iArr2[1] = rol323;
            int i15 = i13 + 1;
            iArr[i14] = rol323;
            int i16 = i15 & 7;
            int rol324 = rol32(iArr[i16] + rol32(rol32, 2), 6);
            iArr2[2] = rol324;
            int i17 = i15 + 1;
            iArr[i16] = rol324;
            int i18 = i17 & 7;
            int rol325 = rol32(iArr[i18] + rol32(rol32, 3), 11);
            iArr2[3] = rol325;
            int i19 = i17 + 1;
            iArr[i18] = rol325;
            int i20 = i19 & 7;
            int rol326 = rol32(iArr[i20] + rol32(rol32, 4), 13);
            iArr2[4] = rol326;
            int i21 = i19 + 1;
            iArr[i20] = rol326;
            int i22 = i21 & 7;
            int rol327 = rol32(iArr[i22] + rol32(rol32, 5), 17);
            iArr2[5] = rol327;
            i10 = i21 + 1;
            iArr[i22] = rol327;
        }
    }

    private void generateRoundKeys(byte[] bArr) {
        int length = (bArr.length >> 1) + 16;
        this.theRounds = length;
        int[] iArr = new int[2];
        iArr[1] = 6;
        iArr[0] = length;
        this.theRoundKeys = (int[][]) Array.newInstance(Integer.TYPE, iArr);
        int length2 = bArr.length / 4;
        int[] iArr2 = new int[length2];
        Pack.littleEndianToInt(bArr, 0, iArr2, 0, length2);
        if (length2 == 4) {
            generate128RoundKeys(iArr2);
        } else if (length2 != 6) {
            generate256RoundKeys(iArr2);
        } else {
            generate192RoundKeys(iArr2);
        }
    }

    private static int leftIndex(int i10) {
        if (i10 == 0) {
            return 3;
        }
        return i10 - 1;
    }

    private static int rightIndex(int i10) {
        if (i10 == 3) {
            return 0;
        }
        return i10 + 1;
    }

    private static int rol32(int i10, int i11) {
        return (i10 >>> (32 - i11)) | (i10 << i11);
    }

    private static int ror32(int i10, int i11) {
        return (i10 << (32 - i11)) | (i10 >>> i11);
    }

    public String getAlgorithmName() {
        return "LEA";
    }

    public int getBlockSize() {
        return 16;
    }

    public void init(boolean z10, CipherParameters cipherParameters) {
        if (cipherParameters instanceof KeyParameter) {
            byte[] key = ((KeyParameter) cipherParameters).getKey();
            int length = key.length;
            if ((length << 1) % 16 != 0 || length < 16 || length > 32) {
                throw new IllegalArgumentException("KeyBitSize must be 128, 192 or 256");
            }
            this.forEncryption = z10;
            generateRoundKeys(key);
            return;
        }
        throw new IllegalArgumentException("Invalid parameter passed to LEA init - " + cipherParameters.getClass().getName());
    }

    public int processBlock(byte[] bArr, int i10, byte[] bArr2, int i11) {
        checkBuffer(bArr, i10, false);
        checkBuffer(bArr2, i11, true);
        return this.forEncryption ? encryptBlock(bArr, i10, bArr2, i11) : decryptBlock(bArr, i10, bArr2, i11);
    }

    public void reset() {
    }
}
