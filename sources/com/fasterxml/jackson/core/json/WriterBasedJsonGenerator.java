package com.fasterxml.jackson.core.json;

import com.fasterxml.jackson.core.Base64Variant;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.d;
import com.fasterxml.jackson.core.g;
import com.fasterxml.jackson.core.i;
import com.fasterxml.jackson.core.io.IOContext;
import com.fasterxml.jackson.core.io.NumberOutput;
import com.fasterxml.jackson.core.io.a;
import com.fasterxml.jackson.core.j;
import com.fasterxml.jackson.core.k;
import com.google.common.primitives.UnsignedBytes;
import java.io.IOException;
import java.io.InputStream;
import java.io.Writer;
import java.math.BigDecimal;
import java.math.BigInteger;

public class WriterBasedJsonGenerator extends JsonGeneratorImpl {

    /* renamed from: w  reason: collision with root package name */
    protected static final char[] f9236w = a.d();

    /* renamed from: n  reason: collision with root package name */
    protected final Writer f9237n;

    /* renamed from: o  reason: collision with root package name */
    protected char f9238o = '\"';

    /* renamed from: p  reason: collision with root package name */
    protected char[] f9239p;

    /* renamed from: q  reason: collision with root package name */
    protected int f9240q;

    /* renamed from: r  reason: collision with root package name */
    protected int f9241r;

    /* renamed from: s  reason: collision with root package name */
    protected int f9242s;

    /* renamed from: t  reason: collision with root package name */
    protected char[] f9243t;

    /* renamed from: u  reason: collision with root package name */
    protected k f9244u;

    /* renamed from: v  reason: collision with root package name */
    protected char[] f9245v;

    public WriterBasedJsonGenerator(IOContext iOContext, int i10, i iVar, Writer writer) {
        super(iOContext, i10, iVar);
        this.f9237n = writer;
        char[] b10 = iOContext.b();
        this.f9239p = b10;
        this.f9242s = b10.length;
    }

    private void I1(String str) throws IOException {
        int i10 = this.f9242s;
        int i11 = this.f9241r;
        int i12 = i10 - i11;
        str.getChars(0, i12, this.f9239p, i11);
        this.f9241r += i12;
        _flushBuffer();
        int length = str.length() - i12;
        while (true) {
            int i13 = this.f9242s;
            if (length > i13) {
                int i14 = i12 + i13;
                str.getChars(i12, i14, this.f9239p, 0);
                this.f9240q = 0;
                this.f9241r = i13;
                _flushBuffer();
                length -= i13;
                i12 = i14;
            } else {
                str.getChars(i12, i12 + length, this.f9239p, 0);
                this.f9240q = 0;
                this.f9241r = length;
                return;
            }
        }
    }

    private char[] _allocateCopyBuffer() {
        if (this.f9245v == null) {
            this.f9245v = this.f9188h.c(2000);
        }
        return this.f9245v;
    }

    private char[] _allocateEntityBuffer() {
        char[] cArr = new char[14];
        cArr[0] = '\\';
        cArr[2] = '\\';
        cArr[3] = 'u';
        cArr[4] = '0';
        cArr[5] = '0';
        cArr[8] = '\\';
        cArr[9] = 'u';
        this.f9243t = cArr;
        return cArr;
    }

    private void _appendCharacterEscape(char c10, int i10) throws IOException, d {
        int i11;
        if (i10 >= 0) {
            if (this.f9241r + 2 > this.f9242s) {
                _flushBuffer();
            }
            char[] cArr = this.f9239p;
            int i12 = this.f9241r;
            int i13 = i12 + 1;
            cArr[i12] = '\\';
            this.f9241r = i13 + 1;
            cArr[i13] = (char) i10;
        } else if (i10 != -2) {
            if (this.f9241r + 5 >= this.f9242s) {
                _flushBuffer();
            }
            int i14 = this.f9241r;
            char[] cArr2 = this.f9239p;
            int i15 = i14 + 1;
            cArr2[i14] = '\\';
            int i16 = i15 + 1;
            cArr2[i15] = 'u';
            if (c10 > 255) {
                int i17 = 255 & (c10 >> 8);
                int i18 = i16 + 1;
                char[] cArr3 = f9236w;
                cArr2[i16] = cArr3[i17 >> 4];
                i11 = i18 + 1;
                cArr2[i18] = cArr3[i17 & 15];
                c10 = (char) (c10 & 255);
            } else {
                int i19 = i16 + 1;
                cArr2[i16] = '0';
                i11 = i19 + 1;
                cArr2[i19] = '0';
            }
            int i20 = i11 + 1;
            char[] cArr4 = f9236w;
            cArr2[i11] = cArr4[c10 >> 4];
            cArr2[i20] = cArr4[c10 & 15];
            this.f9241r = i20 + 1;
        } else {
            k kVar = this.f9244u;
            kVar.getClass();
            String value = kVar.getValue();
            this.f9244u = null;
            int length = value.length();
            if (this.f9241r + length > this.f9242s) {
                _flushBuffer();
                if (length > this.f9242s) {
                    this.f9237n.write(value);
                    return;
                }
            }
            value.getChars(0, length, this.f9239p, this.f9241r);
            this.f9241r += length;
        }
    }

