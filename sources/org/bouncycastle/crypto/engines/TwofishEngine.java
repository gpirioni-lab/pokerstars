package org.bouncycastle.crypto.engines;

import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.google.common.primitives.UnsignedBytes;
import com.plaid.internal.f;
import net.sf.scuba.smartcards.ISO7816;
import net.sf.scuba.smartcards.ISOFileInfo;
import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.OutputLengthException;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.crypto.signers.PSSSigner;
import org.bouncycastle.util.Integers;
import org.bouncycastle.util.Pack;
import org.jmrtd.lds.CVCAFile;

public final class TwofishEngine implements BlockCipher {
    private static final int BLOCK_SIZE = 16;
    private static final int GF256_FDBK = 361;
    private static final int GF256_FDBK_2 = 180;
    private static final int GF256_FDBK_4 = 90;
    private static final int INPUT_WHITEN = 0;
    private static final int MAX_KEY_BITS = 256;
    private static final int MAX_ROUNDS = 16;
    private static final int OUTPUT_WHITEN = 4;
    private static final byte[][] P = {new byte[]{-87, 103, ISO7816.INS_READ_RECORD2, -24, 4, -3, -93, 118, -102, -110, Byte.MIN_VALUE, 120, ISO7816.INS_DELETE_FILE, -35, -47, 56, 13, -58, 53, -104, Ascii.CAN, -9, -20, 108, 67, 117, 55, 38, -6, 19, -108, 72, -14, ISO7816.INS_WRITE_BINARY, ISOFileInfo.SECURITY_ATTR_EXP, ISO7816.INS_DECREASE, -124, 84, -33, 35, Ascii.EM, 91, 61, 89, -13, -82, -94, -126, 99, 1, ISOFileInfo.FILE_IDENTIFIER, 46, -39, 81, -101, 124, -90, -21, ISOFileInfo.A5, -66, Ascii.SYN, 12, -29, 97, ISO7816.INS_GET_RESPONSE, ISOFileInfo.SECURITY_ATTR_COMPACT, 58, -11, 115, ISO7816.INS_UNBLOCK_CHV, 37, 11, -69, 78, -119, 107, 83, 106, ISO7816.INS_READ_BINARY_STAMPED, -15, -31, -26, -67, 69, ISO7816.INS_APPEND_RECORD, -12, ISO7816.INS_READ_RECORD_STAMPED, 102, -52, -107, 3, 86, -44, 28, 30, -41, -5, -61, ISOFileInfo.CHANNEL_SECURITY, -75, -23, -49, -65, -70, -22, 119, 57, -81, 51, -55, ISOFileInfo.FCP_BYTE, 113, ISOFileInfo.DATA_BYTES2, 121, 9, -83, ISO7816.INS_CHANGE_CHV, -51, -7, ISO7816.INS_LOAD_KEY_FILE, -27, -59, -71, 77, ISO7816.INS_REHABILITATE_CHV, 8, -122, -25, ISOFileInfo.A1, 29, -86, -19, 6, ISO7816.INS_MANAGE_CHANNEL, -78, ISO7816.INS_WRITE_RECORD, 65, 123, ISOFileInfo.A0, 17, 49, ISO7816.INS_ENVELOPE, 39, -112, 32, -10, 96, -1, -106, 92, ISO7816.INS_READ_BINARY2, ISOFileInfo.AB, -98, -100, 82, Ascii.ESC, 95, -109, 10, -17, -111, ISOFileInfo.PROP_INFO, 73, -18, 45, 79, -113, 59, 71, ISOFileInfo.FCI_EXT, 109, 70, ISO7816.INS_UPDATE_BINARY, 62, 105, ISOFileInfo.FMD_BYTE, ISO7816.INS_PSO, -50, -53, 47, -4, -105, 5, 122, -84, Ascii.DEL, -43, Ascii.SUB, 75, 14, -89, 90, 40, Ascii.DC4, 63, 41, -120, 60, 76, 2, -72, ISO7816.INS_PUT_DATA, ISO7816.INS_READ_BINARY, Ascii.ETB, 85, Ascii.US, ISOFileInfo.LCS_BYTE, 125, 87, -57, ISOFileInfo.ENV_TEMP_EF, 116, -73, -60, -97, 114, 126, Ascii.NAK, ISO7816.INS_MSE, Ascii.DC2, 88, 7, -103, ISO7816.INS_DECREASE_STAMPED, 110, 80, -34, 104, 101, PSSSigner.TRAILER_IMPLICIT, -37, -8, -56, -88, 43, SignedBytes.MAX_POWER_OF_TWO, ISO7816.INS_UPDATE_RECORD, -2, ISO7816.INS_INCREASE, -92, ISO7816.INS_GET_DATA, 16, 33, -16, -45, 93, 15, 0, ISOFileInfo.FCI_BYTE, -99, 54, CVCAFile.CAR_TAG, 74, 94, -63, ISO7816.INS_CREATE_FILE}, new byte[]{117, -13, -58, -12, -37, 123, -5, -56, 74, -45, -26, 107, 69, 125, -24, 75, ISO7816.INS_UPDATE_BINARY, ISO7816.INS_INCREASE, ISO7816.INS_LOAD_KEY_FILE, -3, 55, 113, -15, -31, ISO7816.INS_DECREASE, 15, -8, Ascii.ESC, ISOFileInfo.FCI_EXT, -6, 6, 63, 94, -70, -82, 91, ISOFileInfo.LCS_BYTE, 0, PSSSigner.TRAILER_IMPLICIT, -99, 109, -63, ISO7816.INS_READ_BINARY2, 14, Byte.MIN_VALUE, 93, ISO7816.INS_WRITE_RECORD, -43, ISOFileInfo.A0, -124, 7, Ascii.DC4, -75, -112, ISO7816.INS_UNBLOCK_CHV, -93, -78, 115, 76, 84, -110, 116, 54, 81, 56, ISO7816.INS_READ_BINARY, -67, 90, -4, 96, ISOFileInfo.FCP_BYTE, -106, 108, CVCAFile.CAR_TAG, -9, 16, 124, 40, 39, ISOFileInfo.SECURITY_ATTR_COMPACT, 19, -107, -100, -57, ISO7816.INS_CHANGE_CHV, 70, 59, ISO7816.INS_MANAGE_CHANNEL, ISO7816.INS_GET_DATA, -29, ISOFileInfo.PROP_INFO, -53, 17, ISO7816.INS_WRITE_BINARY, -109, -72, -90, ISOFileInfo.FILE_IDENTIFIER, 32, -1, -97, 119, -61, -52, 3, ISOFileInfo.FCI_BYTE, 8, -65, SignedBytes.MAX_POWER_OF_TWO, -25, 43, ISO7816.INS_APPEND_RECORD, 121, 12, -86, -126, 65, 58, -22, -71, ISO7816.INS_DELETE_FILE, -102, -92, -105, 126, ISO7816.INS_PUT_DATA, 122, Ascii.ETB, 102, -108, ISOFileInfo.A1, 29, 61, -16, -34, ISO7816.INS_READ_RECORD2, 11, 114, -89, 28, -17, -47, 83, 62, -113, 51, 38, 95, -20, 118, ISO7816.INS_PSO, 73, ISOFileInfo.DATA_BYTES2, -120, -18, 33, -60, Ascii.SUB, -21, -39, -59, 57, -103, -51, -83, 49, ISOFileInfo.SECURITY_ATTR_EXP, 1, Ascii.CAN, 35, -35, Ascii.US, 78, 45, -7, 72, 79, -14, 101, ISOFileInfo.CHANNEL_SECURITY, 120, 92, 88, Ascii.EM, ISOFileInfo.ENV_TEMP_EF, -27, -104, 87, 103, Ascii.DEL, 5, ISOFileInfo.FMD_BYTE, -81, 99, ISO7816.INS_READ_RECORD_STAMPED, -2, -11, -73, 60, ISOFileInfo.A5, -50, -23, 104, ISO7816.INS_REHABILITATE_CHV, ISO7816.INS_CREATE_FILE, 77, 67, 105, 41, 46, -84, Ascii.NAK, 89, -88, 10, -98, 110, 71, -33, ISO7816.INS_DECREASE_STAMPED, 53, 106, -49, ISO7816.INS_UPDATE_RECORD, ISO7816.INS_MSE, -55, ISO7816.INS_GET_RESPONSE, -101, -119, -44, -19, ISOFileInfo.AB, Ascii.DC2, -94, 13, 82, -69, 2, 47, -87, -41, 97, 30, ISO7816.INS_READ_BINARY_STAMPED, 80, 4, -10, ISO7816.INS_ENVELOPE, Ascii.SYN, 37, -122, 86, 85, 9, -66, -111}};
    private static final int P_00 = 1;
    private static final int P_01 = 0;
    private static final int P_02 = 0;
    private static final int P_03 = 1;
    private static final int P_04 = 1;
    private static final int P_10 = 0;
    private static final int P_11 = 0;
    private static final int P_12 = 1;
    private static final int P_13 = 1;
    private static final int P_14 = 0;
    private static final int P_20 = 1;
    private static final int P_21 = 1;
    private static final int P_22 = 0;
    private static final int P_23 = 0;
    private static final int P_24 = 0;
    private static final int P_30 = 0;
    private static final int P_31 = 1;
    private static final int P_32 = 1;
    private static final int P_33 = 0;
    private static final int P_34 = 1;
    private static final int ROUNDS = 16;
    private static final int ROUND_SUBKEYS = 8;
    private static final int RS_GF_FDBK = 333;
    private static final int SK_BUMP = 16843009;
    private static final int SK_ROTL = 9;
    private static final int SK_STEP = 33686018;
    private static final int TOTAL_SUBKEYS = 40;
    private boolean encrypting = false;
    private int[] gMDS0 = new int[256];
    private int[] gMDS1 = new int[256];
    private int[] gMDS2 = new int[256];
    private int[] gMDS3 = new int[256];
    private int[] gSBox;
    private int[] gSubKeys;
    private int k64Cnt = 0;
    private byte[] workingKey = null;

