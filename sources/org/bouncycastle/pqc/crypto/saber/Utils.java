package org.bouncycastle.pqc.crypto.saber;

import com.google.common.base.Ascii;
import com.google.common.primitives.UnsignedBytes;

class Utils {
    private final int SABER_EP;
    private final int SABER_ET;
    private final int SABER_KEYBYTES;
    private final int SABER_L;
    private final int SABER_N;
    private final int SABER_POLYBYTES;

    public Utils(SABEREngine sABEREngine) {
        this.SABER_N = sABEREngine.getSABER_N();
        this.SABER_L = sABEREngine.getSABER_L();
        this.SABER_ET = sABEREngine.getSABER_ET();
        this.SABER_POLYBYTES = sABEREngine.getSABER_POLYBYTES();
        this.SABER_EP = sABEREngine.getSABER_EP();
        this.SABER_KEYBYTES = sABEREngine.getSABER_KEYBYTES();
    }

    private void BS2POLq(byte[] bArr, int i10, short[] sArr) {
        for (short s10 = 0; s10 < this.SABER_N / 8; s10 = (short) (s10 + 1)) {
            short s11 = (short) (s10 * 8);
            int i11 = ((short) (s10 * 13)) + i10;
            byte b10 = bArr[i11 + 0] & UnsignedBytes.MAX_VALUE;
            byte b11 = bArr[i11 + 1];
            sArr[s11 + 0] = (short) (b10 | ((b11 & Ascii.US) << 8));
            int i12 = ((b11 >> 5) & 7) | ((bArr[i11 + 2] & UnsignedBytes.MAX_VALUE) << 3);
            byte b12 = bArr[i11 + 3];
            sArr[s11 + 1] = (short) (i12 | ((b12 & 3) << 11));
            byte b13 = bArr[i11 + 4];
            sArr[s11 + 2] = (short) (((b12 >> 2) & 63) | ((b13 & Ascii.DEL) << 6));
            int i13 = ((b13 >> 7) & 1) | ((bArr[i11 + 5] & UnsignedBytes.MAX_VALUE) << 1);
            byte b14 = bArr[i11 + 6];
            sArr[s11 + 3] = (short) (i13 | ((b14 & 15) << 9));
            int i14 = ((b14 >> 4) & 15) | ((bArr[i11 + 7] & UnsignedBytes.MAX_VALUE) << 4);
            byte b15 = bArr[i11 + 8];
            sArr[s11 + 4] = (short) (i14 | ((b15 & 1) << 12));
            byte b16 = bArr[i11 + 9];
            sArr[s11 + 5] = (short) (((b15 >> 1) & 127) | ((b16 & 63) << 7));
            int i15 = ((b16 >> 6) & 3) | ((bArr[i11 + 10] & UnsignedBytes.MAX_VALUE) << 2);
            byte b17 = bArr[i11 + 11];
            sArr[s11 + 6] = (short) (i15 | ((b17 & 7) << 10));
            sArr[s11 + 7] = (short) (((bArr[i11 + 12] & UnsignedBytes.MAX_VALUE) << 5) | ((b17 >> 3) & 31));
        }
    }

    private void POLp2BS(byte[] bArr, int i10, short[] sArr) {
        for (short s10 = 0; s10 < this.SABER_N / 4; s10 = (short) (s10 + 1)) {
            short s11 = (short) (s10 * 4);
            int i11 = ((short) (s10 * 5)) + i10;
            short s12 = sArr[s11 + 0];
            bArr[i11 + 0] = (byte) (s12 & 255);
            short s13 = sArr[s11 + 1];
            bArr[i11 + 1] = (byte) (((s12 >> 8) & 3) | ((s13 & 63) << 2));
            short s14 = sArr[s11 + 2];
            bArr[i11 + 2] = (byte) (((s13 >> 6) & 15) | ((s14 & 15) << 4));
            short s15 = sArr[s11 + 3];
            bArr[i11 + 3] = (byte) (((s14 >> 4) & 63) | ((s15 & 3) << 6));
            bArr[i11 + 4] = (byte) ((s15 >> 2) & 255);
        }
    }

