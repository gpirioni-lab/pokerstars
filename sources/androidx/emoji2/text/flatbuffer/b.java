package androidx.emoji2.text.flatbuffer;

import androidx.emoji2.text.flatbuffer.a;
import java.nio.ByteBuffer;

public final class b extends a {
    public static String c(byte[] bArr, int i10, int i11) {
        if ((i10 | i11 | ((bArr.length - i10) - i11)) >= 0) {
            int i12 = i10 + i11;
            char[] cArr = new char[i11];
            int i13 = 0;
            while (r12 < i12) {
                byte b10 = bArr[r12];
                if (!a.C0073a.g(b10)) {
                    break;
                }
                i10 = r12 + 1;
                a.C0073a.b(b10, cArr, i13);
                i13++;
            }
            int i14 = i13;
            while (r12 < i12) {
                int i15 = r12 + 1;
                byte b11 = bArr[r12];
                if (a.C0073a.g(b11)) {
                    int i16 = i14 + 1;
                    a.C0073a.b(b11, cArr, i14);
                    while (i15 < i12) {
                        byte b12 = bArr[i15];
                        if (!a.C0073a.g(b12)) {
                            break;
                        }
                        i15++;
                        a.C0073a.b(b12, cArr, i16);
                        i16++;
                    }
                    r12 = i15;
                    i14 = i16;
                } else if (a.C0073a.i(b11)) {
                    if (i15 < i12) {
                        a.C0073a.d(b11, bArr[i15], cArr, i14);
                        r12 = i15 + 1;
                        i14++;
                    } else {
                        throw new IllegalArgumentException("Invalid UTF-8");
                    }
                } else if (a.C0073a.h(b11)) {
                    if (i15 < i12 - 1) {
                        int i17 = i15 + 1;
                        a.C0073a.c(b11, bArr[i15], bArr[i17], cArr, i14);
                        r12 = i17 + 1;
                        i14++;
                    } else {
                        throw new IllegalArgumentException("Invalid UTF-8");
                    }
                } else if (i15 < i12 - 2) {
                    int i18 = i15 + 1;
                    byte b13 = bArr[i15];
                    int i19 = i18 + 1;
                    a.C0073a.a(b11, b13, bArr[i18], bArr[i19], cArr, i14);
                    r12 = i19 + 1;
                    i14 = i14 + 1 + 1;
                } else {
                    throw new IllegalArgumentException("Invalid UTF-8");
                }
            }
            return new String(cArr, 0, i14);
        }
        throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", new Object[]{Integer.valueOf(bArr.length), Integer.valueOf(i10), Integer.valueOf(i11)}));
    }

    public static String d(ByteBuffer byteBuffer, int i10, int i11) {
        if ((i10 | i11 | ((byteBuffer.limit() - i10) - i11)) >= 0) {
            int i12 = i10 + i11;
            char[] cArr = new char[i11];
            int i13 = 0;
            while (r12 < i12) {
                byte b10 = byteBuffer.get(r12);
                if (!a.C0073a.g(b10)) {
                    break;
                }
                i10 = r12 + 1;
                a.C0073a.b(b10, cArr, i13);
                i13++;
            }
            int i14 = i13;
            while (r12 < i12) {
                int i15 = r12 + 1;
                byte b11 = byteBuffer.get(r12);
                if (a.C0073a.g(b11)) {
                    int i16 = i14 + 1;
                    a.C0073a.b(b11, cArr, i14);
                    while (i15 < i12) {
                        byte b12 = byteBuffer.get(i15);
                        if (!a.C0073a.g(b12)) {
                            break;
                        }
                        i15++;
                        a.C0073a.b(b12, cArr, i16);
                        i16++;
                    }
                    r12 = i15;
                    i14 = i16;
                } else if (a.C0073a.i(b11)) {
                    if (i15 < i12) {
                        a.C0073a.d(b11, byteBuffer.get(i15), cArr, i14);
                        r12 = i15 + 1;
                        i14++;
                    } else {
                        throw new IllegalArgumentException("Invalid UTF-8");
                    }
                } else if (a.C0073a.h(b11)) {
                    if (i15 < i12 - 1) {
                        int i17 = i15 + 1;
                        a.C0073a.c(b11, byteBuffer.get(i15), byteBuffer.get(i17), cArr, i14);
                        r12 = i17 + 1;
                        i14++;
                    } else {
                        throw new IllegalArgumentException("Invalid UTF-8");
                    }
                } else if (i15 < i12 - 2) {
                    int i18 = i15 + 1;
                    byte b13 = byteBuffer.get(i15);
                    int i19 = i18 + 1;
                    a.C0073a.a(b11, b13, byteBuffer.get(i18), byteBuffer.get(i19), cArr, i14);
                    r12 = i19 + 1;
                    i14 = i14 + 1 + 1;
                } else {
                    throw new IllegalArgumentException("Invalid UTF-8");
                }
            }
            return new String(cArr, 0, i14);
        }
        throw new ArrayIndexOutOfBoundsException(String.format("buffer limit=%d, index=%d, limit=%d", new Object[]{Integer.valueOf(byteBuffer.limit()), Integer.valueOf(i10), Integer.valueOf(i11)}));
    }

    public String a(ByteBuffer byteBuffer, int i10, int i11) throws IllegalArgumentException {
        if (byteBuffer.hasArray()) {
            return c(byteBuffer.array(), byteBuffer.arrayOffset() + i10, i11);
        }
        return d(byteBuffer, i10, i11);
    }
}