    public TwofishEngine() {
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        int[] iArr3 = new int[2];
        for (int i10 = 0; i10 < 256; i10++) {
            byte[][] bArr = P;
            int i11 = bArr[0][i10] & UnsignedBytes.MAX_VALUE;
            iArr[0] = i11;
            iArr2[0] = Mx_X(i11) & 255;
            iArr3[0] = Mx_Y(i11) & 255;
            int i12 = bArr[1][i10] & UnsignedBytes.MAX_VALUE;
            iArr[1] = i12;
            iArr2[1] = Mx_X(i12) & 255;
            int Mx_Y = Mx_Y(i12) & 255;
            iArr3[1] = Mx_Y;
            this.gMDS0[i10] = (Mx_Y << 24) | iArr[1] | (iArr2[1] << 8) | (Mx_Y << 16);
            int[] iArr4 = this.gMDS1;
            int i13 = iArr3[0];
            iArr4[i10] = i13 | (i13 << 8) | (iArr2[0] << 16) | (iArr[0] << 24);
            int[] iArr5 = this.gMDS2;
            int i14 = iArr2[1];
            int i15 = iArr3[1];
            iArr5[i10] = (iArr[1] << 16) | i14 | (i15 << 8) | (i15 << 24);
            int[] iArr6 = this.gMDS3;
            int i16 = iArr2[0];
            iArr6[i10] = (i16 << 24) | (iArr[0] << 8) | i16 | (iArr3[0] << 16);
        }
    }