    private void POLq2BS(byte[] bArr, int i10, short[] sArr) {
        for (short s10 = 0; s10 < this.SABER_N / 8; s10 = (short) (s10 + 1)) {
            short s11 = (short) (s10 * 8);
            int i11 = ((short) (s10 * 13)) + i10;
            short s12 = sArr[s11 + 0];
            bArr[i11 + 0] = (byte) (s12 & 255);
            short s13 = sArr[s11 + 1];
            bArr[i11 + 1] = (byte) (((s12 >> 8) & 31) | ((s13 & 7) << 5));
            bArr[i11 + 2] = (byte) ((s13 >> 3) & 255);
            short s14 = sArr[s11 + 2];
            bArr[i11 + 3] = (byte) (((s13 >> 11) & 3) | ((s14 & 63) << 2));
            short s15 = sArr[s11 + 3];
            bArr[i11 + 4] = (byte) (((s14 >> 6) & 127) | ((s15 & 1) << 7));
            bArr[i11 + 5] = (byte) ((s15 >> 1) & 255);
            short s16 = sArr[s11 + 4];
            bArr[i11 + 6] = (byte) (((s15 >> 9) & 15) | ((s16 & 15) << 4));
            bArr[i11 + 7] = (byte) ((s16 >> 4) & 255);
            short s17 = sArr[s11 + 5];
            bArr[i11 + 8] = (byte) (((s16 >> 12) & 1) | ((s17 & 127) << 1));
            short s18 = sArr[s11 + 6];
            bArr[i11 + 9] = (byte) (((s17 >> 7) & 63) | ((s18 & 3) << 6));
            bArr[i11 + 10] = (byte) ((s18 >> 2) & 255);
            short s19 = sArr[s11 + 7];
            bArr[i11 + 11] = (byte) (((s18 >> 10) & 7) | ((s19 & 31) << 3));
            bArr[i11 + 12] = (byte) ((s19 >> 5) & 255);
        }
    }

    public void BS2POLT(byte[] bArr, int i10, short[] sArr) {
        int i11 = this.SABER_ET;
        short s10 = 0;
        if (i11 == 3) {
            while (s10 < this.SABER_N / 8) {
                short s11 = (short) (s10 * 8);
                int i12 = ((short) (s10 * 3)) + i10;
                byte b10 = bArr[i12 + 0];
                sArr[s11 + 0] = (short) (b10 & 7);
                sArr[s11 + 1] = (short) ((b10 >> 3) & 7);
                byte b11 = bArr[i12 + 1];
                sArr[s11 + 2] = (short) (((b10 >> 6) & 3) | ((b11 & 1) << 2));
                sArr[s11 + 3] = (short) ((b11 >> 1) & 7);
                sArr[s11 + 4] = (short) ((b11 >> 4) & 7);
                byte b12 = bArr[i12 + 2];
                sArr[s11 + 5] = (short) (((b11 >> 7) & 1) | ((b12 & 3) << 1));
                sArr[s11 + 6] = (short) ((b12 >> 2) & 7);
                sArr[s11 + 7] = (short) ((b12 >> 5) & 7);
                s10 = (short) (s10 + 1);
            }
        } else if (i11 == 4) {
            while (s10 < this.SABER_N / 2) {
                short s12 = (short) (s10 * 2);
                byte b13 = bArr[i10 + s10];
                sArr[s12] = (short) (b13 & 15);
                sArr[s12 + 1] = (short) ((b13 >> 4) & 15);
                s10 = (short) (s10 + 1);
            }
        } else if (i11 == 6) {
            while (s10 < this.SABER_N / 4) {
                short s13 = (short) (s10 * 4);
                int i13 = ((short) (s10 * 3)) + i10;
                byte b14 = bArr[i13 + 0];
                sArr[s13 + 0] = (short) (b14 & 63);
                byte b15 = bArr[i13 + 1];
                sArr[s13 + 1] = (short) (((b14 >> 6) & 3) | ((b15 & 15) << 2));
                byte b16 = bArr[i13 + 2];
                sArr[s13 + 2] = (short) (((b15 & UnsignedBytes.MAX_VALUE) >> 4) | ((b16 & 3) << 4));
                sArr[s13 + 3] = (short) ((b16 & UnsignedBytes.MAX_VALUE) >> 2);
                s10 = (short) (s10 + 1);
            }
        }
    }

    public void BS2POLVECp(byte[] bArr, short[][] sArr) {
        for (byte b10 = 0; b10 < this.SABER_L; b10 = (byte) (b10 + 1)) {
            BS2POLp(bArr, ((this.SABER_EP * this.SABER_N) / 8) * b10, sArr[b10]);
        }
    }

    public void BS2POLVECq(byte[] bArr, int i10, short[][] sArr) {
        for (byte b10 = 0; b10 < this.SABER_L; b10 = (byte) (b10 + 1)) {
            BS2POLq(bArr, (this.SABER_POLYBYTES * b10) + i10, sArr[b10]);
        }
    }

