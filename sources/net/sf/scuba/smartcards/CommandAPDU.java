package net.sf.scuba.smartcards;

import com.google.common.primitives.UnsignedBytes;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.util.Arrays;

public final class CommandAPDU implements Serializable {
    private static final int MAX_APDU_SIZE = 65544;
    private static final long serialVersionUID = 398698301286670877L;
    private byte[] apdu;
    private transient int dataOffset;

    /* renamed from: nc  reason: collision with root package name */
    private transient int f44025nc;

    /* renamed from: ne  reason: collision with root package name */
    private transient int f44026ne;

    public CommandAPDU(byte[] bArr) {
        this.apdu = (byte[]) bArr.clone();
        parse();
    }

    private static int arrayLength(byte[] bArr) {
        if (bArr != null) {
            return bArr.length;
        }
        return 0;
    }

    private void checkArrayBounds(byte[] bArr, int i10, int i11) {
        if (i10 < 0 || i11 < 0) {
            throw new IllegalArgumentException("Offset and length must not be negative");
        } else if (bArr == null) {
            if (i10 != 0 && i11 != 0) {
                throw new IllegalArgumentException("offset and length must be 0 if array is null");
            }
        } else if (i10 > bArr.length - i11) {
            throw new IllegalArgumentException("Offset plus length exceed array size");
        }
    }

    private void parse() {
        byte[] bArr = this.apdu;
        if (bArr.length < 4) {
            throw new IllegalArgumentException("apdu must be at least 4 bytes long");
        } else if (bArr.length != 4) {
            byte b10 = bArr[4] & UnsignedBytes.MAX_VALUE;
            byte b11 = 256;
            if (bArr.length == 5) {
                if (b10 == 0) {
                    b10 = 256;
                }
                this.f44026ne = b10;
            } else if (b10 != 0) {
                if (bArr.length == b10 + 5) {
                    this.f44025nc = b10;
                    this.dataOffset = 5;
                } else if (bArr.length == b10 + 6) {
                    this.f44025nc = b10;
                    this.dataOffset = 5;
                    byte b12 = bArr[bArr.length - 1] & UnsignedBytes.MAX_VALUE;
                    if (b12 != 0) {
                        b11 = b12;
                    }
                    this.f44026ne = b11;
                } else {
                    throw new IllegalArgumentException("Invalid APDU: length=" + this.apdu.length + ", b1=" + b10);
                }
            } else if (bArr.length >= 7) {
                byte b13 = ((bArr[5] & UnsignedBytes.MAX_VALUE) << 8) | (bArr[6] & UnsignedBytes.MAX_VALUE);
                byte b14 = 65536;
                if (bArr.length == 7) {
                    if (b13 == 0) {
                        b13 = 65536;
                    }
                    this.f44026ne = b13;
                } else if (b13 == 0) {
                    throw new IllegalArgumentException("Invalid APDU: length=" + this.apdu.length + ", b1=" + b10 + ", b2||b3=" + b13);
                } else if (bArr.length == b13 + 7) {
                    this.f44025nc = b13;
                    this.dataOffset = 7;
                } else if (bArr.length == b13 + 9) {
                    this.f44025nc = b13;
                    this.dataOffset = 7;
                    int length = bArr.length - 2;
                    byte b15 = (bArr[length + 1] & UnsignedBytes.MAX_VALUE) | ((bArr[length] & UnsignedBytes.MAX_VALUE) << 8);
                    if (b15 != 0) {
                        b14 = b15;
                    }
                    this.f44026ne = b14;
                } else {
                    throw new IllegalArgumentException("Invalid APDU: length=" + this.apdu.length + ", b1=" + b10 + ", b2||b3=" + b13);
                }
            } else {
                throw new IllegalArgumentException("Invalid APDU: length=" + this.apdu.length + ", b1=" + b10);
            }
        }
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        this.apdu = (byte[]) objectInputStream.readUnshared();
        parse();
    }