    private int F32(int i10, int[] iArr) {
        int i11;
        int i12;
        int b02 = b0(i10);
        int b12 = b1(i10);
        int b22 = b2(i10);
        int b32 = b3(i10);
        int i13 = iArr[0];
        int i14 = iArr[1];
        int i15 = iArr[2];
        int i16 = iArr[3];
        int i17 = this.k64Cnt & 3;
        if (i17 == 0) {
            byte[][] bArr = P;
            b02 = (bArr[1][b02] & UnsignedBytes.MAX_VALUE) ^ b0(i16);
            b12 = (bArr[0][b12] & UnsignedBytes.MAX_VALUE) ^ b1(i16);
            b22 = (bArr[0][b22] & UnsignedBytes.MAX_VALUE) ^ b2(i16);
            b32 = (bArr[1][b32] & UnsignedBytes.MAX_VALUE) ^ b3(i16);
        } else if (i17 != 1) {
            if (i17 != 2) {
                if (i17 != 3) {
                    return 0;
                }
            }
            int[] iArr2 = this.gMDS0;
            byte[][] bArr2 = P;
            byte[] bArr3 = bArr2[0];
            i11 = (iArr2[(bArr3[(bArr3[b02] & UnsignedBytes.MAX_VALUE) ^ b0(i14)] & UnsignedBytes.MAX_VALUE) ^ b0(i13)] ^ this.gMDS1[(bArr2[0][(bArr2[1][b12] & UnsignedBytes.MAX_VALUE) ^ b1(i14)] & UnsignedBytes.MAX_VALUE) ^ b1(i13)]) ^ this.gMDS2[(bArr2[1][(bArr2[0][b22] & UnsignedBytes.MAX_VALUE) ^ b2(i14)] & UnsignedBytes.MAX_VALUE) ^ b2(i13)];
            int[] iArr3 = this.gMDS3;
            byte[] bArr4 = bArr2[1];
            i12 = iArr3[(bArr4[(bArr4[b32] & UnsignedBytes.MAX_VALUE) ^ b3(i14)] & UnsignedBytes.MAX_VALUE) ^ b3(i13)];
            return i11 ^ i12;
        } else {
            int[] iArr4 = this.gMDS0;
            byte[][] bArr5 = P;
            i11 = (iArr4[(bArr5[0][b02] & UnsignedBytes.MAX_VALUE) ^ b0(i13)] ^ this.gMDS1[(bArr5[0][b12] & UnsignedBytes.MAX_VALUE) ^ b1(i13)]) ^ this.gMDS2[(bArr5[1][b22] & UnsignedBytes.MAX_VALUE) ^ b2(i13)];
            i12 = this.gMDS3[(bArr5[1][b32] & UnsignedBytes.MAX_VALUE) ^ b3(i13)];
            return i11 ^ i12;
        }
        byte[][] bArr6 = P;
        b02 = (bArr6[1][b02] & UnsignedBytes.MAX_VALUE) ^ b0(i15);
        b12 = (bArr6[1][b12] & UnsignedBytes.MAX_VALUE) ^ b1(i15);
        b22 = (bArr6[0][b22] & UnsignedBytes.MAX_VALUE) ^ b2(i15);
        b32 = (bArr6[0][b32] & UnsignedBytes.MAX_VALUE) ^ b3(i15);
        int[] iArr22 = this.gMDS0;
        byte[][] bArr22 = P;
        byte[] bArr32 = bArr22[0];
        i11 = (iArr22[(bArr32[(bArr32[b02] & UnsignedBytes.MAX_VALUE) ^ b0(i14)] & UnsignedBytes.MAX_VALUE) ^ b0(i13)] ^ this.gMDS1[(bArr22[0][(bArr22[1][b12] & UnsignedBytes.MAX_VALUE) ^ b1(i14)] & UnsignedBytes.MAX_VALUE) ^ b1(i13)]) ^ this.gMDS2[(bArr22[1][(bArr22[0][b22] & UnsignedBytes.MAX_VALUE) ^ b2(i14)] & UnsignedBytes.MAX_VALUE) ^ b2(i13)];
        int[] iArr32 = this.gMDS3;
        byte[] bArr42 = bArr22[1];
        i12 = iArr32[(bArr42[(bArr42[b32] & UnsignedBytes.MAX_VALUE) ^ b3(i14)] & UnsignedBytes.MAX_VALUE) ^ b3(i13)];
        return i11 ^ i12;
    }