    public void BS2POLmsg(byte[] bArr, short[] sArr) {
        for (byte b10 = 0; b10 < this.SABER_KEYBYTES; b10 = (byte) (b10 + 1)) {
            for (byte b11 = 0; b11 < 8; b11 = (byte) (b11 + 1)) {
                sArr[(b10 * 8) + b11] = (short) ((bArr[b10] >> b11) & 1);
            }
        }
    }

    public void BS2POLp(byte[] bArr, int i10, short[] sArr) {
        for (short s10 = 0; s10 < this.SABER_N / 4; s10 = (short) (s10 + 1)) {
            short s11 = (short) (s10 * 4);
            int i11 = ((short) (s10 * 5)) + i10;
            byte b10 = bArr[i11 + 0] & UnsignedBytes.MAX_VALUE;
            byte b11 = bArr[i11 + 1];
            sArr[s11 + 0] = (short) (b10 | ((b11 & 3) << 8));
            byte b12 = bArr[i11 + 2];
            sArr[s11 + 1] = (short) (((b11 >> 2) & 63) | ((b12 & 15) << 6));
            byte b13 = bArr[i11 + 3];
            sArr[s11 + 2] = (short) (((b12 >> 4) & 15) | ((b13 & 63) << 4));
            sArr[s11 + 3] = (short) (((bArr[i11 + 4] & UnsignedBytes.MAX_VALUE) << 2) | ((b13 >> 6) & 3));
        }
    }

    public void POLT2BS(byte[] bArr, int i10, short[] sArr) {
        int i11 = this.SABER_ET;
        short s10 = 0;
        if (i11 == 3) {
            while (s10 < this.SABER_N / 8) {
                short s11 = (short) (s10 * 8);
                int i12 = ((short) (s10 * 3)) + i10;
                short s12 = (sArr[s11 + 0] & 7) | ((sArr[s11 + 1] & 7) << 3);
                short s13 = sArr[s11 + 2];
                bArr[i12 + 0] = (byte) (s12 | ((s13 & 3) << 6));
                int i13 = ((s13 >> 2) & 1) | ((sArr[s11 + 3] & 7) << 1) | ((sArr[s11 + 4] & 7) << 4);
                short s14 = sArr[s11 + 5];
                bArr[i12 + 1] = (byte) (i13 | ((s14 & 1) << 7));
                bArr[i12 + 2] = (byte) (((sArr[s11 + 7] & 7) << 5) | ((s14 >> 1) & 3) | ((sArr[s11 + 6] & 7) << 2));
                s10 = (short) (s10 + 1);
            }
        } else if (i11 == 4) {
            while (s10 < this.SABER_N / 2) {
                short s15 = (short) (s10 * 2);
                bArr[i10 + s10] = (byte) (((sArr[s15 + 1] & 15) << 4) | (sArr[s15] & 15));
                s10 = (short) (s10 + 1);
            }
        } else if (i11 == 6) {
            while (s10 < this.SABER_N / 4) {
                short s16 = (short) (s10 * 4);
                int i14 = ((short) (s10 * 3)) + i10;
                short s17 = sArr[s16 + 1];
                bArr[i14 + 0] = (byte) ((sArr[s16 + 0] & 63) | ((s17 & 3) << 6));
                short s18 = sArr[s16 + 2];
                bArr[i14 + 1] = (byte) (((s17 >> 2) & 15) | ((s18 & 15) << 4));
                bArr[i14 + 2] = (byte) (((sArr[s16 + 3] & 63) << 2) | ((s18 >> 4) & 3));
                s10 = (short) (s10 + 1);
            }
        }
    }

    public void POLVECp2BS(byte[] bArr, short[][] sArr) {
        for (byte b10 = 0; b10 < this.SABER_L; b10 = (byte) (b10 + 1)) {
            POLp2BS(bArr, ((this.SABER_EP * this.SABER_N) / 8) * b10, sArr[b10]);
        }
    }

    public void POLVECq2BS(byte[] bArr, short[][] sArr) {
        for (byte b10 = 0; b10 < this.SABER_L; b10 = (byte) (b10 + 1)) {
            POLq2BS(bArr, this.SABER_POLYBYTES * b10, sArr[b10]);
        }
    }

    public void POLmsg2BS(byte[] bArr, short[] sArr) {
        for (byte b10 = 0; b10 < this.SABER_KEYBYTES; b10 = (byte) (b10 + 1)) {
            for (byte b11 = 0; b11 < 8; b11 = (byte) (b11 + 1)) {
                bArr[b10] = (byte) (bArr[b10] | ((sArr[(b10 * 8) + b11] & 1) << b11));
            }
        }
    }
}