    private void setHeader(int i10, int i11, int i12, int i13) {
        byte[] bArr = this.apdu;
        bArr[0] = (byte) i10;
        bArr[1] = (byte) i11;
        bArr[2] = (byte) i12;
        bArr[3] = (byte) i13;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CommandAPDU)) {
            return false;
        }
        return Arrays.equals(this.apdu, ((CommandAPDU) obj).apdu);
    }

    public byte[] getBytes() {
        return (byte[]) this.apdu.clone();
    }

    public int getCLA() {
        return this.apdu[0] & UnsignedBytes.MAX_VALUE;
    }

    public byte[] getData() {
        int i10 = this.f44025nc;
        byte[] bArr = new byte[i10];
        System.arraycopy(this.apdu, this.dataOffset, bArr, 0, i10);
        return bArr;
    }

    public int getINS() {
        return this.apdu[1] & UnsignedBytes.MAX_VALUE;
    }

    public int getNc() {
        return this.f44025nc;
    }

    public int getNe() {
        return this.f44026ne;
    }

    public int getP1() {
        return this.apdu[2] & UnsignedBytes.MAX_VALUE;
    }

    public int getP2() {
        return this.apdu[3] & UnsignedBytes.MAX_VALUE;
    }

    public int hashCode() {
        return Arrays.hashCode(this.apdu);
    }

    public String toString() {
        return "CommmandAPDU: " + this.apdu.length + " bytes, nc=" + this.f44025nc + ", ne=" + this.f44026ne;
    }

    public CommandAPDU(byte[] bArr, int i10, int i11) {
        checkArrayBounds(bArr, i10, i11);
        byte[] bArr2 = new byte[i11];
        this.apdu = bArr2;
        System.arraycopy(bArr, i10, bArr2, 0, i11);
        parse();
    }

    public CommandAPDU(ByteBuffer byteBuffer) {
        byte[] bArr = new byte[byteBuffer.remaining()];
        this.apdu = bArr;
        byteBuffer.get(bArr);
        parse();
    }

    public CommandAPDU(int i10, int i11, int i12, int i13) {
        this(i10, i11, i12, i13, (byte[]) null, 0, 0, 0);
    }

    public CommandAPDU(int i10, int i11, int i12, int i13, int i14) {
        this(i10, i11, i12, i13, (byte[]) null, 0, 0, i14);
    }

    public CommandAPDU(int i10, int i11, int i12, int i13, byte[] bArr) {
        this(i10, i11, i12, i13, bArr, 0, arrayLength(bArr), 0);
    }

    public CommandAPDU(int i10, int i11, int i12, int i13, byte[] bArr, int i14, int i15) {
        this(i10, i11, i12, i13, bArr, i14, i15, 0);
    }

    public CommandAPDU(int i10, int i11, int i12, int i13, byte[] bArr, int i14) {
        this(i10, i11, i12, i13, bArr, 0, arrayLength(bArr), i14);
    }

    public CommandAPDU(int i10, int i11, int i12, int i13, byte[] bArr, int i14, int i15, int i16) {
        byte b10;
        byte[] bArr2 = bArr;
        int i17 = i14;
        int i18 = i15;
        int i19 = i16;
        checkArrayBounds(bArr2, i17, i18);
        if (i18 > 65535) {
            throw new IllegalArgumentException("dataLength is too large");
        } else if (i19 < 0) {
            throw new IllegalArgumentException("ne must not be negative");
        } else if (i19 <= 65536) {
            this.f44026ne = i19;
            this.f44025nc = i18;
            byte b11 = 0;
            if (i18 == 0) {
                if (i19 == 0) {
                    this.apdu = new byte[4];
                    setHeader(i10, i11, i12, i13);
                } else if (i19 <= 256) {
                    b11 = i19 != 256 ? (byte) i19 : b11;
                    this.apdu = new byte[5];
                    setHeader(i10, i11, i12, i13);
                    this.apdu[4] = b11;
                } else {
                    if (i19 == 65536) {
                        b10 = 0;
                    } else {
                        b11 = (byte) (i19 >> 8);
                        b10 = (byte) i19;
                    }
                    this.apdu = new byte[7];
                    setHeader(i10, i11, i12, i13);
                    byte[] bArr3 = this.apdu;
                    bArr3[5] = b11;
                    bArr3[6] = b10;
                }
            } else if (i19 == 0) {
                if (i18 <= 255) {
                    this.apdu = new byte[(i18 + 5)];
                    setHeader(i10, i11, i12, i13);
                    byte[] bArr4 = this.apdu;
                    bArr4[4] = (byte) i18;
                    this.dataOffset = 5;
                    System.arraycopy(bArr2, i17, bArr4, 5, i18);
                    return;
                }
                this.apdu = new byte[(i18 + 7)];
                setHeader(i10, i11, i12, i13);
                byte[] bArr5 = this.apdu;
                bArr5[4] = 0;
                bArr5[5] = (byte) (i18 >> 8);
                bArr5[6] = (byte) i18;
                this.dataOffset = 7;
                System.arraycopy(bArr2, i17, bArr5, 7, i18);
            } else if (i18 > 255 || i19 > 256) {
                this.apdu = new byte[(i18 + 9)];
                setHeader(i10, i11, i12, i13);
                byte[] bArr6 = this.apdu;
                bArr6[4] = 0;
                bArr6[5] = (byte) (i18 >> 8);
                bArr6[6] = (byte) i18;
                this.dataOffset = 7;
                System.arraycopy(bArr2, i17, bArr6, 7, i18);
                if (i19 != 65536) {
                    byte[] bArr7 = this.apdu;
                    int length = bArr7.length - 2;
                    bArr7[length] = (byte) (i19 >> 8);
                    bArr7[length + 1] = (byte) i19;
                }
            } else {
                this.apdu = new byte[(i18 + 6)];
                setHeader(i10, i11, i12, i13);
                byte[] bArr8 = this.apdu;
                bArr8[4] = (byte) i18;
                this.dataOffset = 5;
                System.arraycopy(bArr2, i17, bArr8, 5, i18);
                byte[] bArr9 = this.apdu;
                bArr9[bArr9.length - 1] = i19 != 256 ? (byte) i19 : b11;
            }
        } else {
            throw new IllegalArgumentException("ne is too large");
        }
    }
}