    private int Fe32_0(int i10) {
        int[] iArr = this.gSBox;
        return iArr[(((i10 >>> 24) & 255) * 2) + 513] ^ ((iArr[((i10 & 255) * 2) + 0] ^ iArr[(((i10 >>> 8) & 255) * 2) + 1]) ^ iArr[(((i10 >>> 16) & 255) * 2) + 512]);
    }

    private int Fe32_3(int i10) {
        int[] iArr = this.gSBox;
        return iArr[(((i10 >>> 16) & 255) * 2) + 513] ^ ((iArr[(((i10 >>> 24) & 255) * 2) + 0] ^ iArr[((i10 & 255) * 2) + 1]) ^ iArr[(((i10 >>> 8) & 255) * 2) + 512]);
    }

    private int LFSR1(int i10) {
        return ((i10 & 1) != 0 ? 180 : 0) ^ (i10 >> 1);
    }

    private int LFSR2(int i10) {
        int i11 = 0;
        int i12 = (i10 >> 2) ^ ((i10 & 2) != 0 ? 180 : 0);
        if ((i10 & 1) != 0) {
            i11 = 90;
        }
        return i12 ^ i11;
    }

    private int Mx_X(int i10) {
        return i10 ^ LFSR2(i10);
    }

    private int Mx_Y(int i10) {
        return LFSR2(i10) ^ (LFSR1(i10) ^ i10);
    }

