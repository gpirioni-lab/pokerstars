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
import java.io.OutputStream;
import java.math.BigDecimal;
import java.math.BigInteger;
import net.sf.scuba.smartcards.ISO7816;

public class UTF8JsonGenerator extends JsonGeneratorImpl {

    /* renamed from: w  reason: collision with root package name */
    private static final byte[] f9215w = a.c();

    /* renamed from: x  reason: collision with root package name */
    private static final byte[] f9216x = {110, 117, 108, 108};

    /* renamed from: y  reason: collision with root package name */
    private static final byte[] f9217y = {116, 114, 117, 101};

    /* renamed from: z  reason: collision with root package name */
    private static final byte[] f9218z = {102, 97, 108, 115, 101};

    /* renamed from: n  reason: collision with root package name */
    protected final OutputStream f9219n;

    /* renamed from: o  reason: collision with root package name */
    protected byte f9220o = ISO7816.INS_MSE;

    /* renamed from: p  reason: collision with root package name */
    protected byte[] f9221p;

    /* renamed from: q  reason: collision with root package name */
    protected int f9222q;

    /* renamed from: r  reason: collision with root package name */
    protected final int f9223r;

    /* renamed from: s  reason: collision with root package name */
    protected final int f9224s;

    /* renamed from: t  reason: collision with root package name */
    protected char[] f9225t;

    /* renamed from: u  reason: collision with root package name */
    protected final int f9226u;

    /* renamed from: v  reason: collision with root package name */
    protected boolean f9227v;

    public UTF8JsonGenerator(IOContext iOContext, int i10, i iVar, OutputStream outputStream) {
        super(iOContext, i10, iVar);
        this.f9219n = outputStream;
        this.f9227v = true;
        byte[] g10 = iOContext.g();
        this.f9221p = g10;
        int length = g10.length;
        this.f9223r = length;
        this.f9224s = length >> 3;
        char[] b10 = iOContext.b();
        this.f9225t = b10;
        this.f9226u = b10.length;
        if (H1(JsonGenerator.b.ESCAPE_NON_ASCII)) {
            X(127);
        }
    }

    private final int _handleLongCustomEscape(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) throws IOException, d {
        int length = bArr2.length;
        if (i10 + length > i11) {
            this.f9222q = i10;
            _flushBuffer();
            int i13 = this.f9222q;
            if (length > bArr.length) {
                this.f9219n.write(bArr2, 0, length);
                return i13;
            }
            System.arraycopy(bArr2, 0, bArr, i13, length);
            i10 = i13 + length;
        }
        if ((i12 * 6) + i10 <= i11) {
            return i10;
        }
        _flushBuffer();
        return this.f9222q;
    }

    private final int _outputMultiByteChar(int i10, int i11) throws IOException {
        byte[] bArr = this.f9221p;
        if (i10 < 55296 || i10 > 57343) {
            int i12 = i11 + 1;
            bArr[i11] = (byte) ((i10 >> 12) | 224);
            int i13 = i12 + 1;
            bArr[i12] = (byte) (((i10 >> 6) & 63) | 128);
            bArr[i13] = (byte) ((i10 & 63) | 128);
            return i13 + 1;
        }
        int i14 = i11 + 1;
        bArr[i11] = 92;
        int i15 = i14 + 1;
        bArr[i14] = 117;
        int i16 = i15 + 1;
        byte[] bArr2 = f9215w;
        bArr[i15] = bArr2[(i10 >> 12) & 15];
        int i17 = i16 + 1;
        bArr[i16] = bArr2[(i10 >> 8) & 15];
        int i18 = i17 + 1;
        bArr[i17] = bArr2[(i10 >> 4) & 15];
        int i19 = i18 + 1;
        bArr[i18] = bArr2[i10 & 15];
        return i19;
    }

    private final int _outputRawMultiByteChar(int i10, char[] cArr, int i11, int i12) throws IOException {
        if (i10 < 55296 || i10 > 57343) {
            byte[] bArr = this.f9221p;
            int i13 = this.f9222q;
            int i14 = i13 + 1;
            bArr[i13] = (byte) ((i10 >> 12) | 224);
            int i15 = i14 + 1;
            bArr[i14] = (byte) (((i10 >> 6) & 63) | 128);
            this.f9222q = i15 + 1;
            bArr[i15] = (byte) ((i10 & 63) | 128);
            return i11;
        }
        if (i11 >= i12 || cArr == null) {
            _reportError(String.format("Split surrogate on writeRaw() input (last character): first character 0x%4x", new Object[]{Integer.valueOf(i10)}));
        }
        _outputSurrogates(i10, cArr[i11]);
        return i11 + 1;
    }