    private void _prependOrWriteCharacterEscape(char c10, int i10) throws IOException, d {
        int i11;
        if (i10 >= 0) {
            int i12 = this.f9241r;
            if (i12 >= 2) {
                int i13 = i12 - 2;
                this.f9240q = i13;
                char[] cArr = this.f9239p;
                cArr[i13] = '\\';
                cArr[i13 + 1] = (char) i10;
                return;
            }
            char[] cArr2 = this.f9243t;
            if (cArr2 == null) {
                cArr2 = _allocateEntityBuffer();
            }
            this.f9240q = this.f9241r;
            cArr2[1] = (char) i10;
            this.f9237n.write(cArr2, 0, 2);
        } else if (i10 != -2) {
            int i14 = this.f9241r;
            if (i14 >= 6) {
                char[] cArr3 = this.f9239p;
                int i15 = i14 - 6;
                this.f9240q = i15;
                cArr3[i15] = '\\';
                int i16 = i15 + 1;
                cArr3[i16] = 'u';
                if (c10 > 255) {
                    int i17 = (c10 >> 8) & 255;
                    int i18 = i16 + 1;
                    char[] cArr4 = f9236w;
                    cArr3[i18] = cArr4[i17 >> 4];
                    i11 = i18 + 1;
                    cArr3[i11] = cArr4[i17 & 15];
                    c10 = (char) (c10 & 255);
                } else {
                    int i19 = i16 + 1;
                    cArr3[i19] = '0';
                    i11 = i19 + 1;
                    cArr3[i11] = '0';
                }
                int i20 = i11 + 1;
                char[] cArr5 = f9236w;
                cArr3[i20] = cArr5[c10 >> 4];
                cArr3[i20 + 1] = cArr5[c10 & 15];
                return;
            }
            char[] cArr6 = this.f9243t;
            if (cArr6 == null) {
                cArr6 = _allocateEntityBuffer();
            }
            this.f9240q = this.f9241r;
            if (c10 > 255) {
                int i21 = (c10 >> 8) & 255;
                char c11 = c10 & 255;
                char[] cArr7 = f9236w;
                cArr6[10] = cArr7[i21 >> 4];
                cArr6[11] = cArr7[i21 & 15];
                cArr6[12] = cArr7[c11 >> 4];
                cArr6[13] = cArr7[c11 & 15];
                this.f9237n.write(cArr6, 8, 6);
                return;
            }
            char[] cArr8 = f9236w;
            cArr6[6] = cArr8[c10 >> 4];
            cArr6[7] = cArr8[c10 & 15];
            this.f9237n.write(cArr6, 2, 6);
        } else {
            k kVar = this.f9244u;
            kVar.getClass();
            String value = kVar.getValue();
            this.f9244u = null;
            int length = value.length();
            int i22 = this.f9241r;
            if (i22 >= length) {
                int i23 = i22 - length;
                this.f9240q = i23;
                value.getChars(0, length, this.f9239p, i23);
                return;
            }
            this.f9240q = i22;
            this.f9237n.write(value);
        }
    }

    private int _readMore(InputStream inputStream, byte[] bArr, int i10, int i11, int i12) throws IOException {
        int i13 = 0;
        while (i10 < i11) {
            bArr[i13] = bArr[i10];
            i13++;
            i10++;
        }
        int min = Math.min(i12, bArr.length);
        do {
            int i14 = min - i13;
            if (i14 == 0) {
                break;
            }
            int read = inputStream.read(bArr, i13, i14);
            if (read < 0) {
                return i13;
            }
            i13 += read;
        } while (i13 < 3);
        return i13;
    }

    private void _writeLongString(String str) throws IOException {
        _flushBuffer();
        int length = str.length();
        int i10 = 0;
        while (true) {
            int i11 = this.f9242s;
            if (i10 + i11 > length) {
                i11 = length - i10;
            }
            int i12 = i10 + i11;
            str.getChars(i10, i12, this.f9239p, 0);
            int i13 = this.f9190j;
            if (i13 != 0) {
                _writeSegmentASCII(i11, i13);
            } else {
                _writeSegment(i11);
            }
            if (i12 < length) {
                i10 = i12;
            } else {
                return;
            }
        }
    }

    private final void _writeNull() throws IOException {
        if (this.f9241r + 4 >= this.f9242s) {
            _flushBuffer();
        }
        int i10 = this.f9241r;
        char[] cArr = this.f9239p;
        cArr[i10] = 'n';
        int i11 = i10 + 1;
        cArr[i11] = 'u';
        int i12 = i11 + 1;
        cArr[i12] = 'l';
        int i13 = i12 + 1;
        cArr[i13] = 'l';
        this.f9241r = i13 + 1;
    }

    private void _writeQuotedInt(int i10) throws IOException {
        if (this.f9241r + 13 >= this.f9242s) {
            _flushBuffer();
        }
        char[] cArr = this.f9239p;
        int i11 = this.f9241r;
        int i12 = i11 + 1;
        this.f9241r = i12;
        cArr[i11] = this.f9238o;
        int b10 = NumberOutput.b(i10, cArr, i12);
        char[] cArr2 = this.f9239p;
        this.f9241r = b10 + 1;
        cArr2[b10] = this.f9238o;
    }

    private void _writeQuotedLong(long j10) throws IOException {
        if (this.f9241r + 23 >= this.f9242s) {
            _flushBuffer();
        }
        char[] cArr = this.f9239p;
        int i10 = this.f9241r;
        int i11 = i10 + 1;
        this.f9241r = i11;
        cArr[i10] = this.f9238o;
        int d10 = NumberOutput.d(j10, cArr, i11);
        char[] cArr2 = this.f9239p;
        this.f9241r = d10 + 1;
        cArr2[d10] = this.f9238o;
    }

    private void _writeQuotedRaw(String str) throws IOException {
        if (this.f9241r >= this.f9242s) {
            _flushBuffer();
        }
        char[] cArr = this.f9239p;
        int i10 = this.f9241r;
        this.f9241r = i10 + 1;
        cArr[i10] = this.f9238o;
        s1(str);
        if (this.f9241r >= this.f9242s) {
            _flushBuffer();
        }
        char[] cArr2 = this.f9239p;
        int i11 = this.f9241r;
        this.f9241r = i11 + 1;
        cArr2[i11] = this.f9238o;
    }

    private void _writeQuotedShort(short s10) throws IOException {
        if (this.f9241r + 8 >= this.f9242s) {
            _flushBuffer();
        }
        char[] cArr = this.f9239p;
        int i10 = this.f9241r;
        int i11 = i10 + 1;
        this.f9241r = i11;
        cArr[i10] = this.f9238o;
        int b10 = NumberOutput.b(s10, cArr, i11);
        char[] cArr2 = this.f9239p;
        this.f9241r = b10 + 1;
        cArr2[b10] = this.f9238o;
    }