    private int RS_MDS_Encode(int i10, int i11) {
        for (int i12 = 0; i12 < 4; i12++) {
            i11 = RS_rem(i11);
        }
        int i13 = i10 ^ i11;
        for (int i14 = 0; i14 < 4; i14++) {
            i13 = RS_rem(i13);
        }
        return i13;
    }

    private int RS_rem(int i10) {
        int i11 = (i10 >>> 24) & 255;
        int i12 = 0;
        int i13 = ((i11 << 1) ^ ((i11 & 128) != 0 ? RS_GF_FDBK : 0)) & 255;
        int i14 = i11 >>> 1;
        if ((i11 & 1) != 0) {
            i12 = f.SDK_ASSET_ILLUSTRATION_ETH_WITH_PLAID_VALUE;
        }
        int i15 = (i14 ^ i12) ^ i13;
        return ((((i10 << 8) ^ (i15 << 24)) ^ (i13 << 16)) ^ (i15 << 8)) ^ i11;
    }

    private int b0(int i10) {
        return i10 & 255;
    }

    private int b1(int i10) {
        return (i10 >>> 8) & 255;
    }

    private int b2(int i10) {
        return (i10 >>> 16) & 255;
    }

    private int b3(int i10) {
        return (i10 >>> 24) & 255;
    }