    private final int _readMore(InputStream inputStream, byte[] bArr, int i10, int i11, int i12) throws IOException {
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

    private final void _writeBytes(byte[] bArr) throws IOException {
        int length = bArr.length;
        if (this.f9222q + length > this.f9223r) {
            _flushBuffer();
            if (length > 512) {
                this.f9219n.write(bArr, 0, length);
                return;
            }
        }
        System.arraycopy(bArr, 0, this.f9221p, this.f9222q, length);
        this.f9222q += length;
    }

    private final int _writeCustomEscape(byte[] bArr, int i10, k kVar, int i11) throws IOException, d {
        byte[] d10 = kVar.d();
        int length = d10.length;
        if (length > 6) {
            return _handleLongCustomEscape(bArr, i10, this.f9223r, d10, i11);
        }
        System.arraycopy(d10, 0, bArr, i10, length);
        return i10 + length;
    }

    private final void _writeCustomStringSegment2(char[] cArr, int i10, int i11) throws IOException {
        if (this.f9222q + ((i11 - i10) * 6) > this.f9223r) {
            _flushBuffer();
        }
        int i12 = this.f9222q;
        byte[] bArr = this.f9221p;
        int[] iArr = this.f9189i;
        int i13 = this.f9190j;
        if (i13 <= 0) {
            i13 = 65535;
        }
        while (i10 < i11) {
            int i14 = i10 + 1;
            char c10 = cArr[i10];
            if (c10 <= 127) {
                int i15 = iArr[c10];
                if (i15 == 0) {
                    bArr[i12] = (byte) c10;
                    i10 = i14;
                    i12++;
                } else if (i15 > 0) {
                    int i16 = i12 + 1;
                    bArr[i12] = 92;
                    i12 = i16 + 1;
                    bArr[i16] = (byte) i15;
                } else if (i15 != -2) {
                    i12 = _writeGenericEscape(c10, i12);
                } else {
                    throw null;
                }
            } else if (c10 > i13) {
                i12 = _writeGenericEscape(c10, i12);
            } else {
                throw null;
            }
            i10 = i14;
        }
        this.f9222q = i12;
    }

    private int _writeGenericEscape(int i10, int i11) throws IOException {
        int i12;
        byte[] bArr = this.f9221p;
        int i13 = i11 + 1;
        bArr[i11] = 92;
        int i14 = i13 + 1;
        bArr[i13] = 117;
        if (i10 > 255) {
            int i15 = 255 & (i10 >> 8);
            int i16 = i14 + 1;
            byte[] bArr2 = f9215w;
            bArr[i14] = bArr2[i15 >> 4];
            i12 = i16 + 1;
            bArr[i16] = bArr2[i15 & 15];
            i10 &= 255;
        } else {
            int i17 = i14 + 1;
            bArr[i14] = ISO7816.INS_DECREASE;
            i12 = i17 + 1;
            bArr[i17] = ISO7816.INS_DECREASE;
        }
        int i18 = i12 + 1;
        byte[] bArr3 = f9215w;
        bArr[i12] = bArr3[i10 >> 4];
        int i19 = i18 + 1;
        bArr[i18] = bArr3[i10 & 15];
        return i19;
    }

    private final void _writeNull() throws IOException {
        if (this.f9222q + 4 >= this.f9223r) {
            _flushBuffer();
        }
        System.arraycopy(f9216x, 0, this.f9221p, this.f9222q, 4);
        this.f9222q += 4;
    }

    private final void _writeQuotedInt(int i10) throws IOException {
        if (this.f9222q + 13 >= this.f9223r) {
            _flushBuffer();
        }
        byte[] bArr = this.f9221p;
        int i11 = this.f9222q;
        int i12 = i11 + 1;
        this.f9222q = i12;
        bArr[i11] = this.f9220o;
        int a10 = NumberOutput.a(i10, bArr, i12);
        byte[] bArr2 = this.f9221p;
        this.f9222q = a10 + 1;
        bArr2[a10] = this.f9220o;
    }

    private final void _writeQuotedLong(long j10) throws IOException {
        if (this.f9222q + 23 >= this.f9223r) {
            _flushBuffer();
        }
        byte[] bArr = this.f9221p;
        int i10 = this.f9222q;
        int i11 = i10 + 1;
        this.f9222q = i11;
        bArr[i10] = this.f9220o;
        int c10 = NumberOutput.c(j10, bArr, i11);
        byte[] bArr2 = this.f9221p;
        this.f9222q = c10 + 1;
        bArr2[c10] = this.f9220o;
    }

    private final void _writeQuotedRaw(String str) throws IOException {
        if (this.f9222q >= this.f9223r) {
            _flushBuffer();
        }
        byte[] bArr = this.f9221p;
        int i10 = this.f9222q;
        this.f9222q = i10 + 1;
        bArr[i10] = this.f9220o;
        s1(str);
        if (this.f9222q >= this.f9223r) {
            _flushBuffer();
        }
        byte[] bArr2 = this.f9221p;
        int i11 = this.f9222q;
        this.f9222q = i11 + 1;
        bArr2[i11] = this.f9220o;
    }

    private final void _writeQuotedShort(short s10) throws IOException {
        if (this.f9222q + 8 >= this.f9223r) {
            _flushBuffer();
        }
        byte[] bArr = this.f9221p;
        int i10 = this.f9222q;
        int i11 = i10 + 1;
        this.f9222q = i11;
        bArr[i10] = this.f9220o;
        int a10 = NumberOutput.a(s10, bArr, i11);
        byte[] bArr2 = this.f9221p;
        this.f9222q = a10 + 1;
        bArr2[a10] = this.f9220o;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0008, code lost:
        r7 = r7 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:4:0x000c, code lost:
        if (r0 >= 2048) goto L_0x0027;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x000e, code lost:
        r1 = r5.f9221p;
        r2 = r5.f9222q;
        r3 = r2 + 1;
        r1[r2] = (byte) ((r0 >> 6) | 192);
        r5.f9222q = r3 + 1;
        r1[r3] = (byte) ((r0 & '?') | 128);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0027, code lost:
        r7 = _outputRawMultiByteChar(r0, r6, r7, r8);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void _writeRawSegment(char[] r6, int r7, int r8) throws java.io.IOException {
        /*
            r5 = this;
        L_0x0000:
            if (r7 >= r8) goto L_0x003b
        L_0x0002:
            char r0 = r6[r7]
            r1 = 127(0x7f, float:1.78E-43)
            if (r0 <= r1) goto L_0x002c
            int r7 = r7 + 1
            r1 = 2048(0x800, float:2.87E-42)
            if (r0 >= r1) goto L_0x0027
            byte[] r1 = r5.f9221p
            int r2 = r5.f9222q
            int r3 = r2 + 1
            int r4 = r0 >> 6
            r4 = r4 | 192(0xc0, float:2.69E-43)
            byte r4 = (byte) r4
            r1[r2] = r4
            int r2 = r3 + 1
            r5.f9222q = r2
            r0 = r0 & 63
            r0 = r0 | 128(0x80, float:1.794E-43)
            byte r0 = (byte) r0
            r1[r3] = r0
            goto L_0x0000
        L_0x0027:
            int r7 = r5._outputRawMultiByteChar(r0, r6, r7, r8)
            goto L_0x0000
        L_0x002c:
            byte[] r1 = r5.f9221p
            int r2 = r5.f9222q
            int r3 = r2 + 1
            r5.f9222q = r3
            byte r0 = (byte) r0
            r1[r2] = r0
            int r7 = r7 + 1
            if (r7 < r8) goto L_0x0002
        L_0x003b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.json.UTF8JsonGenerator._writeRawSegment(char[], int, int):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0037, code lost:
        r9 = _outputRawMultiByteChar(r9, r8, r2, r10);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0013, code lost:
        if ((r7.f9222q + 3) < r7.f9223r) goto L_0x0018;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0015, code lost:
        _flushBuffer();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0018, code lost:
        r2 = r9 + 1;
        r9 = r8[r9];
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x001e, code lost:
        if (r9 >= 2048) goto L_0x0037;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0020, code lost:
        r4 = r7.f9222q;
        r5 = r4 + 1;
        r1[r4] = (byte) ((r9 >> 6) | 192);
        r7.f9222q = r5 + 1;
        r1[r5] = (byte) ((r9 & '?') | 128);
        r9 = r2;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void _writeSegmentedRaw(char[] r8, int r9, int r10) throws java.io.IOException {
        /*
            r7 = this;
            int r0 = r7.f9223r
            byte[] r1 = r7.f9221p
            int r10 = r10 + r9
        L_0x0005:
            if (r9 >= r10) goto L_0x0050
        L_0x0007:
            char r2 = r8[r9]
            r3 = 128(0x80, float:1.794E-43)
            if (r2 < r3) goto L_0x003c
            int r2 = r7.f9222q
            int r2 = r2 + 3
            int r4 = r7.f9223r
            if (r2 < r4) goto L_0x0018
            r7._flushBuffer()
        L_0x0018:
            int r2 = r9 + 1
            char r9 = r8[r9]
            r4 = 2048(0x800, float:2.87E-42)
            if (r9 >= r4) goto L_0x0037
            int r4 = r7.f9222q
            int r5 = r4 + 1
            int r6 = r9 >> 6
            r6 = r6 | 192(0xc0, float:2.69E-43)
            byte r6 = (byte) r6
            r1[r4] = r6
            int r4 = r5 + 1
            r7.f9222q = r4
            r9 = r9 & 63
            r9 = r9 | r3
            byte r9 = (byte) r9
            r1[r5] = r9
            r9 = r2
            goto L_0x0005
        L_0x0037:
            int r9 = r7._outputRawMultiByteChar(r9, r8, r2, r10)
            goto L_0x0005
        L_0x003c:
            int r3 = r7.f9222q
            if (r3 < r0) goto L_0x0043
            r7._flushBuffer()
        L_0x0043:
            int r3 = r7.f9222q
            int r4 = r3 + 1
            r7.f9222q = r4
            byte r2 = (byte) r2
            r1[r3] = r2
            int r9 = r9 + 1
            if (r9 < r10) goto L_0x0007
        L_0x0050:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.json.UTF8JsonGenerator._writeSegmentedRaw(char[], int, int):void");
    }

    private final void _writeStringSegment(char[] cArr, int i10, int i11) throws IOException {
        int i12 = i11 + i10;
        int i13 = this.f9222q;
        byte[] bArr = this.f9221p;
        int[] iArr = this.f9189i;
        while (i10 < i12) {
            char c10 = cArr[i10];
            if (c10 > 127 || iArr[c10] != 0) {
                break;
            }
            bArr[i13] = (byte) c10;
            i10++;
            i13++;
        }
        this.f9222q = i13;
        if (i10 >= i12) {
            return;
        }
        if (this.f9190j == 0) {
            _writeStringSegment2(cArr, i10, i12);
        } else {
            _writeStringSegmentASCII2(cArr, i10, i12);
        }
    }

    private final void _writeStringSegment2(char[] cArr, int i10, int i11) throws IOException {
        if (this.f9222q + ((i11 - i10) * 6) > this.f9223r) {
            _flushBuffer();
        }
        int i12 = this.f9222q;
        byte[] bArr = this.f9221p;
        int[] iArr = this.f9189i;
        while (i10 < i11) {
            int i13 = i10 + 1;
            char c10 = cArr[i10];
            if (c10 <= 127) {
                int i14 = iArr[c10];
                if (i14 == 0) {
                    bArr[i12] = (byte) c10;
                    i10 = i13;
                    i12++;
                } else if (i14 > 0) {
                    int i15 = i12 + 1;
                    bArr[i12] = 92;
                    i12 = i15 + 1;
                    bArr[i15] = (byte) i14;
                } else {
                    i12 = _writeGenericEscape(c10, i12);
                }
            } else if (c10 <= 2047) {
                int i16 = i12 + 1;
                bArr[i12] = (byte) ((c10 >> 6) | 192);
                i12 = i16 + 1;
                bArr[i16] = (byte) ((c10 & '?') | 128);
            } else {
                i12 = _outputMultiByteChar(c10, i12);
            }
            i10 = i13;
        }
        this.f9222q = i12;
    }

    private final void _writeStringSegmentASCII2(char[] cArr, int i10, int i11) throws IOException {
        if (this.f9222q + ((i11 - i10) * 6) > this.f9223r) {
            _flushBuffer();
        }
        int i12 = this.f9222q;
        byte[] bArr = this.f9221p;
        int[] iArr = this.f9189i;
        int i13 = this.f9190j;
        while (i10 < i11) {
            int i14 = i10 + 1;
            char c10 = cArr[i10];
            if (c10 <= 127) {
                int i15 = iArr[c10];
                if (i15 == 0) {
                    bArr[i12] = (byte) c10;
                    i10 = i14;
                    i12++;
                } else if (i15 > 0) {
                    int i16 = i12 + 1;
                    bArr[i12] = 92;
                    i12 = i16 + 1;
                    bArr[i16] = (byte) i15;
                } else {
                    i12 = _writeGenericEscape(c10, i12);
                }
            } else if (c10 > i13) {
                i12 = _writeGenericEscape(c10, i12);
            } else if (c10 <= 2047) {
                int i17 = i12 + 1;
                bArr[i12] = (byte) ((c10 >> 6) | 192);
                i12 = i17 + 1;
                bArr[i17] = (byte) ((c10 & '?') | 128);
            } else {
                i12 = _outputMultiByteChar(c10, i12);
            }
            i10 = i14;
        }
        this.f9222q = i12;
    }

    private final void _writeStringSegments(String str, boolean z10) throws IOException {
        if (z10) {
            if (this.f9222q >= this.f9223r) {
                _flushBuffer();
            }
            byte[] bArr = this.f9221p;
            int i10 = this.f9222q;
            this.f9222q = i10 + 1;
            bArr[i10] = this.f9220o;
        }
        int length = str.length();
        int i11 = 0;
        while (length > 0) {
            int min = Math.min(this.f9224s, length);
            if (this.f9222q + min > this.f9223r) {
                _flushBuffer();
            }
            _writeStringSegment(str, i11, min);
            i11 += min;
            length -= min;
        }
        if (z10) {
            if (this.f9222q >= this.f9223r) {
                _flushBuffer();
            }
            byte[] bArr2 = this.f9221p;
            int i12 = this.f9222q;
            this.f9222q = i12 + 1;
            bArr2[i12] = this.f9220o;
        }
    }

    private final void _writeUTF8Segment(byte[] bArr, int i10, int i11) throws IOException, d {
        int[] iArr = this.f9189i;
        int i12 = i10 + i11;
        int i13 = i10;
        while (i13 < i12) {
            int i14 = i13 + 1;
            byte b10 = bArr[i13];
            if (b10 < 0 || iArr[b10] == 0) {
                i13 = i14;
            } else {
                _writeUTF8Segment2(bArr, i10, i11);
                return;
            }
        }
        if (this.f9222q + i11 > this.f9223r) {
            _flushBuffer();
        }
        System.arraycopy(bArr, i10, this.f9221p, this.f9222q, i11);
        this.f9222q += i11;
    }

    private final void _writeUTF8Segment2(byte[] bArr, int i10, int i11) throws IOException, d {
        int i12;
        int i13;
        int i14 = this.f9222q;
        if ((i11 * 6) + i14 > this.f9223r) {
            _flushBuffer();
            i14 = this.f9222q;
        }
        byte[] bArr2 = this.f9221p;
        int[] iArr = this.f9189i;
        int i15 = i11 + i10;
        while (i10 < i15) {
            int i16 = i10 + 1;
            byte b10 = bArr[i10];
            if (b10 < 0 || (i13 = iArr[b10]) == 0) {
                bArr2[i12] = b10;
                i10 = i16;
                i12++;
            } else {
                if (i13 > 0) {
                    int i17 = i12 + 1;
                    bArr2[i12] = 92;
                    i12 = i17 + 1;
                    bArr2[i17] = (byte) i13;
                } else {
                    i12 = _writeGenericEscape(b10, i12);
                }
                i10 = i16;
            }
        }
        this.f9222q = i12;
    }

    private final void _writeUTF8Segments(byte[] bArr, int i10, int i11) throws IOException, d {
        do {
            int min = Math.min(this.f9224s, i11);
            _writeUTF8Segment(bArr, i10, min);
            i10 += min;
            i11 -= min;
        } while (i11 > 0);
    }

    private final void _writeUnq(k kVar) throws IOException {
        int c10 = kVar.c(this.f9221p, this.f9222q);
        if (c10 < 0) {
            _writeBytes(kVar.b());
        } else {
            this.f9222q += c10;
        }
    }

    public final void A1(k kVar) throws IOException {
        _verifyValueWrite("write a string");
        if (this.f9222q >= this.f9223r) {
            _flushBuffer();
        }
        byte[] bArr = this.f9221p;
        int i10 = this.f9222q;
        int i11 = i10 + 1;
        this.f9222q = i11;
        bArr[i10] = this.f9220o;
        int c10 = kVar.c(bArr, i11);
        if (c10 < 0) {
            _writeBytes(kVar.b());
        } else {
            this.f9222q += c10;
        }
        if (this.f9222q >= this.f9223r) {
            _flushBuffer();
        }
        byte[] bArr2 = this.f9221p;
        int i12 = this.f9222q;
        this.f9222q = i12 + 1;
        bArr2[i12] = this.f9220o;
    }

    public void B1(String str) throws IOException {
        _verifyValueWrite("write a string");
        if (str == null) {
            _writeNull();
            return;
        }
        int length = str.length();
        if (length > this.f9224s) {
            _writeStringSegments(str, true);
            return;
        }
        if (this.f9222q + length >= this.f9223r) {
            _flushBuffer();
        }
        byte[] bArr = this.f9221p;
        int i10 = this.f9222q;
        this.f9222q = i10 + 1;
        bArr[i10] = this.f9220o;
        _writeStringSegment(str, 0, length);
        if (this.f9222q >= this.f9223r) {
            _flushBuffer();
        }
        byte[] bArr2 = this.f9221p;
        int i11 = this.f9222q;
        this.f9222q = i11 + 1;
        bArr2[i11] = this.f9220o;
    }

    public void C1(char[] cArr, int i10, int i11) throws IOException {
        _verifyValueWrite("write a string");
        if (this.f9222q >= this.f9223r) {
            _flushBuffer();
        }
        byte[] bArr = this.f9221p;
        int i12 = this.f9222q;
        int i13 = i12 + 1;
        this.f9222q = i13;
        bArr[i12] = this.f9220o;
        if (i11 <= this.f9224s) {
            if (i13 + i11 > this.f9223r) {
                _flushBuffer();
            }
            _writeStringSegment(cArr, i10, i11);
        } else {
            _writeStringSegments(cArr, i10, i11);
        }
        if (this.f9222q >= this.f9223r) {
            _flushBuffer();
        }
        byte[] bArr2 = this.f9221p;
        int i14 = this.f9222q;
        this.f9222q = i14 + 1;
        bArr2[i14] = this.f9220o;
    }

    public void I1(String str, int i10, int i11) throws IOException {
        char c10;
        char[] cArr = this.f9225t;
        int length = cArr.length;
        if (i11 <= length) {
            str.getChars(i10, i10 + i11, cArr, 0);
            t1(cArr, 0, i11);
            return;
        }
        int i12 = this.f9223r;
        int min = Math.min(length, (i12 >> 2) + (i12 >> 4));
        int i13 = min * 3;
        while (i11 > 0) {
            int min2 = Math.min(min, i11);
            str.getChars(i10, i10 + min2, cArr, 0);
            if (this.f9222q + i13 > this.f9223r) {
                _flushBuffer();
            }
            if (min2 > 1 && (c10 = cArr[min2 - 1]) >= 55296 && c10 <= 56319) {
                min2--;
            }
            _writeRawSegment(cArr, 0, min2);
            i10 += min2;
            i11 -= min2;
        }
    }

    public void X0(boolean z10) throws IOException {
        byte[] bArr;
        _verifyValueWrite("write a boolean value");
        if (this.f9222q + 5 >= this.f9223r) {
            _flushBuffer();
        }
        if (z10) {
            bArr = f9217y;
        } else {
            bArr = f9218z;
        }
        int length = bArr.length;
        System.arraycopy(bArr, 0, this.f9221p, this.f9222q, length);
        this.f9222q += length;
    }

    public final void Z0() throws IOException {
        if (!this.f9051e.f()) {
            _reportError("Current context not Array but " + this.f9051e.j());
        }
        j jVar = this.f9029a;
        if (jVar != null) {
            jVar.g(this, this.f9051e.d());
        } else {
            if (this.f9222q >= this.f9223r) {
                _flushBuffer();
            }
            byte[] bArr = this.f9221p;
            int i10 = this.f9222q;
            this.f9222q = i10 + 1;
            bArr[i10] = 93;
        }
        this.f9051e = this.f9051e.k();
    }

    /* access modifiers changed from: protected */
    public final void _flushBuffer() throws IOException {
        int i10 = this.f9222q;
        if (i10 > 0) {
            this.f9222q = 0;
            this.f9219n.write(this.f9221p, 0, i10);
        }
    }

    /* access modifiers changed from: protected */
    public final void _outputSurrogates(int i10, int i11) throws IOException {
        int _decodeSurrogate = _decodeSurrogate(i10, i11);
        if (this.f9222q + 4 > this.f9223r) {
            _flushBuffer();
        }
        byte[] bArr = this.f9221p;
        int i12 = this.f9222q;
        int i13 = i12 + 1;
        bArr[i12] = (byte) ((_decodeSurrogate >> 18) | 240);
        int i14 = i13 + 1;
        bArr[i13] = (byte) (((_decodeSurrogate >> 12) & 63) | 128);
        int i15 = i14 + 1;
        bArr[i14] = (byte) (((_decodeSurrogate >> 6) & 63) | 128);
        this.f9222q = i15 + 1;
        bArr[i15] = (byte) ((_decodeSurrogate & 63) | 128);
    }

    /* access modifiers changed from: protected */
    public void _releaseBuffers() {
        byte[] bArr = this.f9221p;
        if (bArr != null && this.f9227v) {
            this.f9221p = null;
            this.f9188h.q(bArr);
        }
        char[] cArr = this.f9225t;
        if (cArr != null) {
            this.f9225t = null;
            this.f9188h.m(cArr);
        }
    }

    /* access modifiers changed from: protected */
    public final void _verifyValueWrite(String str) throws IOException {
        byte b10;
        int t10 = this.f9051e.t();
        if (this.f9029a != null) {
            _verifyPrettyValueWrite(str, t10);
            return;
        }
        if (t10 == 1) {
            b10 = ISO7816.INS_UNBLOCK_CHV;
        } else if (t10 == 2) {
            b10 = 58;
        } else if (t10 == 3) {
            k kVar = this.f9191k;
            if (kVar != null) {
                byte[] d10 = kVar.d();
                if (d10.length > 0) {
                    _writeBytes(d10);
                    return;
                }
                return;
            }
            return;
        } else if (t10 == 5) {
            _reportCantWriteValueExpectName(str);
            return;
        } else {
            return;
        }
        if (this.f9222q >= this.f9223r) {
            _flushBuffer();
        }
        byte[] bArr = this.f9221p;
        int i10 = this.f9222q;
        this.f9222q = i10 + 1;
        bArr[i10] = b10;
    }

    /* access modifiers changed from: protected */
    public final void _writeBinary(Base64Variant base64Variant, byte[] bArr, int i10, int i11) throws IOException, d {
        int i12 = i11 - 3;
        int i13 = this.f9223r - 6;
        int m10 = base64Variant.m() >> 2;
        while (i10 <= i12) {
            if (this.f9222q > i13) {
                _flushBuffer();
            }
            int i14 = i10 + 1;
            int i15 = i14 + 1;
            int i16 = i15 + 1;
            int g10 = base64Variant.g((((bArr[i10] << 8) | (bArr[i14] & UnsignedBytes.MAX_VALUE)) << 8) | (bArr[i15] & UnsignedBytes.MAX_VALUE), this.f9221p, this.f9222q);
            this.f9222q = g10;
            m10--;
            if (m10 <= 0) {
                byte[] bArr2 = this.f9221p;
                int i17 = g10 + 1;
                bArr2[g10] = 92;
                this.f9222q = i17 + 1;
                bArr2[i17] = 110;
                m10 = base64Variant.m() >> 2;
            }
            i10 = i16;
        }
        int i18 = i11 - i10;
        if (i18 > 0) {
            if (this.f9222q > i13) {
                _flushBuffer();
            }
            int i19 = i10 + 1;
            int i20 = bArr[i10] << 16;
            if (i18 == 2) {
                i20 |= (bArr[i19] & UnsignedBytes.MAX_VALUE) << 8;
            }
            this.f9222q = base64Variant.j(i20, i18, this.f9221p, this.f9222q);
        }
    }

    /* access modifiers changed from: protected */
    public final void _writePPFieldName(String str) throws IOException {
        int s10 = this.f9051e.s(str);
        if (s10 == 4) {
            _reportError("Can not write a field name, expecting a value");
        }
        if (s10 == 1) {
            this.f9029a.f(this);
        } else {
            this.f9029a.d(this);
        }
        if (this.f9192l) {
            _writeStringSegments(str, false);
            return;
        }
        int length = str.length();
        if (length > this.f9226u) {
            _writeStringSegments(str, true);
            return;
        }
        if (this.f9222q >= this.f9223r) {
            _flushBuffer();
        }
        byte[] bArr = this.f9221p;
        int i10 = this.f9222q;
        this.f9222q = i10 + 1;
        bArr[i10] = this.f9220o;
        str.getChars(0, length, this.f9225t, 0);
        if (length <= this.f9224s) {
            if (this.f9222q + length > this.f9223r) {
                _flushBuffer();
            }
            _writeStringSegment(this.f9225t, 0, length);
        } else {
            _writeStringSegments(this.f9225t, 0, length);
        }
        if (this.f9222q >= this.f9223r) {
            _flushBuffer();
        }
        byte[] bArr2 = this.f9221p;
        int i11 = this.f9222q;
        this.f9222q = i11 + 1;
        bArr2[i11] = this.f9220o;
    }

    public final void a1() throws IOException {
        if (!this.f9051e.g()) {
            _reportError("Current context not Object but " + this.f9051e.j());
        }
        j jVar = this.f9029a;
        if (jVar != null) {
            jVar.j(this, this.f9051e.d());
        } else {
            if (this.f9222q >= this.f9223r) {
                _flushBuffer();
            }
            byte[] bArr = this.f9221p;
            int i10 = this.f9222q;
            this.f9222q = i10 + 1;
            bArr[i10] = 125;
        }
        this.f9051e = this.f9051e.k();
    }

    public void c1(k kVar) throws IOException {
        if (this.f9029a != null) {
            _writePPFieldName(kVar);
            return;
        }
        int s10 = this.f9051e.s(kVar.getValue());
        if (s10 == 4) {
            _reportError("Can not write a field name, expecting a value");
        }
        if (s10 == 1) {
            if (this.f9222q >= this.f9223r) {
                _flushBuffer();
            }
            byte[] bArr = this.f9221p;
            int i10 = this.f9222q;
            this.f9222q = i10 + 1;
            bArr[i10] = ISO7816.INS_UNBLOCK_CHV;
        }
        if (this.f9192l) {
            _writeUnq(kVar);
            return;
        }
        if (this.f9222q >= this.f9223r) {
            _flushBuffer();
        }
        byte[] bArr2 = this.f9221p;
        int i11 = this.f9222q;
        int i12 = i11 + 1;
        this.f9222q = i12;
        bArr2[i11] = this.f9220o;
        int c10 = kVar.c(bArr2, i12);
        if (c10 < 0) {
            _writeBytes(kVar.b());
        } else {
            this.f9222q += c10;
        }
        if (this.f9222q >= this.f9223r) {
            _flushBuffer();
        }
        byte[] bArr3 = this.f9221p;
        int i13 = this.f9222q;
        this.f9222q = i13 + 1;
        bArr3[i13] = this.f9220o;
    }

    public void close() throws IOException {
        super.close();
        if (this.f9221p != null && H1(JsonGenerator.b.AUTO_CLOSE_JSON_CONTENT)) {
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
        this.f9222q = 0;
        if (this.f9219n != null) {
            if (this.f9188h.k() || H1(JsonGenerator.b.AUTO_CLOSE_TARGET)) {
                this.f9219n.close();
            } else if (H1(JsonGenerator.b.FLUSH_PASSED_TO_STREAM)) {
                this.f9219n.flush();
            }
        }
        _releaseBuffers();
    }

    public void d1(String str) throws IOException {
        if (this.f9029a != null) {
            _writePPFieldName(str);
            return;
        }
        int s10 = this.f9051e.s(str);
        if (s10 == 4) {
            _reportError("Can not write a field name, expecting a value");
        }
        if (s10 == 1) {
            if (this.f9222q >= this.f9223r) {
                _flushBuffer();
            }
            byte[] bArr = this.f9221p;
            int i10 = this.f9222q;
            this.f9222q = i10 + 1;
            bArr[i10] = ISO7816.INS_UNBLOCK_CHV;
        }
        if (this.f9192l) {
            _writeStringSegments(str, false);
            return;
        }
        int length = str.length();
        if (length > this.f9226u) {
            _writeStringSegments(str, true);
            return;
        }
        if (this.f9222q >= this.f9223r) {
            _flushBuffer();
        }
        byte[] bArr2 = this.f9221p;
        int i11 = this.f9222q;
        int i12 = i11 + 1;
        this.f9222q = i12;
        bArr2[i11] = this.f9220o;
        if (length <= this.f9224s) {
            if (i12 + length > this.f9223r) {
                _flushBuffer();
            }
            _writeStringSegment(str, 0, length);
        } else {
            _writeStringSegments(str, 0, length);
        }
        if (this.f9222q >= this.f9223r) {
            _flushBuffer();
        }
        byte[] bArr3 = this.f9221p;
        int i13 = this.f9222q;
        this.f9222q = i13 + 1;
        bArr3[i13] = this.f9220o;
    }

    public void e1() throws IOException {
        _verifyValueWrite("write a null");
        _writeNull();
    }

    public void f1(double d10) throws IOException {
        if (this.f9050d || ((Double.isNaN(d10) || Double.isInfinite(d10)) && JsonGenerator.b.QUOTE_NON_NUMERIC_NUMBERS.enabledIn(this.f9049c))) {
            B1(String.valueOf(d10));
            return;
        }
        _verifyValueWrite("write a number");
        s1(String.valueOf(d10));
    }

    public void flush() throws IOException {
        _flushBuffer();
        if (this.f9219n != null && H1(JsonGenerator.b.FLUSH_PASSED_TO_STREAM)) {
            this.f9219n.flush();
        }
    }

    public void g1(float f10) throws IOException {
        if (this.f9050d || ((Float.isNaN(f10) || Float.isInfinite(f10)) && JsonGenerator.b.QUOTE_NON_NUMERIC_NUMBERS.enabledIn(this.f9049c))) {
            B1(String.valueOf(f10));
            return;
        }
        _verifyValueWrite("write a number");
        s1(String.valueOf(f10));
    }

    public int h0(Base64Variant base64Variant, InputStream inputStream, int i10) throws IOException, d {
        _verifyValueWrite("write a binary value");
        if (this.f9222q >= this.f9223r) {
            _flushBuffer();
        }
        byte[] bArr = this.f9221p;
        int i11 = this.f9222q;
        this.f9222q = i11 + 1;
        bArr[i11] = this.f9220o;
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
        if (this.f9222q >= this.f9223r) {
            _flushBuffer();
        }
        byte[] bArr2 = this.f9221p;
        int i12 = this.f9222q;
        this.f9222q = i12 + 1;
        bArr2[i12] = this.f9220o;
        return i10;
    }

    public void h1(int i10) throws IOException {
        _verifyValueWrite("write a number");
        if (this.f9222q + 11 >= this.f9223r) {
            _flushBuffer();
        }
        if (this.f9050d) {
            _writeQuotedInt(i10);
        } else {
            this.f9222q = NumberOutput.a(i10, this.f9221p, this.f9222q);
        }
    }

    public void i1(long j10) throws IOException {
        _verifyValueWrite("write a number");
        if (this.f9050d) {
            _writeQuotedLong(j10);
            return;
        }
        if (this.f9222q + 21 >= this.f9223r) {
            _flushBuffer();
        }
        this.f9222q = NumberOutput.c(j10, this.f9221p, this.f9222q);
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
        if (this.f9222q + 6 >= this.f9223r) {
            _flushBuffer();
        }
        if (this.f9050d) {
            _writeQuotedShort(s10);
        } else {
            this.f9222q = NumberOutput.a(s10, this.f9221p, this.f9222q);
        }
    }

    public void q1(char c10) throws IOException {
        if (this.f9222q + 3 >= this.f9223r) {
            _flushBuffer();
        }
        byte[] bArr = this.f9221p;
        if (c10 <= 127) {
            int i10 = this.f9222q;
            this.f9222q = i10 + 1;
            bArr[i10] = (byte) c10;
        } else if (c10 < 2048) {
            int i11 = this.f9222q;
            int i12 = i11 + 1;
            bArr[i11] = (byte) ((c10 >> 6) | 192);
            this.f9222q = i12 + 1;
            bArr[i12] = (byte) ((c10 & '?') | 128);
        } else {
            _outputRawMultiByteChar(c10, (char[]) null, 0, 0);
        }
    }

    public void r1(k kVar) throws IOException {
        byte[] d10 = kVar.d();
        if (d10.length > 0) {
            _writeBytes(d10);
        }
    }

    public void s1(String str) throws IOException {
        int length = str.length();
        char[] cArr = this.f9225t;
        if (length <= cArr.length) {
            str.getChars(0, length, cArr, 0);
            t1(cArr, 0, length);
            return;
        }
        I1(str, 0, length);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x001c, code lost:
        r7 = r7 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0020, code lost:
        if (r0 >= 2048) goto L_0x003b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0022, code lost:
        r1 = r5.f9221p;
        r2 = r5.f9222q;
        r3 = r2 + 1;
        r1[r2] = (byte) ((r0 >> 6) | 192);
        r5.f9222q = r3 + 1;
        r1[r3] = (byte) ((r0 & '?') | 128);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x003b, code lost:
        r7 = _outputRawMultiByteChar(r0, r6, r7, r8);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void t1(char[] r6, int r7, int r8) throws java.io.IOException {
        /*
            r5 = this;
            int r0 = r8 + r8
            int r0 = r0 + r8
            int r1 = r5.f9222q
            int r1 = r1 + r0
            int r2 = r5.f9223r
            if (r1 <= r2) goto L_0x0013
            if (r2 >= r0) goto L_0x0010
            r5._writeSegmentedRaw(r6, r7, r8)
            return
        L_0x0010:
            r5._flushBuffer()
        L_0x0013:
            int r8 = r8 + r7
        L_0x0014:
            if (r7 >= r8) goto L_0x004f
        L_0x0016:
            char r0 = r6[r7]
            r1 = 127(0x7f, float:1.78E-43)
            if (r0 <= r1) goto L_0x0040
            int r7 = r7 + 1
            r1 = 2048(0x800, float:2.87E-42)
            if (r0 >= r1) goto L_0x003b
            byte[] r1 = r5.f9221p
            int r2 = r5.f9222q
            int r3 = r2 + 1
            int r4 = r0 >> 6
            r4 = r4 | 192(0xc0, float:2.69E-43)
            byte r4 = (byte) r4
            r1[r2] = r4
            int r2 = r3 + 1
            r5.f9222q = r2
            r0 = r0 & 63
            r0 = r0 | 128(0x80, float:1.794E-43)
            byte r0 = (byte) r0
            r1[r3] = r0
            goto L_0x0014
        L_0x003b:
            int r7 = r5._outputRawMultiByteChar(r0, r6, r7, r8)
            goto L_0x0014
        L_0x0040:
            byte[] r1 = r5.f9221p
            int r2 = r5.f9222q
            int r3 = r2 + 1
            r5.f9222q = r3
            byte r0 = (byte) r0
            r1[r2] = r0
            int r7 = r7 + 1
            if (r7 < r8) goto L_0x0016
        L_0x004f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.json.UTF8JsonGenerator.t1(char[], int, int):void");
    }

    public void u1(k kVar) throws IOException {
        _verifyValueWrite("write a raw (unencoded) value");
        byte[] d10 = kVar.d();
        if (d10.length > 0) {
            _writeBytes(d10);
        }
    }

    public final void w1() throws IOException {
        _verifyValueWrite("start an array");
        this.f9051e = this.f9051e.l();
        j jVar = this.f9029a;
        if (jVar != null) {
            jVar.k(this);
            return;
        }
        if (this.f9222q >= this.f9223r) {
            _flushBuffer();
        }
        byte[] bArr = this.f9221p;
        int i10 = this.f9222q;
        this.f9222q = i10 + 1;
        bArr[i10] = 91;
    }

    public final void y1() throws IOException {
        _verifyValueWrite("start an object");
        this.f9051e = this.f9051e.m();
        j jVar = this.f9029a;
        if (jVar != null) {
            jVar.a(this);
            return;
        }
        if (this.f9222q >= this.f9223r) {
            _flushBuffer();
        }
        byte[] bArr = this.f9221p;
        int i10 = this.f9222q;
        this.f9222q = i10 + 1;
        bArr[i10] = 123;
    }

    public void z0(Base64Variant base64Variant, byte[] bArr, int i10, int i11) throws IOException, d {
        _verifyValueWrite("write a binary value");
        if (this.f9222q >= this.f9223r) {
            _flushBuffer();
        }
        byte[] bArr2 = this.f9221p;
        int i12 = this.f9222q;
        this.f9222q = i12 + 1;
        bArr2[i12] = this.f9220o;
        _writeBinary(base64Variant, bArr, i10, i11 + i10);
        if (this.f9222q >= this.f9223r) {
            _flushBuffer();
        }
        byte[] bArr3 = this.f9221p;
        int i13 = this.f9222q;
        this.f9222q = i13 + 1;
        bArr3[i13] = this.f9220o;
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
        if (this.f9222q >= this.f9223r) {
            _flushBuffer();
        }
        byte[] bArr = this.f9221p;
        int i10 = this.f9222q;
        this.f9222q = i10 + 1;
        bArr[i10] = 123;
    }

    private final void _writeBytes(byte[] bArr, int i10, int i11) throws IOException {
        if (this.f9222q + i11 > this.f9223r) {
            _flushBuffer();
            if (i11 > 512) {
                this.f9219n.write(bArr, i10, i11);
                return;
            }
        }
        System.arraycopy(bArr, i10, this.f9221p, this.f9222q, i11);
        this.f9222q += i11;
    }

    private final void _writeStringSegment(String str, int i10, int i11) throws IOException {
        int i12 = i11 + i10;
        int i13 = this.f9222q;
        byte[] bArr = this.f9221p;
        int[] iArr = this.f9189i;
        while (i10 < i12) {
            char charAt = str.charAt(i10);
            if (charAt > 127 || iArr[charAt] != 0) {
                break;
            }
            bArr[i13] = (byte) charAt;
            i10++;
            i13++;
        }
        this.f9222q = i13;
        if (i10 >= i12) {
            return;
        }
        if (this.f9190j == 0) {
            _writeStringSegment2(str, i10, i12);
        } else {
            _writeStringSegmentASCII2(str, i10, i12);
        }
    }

    private final void _writeStringSegments(char[] cArr, int i10, int i11) throws IOException {
        do {
            int min = Math.min(this.f9224s, i11);
            if (this.f9222q + min > this.f9223r) {
                _flushBuffer();
            }
            _writeStringSegment(cArr, i10, min);
            i10 += min;
            i11 -= min;
        } while (i11 > 0);
    }

    private final void _writeStringSegment2(String str, int i10, int i11) throws IOException {
        if (this.f9222q + ((i11 - i10) * 6) > this.f9223r) {
            _flushBuffer();
        }
        int i12 = this.f9222q;
        byte[] bArr = this.f9221p;
        int[] iArr = this.f9189i;
        while (i10 < i11) {
            int i13 = i10 + 1;
            char charAt = str.charAt(i10);
            if (charAt <= 127) {
                int i14 = iArr[charAt];
                if (i14 == 0) {
                    bArr[i12] = (byte) charAt;
                    i10 = i13;
                    i12++;
                } else if (i14 > 0) {
                    int i15 = i12 + 1;
                    bArr[i12] = 92;
                    i12 = i15 + 1;
                    bArr[i15] = (byte) i14;
                } else {
                    i12 = _writeGenericEscape(charAt, i12);
                }
            } else if (charAt <= 2047) {
                int i16 = i12 + 1;
                bArr[i12] = (byte) ((charAt >> 6) | 192);
                i12 = i16 + 1;
                bArr[i16] = (byte) ((charAt & '?') | 128);
            } else {
                i12 = _outputMultiByteChar(charAt, i12);
            }
            i10 = i13;
        }
        this.f9222q = i12;
    }

    private final void _writeStringSegments(String str, int i10, int i11) throws IOException {
        do {
            int min = Math.min(this.f9224s, i11);
            if (this.f9222q + min > this.f9223r) {
                _flushBuffer();
            }
            _writeStringSegment(str, i10, min);
            i10 += min;
            i11 -= min;
        } while (i11 > 0);
    }

    private final void _writeCustomStringSegment2(String str, int i10, int i11) throws IOException {
        if (this.f9222q + ((i11 - i10) * 6) > this.f9223r) {
            _flushBuffer();
        }
        int i12 = this.f9222q;
        byte[] bArr = this.f9221p;
        int[] iArr = this.f9189i;
        int i13 = this.f9190j;
        if (i13 <= 0) {
            i13 = 65535;
        }
        while (i10 < i11) {
            int i14 = i10 + 1;
            char charAt = str.charAt(i10);
            if (charAt <= 127) {
                int i15 = iArr[charAt];
                if (i15 == 0) {
                    bArr[i12] = (byte) charAt;
                    i10 = i14;
                    i12++;
                } else if (i15 > 0) {
                    int i16 = i12 + 1;
                    bArr[i12] = 92;
                    i12 = i16 + 1;
                    bArr[i16] = (byte) i15;
                } else if (i15 != -2) {
                    i12 = _writeGenericEscape(charAt, i12);
                } else {
                    throw null;
                }
            } else if (charAt > i13) {
                i12 = _writeGenericEscape(charAt, i12);
            } else {
                throw null;
            }
            i10 = i14;
        }
        this.f9222q = i12;
    }

    /* access modifiers changed from: protected */
    public final int _writeBinary(Base64Variant base64Variant, InputStream inputStream, byte[] bArr, int i10) throws IOException, d {
        int _readMore;
        int i11 = this.f9223r - 6;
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
            if (this.f9222q > i11) {
                _flushBuffer();
            }
            int i16 = i14 + 1;
            int i17 = i16 + 1;
            i14 = i17 + 1;
            i10 -= 3;
            int g10 = base64Variant.g((((bArr[i16] & UnsignedBytes.MAX_VALUE) | (bArr[i14] << 8)) << 8) | (bArr[i17] & UnsignedBytes.MAX_VALUE), this.f9221p, this.f9222q);
            this.f9222q = g10;
            m10--;
            if (m10 <= 0) {
                byte[] bArr2 = this.f9221p;
                int i18 = g10 + 1;
                bArr2[g10] = 92;
                this.f9222q = i18 + 1;
                bArr2[i18] = 110;
                m10 = base64Variant.m() >> 2;
            }
        }
        if (i10 <= 0 || (_readMore = _readMore(inputStream, bArr, i14, i15, i10)) <= 0) {
            return i10;
        }
        if (this.f9222q > i11) {
            _flushBuffer();
        }
        int i19 = bArr[0] << 16;
        if (1 < _readMore) {
            i19 |= (bArr[1] & UnsignedBytes.MAX_VALUE) << 8;
        } else {
            i12 = 1;
        }
        this.f9222q = base64Variant.j(i19, i12, this.f9221p, this.f9222q);
        return i10 - i12;
    }

    private final void _writeStringSegmentASCII2(String str, int i10, int i11) throws IOException {
        if (this.f9222q + ((i11 - i10) * 6) > this.f9223r) {
            _flushBuffer();
        }
        int i12 = this.f9222q;
        byte[] bArr = this.f9221p;
        int[] iArr = this.f9189i;
        int i13 = this.f9190j;
        while (i10 < i11) {
            int i14 = i10 + 1;
            char charAt = str.charAt(i10);
            if (charAt <= 127) {
                int i15 = iArr[charAt];
                if (i15 == 0) {
                    bArr[i12] = (byte) charAt;
                    i10 = i14;
                    i12++;
                } else if (i15 > 0) {
                    int i16 = i12 + 1;
                    bArr[i12] = 92;
                    i12 = i16 + 1;
                    bArr[i16] = (byte) i15;
                } else {
                    i12 = _writeGenericEscape(charAt, i12);
                }
            } else if (charAt > i13) {
                i12 = _writeGenericEscape(charAt, i12);
            } else if (charAt <= 2047) {
                int i17 = i12 + 1;
                bArr[i12] = (byte) ((charAt >> 6) | 192);
                i12 = i17 + 1;
                bArr[i17] = (byte) ((charAt & '?') | 128);
            } else {
                i12 = _outputMultiByteChar(charAt, i12);
            }
            i10 = i14;
        }
        this.f9222q = i12;
    }

    /* access modifiers changed from: protected */
    public final void _writePPFieldName(k kVar) throws IOException {
        int s10 = this.f9051e.s(kVar.getValue());
        if (s10 == 4) {
            _reportError("Can not write a field name, expecting a value");
        }
        if (s10 == 1) {
            this.f9029a.f(this);
        } else {
            this.f9029a.d(this);
        }
        boolean z10 = !this.f9192l;
        if (z10) {
            if (this.f9222q >= this.f9223r) {
                _flushBuffer();
            }
            byte[] bArr = this.f9221p;
            int i10 = this.f9222q;
            this.f9222q = i10 + 1;
            bArr[i10] = this.f9220o;
        }
        _writeBytes(kVar.b());
        if (z10) {
            if (this.f9222q >= this.f9223r) {
                _flushBuffer();
            }
            byte[] bArr2 = this.f9221p;
            int i11 = this.f9222q;
            this.f9222q = i11 + 1;
            bArr2[i11] = this.f9220o;
        }
    }

    /* access modifiers changed from: protected */
    public final int _writeBinary(Base64Variant base64Variant, InputStream inputStream, byte[] bArr) throws IOException, d {
        int i10 = this.f9223r - 6;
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
            if (this.f9222q > i10) {
                _flushBuffer();
            }
            int i16 = i13 + 1;
            int i17 = i16 + 1;
            i13 = i17 + 1;
            i15 += 3;
            int g10 = base64Variant.g((((bArr[i16] & UnsignedBytes.MAX_VALUE) | (bArr[i13] << 8)) << 8) | (bArr[i17] & UnsignedBytes.MAX_VALUE), this.f9221p, this.f9222q);
            this.f9222q = g10;
            m10--;
            if (m10 <= 0) {
                byte[] bArr2 = this.f9221p;
                int i18 = g10 + 1;
                bArr2[g10] = 92;
                this.f9222q = i18 + 1;
                bArr2[i18] = 110;
                m10 = base64Variant.m() >> 2;
            }
        }
        if (i14 <= 0) {
            return i15;
        }
        if (this.f9222q > i10) {
            _flushBuffer();
        }
        int i19 = bArr[0] << 16;
        if (1 < i14) {
            i19 |= (bArr[1] & UnsignedBytes.MAX_VALUE) << 8;
        } else {
            i11 = 1;
        }
        int i20 = i15 + i11;
        this.f9222q = base64Variant.j(i19, i11, this.f9221p, this.f9222q);
        return i20;
    }
}