    private void _writeSegment(int i10) throws IOException {
        char[] cArr;
        char c10;
        int[] iArr = this.f9189i;
        int length = iArr.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < i10) {
            do {
                cArr = this.f9239p;
                c10 = cArr[i11];
                if ((c10 < length && iArr[c10] != 0) || (i11 = i11 + 1) >= i10) {
                    int i13 = i11 - i12;
                }
                cArr = this.f9239p;
                c10 = cArr[i11];
                break;
            } while ((i11 = i11 + 1) >= i10);
            int i132 = i11 - i12;
            if (i132 > 0) {
                this.f9237n.write(cArr, i12, i132);
                if (i11 >= i10) {
                    return;
                }
            }
            i11++;
            i12 = _prependOrWriteCharacterEscape(this.f9239p, i11, i10, c10, iArr[c10]);
        }
    }

    private void _writeSegmentASCII(int i10, int i11) throws IOException, d {
        char[] cArr;
        char c10;
        int[] iArr = this.f9189i;
        int min = Math.min(iArr.length, i11 + 1);
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        while (i12 < i10) {
            while (true) {
                cArr = this.f9239p;
                c10 = cArr[i12];
                if (c10 >= min) {
                    if (c10 > i11) {
                        i14 = -1;
                        break;
                    }
                } else {
                    i14 = iArr[c10];
                    if (i14 != 0) {
                        break;
                    }
                }
                i12++;
                if (i12 >= i10) {
                    break;
                }
            }
            int i15 = i12 - i13;
            if (i15 > 0) {
                this.f9237n.write(cArr, i13, i15);
                if (i12 >= i10) {
                    return;
                }
            }
            i12++;
            i13 = _prependOrWriteCharacterEscape(this.f9239p, i12, i10, c10, i14);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:27:0x0026 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:7:0x001b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void _writeSegmentCustom(int r13) throws java.io.IOException, com.fasterxml.jackson.core.d {
        /*
            r12 = this;
            int[] r0 = r12.f9189i
            int r1 = r12.f9190j
            r2 = 1
            if (r1 >= r2) goto L_0x000a
            r1 = 65535(0xffff, float:9.1834E-41)
        L_0x000a:
            int r2 = r0.length
            int r3 = r1 + 1
            int r2 = java.lang.Math.min(r2, r3)
            r3 = 0
            r4 = 0
        L_0x0013:
            if (r3 >= r13) goto L_0x0044
        L_0x0015:
            char[] r5 = r12.f9239p
            char r10 = r5[r3]
            if (r10 >= r2) goto L_0x0026
            r6 = r0[r10]
            if (r6 == 0) goto L_0x0021
        L_0x001f:
            r11 = r6
            goto L_0x002a
        L_0x0021:
            int r3 = r3 + 1
            if (r3 < r13) goto L_0x0015
            goto L_0x001f
        L_0x0026:
            if (r10 <= r1) goto L_0x0042
            r6 = -1
            r11 = -1
        L_0x002a:
            int r6 = r3 - r4
            if (r6 <= 0) goto L_0x0036
            java.io.Writer r7 = r12.f9237n
            r7.write(r5, r4, r6)
            if (r3 < r13) goto L_0x0036
            goto L_0x0044
        L_0x0036:
            int r3 = r3 + 1
            char[] r7 = r12.f9239p
            r6 = r12
            r8 = r3
            r9 = r13
            int r4 = r6._prependOrWriteCharacterEscape(r7, r8, r9, r10, r11)
            goto L_0x0013
        L_0x0042:
            r13 = 0
            throw r13
        L_0x0044:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.json.WriterBasedJsonGenerator._writeSegmentCustom(int):void");
    }

    private void _writeString(String str) throws IOException {
        int length = str.length();
        int i10 = this.f9242s;
        if (length > i10) {
            _writeLongString(str);
            return;
        }
        if (this.f9241r + length > i10) {
            _flushBuffer();
        }
        str.getChars(0, length, this.f9239p, this.f9241r);
        int i11 = this.f9190j;
        if (i11 != 0) {
            _writeStringASCII(length, i11);
        } else {
            _writeString2(length);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0020, code lost:
        r2 = r6.f9239p;
        r3 = r6.f9241r;
        r6.f9241r = r3 + 1;
        r2 = r2[r3];
        _prependOrWriteCharacterEscape(r2, r7[r2]);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0016, code lost:
        r4 = r6.f9240q;
        r3 = r3 - r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0019, code lost:
        if (r3 <= 0) goto L_0x0020;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x001b, code lost:
        r6.f9237n.write(r2, r4, r3);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void _writeString2(int r7) throws java.io.IOException {
        /*
            r6 = this;
            int r0 = r6.f9241r
            int r0 = r0 + r7
            int[] r7 = r6.f9189i
            int r1 = r7.length
        L_0x0006:
            int r2 = r6.f9241r
            if (r2 >= r0) goto L_0x0036
        L_0x000a:
            char[] r2 = r6.f9239p
            int r3 = r6.f9241r
            char r4 = r2[r3]
            if (r4 >= r1) goto L_0x0030
            r4 = r7[r4]
            if (r4 == 0) goto L_0x0030
            int r4 = r6.f9240q
            int r3 = r3 - r4
            if (r3 <= 0) goto L_0x0020
            java.io.Writer r5 = r6.f9237n
            r5.write(r2, r4, r3)
        L_0x0020:
            char[] r2 = r6.f9239p
            int r3 = r6.f9241r
            int r4 = r3 + 1
            r6.f9241r = r4
            char r2 = r2[r3]
            r3 = r7[r2]
            r6._prependOrWriteCharacterEscape(r2, r3)
            goto L_0x0006
        L_0x0030:
            int r3 = r3 + 1
            r6.f9241r = r3
            if (r3 < r0) goto L_0x000a
        L_0x0036:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.json.WriterBasedJsonGenerator._writeString2(int):void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x003a A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void _writeStringASCII(int r9, int r10) throws java.io.IOException, com.fasterxml.jackson.core.d {
        /*
            r8 = this;
            int r0 = r8.f9241r
            int r0 = r0 + r9
            int[] r9 = r8.f9189i
            int r1 = r9.length
            int r2 = r10 + 1
            int r1 = java.lang.Math.min(r1, r2)
        L_0x000c:
            int r2 = r8.f9241r
            if (r2 >= r0) goto L_0x003a
        L_0x0010:
            char[] r2 = r8.f9239p
            int r3 = r8.f9241r
            char r4 = r2[r3]
            if (r4 >= r1) goto L_0x001d
            r5 = r9[r4]
            if (r5 == 0) goto L_0x0034
            goto L_0x0020
        L_0x001d:
            if (r4 <= r10) goto L_0x0034
            r5 = -1
        L_0x0020:
            int r6 = r8.f9240q
            int r3 = r3 - r6
            if (r3 <= 0) goto L_0x002a
            java.io.Writer r7 = r8.f9237n
            r7.write(r2, r6, r3)
        L_0x002a:
            int r2 = r8.f9241r
            int r2 = r2 + 1
            r8.f9241r = r2
            r8._prependOrWriteCharacterEscape(r4, r5)
            goto L_0x000c
        L_0x0034:
            int r3 = r3 + 1
            r8.f9241r = r3
            if (r3 < r0) goto L_0x0010
        L_0x003a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.json.WriterBasedJsonGenerator._writeStringASCII(int, int):void");
    }

    private void _writeStringCustom(int i10) throws IOException, d {
        char[] cArr;
        int i11;
        char c10;
        int i12;
        int i13 = this.f9241r + i10;
        int[] iArr = this.f9189i;
        int i14 = this.f9190j;
        if (i14 < 1) {
            i14 = 65535;
        }
        int min = Math.min(iArr.length, i14 + 1);
        while (this.f9241r < i13) {
            while (true) {
                cArr = this.f9239p;
                i11 = this.f9241r;
                c10 = cArr[i11];
                if (c10 < min) {
                    i12 = iArr[c10];
                    if (i12 != 0) {
                        break;
                    }
                    int i15 = i11 + 1;
                    this.f9241r = i15;
                    if (i15 >= i13) {
                        return;
                    }
                } else if (c10 > i14) {
                    i12 = -1;
                } else {
                    throw null;
                }
            }
            int i16 = this.f9240q;
            int i17 = i11 - i16;
            if (i17 > 0) {
                this.f9237n.write(cArr, i16, i17);
            }
            this.f9241r++;
            _prependOrWriteCharacterEscape(c10, i12);
        }
    }

    public void A1(k kVar) throws IOException {
        _verifyValueWrite("write a string");
        if (this.f9241r >= this.f9242s) {
            _flushBuffer();
        }
        char[] cArr = this.f9239p;
        int i10 = this.f9241r;
        this.f9241r = i10 + 1;
        cArr[i10] = this.f9238o;
        char[] a10 = kVar.a();
        int length = a10.length;
        if (length < 32) {
            if (length > this.f9242s - this.f9241r) {
                _flushBuffer();
            }
            System.arraycopy(a10, 0, this.f9239p, this.f9241r, length);
            this.f9241r += length;
        } else {
            _flushBuffer();
            this.f9237n.write(a10, 0, length);
        }
        if (this.f9241r >= this.f9242s) {
            _flushBuffer();
        }
        char[] cArr2 = this.f9239p;
        int i11 = this.f9241r;
        this.f9241r = i11 + 1;
        cArr2[i11] = this.f9238o;
    }

    public void B1(String str) throws IOException {
        _verifyValueWrite("write a string");
        if (str == null) {
            _writeNull();
            return;
        }
        if (this.f9241r >= this.f9242s) {
            _flushBuffer();
        }
        char[] cArr = this.f9239p;
        int i10 = this.f9241r;
        this.f9241r = i10 + 1;
        cArr[i10] = this.f9238o;
        _writeString(str);
        if (this.f9241r >= this.f9242s) {
            _flushBuffer();
        }
        char[] cArr2 = this.f9239p;
        int i11 = this.f9241r;
        this.f9241r = i11 + 1;
        cArr2[i11] = this.f9238o;
    }

    public void C1(char[] cArr, int i10, int i11) throws IOException {
        _verifyValueWrite("write a string");
        if (this.f9241r >= this.f9242s) {
            _flushBuffer();
        }
        char[] cArr2 = this.f9239p;
        int i12 = this.f9241r;
        this.f9241r = i12 + 1;
        cArr2[i12] = this.f9238o;
        _writeString(cArr, i10, i11);
        if (this.f9241r >= this.f9242s) {
            _flushBuffer();
        }
        char[] cArr3 = this.f9239p;
        int i13 = this.f9241r;
        this.f9241r = i13 + 1;
        cArr3[i13] = this.f9238o;
    }

    public void X0(boolean z10) throws IOException {
        int i10;
        _verifyValueWrite("write a boolean value");
        if (this.f9241r + 5 >= this.f9242s) {
            _flushBuffer();
        }
        int i11 = this.f9241r;
        char[] cArr = this.f9239p;
        if (z10) {
            cArr[i11] = 't';
            int i12 = i11 + 1;
            cArr[i12] = 'r';
            int i13 = i12 + 1;
            cArr[i13] = 'u';
            i10 = i13 + 1;
            cArr[i10] = 'e';
        } else {
            cArr[i11] = 'f';
            int i14 = i11 + 1;
            cArr[i14] = 'a';
            int i15 = i14 + 1;
            cArr[i15] = 'l';
            int i16 = i15 + 1;
            cArr[i16] = 's';
            i10 = i16 + 1;
            cArr[i10] = 'e';
        }
        this.f9241r = i10 + 1;
    }

    public void Z0() throws IOException {
        if (!this.f9051e.f()) {
            _reportError("Current context not Array but " + this.f9051e.j());
        }
        j jVar = this.f9029a;
        if (jVar != null) {
            jVar.g(this, this.f9051e.d());
        } else {
            if (this.f9241r >= this.f9242s) {
                _flushBuffer();
            }
            char[] cArr = this.f9239p;
            int i10 = this.f9241r;
            this.f9241r = i10 + 1;
            cArr[i10] = ']';
        }
        this.f9051e = this.f9051e.k();
    }

    /* access modifiers changed from: protected */
    public void _flushBuffer() throws IOException {
        int i10 = this.f9241r;
        int i11 = this.f9240q;
        int i12 = i10 - i11;
        if (i12 > 0) {
            this.f9240q = 0;
            this.f9241r = 0;
            this.f9237n.write(this.f9239p, i11, i12);
        }
    }

    /* access modifiers changed from: protected */
    public void _releaseBuffers() {
        char[] cArr = this.f9239p;
        if (cArr != null) {
            this.f9239p = null;
            this.f9188h.m(cArr);
        }
        char[] cArr2 = this.f9245v;
        if (cArr2 != null) {
            this.f9245v = null;
            this.f9188h.n(cArr2);
        }
    }

    /* access modifiers changed from: protected */
    public final void _verifyValueWrite(String str) throws IOException {
        char c10;
        int t10 = this.f9051e.t();
        if (this.f9029a != null) {
            _verifyPrettyValueWrite(str, t10);
            return;
        }
        if (t10 == 1) {
            c10 = ',';
        } else if (t10 == 2) {
            c10 = ':';
        } else if (t10 == 3) {
            k kVar = this.f9191k;
            if (kVar != null) {
                s1(kVar.getValue());
                return;
            }
            return;
        } else if (t10 == 5) {
            _reportCantWriteValueExpectName(str);
            return;
        } else {
            return;
        }
        if (this.f9241r >= this.f9242s) {
            _flushBuffer();
        }
        char[] cArr = this.f9239p;
        int i10 = this.f9241r;
        this.f9241r = i10 + 1;
        cArr[i10] = c10;
    }

    /* access modifiers changed from: protected */
    public final void _writeBinary(Base64Variant base64Variant, byte[] bArr, int i10, int i11) throws IOException, d {
        int i12 = i11 - 3;
        int i13 = this.f9242s - 6;
        int m10 = base64Variant.m() >> 2;
        while (i10 <= i12) {
            if (this.f9241r > i13) {
                _flushBuffer();
            }
            int i14 = i10 + 1;
            int i15 = i14 + 1;
            int i16 = i15 + 1;
            int h10 = base64Variant.h((((bArr[i10] << 8) | (bArr[i14] & UnsignedBytes.MAX_VALUE)) << 8) | (bArr[i15] & UnsignedBytes.MAX_VALUE), this.f9239p, this.f9241r);
            this.f9241r = h10;
            m10--;
            if (m10 <= 0) {
                char[] cArr = this.f9239p;
                int i17 = h10 + 1;
                cArr[h10] = '\\';
                this.f9241r = i17 + 1;
                cArr[i17] = 'n';
                m10 = base64Variant.m() >> 2;
            }
            i10 = i16;
        }
        int i18 = i11 - i10;
        if (i18 > 0) {
            if (this.f9241r > i13) {
                _flushBuffer();
            }
            int i19 = i10 + 1;
            int i20 = bArr[i10] << 16;
            if (i18 == 2) {
                i20 |= (bArr[i19] & UnsignedBytes.MAX_VALUE) << 8;
            }
            this.f9241r = base64Variant.k(i20, i18, this.f9239p, this.f9241r);
        }
    }

    /* access modifiers changed from: protected */
    public final void _writeFieldName(String str, boolean z10) throws IOException {
        if (this.f9029a != null) {
            _writePPFieldName(str, z10);
            return;
        }
        if (this.f9241r + 1 >= this.f9242s) {
            _flushBuffer();
        }
        if (z10) {
            char[] cArr = this.f9239p;
            int i10 = this.f9241r;
            this.f9241r = i10 + 1;
            cArr[i10] = ',';
        }
        if (this.f9192l) {
            _writeString(str);
            return;
        }
        char[] cArr2 = this.f9239p;
        int i11 = this.f9241r;
        this.f9241r = i11 + 1;
        cArr2[i11] = this.f9238o;
        _writeString(str);
        if (this.f9241r >= this.f9242s) {
            _flushBuffer();
        }
        char[] cArr3 = this.f9239p;
        int i12 = this.f9241r;
        this.f9241r = i12 + 1;
        cArr3[i12] = this.f9238o;
    }

    /* access modifiers changed from: protected */
    public final void _writePPFieldName(String str, boolean z10) throws IOException {
        if (z10) {
            this.f9029a.f(this);
        } else {
            this.f9029a.d(this);
        }
        if (this.f9192l) {
            _writeString(str);
            return;
        }
        if (this.f9241r >= this.f9242s) {
            _flushBuffer();
        }
        char[] cArr = this.f9239p;
        int i10 = this.f9241r;
        this.f9241r = i10 + 1;
        cArr[i10] = this.f9238o;
        _writeString(str);
        if (this.f9241r >= this.f9242s) {
            _flushBuffer();
        }
        char[] cArr2 = this.f9239p;
        int i11 = this.f9241r;
        this.f9241r = i11 + 1;
        cArr2[i11] = this.f9238o;
    }

    public void a1() throws IOException {
        if (!this.f9051e.g()) {
            _reportError("Current context not Object but " + this.f9051e.j());
        }
        j jVar = this.f9029a;
        if (jVar != null) {
            jVar.j(this, this.f9051e.d());
        } else {
            if (this.f9241r >= this.f9242s) {
                _flushBuffer();
            }
            char[] cArr = this.f9239p;
            int i10 = this.f9241r;
            this.f9241r = i10 + 1;
            cArr[i10] = '}';
        }
        this.f9051e = this.f9051e.k();
    }

    public void c1(k kVar) throws IOException {
        int s10 = this.f9051e.s(kVar.getValue());
        if (s10 == 4) {
            _reportError("Can not write a field name, expecting a value");
        }
        boolean z10 = true;
        if (s10 != 1) {
            z10 = false;
        }
        _writeFieldName(kVar, z10);
    }

    public void close() throws IOException {
        super.close();
        if (this.f9239p != null && H1(JsonGenerator.b.AUTO_CLOSE_JSON_CONTENT)) {
            while (true) {
                g A = A();
                if (!A.f()) {
                    if (!A.g()) {
                        break;
                    }
                    a1();
                } else {
                    Z0();
                }
            }
        }
        _flushBuffer();
        this.f9240q = 0;
        this.f9241r = 0;
        if (this.f9237n != null) {
            if (this.f9188h.k() || H1(JsonGenerator.b.AUTO_CLOSE_TARGET)) {
                this.f9237n.close();
            } else if (H1(JsonGenerator.b.FLUSH_PASSED_TO_STREAM)) {
                this.f9237n.flush();
            }
        }
        _releaseBuffers();
    }

    public void d1(String str) throws IOException {
        int s10 = this.f9051e.s(str);
        if (s10 == 4) {
            _reportError("Can not write a field name, expecting a value");
        }
        boolean z10 = true;
        if (s10 != 1) {
            z10 = false;
        }
        _writeFieldName(str, z10);
    }

    public void e1() throws IOException {
        _verifyValueWrite("write a null");
        _writeNull();
    }

    public void f1(double d10) throws IOException {
        if (this.f9050d || (H1(JsonGenerator.b.QUOTE_NON_NUMERIC_NUMBERS) && (Double.isNaN(d10) || Double.isInfinite(d10)))) {
            B1(String.valueOf(d10));
            return;
        }
        _verifyValueWrite("write a number");
        s1(String.valueOf(d10));
    }

    public void flush() throws IOException {
        _flushBuffer();
        if (this.f9237n != null && H1(JsonGenerator.b.FLUSH_PASSED_TO_STREAM)) {
            this.f9237n.flush();
        }
    }

    public void g1(float f10) throws IOException {
        if (this.f9050d || (H1(JsonGenerator.b.QUOTE_NON_NUMERIC_NUMBERS) && (Float.isNaN(f10) || Float.isInfinite(f10)))) {
            B1(String.valueOf(f10));
            return;
        }
        _verifyValueWrite("write a number");
        s1(String.valueOf(f10));
    }

    public int h0(Base64Variant base64Variant, InputStream inputStream, int i10) throws IOException, d {
        _verifyValueWrite("write a binary value");
        if (this.f9241r >= this.f9242s) {
            _flushBuffer();
        }
        char[] cArr = this.f9239p;
        int i11 = this.f9241r;
        this.f9241r = i11 + 1;
        cArr[i11] = this.f9238o;
        byte[] a10 = this.f9188h.a();
        if (i10 < 0) {
            try {
                i10 = _writeBinary(base64Variant, inputStream, a10);
            } catch (Throwable th2) {
                this.f9188h.l(a10);
                throw th2;
            }
        } else {
            int _writeBinary = _writeBinary(base64Variant, inputStream, a10, i10);
            if (_writeBinary > 0) {
                _reportError("Too few bytes available: missing " + _writeBinary + " bytes (out of " + i10 + ")");
            }
        }
        this.f9188h.l(a10);
        if (this.f9241r >= this.f9242s) {
            _flushBuffer();
        }
        char[] cArr2 = this.f9239p;
        int i12 = this.f9241r;
        this.f9241r = i12 + 1;
        cArr2[i12] = this.f9238o;
        return i10;
    }

    public void h1(int i10) throws IOException {
        _verifyValueWrite("write a number");
        if (this.f9050d) {
            _writeQuotedInt(i10);
            return;
        }
        if (this.f9241r + 11 >= this.f9242s) {
            _flushBuffer();
        }
        this.f9241r = NumberOutput.b(i10, this.f9239p, this.f9241r);
    }

    public void i1(long j10) throws IOException {
        _verifyValueWrite("write a number");
        if (this.f9050d) {
            _writeQuotedLong(j10);
            return;
        }
        if (this.f9241r + 21 >= this.f9242s) {
            _flushBuffer();
        }
        this.f9241r = NumberOutput.d(j10, this.f9239p, this.f9241r);
    }

    public void j1(String str) throws IOException {
        _verifyValueWrite("write a number");
        if (this.f9050d) {
            _writeQuotedRaw(str);
        } else {
            s1(str);
        }
    }

    public void k1(BigDecimal bigDecimal) throws IOException {
        _verifyValueWrite("write a number");
        if (bigDecimal == null) {
            _writeNull();
        } else if (this.f9050d) {
            _writeQuotedRaw(_asString(bigDecimal));
        } else {
            s1(_asString(bigDecimal));
        }
    }

    public void l1(BigInteger bigInteger) throws IOException {
        _verifyValueWrite("write a number");
        if (bigInteger == null) {
            _writeNull();
        } else if (this.f9050d) {
            _writeQuotedRaw(bigInteger.toString());
        } else {
            s1(bigInteger.toString());
        }
    }

    public void m1(short s10) throws IOException {
        _verifyValueWrite("write a number");
        if (this.f9050d) {
            _writeQuotedShort(s10);
            return;
        }
        if (this.f9241r + 6 >= this.f9242s) {
            _flushBuffer();
        }
        this.f9241r = NumberOutput.b(s10, this.f9239p, this.f9241r);
    }

    public void q1(char c10) throws IOException {
        if (this.f9241r >= this.f9242s) {
            _flushBuffer();
        }
        char[] cArr = this.f9239p;
        int i10 = this.f9241r;
        this.f9241r = i10 + 1;
        cArr[i10] = c10;
    }

    public void r1(k kVar) throws IOException {
        s1(kVar.getValue());
    }

    public void s1(String str) throws IOException {
        int length = str.length();
        int i10 = this.f9242s - this.f9241r;
        if (i10 == 0) {
            _flushBuffer();
            i10 = this.f9242s - this.f9241r;
        }
        if (i10 >= length) {
            str.getChars(0, length, this.f9239p, this.f9241r);
            this.f9241r += length;
            return;
        }
        I1(str);
    }

    public void t1(char[] cArr, int i10, int i11) throws IOException {
        if (i11 < 32) {
            if (i11 > this.f9242s - this.f9241r) {
                _flushBuffer();
            }
            System.arraycopy(cArr, i10, this.f9239p, this.f9241r, i11);
            this.f9241r += i11;
            return;
        }
        _flushBuffer();
        this.f9237n.write(cArr, i10, i11);
    }

    public void w1() throws IOException {
        _verifyValueWrite("start an array");
        this.f9051e = this.f9051e.l();
        j jVar = this.f9029a;
        if (jVar != null) {
            jVar.k(this);
            return;
        }
        if (this.f9241r >= this.f9242s) {
            _flushBuffer();
        }
        char[] cArr = this.f9239p;
        int i10 = this.f9241r;
        this.f9241r = i10 + 1;
        cArr[i10] = '[';
    }

    public void y1() throws IOException {
        _verifyValueWrite("start an object");
        this.f9051e = this.f9051e.m();
        j jVar = this.f9029a;
        if (jVar != null) {
            jVar.a(this);
            return;
        }
        if (this.f9241r >= this.f9242s) {
            _flushBuffer();
        }
        char[] cArr = this.f9239p;
        int i10 = this.f9241r;
        this.f9241r = i10 + 1;
        cArr[i10] = '{';
    }

    public void z0(Base64Variant base64Variant, byte[] bArr, int i10, int i11) throws IOException, d {
        _verifyValueWrite("write a binary value");
        if (this.f9241r >= this.f9242s) {
            _flushBuffer();
        }
        char[] cArr = this.f9239p;
        int i12 = this.f9241r;
        this.f9241r = i12 + 1;
        cArr[i12] = this.f9238o;
        _writeBinary(base64Variant, bArr, i10, i11 + i10);
        if (this.f9241r >= this.f9242s) {
            _flushBuffer();
        }
        char[] cArr2 = this.f9239p;
        int i13 = this.f9241r;
        this.f9241r = i13 + 1;
        cArr2[i13] = this.f9238o;
    }

    public void z1(Object obj) throws IOException {
        _verifyValueWrite("start an object");
        JsonWriteContext m10 = this.f9051e.m();
        this.f9051e = m10;
        if (obj != null) {
            m10.i(obj);
        }
        j jVar = this.f9029a;
        if (jVar != null) {
            jVar.a(this);
            return;
        }
        if (this.f9241r >= this.f9242s) {
            _flushBuffer();
        }
        char[] cArr = this.f9239p;
        int i10 = this.f9241r;
        this.f9241r = i10 + 1;
        cArr[i10] = '{';
    }

    private void _writeString(char[] cArr, int i10, int i11) throws IOException {
        int i12 = this.f9190j;
        if (i12 != 0) {
            _writeStringASCII(cArr, i10, i11, i12);
            return;
        }
        int i13 = i11 + i10;
        int[] iArr = this.f9189i;
        int length = iArr.length;
        while (i10 < i13) {
            int i14 = i10;
            do {
                char c10 = cArr[i14];
                if ((c10 < length && iArr[c10] != 0) || (i14 = i14 + 1) >= i13) {
                    int i15 = i14 - i10;
                }
                char c102 = cArr[i14];
                break;
            } while ((i14 = i14 + 1) >= i13);
            int i152 = i14 - i10;
            if (i152 < 32) {
                if (this.f9241r + i152 > this.f9242s) {
                    _flushBuffer();
                }
                if (i152 > 0) {
                    System.arraycopy(cArr, i10, this.f9239p, this.f9241r, i152);
                    this.f9241r += i152;
                }
            } else {
                _flushBuffer();
                this.f9237n.write(cArr, i10, i152);
            }
            if (i14 < i13) {
                i10 = i14 + 1;
                char c11 = cArr[i14];
                _appendCharacterEscape(c11, iArr[c11]);
            } else {
                return;
            }
        }
    }

    private void _writeStringASCII(char[] cArr, int i10, int i11, int i12) throws IOException, d {
        char c10;
        int i13 = i11 + i10;
        int[] iArr = this.f9189i;
        int min = Math.min(iArr.length, i12 + 1);
        int i14 = 0;
        while (i10 < i13) {
            int i15 = i10;
            while (true) {
                c10 = cArr[i15];
                if (c10 >= min) {
                    if (c10 > i12) {
                        i14 = -1;
                        break;
                    }
                } else {
                    i14 = iArr[c10];
                    if (i14 != 0) {
                        break;
                    }
                }
                i15++;
                if (i15 >= i13) {
                    break;
                }
            }
            int i16 = i15 - i10;
            if (i16 < 32) {
                if (this.f9241r + i16 > this.f9242s) {
                    _flushBuffer();
                }
                if (i16 > 0) {
                    System.arraycopy(cArr, i10, this.f9239p, this.f9241r, i16);
                    this.f9241r += i16;
                }
            } else {
                _flushBuffer();
                this.f9237n.write(cArr, i10, i16);
            }
            if (i15 < i13) {
                i10 = i15 + 1;
                _appendCharacterEscape(c10, i14);
            } else {
                return;
            }
        }
    }

    /* access modifiers changed from: protected */
    public final void _writePPFieldName(k kVar, boolean z10) throws IOException {
        if (z10) {
            this.f9029a.f(this);
        } else {
            this.f9029a.d(this);
        }
        char[] a10 = kVar.a();
        if (this.f9192l) {
            t1(a10, 0, a10.length);
            return;
        }
        if (this.f9241r >= this.f9242s) {
            _flushBuffer();
        }
        char[] cArr = this.f9239p;
        int i10 = this.f9241r;
        this.f9241r = i10 + 1;
        cArr[i10] = this.f9238o;
        t1(a10, 0, a10.length);
        if (this.f9241r >= this.f9242s) {
            _flushBuffer();
        }
        char[] cArr2 = this.f9239p;
        int i11 = this.f9241r;
        this.f9241r = i11 + 1;
        cArr2[i11] = this.f9238o;
    }

    /* access modifiers changed from: protected */
    public final void _writeFieldName(k kVar, boolean z10) throws IOException {
        if (this.f9029a != null) {
            _writePPFieldName(kVar, z10);
            return;
        }
        if (this.f9241r + 1 >= this.f9242s) {
            _flushBuffer();
        }
        if (z10) {
            char[] cArr = this.f9239p;
            int i10 = this.f9241r;
            this.f9241r = i10 + 1;
            cArr[i10] = ',';
        }
        char[] a10 = kVar.a();
        if (this.f9192l) {
            t1(a10, 0, a10.length);
            return;
        }
        char[] cArr2 = this.f9239p;
        int i11 = this.f9241r;
        int i12 = i11 + 1;
        this.f9241r = i12;
        cArr2[i11] = this.f9238o;
        int length = a10.length;
        if (i12 + length + 1 >= this.f9242s) {
            t1(a10, 0, length);
            if (this.f9241r >= this.f9242s) {
                _flushBuffer();
            }
            char[] cArr3 = this.f9239p;
            int i13 = this.f9241r;
            this.f9241r = i13 + 1;
            cArr3[i13] = this.f9238o;
            return;
        }
        System.arraycopy(a10, 0, cArr2, i12, length);
        int i14 = this.f9241r + length;
        char[] cArr4 = this.f9239p;
        this.f9241r = i14 + 1;
        cArr4[i14] = this.f9238o;
    }

    private void _writeStringCustom(char[] cArr, int i10, int i11) throws IOException, d {
        char c10;
        int i12;
        int i13 = i11 + i10;
        int[] iArr = this.f9189i;
        int i14 = this.f9190j;
        if (i14 < 1) {
            i14 = 65535;
        }
        int min = Math.min(iArr.length, i14 + 1);
        while (i10 < i13) {
            int i15 = i10;
            while (true) {
                c10 = cArr[i15];
                if (c10 < min) {
                    i12 = iArr[c10];
                    if (i12 != 0) {
                        break;
                    }
                    i15++;
                    if (i15 >= i13) {
                        break;
                    }
                } else if (c10 > i14) {
                    i12 = -1;
                } else {
                    throw null;
                }
            }
            int i16 = i15 - i10;
            if (i16 < 32) {
                if (this.f9241r + i16 > this.f9242s) {
                    _flushBuffer();
                }
                if (i16 > 0) {
                    System.arraycopy(cArr, i10, this.f9239p, this.f9241r, i16);
                    this.f9241r += i16;
                }
            } else {
                _flushBuffer();
                this.f9237n.write(cArr, i10, i16);
            }
            if (i15 < i13) {
                i10 = i15 + 1;
                _appendCharacterEscape(c10, i12);
            } else {
                return;
            }
        }
    }

    /* access modifiers changed from: protected */
    public final int _writeBinary(Base64Variant base64Variant, InputStream inputStream, byte[] bArr, int i10) throws IOException, d {
        int _readMore;
        int i11 = this.f9242s - 6;
        int i12 = 2;
        int m10 = base64Variant.m() >> 2;
        int i13 = -3;
        int i14 = 0;
        int i15 = 0;
        while (true) {
            if (i10 <= 2) {
                break;
            }
            if (i14 > i13) {
                i15 = _readMore(inputStream, bArr, i14, i15, i10);
                if (i15 < 3) {
                    i14 = 0;
                    break;
                }
                i13 = i15 - 3;
                i14 = 0;
            }
            if (this.f9241r > i11) {
                _flushBuffer();
            }
            int i16 = i14 + 1;
            int i17 = i16 + 1;
            i14 = i17 + 1;
            i10 -= 3;
            int h10 = base64Variant.h((((bArr[i16] & UnsignedBytes.MAX_VALUE) | (bArr[i14] << 8)) << 8) | (bArr[i17] & UnsignedBytes.MAX_VALUE), this.f9239p, this.f9241r);
            this.f9241r = h10;
            m10--;
            if (m10 <= 0) {
                char[] cArr = this.f9239p;
                int i18 = h10 + 1;
                cArr[h10] = '\\';
                this.f9241r = i18 + 1;
                cArr[i18] = 'n';
                m10 = base64Variant.m() >> 2;
            }
        }
        if (i10 <= 0 || (_readMore = _readMore(inputStream, bArr, i14, i15, i10)) <= 0) {
            return i10;
        }
        if (this.f9241r > i11) {
            _flushBuffer();
        }
        int i19 = bArr[0] << 16;
        if (1 < _readMore) {
            i19 |= (bArr[1] & UnsignedBytes.MAX_VALUE) << 8;
        } else {
            i12 = 1;
        }
        this.f9241r = base64Variant.k(i19, i12, this.f9239p, this.f9241r);
        return i10 - i12;
    }

    /* access modifiers changed from: protected */
    public final int _writeBinary(Base64Variant base64Variant, InputStream inputStream, byte[] bArr) throws IOException, d {
        int i10 = this.f9242s - 6;
        int i11 = 2;
        int m10 = base64Variant.m() >> 2;
        int i12 = -3;
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        while (true) {
            if (i13 > i12) {
                i14 = _readMore(inputStream, bArr, i13, i14, bArr.length);
                if (i14 < 3) {
                    break;
                }
                i12 = i14 - 3;
                i13 = 0;
            }
            if (this.f9241r > i10) {
                _flushBuffer();
            }
            int i16 = i13 + 1;
            int i17 = i16 + 1;
            i13 = i17 + 1;
            i15 += 3;
            int h10 = base64Variant.h((((bArr[i16] & UnsignedBytes.MAX_VALUE) | (bArr[i13] << 8)) << 8) | (bArr[i17] & UnsignedBytes.MAX_VALUE), this.f9239p, this.f9241r);
            this.f9241r = h10;
            m10--;
            if (m10 <= 0) {
                char[] cArr = this.f9239p;
                int i18 = h10 + 1;
                cArr[h10] = '\\';
                this.f9241r = i18 + 1;
                cArr[i18] = 'n';
                m10 = base64Variant.m() >> 2;
            }
        }
        if (i14 <= 0) {
            return i15;
        }
        if (this.f9241r > i10) {
            _flushBuffer();
        }
        int i19 = bArr[0] << 16;
        if (1 < i14) {
            i19 |= (bArr[1] & UnsignedBytes.MAX_VALUE) << 8;
        } else {
            i11 = 1;
        }
        int i20 = i15 + i11;
        this.f9241r = base64Variant.k(i19, i11, this.f9239p, this.f9241r);
        return i20;
    }

    private int _prependOrWriteCharacterEscape(char[] cArr, int i10, int i11, char c10, int i12) throws IOException, d {
        int i13;
        if (i12 >= 0) {
            if (i10 <= 1 || i10 >= i11) {
                char[] cArr2 = this.f9243t;
                if (cArr2 == null) {
                    cArr2 = _allocateEntityBuffer();
                }
                cArr2[1] = (char) i12;
                this.f9237n.write(cArr2, 0, 2);
                return i10;
            }
            int i14 = i10 - 2;
            cArr[i14] = '\\';
            cArr[i14 + 1] = (char) i12;
            return i14;
        } else if (i12 == -2) {
            k kVar = this.f9244u;
            kVar.getClass();
            String value = kVar.getValue();
            this.f9244u = null;
            int length = value.length();
            if (i10 < length || i10 >= i11) {
                this.f9237n.write(value);
                return i10;
            }
            int i15 = i10 - length;
            value.getChars(0, length, cArr, i15);
            return i15;
        } else if (i10 <= 5 || i10 >= i11) {
            char[] cArr3 = this.f9243t;
            if (cArr3 == null) {
                cArr3 = _allocateEntityBuffer();
            }
            this.f9240q = this.f9241r;
            if (c10 > 255) {
                int i16 = (c10 >> 8) & 255;
                char c11 = c10 & 255;
                char[] cArr4 = f9236w;
                cArr3[10] = cArr4[i16 >> 4];
                cArr3[11] = cArr4[i16 & 15];
                cArr3[12] = cArr4[c11 >> 4];
                cArr3[13] = cArr4[c11 & 15];
                this.f9237n.write(cArr3, 8, 6);
                return i10;
            }
            char[] cArr5 = f9236w;
            cArr3[6] = cArr5[c10 >> 4];
            cArr3[7] = cArr5[c10 & 15];
            this.f9237n.write(cArr3, 2, 6);
            return i10;
        } else {
            int i17 = i10 - 6;
            int i18 = i17 + 1;
            cArr[i17] = '\\';
            int i19 = i18 + 1;
            cArr[i18] = 'u';
            if (c10 > 255) {
                int i20 = (c10 >> 8) & 255;
                int i21 = i19 + 1;
                char[] cArr6 = f9236w;
                cArr[i19] = cArr6[i20 >> 4];
                i13 = i21 + 1;
                cArr[i21] = cArr6[i20 & 15];
                c10 = (char) (c10 & 255);
            } else {
                int i22 = i19 + 1;
                cArr[i19] = '0';
                i13 = i22 + 1;
                cArr[i22] = '0';
            }
            int i23 = i13 + 1;
            char[] cArr7 = f9236w;
            cArr[i13] = cArr7[c10 >> 4];
            cArr[i23] = cArr7[c10 & 15];
            return i23 - 5;
        }
    }
}