    private void decryptBlock(byte[] bArr, int i10, byte[] bArr2, int i11) {
        int littleEndianToInt = Pack.littleEndianToInt(bArr, i10) ^ this.gSubKeys[4];
        int littleEndianToInt2 = Pack.littleEndianToInt(bArr, i10 + 4) ^ this.gSubKeys[5];
        int littleEndianToInt3 = Pack.littleEndianToInt(bArr, i10 + 8) ^ this.gSubKeys[6];
        int littleEndianToInt4 = Pack.littleEndianToInt(bArr, i10 + 12) ^ this.gSubKeys[7];
        int i12 = 39;
        int i13 = 0;
        while (i13 < 16) {
            int Fe32_0 = Fe32_0(littleEndianToInt);
            int Fe32_3 = Fe32_3(littleEndianToInt2);
            int i14 = i12 - 1;
            int i15 = Fe32_0 + Fe32_3;
            int i16 = i14 - 1;
            littleEndianToInt3 = Integers.rotateLeft(littleEndianToInt3, 1) ^ (i15 + this.gSubKeys[i14]);
            littleEndianToInt4 = Integers.rotateRight(littleEndianToInt4 ^ (((Fe32_3 * 2) + Fe32_0) + this.gSubKeys[i12]), 1);
            int Fe32_02 = Fe32_0(littleEndianToInt3);
            int Fe32_32 = Fe32_3(littleEndianToInt4);
            int i17 = i16 - 1;
            littleEndianToInt = Integers.rotateLeft(littleEndianToInt, 1) ^ ((Fe32_02 + Fe32_32) + this.gSubKeys[i17]);
            littleEndianToInt2 = Integers.rotateRight(littleEndianToInt2 ^ (((Fe32_32 * 2) + Fe32_02) + this.gSubKeys[i16]), 1);
            i13 += 2;
            i12 = i17 - 1;
        }
        Pack.intToLittleEndian(this.gSubKeys[0] ^ littleEndianToInt3, bArr2, i11);
        Pack.intToLittleEndian(littleEndianToInt4 ^ this.gSubKeys[1], bArr2, i11 + 4);
        Pack.intToLittleEndian(this.gSubKeys[2] ^ littleEndianToInt, bArr2, i11 + 8);
        Pack.intToLittleEndian(this.gSubKeys[3] ^ littleEndianToInt2, bArr2, i11 + 12);
    }

    private void encryptBlock(byte[] bArr, int i10, byte[] bArr2, int i11) {
        int i12 = 0;
        int littleEndianToInt = Pack.littleEndianToInt(bArr, i10) ^ this.gSubKeys[0];
        int littleEndianToInt2 = Pack.littleEndianToInt(bArr, i10 + 4) ^ this.gSubKeys[1];
        int littleEndianToInt3 = Pack.littleEndianToInt(bArr, i10 + 8) ^ this.gSubKeys[2];
        int littleEndianToInt4 = Pack.littleEndianToInt(bArr, i10 + 12) ^ this.gSubKeys[3];
        int i13 = 8;
        while (i12 < 16) {
            int Fe32_0 = Fe32_0(littleEndianToInt);
            int Fe32_3 = Fe32_3(littleEndianToInt2);
            int i14 = i13 + 1;
            littleEndianToInt3 = Integers.rotateRight(littleEndianToInt3 ^ ((Fe32_0 + Fe32_3) + this.gSubKeys[i13]), 1);
            int i15 = Fe32_0 + (Fe32_3 * 2);
            int i16 = i14 + 1;
            littleEndianToInt4 = Integers.rotateLeft(littleEndianToInt4, 1) ^ (i15 + this.gSubKeys[i14]);
            int Fe32_02 = Fe32_0(littleEndianToInt3);
            int Fe32_32 = Fe32_3(littleEndianToInt4);
            int i17 = i16 + 1;
            littleEndianToInt = Integers.rotateRight(littleEndianToInt ^ ((Fe32_02 + Fe32_32) + this.gSubKeys[i16]), 1);
            littleEndianToInt2 = Integers.rotateLeft(littleEndianToInt2, 1) ^ ((Fe32_02 + (Fe32_32 * 2)) + this.gSubKeys[i17]);
            i12 += 2;
            i13 = i17 + 1;
        }
        Pack.intToLittleEndian(this.gSubKeys[4] ^ littleEndianToInt3, bArr2, i11);
        Pack.intToLittleEndian(littleEndianToInt4 ^ this.gSubKeys[5], bArr2, i11 + 4);
        Pack.intToLittleEndian(this.gSubKeys[6] ^ littleEndianToInt, bArr2, i11 + 8);
        Pack.intToLittleEndian(this.gSubKeys[7] ^ littleEndianToInt2, bArr2, i11 + 12);
    }

    private void setKey(byte[] bArr) {
        byte b10;
        byte b11;
        byte b12;
        byte b13;
        byte b14;
        byte b15;
        byte b16;
        byte b17;
        byte[] bArr2 = bArr;
        int[] iArr = new int[4];
        int[] iArr2 = new int[4];
        int[] iArr3 = new int[4];
        this.gSubKeys = new int[40];
        for (int i10 = 0; i10 < this.k64Cnt; i10++) {
            int i11 = i10 * 8;
            iArr[i10] = Pack.littleEndianToInt(bArr2, i11);
            int littleEndianToInt = Pack.littleEndianToInt(bArr2, i11 + 4);
            iArr2[i10] = littleEndianToInt;
            iArr3[(this.k64Cnt - 1) - i10] = RS_MDS_Encode(iArr[i10], littleEndianToInt);
        }
        for (int i12 = 0; i12 < 20; i12++) {
            int i13 = SK_STEP * i12;
            int F32 = F32(i13, iArr);
            int rotateLeft = Integers.rotateLeft(F32(i13 + SK_BUMP, iArr2), 8);
            int i14 = F32 + rotateLeft;
            int[] iArr4 = this.gSubKeys;
            int i15 = i12 * 2;
            iArr4[i15] = i14;
            int i16 = i14 + rotateLeft;
            iArr4[i15 + 1] = (i16 << 9) | (i16 >>> 23);
        }
        int i17 = iArr3[0];
        int i18 = iArr3[1];
        int i19 = 2;
        int i20 = iArr3[2];
        int i21 = iArr3[3];
        this.gSBox = new int[1024];
        int i22 = 0;
        while (i22 < 256) {
            int i23 = this.k64Cnt & 3;
            if (i23 != 0) {
                if (i23 == 1) {
                    int[] iArr5 = this.gSBox;
                    int i24 = i22 * 2;
                    int[] iArr6 = this.gMDS0;
                    byte[][] bArr3 = P;
                    iArr5[i24] = iArr6[(bArr3[0][i22] & UnsignedBytes.MAX_VALUE) ^ b0(i17)];
                    this.gSBox[i24 + 1] = this.gMDS1[(bArr3[0][i22] & UnsignedBytes.MAX_VALUE) ^ b1(i17)];
                    this.gSBox[i24 + 512] = this.gMDS2[(bArr3[1][i22] & UnsignedBytes.MAX_VALUE) ^ b2(i17)];
                    this.gSBox[i24 + 513] = this.gMDS3[(bArr3[1][i22] & UnsignedBytes.MAX_VALUE) ^ b3(i17)];
                } else if (i23 == i19) {
                    b13 = i22;
                    b12 = b13;
                    b11 = b12;
                    b10 = b11;
                    int[] iArr7 = this.gSBox;
                    int i25 = i22 * 2;
                    int[] iArr8 = this.gMDS0;
                    byte[][] bArr4 = P;
                    byte[] bArr5 = bArr4[0];
                    iArr7[i25] = iArr8[(bArr5[(bArr5[b12] & UnsignedBytes.MAX_VALUE) ^ b0(i18)] & UnsignedBytes.MAX_VALUE) ^ b0(i17)];
                    this.gSBox[i25 + 1] = this.gMDS1[(bArr4[0][(bArr4[1][b11] & UnsignedBytes.MAX_VALUE) ^ b1(i18)] & UnsignedBytes.MAX_VALUE) ^ b1(i17)];
                    this.gSBox[i25 + 512] = this.gMDS2[(bArr4[1][(bArr4[0][b10] & UnsignedBytes.MAX_VALUE) ^ b2(i18)] & UnsignedBytes.MAX_VALUE) ^ b2(i17)];
                    int[] iArr9 = this.gMDS3;
                    byte[] bArr6 = bArr4[1];
                    this.gSBox[i25 + 513] = iArr9[(bArr6[(bArr6[b13] & UnsignedBytes.MAX_VALUE) ^ b3(i18)] & UnsignedBytes.MAX_VALUE) ^ b3(i17)];
                } else if (i23 == 3) {
                    b17 = i22;
                    b16 = b17;
                    b15 = b16;
                    b14 = b15;
                }
                i22++;
                i19 = 2;
            } else {
                byte[][] bArr7 = P;
                b16 = (bArr7[1][i22] & UnsignedBytes.MAX_VALUE) ^ b0(i21);
                b15 = (bArr7[0][i22] & UnsignedBytes.MAX_VALUE) ^ b1(i21);
                b14 = (bArr7[0][i22] & UnsignedBytes.MAX_VALUE) ^ b2(i21);
                b17 = (bArr7[1][i22] & UnsignedBytes.MAX_VALUE) ^ b3(i21);
            }
            byte[][] bArr8 = P;
            b12 = (bArr8[1][b16] & UnsignedBytes.MAX_VALUE) ^ b0(i20);
            b11 = (bArr8[1][b15] & UnsignedBytes.MAX_VALUE) ^ b1(i20);
            b10 = (bArr8[0][b14] & UnsignedBytes.MAX_VALUE) ^ b2(i20);
            b13 = (bArr8[0][b17] & UnsignedBytes.MAX_VALUE) ^ b3(i20);
            int[] iArr72 = this.gSBox;
            int i252 = i22 * 2;
            int[] iArr82 = this.gMDS0;
            byte[][] bArr42 = P;
            byte[] bArr52 = bArr42[0];
            iArr72[i252] = iArr82[(bArr52[(bArr52[b12] & UnsignedBytes.MAX_VALUE) ^ b0(i18)] & UnsignedBytes.MAX_VALUE) ^ b0(i17)];
            this.gSBox[i252 + 1] = this.gMDS1[(bArr42[0][(bArr42[1][b11] & UnsignedBytes.MAX_VALUE) ^ b1(i18)] & UnsignedBytes.MAX_VALUE) ^ b1(i17)];
            this.gSBox[i252 + 512] = this.gMDS2[(bArr42[1][(bArr42[0][b10] & UnsignedBytes.MAX_VALUE) ^ b2(i18)] & UnsignedBytes.MAX_VALUE) ^ b2(i17)];
            int[] iArr92 = this.gMDS3;
            byte[] bArr62 = bArr42[1];
            this.gSBox[i252 + 513] = iArr92[(bArr62[(bArr62[b13] & UnsignedBytes.MAX_VALUE) ^ b3(i18)] & UnsignedBytes.MAX_VALUE) ^ b3(i17)];
            i22++;
            i19 = 2;
        }
    }

    public String getAlgorithmName() {
        return "Twofish";
    }

    public int getBlockSize() {
        return 16;
    }

    public void init(boolean z10, CipherParameters cipherParameters) {
        if (cipherParameters instanceof KeyParameter) {
            this.encrypting = z10;
            byte[] key = ((KeyParameter) cipherParameters).getKey();
            this.workingKey = key;
            int length = key.length * 8;
            if (length == 128 || length == 192 || length == 256) {
                this.k64Cnt = key.length / 8;
                setKey(key);
                return;
            }
            throw new IllegalArgumentException("Key length not 128/192/256 bits.");
        }
        throw new IllegalArgumentException("invalid parameter passed to Twofish init - " + cipherParameters.getClass().getName());
    }

    public int processBlock(byte[] bArr, int i10, byte[] bArr2, int i11) {
        if (this.workingKey == null) {
            throw new IllegalStateException("Twofish not initialised");
        } else if (i10 + 16 > bArr.length) {
            throw new DataLengthException("input buffer too short");
        } else if (i11 + 16 > bArr2.length) {
            throw new OutputLengthException("output buffer too short");
        } else if (this.encrypting) {
            encryptBlock(bArr, i10, bArr2, i11);
            return 16;
        } else {
            decryptBlock(bArr, i10, bArr2, i11);
            return 16;
        }
    }

    public void reset() {
        byte[] bArr = this.workingKey;
        if (bArr != null) {
            setKey(bArr);
        }
    }
}
