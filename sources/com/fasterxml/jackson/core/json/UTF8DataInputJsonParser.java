package com.fasterxml.jackson.core.json;

import com.fasterxml.jackson.core.Base64Variant;
import com.fasterxml.jackson.core.JsonLocation;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.base.ParserBase;
import com.fasterxml.jackson.core.e;
import com.fasterxml.jackson.core.h;
import com.fasterxml.jackson.core.i;
import com.fasterxml.jackson.core.io.IOContext;
import com.fasterxml.jackson.core.io.a;
import com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer;
import com.fasterxml.jackson.core.util.ByteArrayBuilder;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.pokerstars.mpsrv.mpsrvConstants;
import java.io.DataInput;
import java.io.EOFException;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Arrays;

public class UTF8DataInputJsonParser extends ParserBase {

    /* renamed from: f0  reason: collision with root package name */
    private static final int[] f9212f0 = a.i();

    /* renamed from: g0  reason: collision with root package name */
    protected static final int[] f9213g0 = a.g();
    protected i R;
    protected final ByteQuadsCanonicalizer S;
    protected int[] T = new int[16];
    protected boolean X;
    private int Y;
    protected DataInput Z;

    /* renamed from: a0  reason: collision with root package name */
    protected int f9214a0;

    public UTF8DataInputJsonParser(IOContext iOContext, int i10, DataInput dataInput, i iVar, ByteQuadsCanonicalizer byteQuadsCanonicalizer, int i11) {
        super(iOContext, i10);
        this.R = iVar;
        this.S = byteQuadsCanonicalizer;
        this.Z = dataInput;
        this.f9214a0 = i11;
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x0061  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x007a  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0084  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x00bb  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x00bf  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final java.lang.String X1(int[] r17, int r18, int r19) throws com.fasterxml.jackson.core.e {
        /*
            r16 = this;
            r0 = r16
            r1 = r17
            r2 = r18
            r3 = r19
            int r4 = r2 << 2
            r5 = 4
            int r4 = r4 - r5
            int r4 = r4 + r3
            r7 = 3
            if (r3 >= r5) goto L_0x001c
            int r8 = r2 + -1
            r9 = r1[r8]
            int r10 = 4 - r3
            int r10 = r10 << r7
            int r10 = r9 << r10
            r1[r8] = r10
            goto L_0x001d
        L_0x001c:
            r9 = 0
        L_0x001d:
            com.fasterxml.jackson.core.util.l r8 = r0.f9065z
            char[] r8 = r8.m()
            r10 = 0
            r11 = 0
        L_0x0025:
            if (r10 >= r4) goto L_0x00f2
            int r12 = r10 >> 2
            r12 = r1[r12]
            r13 = r10 & 3
            int r13 = 3 - r13
            int r13 = r13 << r7
            int r12 = r12 >> r13
            r12 = r12 & 255(0xff, float:3.57E-43)
            int r10 = r10 + 1
            r13 = 127(0x7f, float:1.78E-43)
            if (r12 <= r13) goto L_0x00df
            r13 = r12 & 224(0xe0, float:3.14E-43)
            r14 = 192(0xc0, float:2.69E-43)
            r5 = 1
            if (r13 != r14) goto L_0x0044
            r12 = r12 & 31
        L_0x0042:
            r13 = 1
            goto L_0x005d
        L_0x0044:
            r13 = r12 & 240(0xf0, float:3.36E-43)
            r14 = 224(0xe0, float:3.14E-43)
            if (r13 != r14) goto L_0x004e
            r12 = r12 & 15
            r13 = 2
            goto L_0x005d
        L_0x004e:
            r13 = r12 & 248(0xf8, float:3.48E-43)
            r14 = 240(0xf0, float:3.36E-43)
            if (r13 != r14) goto L_0x0058
            r12 = r12 & 7
            r13 = 3
            goto L_0x005d
        L_0x0058:
            r0._reportInvalidInitial(r12)
            r12 = 1
            goto L_0x0042
        L_0x005d:
            int r14 = r10 + r13
            if (r14 <= r4) goto L_0x0068
            com.fasterxml.jackson.core.h r14 = com.fasterxml.jackson.core.h.FIELD_NAME
            java.lang.String r6 = " in field name"
            r0._reportInvalidEOF(r6, r14)
        L_0x0068:
            int r6 = r10 >> 2
            r6 = r1[r6]
            r14 = r10 & 3
            int r14 = 3 - r14
            int r14 = r14 << r7
            int r6 = r6 >> r14
            int r10 = r10 + 1
            r14 = r6 & 192(0xc0, float:2.69E-43)
            r15 = 128(0x80, float:1.794E-43)
            if (r14 == r15) goto L_0x007d
            r0._reportInvalidOther(r6)
        L_0x007d:
            int r12 = r12 << 6
            r6 = r6 & 63
            r6 = r6 | r12
            if (r13 <= r5) goto L_0x00bb
            int r5 = r10 >> 2
            r5 = r1[r5]
            r12 = r10 & 3
            int r12 = 3 - r12
            int r12 = r12 << r7
            int r5 = r5 >> r12
            int r10 = r10 + 1
            r12 = r5 & 192(0xc0, float:2.69E-43)
            if (r12 == r15) goto L_0x0097
            r0._reportInvalidOther(r5)
        L_0x0097:
            int r6 = r6 << 6
            r5 = r5 & 63
            r5 = r5 | r6
            r6 = 2
            if (r13 <= r6) goto L_0x00b9
            int r6 = r10 >> 2
            r6 = r1[r6]
            r12 = r10 & 3
            int r12 = 3 - r12
            int r12 = r12 << r7
            int r6 = r6 >> r12
            int r10 = r10 + 1
            r12 = r6 & 192(0xc0, float:2.69E-43)
            if (r12 == r15) goto L_0x00b4
            r12 = r6 & 255(0xff, float:3.57E-43)
            r0._reportInvalidOther(r12)
        L_0x00b4:
            int r5 = r5 << 6
            r6 = r6 & 63
            r5 = r5 | r6
        L_0x00b9:
            r12 = r5
            goto L_0x00bc
        L_0x00bb:
            r12 = r6
        L_0x00bc:
            r5 = 2
            if (r13 <= r5) goto L_0x00df
            r5 = 65536(0x10000, float:9.18355E-41)
            int r12 = r12 - r5
            int r5 = r8.length
            if (r11 < r5) goto L_0x00cc
            com.fasterxml.jackson.core.util.l r5 = r0.f9065z
            char[] r5 = r5.o()
            r8 = r5
        L_0x00cc:
            int r5 = r11 + 1
            r6 = 55296(0xd800, float:7.7486E-41)
            int r13 = r12 >> 10
            int r13 = r13 + r6
            char r6 = (char) r13
            r8[r11] = r6
            r6 = 56320(0xdc00, float:7.8921E-41)
            r11 = r12 & 1023(0x3ff, float:1.434E-42)
            r12 = r11 | r6
            r11 = r5
        L_0x00df:
            int r5 = r8.length
            if (r11 < r5) goto L_0x00e9
            com.fasterxml.jackson.core.util.l r5 = r0.f9065z
            char[] r5 = r5.o()
            r8 = r5
        L_0x00e9:
            int r5 = r11 + 1
            char r6 = (char) r12
            r8[r11] = r6
            r11 = r5
            r5 = 4
            goto L_0x0025
        L_0x00f2:
            java.lang.String r4 = new java.lang.String
            r5 = 0
            r4.<init>(r8, r5, r11)
            r5 = 4
            if (r3 >= r5) goto L_0x00ff
            int r3 = r2 + -1
            r1[r3] = r9
        L_0x00ff:
            com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer r3 = r0.S
            java.lang.String r1 = r3.h(r4, r1, r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.json.UTF8DataInputJsonParser.X1(int[], int, int):java.lang.String");
    }

    private final String Y1(int i10, int i11) throws e {
        int c22 = c2(i10, i11);
        String o10 = this.S.o(c22);
        if (o10 != null) {
            return o10;
        }
        int[] iArr = this.T;
        iArr[0] = c22;
        return X1(iArr, 1, i11);
    }

    private final String Z1(int i10, int i11, int i12) throws e {
        int c22 = c2(i11, i12);
        String p10 = this.S.p(i10, c22);
        if (p10 != null) {
            return p10;
        }
        int[] iArr = this.T;
        iArr[0] = i10;
        iArr[1] = c22;
        return X1(iArr, 2, i12);
    }

    private final void _checkMatchEnd(String str, int i10, int i11) throws IOException {
        char _decodeCharForError = (char) _decodeCharForError(i11);
        if (Character.isJavaIdentifierPart(_decodeCharForError)) {
            _reportInvalidToken(_decodeCharForError, str.substring(0, i10));
        }
    }

    private void _closeScope(int i10) throws e {
        if (i10 == 93) {
            if (!this.f9063x.f()) {
                _reportMismatchedEndMarker(i10, '}');
            }
            this.f9063x = this.f9063x.k();
            this.f9076b = h.END_ARRAY;
        }
        if (i10 == 125) {
            if (!this.f9063x.g()) {
                _reportMismatchedEndMarker(i10, ']');
            }
            this.f9063x = this.f9063x.k();
            this.f9076b = h.END_OBJECT;
        }
    }

    private final int _decodeUtf8_2(int i10) throws IOException {
        int readUnsignedByte = this.Z.readUnsignedByte();
        if ((readUnsignedByte & 192) != 128) {
            _reportInvalidOther(readUnsignedByte & 255);
        }
        return ((i10 & 31) << 6) | (readUnsignedByte & 63);
    }

    private final int _decodeUtf8_3(int i10) throws IOException {
        int i11 = i10 & 15;
        int readUnsignedByte = this.Z.readUnsignedByte();
        if ((readUnsignedByte & 192) != 128) {
            _reportInvalidOther(readUnsignedByte & 255);
        }
        int i12 = (i11 << 6) | (readUnsignedByte & 63);
        int readUnsignedByte2 = this.Z.readUnsignedByte();
        if ((readUnsignedByte2 & 192) != 128) {
            _reportInvalidOther(readUnsignedByte2 & 255);
        }
        return (i12 << 6) | (readUnsignedByte2 & 63);
    }

    private final int _decodeUtf8_4(int i10) throws IOException {
        int readUnsignedByte = this.Z.readUnsignedByte();
        if ((readUnsignedByte & 192) != 128) {
            _reportInvalidOther(readUnsignedByte & 255);
        }
        int i11 = ((i10 & 7) << 6) | (readUnsignedByte & 63);
        int readUnsignedByte2 = this.Z.readUnsignedByte();
        if ((readUnsignedByte2 & 192) != 128) {
            _reportInvalidOther(readUnsignedByte2 & 255);
        }
        int i12 = (i11 << 6) | (readUnsignedByte2 & 63);
        int readUnsignedByte3 = this.Z.readUnsignedByte();
        if ((readUnsignedByte3 & 192) != 128) {
            _reportInvalidOther(readUnsignedByte3 & 255);
        }
        return ((i12 << 6) | (readUnsignedByte3 & 63)) - 65536;
    }

    private String _finishAndReturnString() throws IOException {
        char[] m10 = this.f9065z.m();
        int[] iArr = f9212f0;
        int length = m10.length;
        int i10 = 0;
        while (true) {
            int readUnsignedByte = this.Z.readUnsignedByte();
            if (iArr[readUnsignedByte] == 0) {
                int i11 = i10 + 1;
                m10[i10] = (char) readUnsignedByte;
                if (i11 >= length) {
                    _finishString2(m10, i11, this.Z.readUnsignedByte());
                    return this.f9065z.l();
                }
                i10 = i11;
            } else if (readUnsignedByte == 34) {
                return this.f9065z.D(i10);
            } else {
                _finishString2(m10, i10, readUnsignedByte);
                return this.f9065z.l();
            }
        }
    }

    private final void _finishString2(char[] cArr, int i10, int i11) throws IOException {
        int[] iArr = f9212f0;
        int length = cArr.length;
        while (true) {
            int i12 = iArr[i11];
            int i13 = 0;
            if (i12 == 0) {
                if (r8 >= length) {
                    cArr = this.f9065z.p();
                    length = cArr.length;
                    r8 = 0;
                }
                cArr[r8] = (char) i11;
                i11 = this.Z.readUnsignedByte();
                i10 = r8 + 1;
            } else if (i11 == 34) {
                this.f9065z.E(r8);
                return;
            } else {
                if (i12 == 1) {
                    i11 = _decodeEscaped();
                } else if (i12 == 2) {
                    i11 = _decodeUtf8_2(i11);
                } else if (i12 == 3) {
                    i11 = _decodeUtf8_3(i11);
                } else if (i12 == 4) {
                    int _decodeUtf8_4 = _decodeUtf8_4(i11);
                    int i14 = r8 + 1;
                    cArr[r8] = (char) (55296 | (_decodeUtf8_4 >> 10));
                    if (i14 >= cArr.length) {
                        cArr = this.f9065z.p();
                        length = cArr.length;
                        r8 = 0;
                    } else {
                        r8 = i14;
                    }
                    i11 = (_decodeUtf8_4 & 1023) | 56320;
                } else if (i11 < 32) {
                    _throwUnquotedSpace(i11, "string value");
                } else {
                    _reportInvalidChar(i11);
                }
                if (r8 >= cArr.length) {
                    cArr = this.f9065z.p();
                    length = cArr.length;
                } else {
                    i13 = r8;
                }
                i10 = i13 + 1;
                cArr[i13] = (char) i11;
                i11 = this.Z.readUnsignedByte();
            }
        }
    }

    private static int[] _growArrayBy(int[] iArr, int i10) {
        if (iArr == null) {
            return new int[i10];
        }
        return Arrays.copyOf(iArr, iArr.length + i10);
    }

    private final int _handleLeadingZeroes() throws IOException {
        int readUnsignedByte = this.Z.readUnsignedByte();
        if (readUnsignedByte >= 48 && readUnsignedByte <= 57) {
            if (!n1(JsonParser.a.ALLOW_NUMERIC_LEADING_ZEROS)) {
                D1("Leading zeroes not allowed");
            }
            while (readUnsignedByte == 48) {
                readUnsignedByte = this.Z.readUnsignedByte();
            }
        }
        return readUnsignedByte;
    }

    private final h _nextAfterName() {
        this.B = false;
        h hVar = this.f9064y;
        this.f9064y = null;
        if (hVar == h.START_ARRAY) {
            this.f9063x = this.f9063x.l(this.f9061v, this.f9062w);
        } else if (hVar == h.START_OBJECT) {
            this.f9063x = this.f9063x.m(this.f9061v, this.f9062w);
        }
        this.f9076b = hVar;
        return hVar;
    }

    private final h _nextTokenNotInObject(int i10) throws IOException {
        if (i10 == 34) {
            this.X = true;
            h hVar = h.VALUE_STRING;
            this.f9076b = hVar;
            return hVar;
        } else if (i10 == 45) {
            h _parseNegNumber = _parseNegNumber();
            this.f9076b = _parseNegNumber;
            return _parseNegNumber;
        } else if (i10 == 91) {
            this.f9063x = this.f9063x.l(this.f9061v, this.f9062w);
            h hVar2 = h.START_ARRAY;
            this.f9076b = hVar2;
            return hVar2;
        } else if (i10 == 102) {
            _matchToken(mpsrvConstants.PYRC2LFalse, 1);
            h hVar3 = h.VALUE_FALSE;
            this.f9076b = hVar3;
            return hVar3;
        } else if (i10 == 110) {
            _matchToken("null", 1);
            h hVar4 = h.VALUE_NULL;
            this.f9076b = hVar4;
            return hVar4;
        } else if (i10 == 116) {
            _matchToken(mpsrvConstants.PYRC2LTrue, 1);
            h hVar5 = h.VALUE_TRUE;
            this.f9076b = hVar5;
            return hVar5;
        } else if (i10 != 123) {
            switch (i10) {
                case 48:
                case 49:
                case 50:
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                    h _parsePosNumber = _parsePosNumber(i10);
                    this.f9076b = _parsePosNumber;
                    return _parsePosNumber;
                default:
                    h _handleUnexpectedValue = _handleUnexpectedValue(i10);
                    this.f9076b = _handleUnexpectedValue;
                    return _handleUnexpectedValue;
            }
        } else {
            this.f9063x = this.f9063x.m(this.f9061v, this.f9062w);
            h hVar6 = h.START_OBJECT;
            this.f9076b = hVar6;
            return hVar6;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x0030  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final com.fasterxml.jackson.core.h _parseFloat(char[] r8, int r9, int r10, boolean r11, int r12) throws java.io.IOException {
        /*
            r7 = this;
            r0 = 57
            r1 = 48
            r2 = 0
            r3 = 46
            if (r10 != r3) goto L_0x0039
            int r3 = r9 + 1
            char r10 = (char) r10
            r8[r9] = r10
            r9 = r3
            r10 = 0
        L_0x0010:
            java.io.DataInput r3 = r7.Z
            int r3 = r3.readUnsignedByte()
            if (r3 < r1) goto L_0x002e
            if (r3 <= r0) goto L_0x001b
            goto L_0x002e
        L_0x001b:
            int r10 = r10 + 1
            int r4 = r8.length
            if (r9 < r4) goto L_0x0027
            com.fasterxml.jackson.core.util.l r8 = r7.f9065z
            char[] r8 = r8.p()
            r9 = 0
        L_0x0027:
            int r4 = r9 + 1
            char r3 = (char) r3
            r8[r9] = r3
            r9 = r4
            goto L_0x0010
        L_0x002e:
            if (r10 != 0) goto L_0x0035
            java.lang.String r4 = "Decimal point not followed by a digit"
            r7.G1(r3, r4)
        L_0x0035:
            r6 = r3
            r3 = r10
            r10 = r6
            goto L_0x003a
        L_0x0039:
            r3 = 0
        L_0x003a:
            r4 = 101(0x65, float:1.42E-43)
            if (r10 == r4) goto L_0x0042
            r4 = 69
            if (r10 != r4) goto L_0x00a2
        L_0x0042:
            int r4 = r8.length
            if (r9 < r4) goto L_0x004c
            com.fasterxml.jackson.core.util.l r8 = r7.f9065z
            char[] r8 = r8.p()
            r9 = 0
        L_0x004c:
            int r4 = r9 + 1
            char r10 = (char) r10
            r8[r9] = r10
            java.io.DataInput r9 = r7.Z
            int r9 = r9.readUnsignedByte()
            r10 = 45
            if (r9 == r10) goto L_0x0064
            r10 = 43
            if (r9 != r10) goto L_0x0060
            goto L_0x0064
        L_0x0060:
            r10 = r9
            r9 = r4
            r4 = 0
            goto L_0x007d
        L_0x0064:
            int r10 = r8.length
            if (r4 < r10) goto L_0x006e
            com.fasterxml.jackson.core.util.l r8 = r7.f9065z
            char[] r8 = r8.p()
            r4 = 0
        L_0x006e:
            int r10 = r4 + 1
            char r9 = (char) r9
            r8[r4] = r9
            java.io.DataInput r9 = r7.Z
            int r9 = r9.readUnsignedByte()
            r4 = 0
            r6 = r10
            r10 = r9
            r9 = r6
        L_0x007d:
            if (r10 > r0) goto L_0x009a
            if (r10 < r1) goto L_0x009a
            int r4 = r4 + 1
            int r5 = r8.length
            if (r9 < r5) goto L_0x008d
            com.fasterxml.jackson.core.util.l r8 = r7.f9065z
            char[] r8 = r8.p()
            r9 = 0
        L_0x008d:
            int r5 = r9 + 1
            char r10 = (char) r10
            r8[r9] = r10
            java.io.DataInput r9 = r7.Z
            int r10 = r9.readUnsignedByte()
            r9 = r5
            goto L_0x007d
        L_0x009a:
            if (r4 != 0) goto L_0x00a1
            java.lang.String r8 = "Exponent indicator not followed by a digit"
            r7.G1(r10, r8)
        L_0x00a1:
            r2 = r4
        L_0x00a2:
            r7.f9214a0 = r10
            com.fasterxml.jackson.core.json.JsonReadContext r8 = r7.f9063x
            boolean r8 = r8.h()
            if (r8 == 0) goto L_0x00af
            r7._verifyRootSpace()
        L_0x00af:
            com.fasterxml.jackson.core.util.l r8 = r7.f9065z
            r8.E(r9)
            com.fasterxml.jackson.core.h r8 = r7.V1(r11, r12, r3, r2)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.json.UTF8DataInputJsonParser._parseFloat(char[], int, int, boolean, int):com.fasterxml.jackson.core.h");
    }

    private final String _parseLongName(int i10, int i11, int i12) throws IOException {
        int[] iArr = this.T;
        iArr[0] = this.Y;
        iArr[1] = i11;
        iArr[2] = i12;
        int[] iArr2 = f9213g0;
        int i13 = i10;
        int i14 = 3;
        while (true) {
            int readUnsignedByte = this.Z.readUnsignedByte();
            if (iArr2[readUnsignedByte] == 0) {
                int i15 = (i13 << 8) | readUnsignedByte;
                int readUnsignedByte2 = this.Z.readUnsignedByte();
                if (iArr2[readUnsignedByte2] == 0) {
                    int i16 = (i15 << 8) | readUnsignedByte2;
                    int readUnsignedByte3 = this.Z.readUnsignedByte();
                    if (iArr2[readUnsignedByte3] == 0) {
                        int i17 = (i16 << 8) | readUnsignedByte3;
                        int readUnsignedByte4 = this.Z.readUnsignedByte();
                        if (iArr2[readUnsignedByte4] == 0) {
                            int[] iArr3 = this.T;
                            if (i14 >= iArr3.length) {
                                this.T = _growArrayBy(iArr3, i14);
                            }
                            this.T[i14] = i17;
                            i14++;
                            i13 = readUnsignedByte4;
                        } else if (readUnsignedByte4 == 34) {
                            return b2(this.T, i14, i17, 4);
                        } else {
                            return d2(this.T, i14, i17, readUnsignedByte4, 4);
                        }
                    } else if (readUnsignedByte3 == 34) {
                        return b2(this.T, i14, i16, 3);
                    } else {
                        return d2(this.T, i14, i16, readUnsignedByte3, 3);
                    }
                } else if (readUnsignedByte2 == 34) {
                    return b2(this.T, i14, i15, 2);
                } else {
                    return d2(this.T, i14, i15, readUnsignedByte2, 2);
                }
            } else if (readUnsignedByte == 34) {
                return b2(this.T, i14, i13, 1);
            } else {
                return d2(this.T, i14, i13, readUnsignedByte, 1);
            }
        }
    }

    private final String _parseMediumName(int i10) throws IOException {
        int[] iArr = f9213g0;
        int readUnsignedByte = this.Z.readUnsignedByte();
        if (iArr[readUnsignedByte] == 0) {
            int i11 = (i10 << 8) | readUnsignedByte;
            int readUnsignedByte2 = this.Z.readUnsignedByte();
            if (iArr[readUnsignedByte2] == 0) {
                int i12 = (i11 << 8) | readUnsignedByte2;
                int readUnsignedByte3 = this.Z.readUnsignedByte();
                if (iArr[readUnsignedByte3] == 0) {
                    int i13 = (i12 << 8) | readUnsignedByte3;
                    int readUnsignedByte4 = this.Z.readUnsignedByte();
                    if (iArr[readUnsignedByte4] == 0) {
                        return _parseMediumName2(readUnsignedByte4, i13);
                    }
                    if (readUnsignedByte4 == 34) {
                        return Z1(this.Y, i13, 4);
                    }
                    return f2(this.Y, i13, readUnsignedByte4, 4);
                } else if (readUnsignedByte3 == 34) {
                    return Z1(this.Y, i12, 3);
                } else {
                    return f2(this.Y, i12, readUnsignedByte3, 3);
                }
            } else if (readUnsignedByte2 == 34) {
                return Z1(this.Y, i11, 2);
            } else {
                return f2(this.Y, i11, readUnsignedByte2, 2);
            }
        } else if (readUnsignedByte == 34) {
            return Z1(this.Y, i10, 1);
        } else {
            return f2(this.Y, i10, readUnsignedByte, 1);
        }
    }

    private final String _parseMediumName2(int i10, int i11) throws IOException {
        int[] iArr = f9213g0;
        int readUnsignedByte = this.Z.readUnsignedByte();
        if (iArr[readUnsignedByte] == 0) {
            int i12 = (i10 << 8) | readUnsignedByte;
            int readUnsignedByte2 = this.Z.readUnsignedByte();
            if (iArr[readUnsignedByte2] == 0) {
                int i13 = (i12 << 8) | readUnsignedByte2;
                int readUnsignedByte3 = this.Z.readUnsignedByte();
                if (iArr[readUnsignedByte3] == 0) {
                    int i14 = (i13 << 8) | readUnsignedByte3;
                    int readUnsignedByte4 = this.Z.readUnsignedByte();
                    if (iArr[readUnsignedByte4] == 0) {
                        return _parseLongName(readUnsignedByte4, i11, i14);
                    }
                    if (readUnsignedByte4 == 34) {
                        return a2(this.Y, i11, i14, 4);
                    }
                    return g2(this.Y, i11, i14, readUnsignedByte4, 4);
                } else if (readUnsignedByte3 == 34) {
                    return a2(this.Y, i11, i13, 3);
                } else {
                    return g2(this.Y, i11, i13, readUnsignedByte3, 3);
                }
            } else if (readUnsignedByte2 == 34) {
                return a2(this.Y, i11, i12, 2);
            } else {
                return g2(this.Y, i11, i12, readUnsignedByte2, 2);
            }
        } else if (readUnsignedByte == 34) {
            return a2(this.Y, i11, i10, 1);
        } else {
            return g2(this.Y, i11, i10, readUnsignedByte, 1);
        }
    }

    private void _reportInvalidOther(int i10) throws e {
        _reportError("Invalid UTF-8 middle byte 0x" + Integer.toHexString(i10));
    }

    private final void _skipCComment() throws IOException {
        int[] f10 = a.f();
        int readUnsignedByte = this.Z.readUnsignedByte();
        while (true) {
            int i10 = f10[readUnsignedByte];
            if (i10 != 0) {
                if (i10 == 2) {
                    _skipUtf8_2();
                } else if (i10 == 3) {
                    _skipUtf8_3();
                } else if (i10 == 4) {
                    _skipUtf8_4();
                } else if (i10 == 10 || i10 == 13) {
                    this.f9058s++;
                } else if (i10 != 42) {
                    _reportInvalidChar(readUnsignedByte);
                } else {
                    readUnsignedByte = this.Z.readUnsignedByte();
                    if (readUnsignedByte == 47) {
                        return;
                    }
                }
            }
            readUnsignedByte = this.Z.readUnsignedByte();
        }
    }

    private final int _skipColon() throws IOException {
        int i10 = this.f9214a0;
        if (i10 < 0) {
            i10 = this.Z.readUnsignedByte();
        } else {
            this.f9214a0 = -1;
        }
        if (i10 == 58) {
            int readUnsignedByte = this.Z.readUnsignedByte();
            if (readUnsignedByte > 32) {
                if (readUnsignedByte == 47 || readUnsignedByte == 35) {
                    return _skipColon2(readUnsignedByte, true);
                }
                return readUnsignedByte;
            } else if ((readUnsignedByte != 32 && readUnsignedByte != 9) || (readUnsignedByte = this.Z.readUnsignedByte()) <= 32) {
                return _skipColon2(readUnsignedByte, true);
            } else {
                if (readUnsignedByte == 47 || readUnsignedByte == 35) {
                    return _skipColon2(readUnsignedByte, true);
                }
                return readUnsignedByte;
            }
        } else {
            if (i10 == 32 || i10 == 9) {
                i10 = this.Z.readUnsignedByte();
            }
            if (i10 != 58) {
                return _skipColon2(i10, false);
            }
            int readUnsignedByte2 = this.Z.readUnsignedByte();
            if (readUnsignedByte2 > 32) {
                if (readUnsignedByte2 == 47 || readUnsignedByte2 == 35) {
                    return _skipColon2(readUnsignedByte2, true);
                }
                return readUnsignedByte2;
            } else if ((readUnsignedByte2 != 32 && readUnsignedByte2 != 9) || (readUnsignedByte2 = this.Z.readUnsignedByte()) <= 32) {
                return _skipColon2(readUnsignedByte2, true);
            } else {
                if (readUnsignedByte2 == 47 || readUnsignedByte2 == 35) {
                    return _skipColon2(readUnsignedByte2, true);
                }
                return readUnsignedByte2;
            }
        }
    }

    private final int _skipColon2(int i10, boolean z10) throws IOException {
        while (true) {
            if (i10 > 32) {
                if (i10 == 47) {
                    _skipComment();
                } else if (i10 != 35 || !_skipYAMLComment()) {
                    if (z10) {
                        return i10;
                    }
                    if (i10 != 58) {
                        _reportUnexpectedChar(i10, "was expecting a colon to separate field name and value");
                    }
                    z10 = true;
                }
            } else if (i10 == 13 || i10 == 10) {
                this.f9058s++;
            }
            i10 = this.Z.readUnsignedByte();
        }
    }

    private final void _skipComment() throws IOException {
        if (!n1(JsonParser.a.ALLOW_COMMENTS)) {
            _reportUnexpectedChar(47, "maybe a (non-standard) comment? (not recognized as one since Feature 'ALLOW_COMMENTS' not enabled for parser)");
        }
        int readUnsignedByte = this.Z.readUnsignedByte();
        if (readUnsignedByte == 47) {
            _skipLine();
        } else if (readUnsignedByte == 42) {
            _skipCComment();
        } else {
            _reportUnexpectedChar(readUnsignedByte, "was expecting either '*' or '/' for a comment");
        }
    }

    private final void _skipLine() throws IOException {
        int[] f10 = a.f();
        while (true) {
            int readUnsignedByte = this.Z.readUnsignedByte();
            int i10 = f10[readUnsignedByte];
            if (i10 != 0) {
                if (i10 == 2) {
                    _skipUtf8_2();
                } else if (i10 == 3) {
                    _skipUtf8_3();
                } else if (i10 == 4) {
                    _skipUtf8_4();
                } else if (i10 == 10 || i10 == 13) {
                    this.f9058s++;
                } else if (i10 != 42 && i10 < 0) {
                    _reportInvalidChar(readUnsignedByte);
                }
            }
        }
        this.f9058s++;
    }

    private final void _skipUtf8_2() throws IOException {
        int readUnsignedByte = this.Z.readUnsignedByte();
        if ((readUnsignedByte & 192) != 128) {
            _reportInvalidOther(readUnsignedByte & 255);
        }
    }

    private final void _skipUtf8_3() throws IOException {
        int readUnsignedByte = this.Z.readUnsignedByte();
        if ((readUnsignedByte & 192) != 128) {
            _reportInvalidOther(readUnsignedByte & 255);
        }
        int readUnsignedByte2 = this.Z.readUnsignedByte();
        if ((readUnsignedByte2 & 192) != 128) {
            _reportInvalidOther(readUnsignedByte2 & 255);
        }
    }

    private final void _skipUtf8_4() throws IOException {
        int readUnsignedByte = this.Z.readUnsignedByte();
        if ((readUnsignedByte & 192) != 128) {
            _reportInvalidOther(readUnsignedByte & 255);
        }
        int readUnsignedByte2 = this.Z.readUnsignedByte();
        if ((readUnsignedByte2 & 192) != 128) {
            _reportInvalidOther(readUnsignedByte2 & 255);
        }
        int readUnsignedByte3 = this.Z.readUnsignedByte();
        if ((readUnsignedByte3 & 192) != 128) {
            _reportInvalidOther(readUnsignedByte3 & 255);
        }
    }

    private final int _skipWS() throws IOException {
        int i10 = this.f9214a0;
        if (i10 < 0) {
            i10 = this.Z.readUnsignedByte();
        } else {
            this.f9214a0 = -1;
        }
        while (i10 <= 32) {
            if (i10 == 13 || i10 == 10) {
                this.f9058s++;
            }
            i10 = this.Z.readUnsignedByte();
        }
        if (i10 == 47 || i10 == 35) {
            return _skipWSComment(i10);
        }
        return i10;
    }

    private final int _skipWSComment(int i10) throws IOException {
        while (true) {
            if (i10 > 32) {
                if (i10 == 47) {
                    _skipComment();
                } else if (i10 != 35 || !_skipYAMLComment()) {
                    return i10;
                }
            } else if (i10 == 13 || i10 == 10) {
                this.f9058s++;
            }
            i10 = this.Z.readUnsignedByte();
        }
        return i10;
    }

    private final int _skipWSOrEnd() throws IOException {
        int i10 = this.f9214a0;
        if (i10 < 0) {
            try {
                i10 = this.Z.readUnsignedByte();
            } catch (EOFException unused) {
                return _eofAsNextChar();
            }
        } else {
            this.f9214a0 = -1;
        }
        while (i10 <= 32) {
            if (i10 == 13 || i10 == 10) {
                this.f9058s++;
            }
            try {
                i10 = this.Z.readUnsignedByte();
            } catch (EOFException unused2) {
                return _eofAsNextChar();
            }
        }
        if (i10 == 47 || i10 == 35) {
            return _skipWSComment(i10);
        }
        return i10;
    }

    private final boolean _skipYAMLComment() throws IOException {
        if (!n1(JsonParser.a.ALLOW_YAML_COMMENTS)) {
            return false;
        }
        _skipLine();
        return true;
    }

    private final void _verifyRootSpace() throws IOException {
        int i10 = this.f9214a0;
        if (i10 <= 32) {
            this.f9214a0 = -1;
            if (i10 == 13 || i10 == 10) {
                this.f9058s++;
                return;
            }
            return;
        }
        _reportMissingRootWS(i10);
    }

    private final String a2(int i10, int i11, int i12, int i13) throws e {
        int c22 = c2(i12, i13);
        String q10 = this.S.q(i10, i11, c22);
        if (q10 != null) {
            return q10;
        }
        int[] iArr = this.T;
        iArr[0] = i10;
        iArr[1] = i11;
        iArr[2] = c2(c22, i13);
        return X1(iArr, 3, i13);
    }

    private final String b2(int[] iArr, int i10, int i11, int i12) throws e {
        if (i10 >= iArr.length) {
            iArr = _growArrayBy(iArr, iArr.length);
            this.T = iArr;
        }
        int i13 = i10 + 1;
        iArr[i10] = c2(i11, i12);
        String r10 = this.S.r(iArr, i13);
        if (r10 == null) {
            return X1(iArr, i13, i12);
        }
        return r10;
    }

    private static final int c2(int i10, int i11) {
        return i11 == 4 ? i10 : i10 | (-1 << (i11 << 3));
    }

    private final String e2(int i10, int i11, int i12) throws IOException {
        return d2(this.T, 0, i10, i11, i12);
    }

    private final String f2(int i10, int i11, int i12, int i13) throws IOException {
        int[] iArr = this.T;
        iArr[0] = i10;
        return d2(iArr, 1, i11, i12, i13);
    }

    private final String g2(int i10, int i11, int i12, int i13, int i14) throws IOException {
        int[] iArr = this.T;
        iArr[0] = i10;
        iArr[1] = i11;
        return d2(iArr, 2, i12, i13, i14);
    }

    public byte[] A(Base64Variant base64Variant) throws IOException {
        h hVar = this.f9076b;
        if (hVar != h.VALUE_STRING && (hVar != h.VALUE_EMBEDDED_OBJECT || this.D == null)) {
            _reportError("Current token (" + this.f9076b + ") not VALUE_STRING or VALUE_EMBEDDED_OBJECT, can not access as binary");
        }
        if (this.X) {
            try {
                this.D = _decodeBase64(base64Variant);
                this.X = false;
            } catch (IllegalArgumentException e10) {
                throw _constructError("Failed to decode VALUE_STRING as base64 (" + base64Variant + "): " + e10.getMessage());
            }
        } else if (this.D == null) {
            ByteArrayBuilder _getByteArrayBuilder = _getByteArrayBuilder();
            _decodeBase64(X0(), _getByteArrayBuilder, base64Variant);
            this.D = _getByteArrayBuilder.L();
        }
        return this.D;
    }

    public i E() {
        return this.R;
    }

    public JsonLocation L() {
        return new JsonLocation(_getSourceReference(), -1, -1, this.f9058s, -1);
    }

    public String X0() throws IOException {
        h hVar = this.f9076b;
        if (hVar != h.VALUE_STRING) {
            return _getText2(hVar);
        }
        if (!this.X) {
            return this.f9065z.l();
        }
        this.X = false;
        return _finishAndReturnString();
    }

    public char[] Y0() throws IOException {
        h hVar = this.f9076b;
        if (hVar == null) {
            return null;
        }
        int id2 = hVar.id();
        if (id2 != 5) {
            if (id2 != 6) {
                if (!(id2 == 7 || id2 == 8)) {
                    return this.f9076b.asCharArray();
                }
            } else if (this.X) {
                this.X = false;
                _finishString();
            }
            return this.f9065z.t();
        }
        if (!this.B) {
            String b10 = this.f9063x.b();
            int length = b10.length();
            char[] cArr = this.A;
            if (cArr == null) {
                this.A = this.f9053n.c(length);
            } else if (cArr.length < length) {
                this.A = new char[length];
            }
            b10.getChars(0, length, this.A, 0);
            this.B = true;
        }
        return this.A;
    }

    public int Z0() throws IOException {
        h hVar = this.f9076b;
        if (hVar == h.VALUE_STRING) {
            if (this.X) {
                this.X = false;
                _finishString();
            }
            return this.f9065z.F();
        } else if (hVar == h.FIELD_NAME) {
            return this.f9063x.b().length();
        } else {
            if (hVar == null) {
                return 0;
            }
            if (hVar.isNumeric()) {
                return this.f9065z.F();
            }
            return this.f9076b.asCharArray().length;
        }
    }

    /* access modifiers changed from: protected */
    public void _closeInput() throws IOException {
    }

    /* access modifiers changed from: protected */
    public final byte[] _decodeBase64(Base64Variant base64Variant) throws IOException {
        int readUnsignedByte;
        ByteArrayBuilder _getByteArrayBuilder = _getByteArrayBuilder();
        while (true) {
            int readUnsignedByte2 = this.Z.readUnsignedByte();
            if (readUnsignedByte2 > 32) {
                int d10 = base64Variant.d(readUnsignedByte2);
                if (d10 < 0) {
                    if (readUnsignedByte2 == 34) {
                        return _getByteArrayBuilder.L();
                    }
                    d10 = _decodeBase64Escape(base64Variant, readUnsignedByte2, 0);
                    if (d10 < 0) {
                        continue;
                    }
                }
                int readUnsignedByte3 = this.Z.readUnsignedByte();
                int d11 = base64Variant.d(readUnsignedByte3);
                if (d11 < 0) {
                    d11 = _decodeBase64Escape(base64Variant, readUnsignedByte3, 1);
                }
                int i10 = (d10 << 6) | d11;
                int readUnsignedByte4 = this.Z.readUnsignedByte();
                int d12 = base64Variant.d(readUnsignedByte4);
                if (d12 < 0) {
                    if (d12 != -2) {
                        if (readUnsignedByte4 == 34) {
                            _getByteArrayBuilder.a(i10 >> 4);
                            if (base64Variant.q()) {
                                _handleBase64MissingPadding(base64Variant);
                            }
                            return _getByteArrayBuilder.L();
                        }
                        d12 = _decodeBase64Escape(base64Variant, readUnsignedByte4, 2);
                    }
                    if (d12 == -2) {
                        readUnsignedByte = this.Z.readUnsignedByte();
                        if (base64Variant.s(readUnsignedByte) || (readUnsignedByte == 92 && _decodeBase64Escape(base64Variant, readUnsignedByte, 3) == -2)) {
                            _getByteArrayBuilder.a(i10 >> 4);
                        }
                    }
                }
                int i11 = (i10 << 6) | d12;
                int readUnsignedByte5 = this.Z.readUnsignedByte();
                int d13 = base64Variant.d(readUnsignedByte5);
                if (d13 < 0) {
                    if (d13 != -2) {
                        if (readUnsignedByte5 == 34) {
                            _getByteArrayBuilder.d(i11 >> 2);
                            if (base64Variant.q()) {
                                _handleBase64MissingPadding(base64Variant);
                            }
                            return _getByteArrayBuilder.L();
                        }
                        d13 = _decodeBase64Escape(base64Variant, readUnsignedByte5, 3);
                    }
                    if (d13 == -2) {
                        _getByteArrayBuilder.d(i11 >> 2);
                    }
                }
                _getByteArrayBuilder.b((i11 << 6) | d13);
            }
        }
        throw S1(base64Variant, readUnsignedByte, 3, "expected padding character '" + base64Variant.o() + "'");
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0038  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0044  */
    /* JADX WARNING: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int _decodeCharForError(int r7) throws java.io.IOException {
        /*
            r6 = this;
            r7 = r7 & 255(0xff, float:3.57E-43)
            r0 = 127(0x7f, float:1.78E-43)
            if (r7 <= r0) goto L_0x006e
            r0 = r7 & 224(0xe0, float:3.14E-43)
            r1 = 2
            r2 = 1
            r3 = 192(0xc0, float:2.69E-43)
            if (r0 != r3) goto L_0x0012
            r7 = r7 & 31
        L_0x0010:
            r0 = 1
            goto L_0x002c
        L_0x0012:
            r0 = r7 & 240(0xf0, float:3.36E-43)
            r3 = 224(0xe0, float:3.14E-43)
            if (r0 != r3) goto L_0x001c
            r7 = r7 & 15
            r0 = 2
            goto L_0x002c
        L_0x001c:
            r0 = r7 & 248(0xf8, float:3.48E-43)
            r3 = 240(0xf0, float:3.36E-43)
            if (r0 != r3) goto L_0x0026
            r7 = r7 & 7
            r0 = 3
            goto L_0x002c
        L_0x0026:
            r0 = r7 & 255(0xff, float:3.57E-43)
            r6._reportInvalidInitial(r0)
            goto L_0x0010
        L_0x002c:
            java.io.DataInput r3 = r6.Z
            int r3 = r3.readUnsignedByte()
            r4 = r3 & 192(0xc0, float:2.69E-43)
            r5 = 128(0x80, float:1.794E-43)
            if (r4 == r5) goto L_0x003d
            r4 = r3 & 255(0xff, float:3.57E-43)
            r6._reportInvalidOther(r4)
        L_0x003d:
            int r7 = r7 << 6
            r3 = r3 & 63
            r7 = r7 | r3
            if (r0 <= r2) goto L_0x006e
            java.io.DataInput r2 = r6.Z
            int r2 = r2.readUnsignedByte()
            r3 = r2 & 192(0xc0, float:2.69E-43)
            if (r3 == r5) goto L_0x0053
            r3 = r2 & 255(0xff, float:3.57E-43)
            r6._reportInvalidOther(r3)
        L_0x0053:
            int r7 = r7 << 6
            r2 = r2 & 63
            r7 = r7 | r2
            if (r0 <= r1) goto L_0x006e
            java.io.DataInput r0 = r6.Z
            int r0 = r0.readUnsignedByte()
            r1 = r0 & 192(0xc0, float:2.69E-43)
            if (r1 == r5) goto L_0x0069
            r1 = r0 & 255(0xff, float:3.57E-43)
            r6._reportInvalidOther(r1)
        L_0x0069:
            int r7 = r7 << 6
            r0 = r0 & 63
            r7 = r7 | r0
        L_0x006e:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.json.UTF8DataInputJsonParser._decodeCharForError(int):int");
    }

    /* access modifiers changed from: protected */
    public char _decodeEscaped() throws IOException {
        int readUnsignedByte = this.Z.readUnsignedByte();
        if (readUnsignedByte == 34 || readUnsignedByte == 47 || readUnsignedByte == 92) {
            return (char) readUnsignedByte;
        }
        if (readUnsignedByte == 98) {
            return 8;
        }
        if (readUnsignedByte == 102) {
            return 12;
        }
        if (readUnsignedByte == 110) {
            return 10;
        }
        if (readUnsignedByte == 114) {
            return 13;
        }
        if (readUnsignedByte == 116) {
            return 9;
        }
        if (readUnsignedByte != 117) {
            return _handleUnrecognizedCharacterEscape((char) _decodeCharForError(readUnsignedByte));
        }
        int i10 = 0;
        for (int i11 = 0; i11 < 4; i11++) {
            int readUnsignedByte2 = this.Z.readUnsignedByte();
            int b10 = a.b(readUnsignedByte2);
            if (b10 < 0) {
                _reportUnexpectedChar(readUnsignedByte2, "expected a hex-digit for character escape sequence");
            }
            i10 = (i10 << 4) | b10;
        }
        return (char) i10;
    }

    /* access modifiers changed from: protected */
    public void _finishString() throws IOException {
        char[] m10 = this.f9065z.m();
        int[] iArr = f9212f0;
        int length = m10.length;
        int i10 = 0;
        while (true) {
            int readUnsignedByte = this.Z.readUnsignedByte();
            if (iArr[readUnsignedByte] == 0) {
                int i11 = i10 + 1;
                m10[i10] = (char) readUnsignedByte;
                if (i11 >= length) {
                    _finishString2(m10, i11, this.Z.readUnsignedByte());
                    return;
                }
                i10 = i11;
            } else if (readUnsignedByte == 34) {
                this.f9065z.E(i10);
                return;
            } else {
                _finishString2(m10, i10, readUnsignedByte);
                return;
            }
        }
    }

    /* access modifiers changed from: protected */
    public final String _getText2(h hVar) {
        if (hVar == null) {
            return null;
        }
        int id2 = hVar.id();
        if (id2 == 5) {
            return this.f9063x.b();
        }
        if (id2 == 6 || id2 == 7 || id2 == 8) {
            return this.f9065z.l();
        }
        return hVar.asString();
    }

    /* access modifiers changed from: protected */
    public h _handleApos() throws IOException {
        int i10;
        char[] m10 = this.f9065z.m();
        int[] iArr = f9212f0;
        int i11 = 0;
        while (true) {
            int length = m10.length;
            if (i11 >= m10.length) {
                m10 = this.f9065z.p();
                length = m10.length;
                i11 = 0;
            }
            while (true) {
                int readUnsignedByte = this.Z.readUnsignedByte();
                if (readUnsignedByte != 39) {
                    int i12 = iArr[readUnsignedByte];
                    if (i12 == 0) {
                        int i13 = i10 + 1;
                        m10[i10] = (char) readUnsignedByte;
                        i11 = i13;
                        if (i13 >= length) {
                            break;
                        }
                    } else {
                        if (i12 == 1) {
                            readUnsignedByte = _decodeEscaped();
                        } else if (i12 == 2) {
                            readUnsignedByte = _decodeUtf8_2(readUnsignedByte);
                        } else if (i12 == 3) {
                            readUnsignedByte = _decodeUtf8_3(readUnsignedByte);
                        } else if (i12 != 4) {
                            if (readUnsignedByte < 32) {
                                _throwUnquotedSpace(readUnsignedByte, "string value");
                            }
                            _reportInvalidChar(readUnsignedByte);
                        } else {
                            int _decodeUtf8_4 = _decodeUtf8_4(readUnsignedByte);
                            int i14 = i10 + 1;
                            m10[i10] = (char) (55296 | (_decodeUtf8_4 >> 10));
                            if (i14 >= m10.length) {
                                m10 = this.f9065z.p();
                                i10 = 0;
                            } else {
                                i10 = i14;
                            }
                            readUnsignedByte = 56320 | (_decodeUtf8_4 & 1023);
                        }
                        if (i10 >= m10.length) {
                            m10 = this.f9065z.p();
                            i10 = 0;
                        }
                        m10[i10] = (char) readUnsignedByte;
                        i11 = i10 + 1;
                    }
                } else {
                    this.f9065z.E(i10);
                    return h.VALUE_STRING;
                }
            }
        }
    }

    /* access modifiers changed from: protected */
    public h _handleInvalidNumberStart(int i10, boolean z10) throws IOException {
        String str;
        double d10;
        while (i10 == 73) {
            i10 = this.Z.readUnsignedByte();
            if (i10 != 78) {
                if (i10 != 110) {
                    break;
                } else if (z10) {
                    str = "-Infinity";
                } else {
                    str = "+Infinity";
                }
            } else if (z10) {
                str = "-INF";
            } else {
                str = "+INF";
            }
            _matchToken(str, 3);
            if (n1(JsonParser.a.ALLOW_NON_NUMERIC_NUMBERS)) {
                if (z10) {
                    d10 = Double.NEGATIVE_INFINITY;
                } else {
                    d10 = Double.POSITIVE_INFINITY;
                }
                return U1(str, d10);
            }
            _reportError("Non-standard token '" + str + "': enable JsonParser.Feature.ALLOW_NON_NUMERIC_NUMBERS to allow");
        }
        G1(i10, "expected digit (0-9) to follow minus sign, for valid numeric value");
        return null;
    }

    /* access modifiers changed from: protected */
    public String _handleOddName(int i10) throws IOException {
        if (i10 == 39 && n1(JsonParser.a.ALLOW_SINGLE_QUOTES)) {
            return _parseAposName();
        }
        if (!n1(JsonParser.a.ALLOW_UNQUOTED_FIELD_NAMES)) {
            _reportUnexpectedChar((char) _decodeCharForError(i10), "was expecting double-quote to start field name");
        }
        int[] j10 = a.j();
        if (j10[i10] != 0) {
            _reportUnexpectedChar(i10, "was expecting either valid name character (for unquoted name) or double-quote (for quoted) to start field name");
        }
        int[] iArr = this.T;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        do {
            if (i11 < 4) {
                i11++;
                i13 = i10 | (i13 << 8);
            } else {
                if (i12 >= iArr.length) {
                    iArr = _growArrayBy(iArr, iArr.length);
                    this.T = iArr;
                }
                iArr[i12] = i13;
                i13 = i10;
                i12++;
                i11 = 1;
            }
            i10 = this.Z.readUnsignedByte();
        } while (j10[i10] == 0);
        this.f9214a0 = i10;
        if (i11 > 0) {
            if (i12 >= iArr.length) {
                int[] _growArrayBy = _growArrayBy(iArr, iArr.length);
                this.T = _growArrayBy;
                iArr = _growArrayBy;
            }
            iArr[i12] = i13;
            i12++;
        }
        String r10 = this.S.r(iArr, i12);
        if (r10 == null) {
            return X1(iArr, i12, i11);
        }
        return r10;
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x001b, code lost:
        if (r4 != 44) goto L_0x0087;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0030, code lost:
        if (r3.f9063x.f() == false) goto L_0x0087;
     */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x008d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.fasterxml.jackson.core.h _handleUnexpectedValue(int r4) throws java.io.IOException {
        /*
            r3 = this;
            r0 = 39
            if (r4 == r0) goto L_0x007a
            r0 = 73
            r1 = 1
            if (r4 == r0) goto L_0x0060
            r0 = 78
            if (r4 == r0) goto L_0x0046
            r0 = 93
            if (r4 == r0) goto L_0x002a
            r0 = 125(0x7d, float:1.75E-43)
            if (r4 == r0) goto L_0x0040
            r0 = 43
            if (r4 == r0) goto L_0x001e
            r0 = 44
            if (r4 == r0) goto L_0x0033
            goto L_0x0087
        L_0x001e:
            java.io.DataInput r4 = r3.Z
            int r4 = r4.readUnsignedByte()
            r0 = 0
            com.fasterxml.jackson.core.h r4 = r3._handleInvalidNumberStart(r4, r0)
            return r4
        L_0x002a:
            com.fasterxml.jackson.core.json.JsonReadContext r0 = r3.f9063x
            boolean r0 = r0.f()
            if (r0 != 0) goto L_0x0033
            goto L_0x0087
        L_0x0033:
            com.fasterxml.jackson.core.JsonParser$a r0 = com.fasterxml.jackson.core.JsonParser.a.ALLOW_MISSING_VALUES
            boolean r0 = r3.n1(r0)
            if (r0 == 0) goto L_0x0040
            r3.f9214a0 = r4
            com.fasterxml.jackson.core.h r4 = com.fasterxml.jackson.core.h.VALUE_NULL
            return r4
        L_0x0040:
            java.lang.String r0 = "expected a value"
            r3._reportUnexpectedChar(r4, r0)
            goto L_0x007a
        L_0x0046:
            java.lang.String r0 = "NaN"
            r3._matchToken(r0, r1)
            com.fasterxml.jackson.core.JsonParser$a r1 = com.fasterxml.jackson.core.JsonParser.a.ALLOW_NON_NUMERIC_NUMBERS
            boolean r1 = r3.n1(r1)
            if (r1 == 0) goto L_0x005a
            r1 = 9221120237041090560(0x7ff8000000000000, double:NaN)
            com.fasterxml.jackson.core.h r4 = r3.U1(r0, r1)
            return r4
        L_0x005a:
            java.lang.String r0 = "Non-standard token 'NaN': enable JsonParser.Feature.ALLOW_NON_NUMERIC_NUMBERS to allow"
            r3._reportError(r0)
            goto L_0x0087
        L_0x0060:
            java.lang.String r0 = "Infinity"
            r3._matchToken(r0, r1)
            com.fasterxml.jackson.core.JsonParser$a r1 = com.fasterxml.jackson.core.JsonParser.a.ALLOW_NON_NUMERIC_NUMBERS
            boolean r1 = r3.n1(r1)
            if (r1 == 0) goto L_0x0074
            r1 = 9218868437227405312(0x7ff0000000000000, double:Infinity)
            com.fasterxml.jackson.core.h r4 = r3.U1(r0, r1)
            return r4
        L_0x0074:
            java.lang.String r0 = "Non-standard token 'Infinity': enable JsonParser.Feature.ALLOW_NON_NUMERIC_NUMBERS to allow"
            r3._reportError(r0)
            goto L_0x0087
        L_0x007a:
            com.fasterxml.jackson.core.JsonParser$a r0 = com.fasterxml.jackson.core.JsonParser.a.ALLOW_SINGLE_QUOTES
            boolean r0 = r3.n1(r0)
            if (r0 == 0) goto L_0x0087
            com.fasterxml.jackson.core.h r4 = r3._handleApos()
            return r4
        L_0x0087:
            boolean r0 = java.lang.Character.isJavaIdentifierStart(r4)
            if (r0 == 0) goto L_0x00a4
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = ""
            r0.append(r1)
            char r1 = (char) r4
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "('true', 'false' or 'null')"
            r3._reportInvalidToken(r4, r0, r1)
        L_0x00a4:
            java.lang.String r0 = "expected a valid value (number, String, array, object, 'true', 'false' or 'null')"
            r3._reportUnexpectedChar(r4, r0)
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.json.UTF8DataInputJsonParser._handleUnexpectedValue(int):com.fasterxml.jackson.core.h");
    }

    /* access modifiers changed from: protected */
    public final void _matchToken(String str, int i10) throws IOException {
        int length = str.length();
        do {
            int readUnsignedByte = this.Z.readUnsignedByte();
            if (readUnsignedByte != str.charAt(i10)) {
                _reportInvalidToken(readUnsignedByte, str.substring(0, i10));
            }
            i10++;
        } while (i10 < length);
        int readUnsignedByte2 = this.Z.readUnsignedByte();
        if (!(readUnsignedByte2 < 48 || readUnsignedByte2 == 93 || readUnsignedByte2 == 125)) {
            _checkMatchEnd(str, i10, readUnsignedByte2);
        }
        this.f9214a0 = readUnsignedByte2;
    }

    /* access modifiers changed from: protected */
    public String _parseAposName() throws IOException {
        int i10;
        int i11;
        int readUnsignedByte = this.Z.readUnsignedByte();
        if (readUnsignedByte == 39) {
            return "";
        }
        int[] iArr = this.T;
        int[] iArr2 = f9213g0;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        while (readUnsignedByte != 39) {
            if (!(readUnsignedByte == 34 || iArr2[readUnsignedByte] == 0)) {
                if (readUnsignedByte != 92) {
                    _throwUnquotedSpace(readUnsignedByte, AppMeasurementSdk.ConditionalUserProperty.NAME);
                } else {
                    readUnsignedByte = _decodeEscaped();
                }
                if (readUnsignedByte > 127) {
                    if (i11 >= 4) {
                        if (i13 >= iArr.length) {
                            iArr = _growArrayBy(iArr, iArr.length);
                            this.T = iArr;
                        }
                        iArr[i13] = i10;
                        i13++;
                        i11 = 0;
                        i10 = 0;
                    }
                    if (readUnsignedByte < 2048) {
                        i10 = (i10 << 8) | (readUnsignedByte >> 6) | 192;
                        i11++;
                    } else {
                        int i15 = (i10 << 8) | (readUnsignedByte >> 12) | 224;
                        int i16 = i11 + 1;
                        if (i16 >= 4) {
                            if (i13 >= iArr.length) {
                                iArr = _growArrayBy(iArr, iArr.length);
                                this.T = iArr;
                            }
                            iArr[i13] = i15;
                            i13++;
                            i16 = 0;
                            i15 = 0;
                        }
                        i10 = (i15 << 8) | ((readUnsignedByte >> 6) & 63) | 128;
                        i11 = i16 + 1;
                    }
                    readUnsignedByte = (readUnsignedByte & 63) | 128;
                }
            }
            if (i11 < 4) {
                i12 = i11 + 1;
                i14 = readUnsignedByte | (i10 << 8);
            } else {
                if (i13 >= iArr.length) {
                    iArr = _growArrayBy(iArr, iArr.length);
                    this.T = iArr;
                }
                iArr[i13] = i10;
                i14 = readUnsignedByte;
                i13++;
                i12 = 1;
            }
            readUnsignedByte = this.Z.readUnsignedByte();
        }
        if (i11 > 0) {
            if (i13 >= iArr.length) {
                int[] _growArrayBy = _growArrayBy(iArr, iArr.length);
                this.T = _growArrayBy;
                iArr = _growArrayBy;
            }
            iArr[i13] = c2(i10, i11);
            i13++;
        }
        String r10 = this.S.r(iArr, i13);
        if (r10 == null) {
            return X1(iArr, i13, i11);
        }
        return r10;
    }

    /* access modifiers changed from: protected */
    public final String _parseName(int i10) throws IOException {
        if (i10 != 34) {
            return _handleOddName(i10);
        }
        int[] iArr = f9213g0;
        int readUnsignedByte = this.Z.readUnsignedByte();
        if (iArr[readUnsignedByte] == 0) {
            int readUnsignedByte2 = this.Z.readUnsignedByte();
            if (iArr[readUnsignedByte2] == 0) {
                int i11 = (readUnsignedByte << 8) | readUnsignedByte2;
                int readUnsignedByte3 = this.Z.readUnsignedByte();
                if (iArr[readUnsignedByte3] == 0) {
                    int i12 = (i11 << 8) | readUnsignedByte3;
                    int readUnsignedByte4 = this.Z.readUnsignedByte();
                    if (iArr[readUnsignedByte4] == 0) {
                        int i13 = (i12 << 8) | readUnsignedByte4;
                        int readUnsignedByte5 = this.Z.readUnsignedByte();
                        if (iArr[readUnsignedByte5] == 0) {
                            this.Y = i13;
                            return _parseMediumName(readUnsignedByte5);
                        } else if (readUnsignedByte5 == 34) {
                            return Y1(i13, 4);
                        } else {
                            return e2(i13, readUnsignedByte5, 4);
                        }
                    } else if (readUnsignedByte4 == 34) {
                        return Y1(i12, 3);
                    } else {
                        return e2(i12, readUnsignedByte4, 3);
                    }
                } else if (readUnsignedByte3 == 34) {
                    return Y1(i11, 2);
                } else {
                    return e2(i11, readUnsignedByte3, 2);
                }
            } else if (readUnsignedByte2 == 34) {
                return Y1(readUnsignedByte, 1);
            } else {
                return e2(readUnsignedByte, readUnsignedByte2, 1);
            }
        } else if (readUnsignedByte == 34) {
            return "";
        } else {
            return e2(0, readUnsignedByte, 0);
        }
    }

    /* access modifiers changed from: protected */
    public h _parseNegNumber() throws IOException {
        int i10;
        char[] m10 = this.f9065z.m();
        m10[0] = '-';
        int readUnsignedByte = this.Z.readUnsignedByte();
        m10[1] = (char) readUnsignedByte;
        if (readUnsignedByte <= 48) {
            if (readUnsignedByte != 48) {
                return _handleInvalidNumberStart(readUnsignedByte, true);
            }
            i10 = _handleLeadingZeroes();
        } else if (readUnsignedByte > 57) {
            return _handleInvalidNumberStart(readUnsignedByte, true);
        } else {
            i10 = this.Z.readUnsignedByte();
        }
        int i11 = 2;
        int i12 = 1;
        while (i10 <= 57 && i10 >= 48) {
            i12++;
            m10[i11] = (char) i10;
            i10 = this.Z.readUnsignedByte();
            i11++;
        }
        if (i10 == 46 || i10 == 101 || i10 == 69) {
            return _parseFloat(m10, i11, i10, true, i12);
        }
        this.f9065z.E(i11);
        this.f9214a0 = i10;
        if (this.f9063x.h()) {
            _verifyRootSpace();
        }
        return W1(true, i12);
    }

    /* access modifiers changed from: protected */
    public h _parsePosNumber(int i10) throws IOException {
        int i11;
        char[] m10 = this.f9065z.m();
        int i12 = 1;
        if (i10 == 48) {
            i11 = _handleLeadingZeroes();
            if (i11 > 57 || i11 < 48) {
                m10[0] = '0';
            } else {
                i12 = 0;
            }
        } else {
            m10[0] = (char) i10;
            i11 = this.Z.readUnsignedByte();
        }
        int i13 = i11;
        int i14 = i12;
        int i15 = i14;
        while (i13 <= 57 && i13 >= 48) {
            i15++;
            m10[i14] = (char) i13;
            i13 = this.Z.readUnsignedByte();
            i14++;
        }
        if (i13 == 46 || i13 == 101 || i13 == 69) {
            return _parseFloat(m10, i14, i13, false, i15);
        }
        this.f9065z.E(i14);
        if (this.f9063x.h()) {
            _verifyRootSpace();
        } else {
            this.f9214a0 = i13;
        }
        return W1(false, i15);
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x00d2, code lost:
        r11.X = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x00d4, code lost:
        if (r3 <= 0) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x00d6, code lost:
        r4 = r4 + r3;
        r13.write(r14, 0, r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:?, code lost:
        return r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:?, code lost:
        return r4;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int _readBinary(com.fasterxml.jackson.core.Base64Variant r12, java.io.OutputStream r13, byte[] r14) throws java.io.IOException {
        /*
            r11 = this;
            int r0 = r14.length
            r1 = 3
            int r0 = r0 - r1
            r2 = 0
            r3 = 0
            r4 = 0
        L_0x0006:
            java.io.DataInput r5 = r11.Z
            int r5 = r5.readUnsignedByte()
            r6 = 32
            if (r5 <= r6) goto L_0x0006
            int r6 = r12.d(r5)
            r7 = 34
            if (r6 >= 0) goto L_0x0023
            if (r5 != r7) goto L_0x001c
            goto L_0x00d2
        L_0x001c:
            int r6 = r11._decodeBase64Escape((com.fasterxml.jackson.core.Base64Variant) r12, (int) r5, (int) r2)
            if (r6 >= 0) goto L_0x0023
            goto L_0x0006
        L_0x0023:
            if (r3 <= r0) goto L_0x002a
            int r4 = r4 + r3
            r13.write(r14, r2, r3)
            r3 = 0
        L_0x002a:
            java.io.DataInput r5 = r11.Z
            int r5 = r5.readUnsignedByte()
            int r8 = r12.d(r5)
            if (r8 >= 0) goto L_0x003b
            r8 = 1
            int r8 = r11._decodeBase64Escape((com.fasterxml.jackson.core.Base64Variant) r12, (int) r5, (int) r8)
        L_0x003b:
            int r5 = r6 << 6
            r5 = r5 | r8
            java.io.DataInput r6 = r11.Z
            int r6 = r6.readUnsignedByte()
            int r8 = r12.d(r6)
            r9 = 2
            r10 = -2
            if (r8 >= 0) goto L_0x00a8
            if (r8 == r10) goto L_0x0068
            if (r6 != r7) goto L_0x0063
            int r0 = r5 >> 4
            int r1 = r3 + 1
            byte r0 = (byte) r0
            r14[r3] = r0
            boolean r0 = r12.q()
            if (r0 == 0) goto L_0x0060
            r11._handleBase64MissingPadding(r12)
        L_0x0060:
            r3 = r1
            goto L_0x00d2
        L_0x0063:
            int r6 = r11._decodeBase64Escape((com.fasterxml.jackson.core.Base64Variant) r12, (int) r6, (int) r9)
            r8 = r6
        L_0x0068:
            if (r8 != r10) goto L_0x00a8
            java.io.DataInput r6 = r11.Z
            int r6 = r6.readUnsignedByte()
            boolean r7 = r12.s(r6)
            if (r7 != 0) goto L_0x00a0
            r7 = 92
            if (r6 != r7) goto L_0x0081
            int r7 = r11._decodeBase64Escape((com.fasterxml.jackson.core.Base64Variant) r12, (int) r6, (int) r1)
            if (r7 != r10) goto L_0x0081
            goto L_0x00a0
        L_0x0081:
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            java.lang.String r14 = "expected padding character '"
            r13.append(r14)
            char r14 = r12.o()
            r13.append(r14)
            java.lang.String r14 = "'"
            r13.append(r14)
            java.lang.String r13 = r13.toString()
            java.lang.IllegalArgumentException r12 = r11.S1(r12, r6, r1, r13)
            throw r12
        L_0x00a0:
            int r5 = r5 >> 4
            int r6 = r3 + 1
            byte r5 = (byte) r5
            r14[r3] = r5
            goto L_0x0108
        L_0x00a8:
            int r5 = r5 << 6
            r5 = r5 | r8
            java.io.DataInput r6 = r11.Z
            int r6 = r6.readUnsignedByte()
            int r8 = r12.d(r6)
            if (r8 >= 0) goto L_0x00f2
            if (r8 == r10) goto L_0x00e0
            if (r6 != r7) goto L_0x00db
            int r0 = r5 >> 2
            int r1 = r3 + 1
            int r5 = r0 >> 8
            byte r5 = (byte) r5
            r14[r3] = r5
            int r3 = r1 + 1
            byte r0 = (byte) r0
            r14[r1] = r0
            boolean r0 = r12.q()
            if (r0 == 0) goto L_0x00d2
            r11._handleBase64MissingPadding(r12)
        L_0x00d2:
            r11.X = r2
            if (r3 <= 0) goto L_0x00da
            int r4 = r4 + r3
            r13.write(r14, r2, r3)
        L_0x00da:
            return r4
        L_0x00db:
            int r6 = r11._decodeBase64Escape((com.fasterxml.jackson.core.Base64Variant) r12, (int) r6, (int) r1)
            r8 = r6
        L_0x00e0:
            if (r8 != r10) goto L_0x00f2
            int r5 = r5 >> 2
            int r6 = r3 + 1
            int r7 = r5 >> 8
            byte r7 = (byte) r7
            r14[r3] = r7
            int r3 = r6 + 1
            byte r5 = (byte) r5
            r14[r6] = r5
            goto L_0x0006
        L_0x00f2:
            int r5 = r5 << 6
            r5 = r5 | r8
            int r6 = r3 + 1
            int r7 = r5 >> 16
            byte r7 = (byte) r7
            r14[r3] = r7
            int r3 = r6 + 1
            int r7 = r5 >> 8
            byte r7 = (byte) r7
            r14[r6] = r7
            int r6 = r3 + 1
            byte r5 = (byte) r5
            r14[r3] = r5
        L_0x0108:
            r3 = r6
            goto L_0x0006
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.json.UTF8DataInputJsonParser._readBinary(com.fasterxml.jackson.core.Base64Variant, java.io.OutputStream, byte[]):int");
    }

    /* access modifiers changed from: protected */
    public void _releaseBuffers() throws IOException {
        super._releaseBuffers();
        this.S.y();
    }

    /* access modifiers changed from: protected */
    public void _reportInvalidChar(int i10) throws e {
        if (i10 < 32) {
            _throwInvalidSpace(i10);
        }
        _reportInvalidInitial(i10);
    }

    /* access modifiers changed from: protected */
    public void _reportInvalidInitial(int i10) throws e {
        _reportError("Invalid UTF-8 start byte 0x" + Integer.toHexString(i10));
    }

    /* access modifiers changed from: protected */
    public void _reportInvalidToken(int i10, String str) throws IOException {
        _reportInvalidToken(i10, str, "'null', 'true', 'false' or NaN");
    }

    /* access modifiers changed from: protected */
    public void _skipString() throws IOException {
        this.X = false;
        int[] iArr = f9212f0;
        while (true) {
            int readUnsignedByte = this.Z.readUnsignedByte();
            int i10 = iArr[readUnsignedByte];
            if (i10 != 0) {
                if (readUnsignedByte != 34) {
                    if (i10 == 1) {
                        _decodeEscaped();
                    } else if (i10 == 2) {
                        _skipUtf8_2();
                    } else if (i10 == 3) {
                        _skipUtf8_3();
                    } else if (i10 == 4) {
                        _skipUtf8_4();
                    } else if (readUnsignedByte < 32) {
                        _throwUnquotedSpace(readUnsignedByte, "string value");
                    } else {
                        _reportInvalidChar(readUnsignedByte);
                    }
                } else {
                    return;
                }
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0011, code lost:
        if (r0 != 8) goto L_0x0024;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int a1() throws java.io.IOException {
        /*
            r3 = this;
            com.fasterxml.jackson.core.h r0 = r3.f9076b
            r1 = 0
            if (r0 == 0) goto L_0x0024
            int r0 = r0.id()
            r2 = 6
            if (r0 == r2) goto L_0x0014
            r2 = 7
            if (r0 == r2) goto L_0x001d
            r2 = 8
            if (r0 == r2) goto L_0x001d
            goto L_0x0024
        L_0x0014:
            boolean r0 = r3.X
            if (r0 == 0) goto L_0x001d
            r3.X = r1
            r3._finishString()
        L_0x001d:
            com.fasterxml.jackson.core.util.l r0 = r3.f9065z
            int r0 = r0.u()
            return r0
        L_0x0024:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.json.UTF8DataInputJsonParser.a1():int");
    }

    public JsonLocation b1() {
        return new JsonLocation(_getSourceReference(), -1, -1, this.f9061v, -1);
    }

    public int d1() throws IOException {
        h hVar = this.f9076b;
        if (hVar != h.VALUE_NUMBER_INT && hVar != h.VALUE_NUMBER_FLOAT) {
            return super.e1(0);
        }
        int i10 = this.E;
        if ((i10 & 1) == 0) {
            if (i10 == 0) {
                return _parseIntValue();
            }
            if ((i10 & 1) == 0) {
                K1();
            }
        }
        return this.F;
    }

    /* access modifiers changed from: protected */
    public final String d2(int[] iArr, int i10, int i11, int i12, int i13) throws IOException {
        int[] iArr2 = f9213g0;
        while (true) {
            if (iArr2[i12] != 0) {
                if (i12 == 34) {
                    break;
                }
                if (i12 != 92) {
                    _throwUnquotedSpace(i12, AppMeasurementSdk.ConditionalUserProperty.NAME);
                } else {
                    i12 = _decodeEscaped();
                }
                if (i12 > 127) {
                    int i14 = 0;
                    if (r10 >= 4) {
                        if (i10 >= iArr.length) {
                            iArr = _growArrayBy(iArr, iArr.length);
                            this.T = iArr;
                        }
                        iArr[i10] = r8;
                        i10++;
                        r8 = 0;
                        r10 = 0;
                    }
                    if (i12 < 2048) {
                        r8 = (r8 << 8) | (i12 >> 6) | 192;
                        r10++;
                    } else {
                        int i15 = (r8 << 8) | (i12 >> 12) | 224;
                        int i16 = r10 + 1;
                        if (i16 >= 4) {
                            if (i10 >= iArr.length) {
                                iArr = _growArrayBy(iArr, iArr.length);
                                this.T = iArr;
                            }
                            iArr[i10] = i15;
                            i10++;
                            i16 = 0;
                        } else {
                            i14 = i15;
                        }
                        r8 = (i14 << 8) | ((i12 >> 6) & 63) | 128;
                        r10 = i16 + 1;
                    }
                    i12 = (i12 & 63) | 128;
                }
            }
            if (r10 < 4) {
                i13 = r10 + 1;
                i11 = (r8 << 8) | i12;
            } else {
                if (i10 >= iArr.length) {
                    iArr = _growArrayBy(iArr, iArr.length);
                    this.T = iArr;
                }
                iArr[i10] = r8;
                i11 = i12;
                i10++;
                i13 = 1;
            }
            i12 = this.Z.readUnsignedByte();
        }
        if (r10 > 0) {
            if (i10 >= iArr.length) {
                iArr = _growArrayBy(iArr, iArr.length);
                this.T = iArr;
            }
            iArr[i10] = c2(r8, r10);
            i10++;
        }
        String r10 = this.S.r(iArr, i10);
        if (r10 == null) {
            return X1(iArr, i10, r10);
        }
        return r10;
    }

    public int e1(int i10) throws IOException {
        h hVar = this.f9076b;
        if (hVar != h.VALUE_NUMBER_INT && hVar != h.VALUE_NUMBER_FLOAT) {
            return super.e1(i10);
        }
        int i11 = this.E;
        if ((i11 & 1) == 0) {
            if (i11 == 0) {
                return _parseIntValue();
            }
            if ((i11 & 1) == 0) {
                K1();
            }
        }
        return this.F;
    }

    public String h1() throws IOException {
        h hVar = this.f9076b;
        if (hVar == h.VALUE_STRING) {
            if (!this.X) {
                return this.f9065z.l();
            }
            this.X = false;
            return _finishAndReturnString();
        } else if (hVar == h.FIELD_NAME) {
            return V();
        } else {
            return super.i1((String) null);
        }
    }

    public String i1(String str) throws IOException {
        h hVar = this.f9076b;
        if (hVar == h.VALUE_STRING) {
            if (!this.X) {
                return this.f9065z.l();
            }
            this.X = false;
            return _finishAndReturnString();
        } else if (hVar == h.FIELD_NAME) {
            return V();
        } else {
            return super.i1(str);
        }
    }

    public String r1() throws IOException {
        h hVar;
        this.E = 0;
        h hVar2 = this.f9076b;
        h hVar3 = h.FIELD_NAME;
        if (hVar2 == hVar3) {
            _nextAfterName();
            return null;
        }
        if (this.X) {
            _skipString();
        }
        int _skipWS = _skipWS();
        this.D = null;
        this.f9061v = this.f9058s;
        if (_skipWS == 93 || _skipWS == 125) {
            _closeScope(_skipWS);
            return null;
        }
        if (this.f9063x.o()) {
            if (_skipWS != 44) {
                _reportUnexpectedChar(_skipWS, "was expecting comma to separate " + this.f9063x.j() + " entries");
            }
            _skipWS = _skipWS();
            if (JsonParser.a.ALLOW_TRAILING_COMMA.enabledIn(this.f9037a) && (_skipWS == 93 || _skipWS == 125)) {
                _closeScope(_skipWS);
                return null;
            }
        }
        if (!this.f9063x.g()) {
            _nextTokenNotInObject(_skipWS);
            return null;
        }
        String _parseName = _parseName(_skipWS);
        this.f9063x.t(_parseName);
        this.f9076b = hVar3;
        int _skipColon = _skipColon();
        if (_skipColon == 34) {
            this.X = true;
            this.f9064y = h.VALUE_STRING;
            return _parseName;
        }
        if (_skipColon == 45) {
            hVar = _parseNegNumber();
        } else if (_skipColon == 91) {
            hVar = h.START_ARRAY;
        } else if (_skipColon == 102) {
            _matchToken(mpsrvConstants.PYRC2LFalse, 1);
            hVar = h.VALUE_FALSE;
        } else if (_skipColon == 110) {
            _matchToken("null", 1);
            hVar = h.VALUE_NULL;
        } else if (_skipColon == 116) {
            _matchToken(mpsrvConstants.PYRC2LTrue, 1);
            hVar = h.VALUE_TRUE;
        } else if (_skipColon != 123) {
            switch (_skipColon) {
                case 48:
                case 49:
                case 50:
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                    hVar = _parsePosNumber(_skipColon);
                    break;
                default:
                    hVar = _handleUnexpectedValue(_skipColon);
                    break;
            }
        } else {
            hVar = h.START_OBJECT;
        }
        this.f9064y = hVar;
        return _parseName;
    }

    public String s1() throws IOException {
        if (this.f9076b == h.FIELD_NAME) {
            this.B = false;
            h hVar = this.f9064y;
            this.f9064y = null;
            this.f9076b = hVar;
            if (hVar != h.VALUE_STRING) {
                if (hVar == h.START_ARRAY) {
                    this.f9063x = this.f9063x.l(this.f9061v, this.f9062w);
                } else if (hVar == h.START_OBJECT) {
                    this.f9063x = this.f9063x.m(this.f9061v, this.f9062w);
                }
                return null;
            } else if (!this.X) {
                return this.f9065z.l();
            } else {
                this.X = false;
                return _finishAndReturnString();
            }
        } else if (t1() == h.VALUE_STRING) {
            return X0();
        } else {
            return null;
        }
    }

    public h t1() throws IOException {
        h hVar;
        if (this.f9054o) {
            return null;
        }
        h hVar2 = this.f9076b;
        h hVar3 = h.FIELD_NAME;
        if (hVar2 == hVar3) {
            return _nextAfterName();
        }
        this.E = 0;
        if (this.X) {
            _skipString();
        }
        int _skipWSOrEnd = _skipWSOrEnd();
        if (_skipWSOrEnd < 0) {
            close();
            this.f9076b = null;
            return null;
        }
        this.D = null;
        this.f9061v = this.f9058s;
        if (_skipWSOrEnd == 93 || _skipWSOrEnd == 125) {
            _closeScope(_skipWSOrEnd);
            return this.f9076b;
        }
        if (this.f9063x.o()) {
            if (_skipWSOrEnd != 44) {
                _reportUnexpectedChar(_skipWSOrEnd, "was expecting comma to separate " + this.f9063x.j() + " entries");
            }
            _skipWSOrEnd = _skipWS();
            if (JsonParser.a.ALLOW_TRAILING_COMMA.enabledIn(this.f9037a) && (_skipWSOrEnd == 93 || _skipWSOrEnd == 125)) {
                _closeScope(_skipWSOrEnd);
                return this.f9076b;
            }
        }
        if (!this.f9063x.g()) {
            return _nextTokenNotInObject(_skipWSOrEnd);
        }
        this.f9063x.t(_parseName(_skipWSOrEnd));
        this.f9076b = hVar3;
        int _skipColon = _skipColon();
        if (_skipColon == 34) {
            this.X = true;
            this.f9064y = h.VALUE_STRING;
            return this.f9076b;
        }
        if (_skipColon == 45) {
            hVar = _parseNegNumber();
        } else if (_skipColon == 91) {
            hVar = h.START_ARRAY;
        } else if (_skipColon == 102) {
            _matchToken(mpsrvConstants.PYRC2LFalse, 1);
            hVar = h.VALUE_FALSE;
        } else if (_skipColon == 110) {
            _matchToken("null", 1);
            hVar = h.VALUE_NULL;
        } else if (_skipColon == 116) {
            _matchToken(mpsrvConstants.PYRC2LTrue, 1);
            hVar = h.VALUE_TRUE;
        } else if (_skipColon != 123) {
            switch (_skipColon) {
                case 48:
                case 49:
                case 50:
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                    hVar = _parsePosNumber(_skipColon);
                    break;
                default:
                    hVar = _handleUnexpectedValue(_skipColon);
                    break;
            }
        } else {
            hVar = h.START_OBJECT;
        }
        this.f9064y = hVar;
        return this.f9076b;
    }

    public int x1(Base64Variant base64Variant, OutputStream outputStream) throws IOException {
        if (!this.X || this.f9076b != h.VALUE_STRING) {
            byte[] A = A(base64Variant);
            outputStream.write(A);
            return A.length;
        }
        byte[] a10 = this.f9053n.a();
        try {
            return _readBinary(base64Variant, outputStream, a10);
        } finally {
            this.f9053n.l(a10);
        }
    }

    /* access modifiers changed from: protected */
    public void _reportInvalidToken(int i10, String str, String str2) throws IOException {
        StringBuilder sb2 = new StringBuilder(str);
        while (true) {
            char _decodeCharForError = (char) _decodeCharForError(i10);
            if (!Character.isJavaIdentifierPart(_decodeCharForError)) {
                _reportError("Unrecognized token '" + sb2.toString() + "': was expecting " + str2);
                return;
            }
            sb2.append(_decodeCharForError);
            i10 = this.Z.readUnsignedByte();
        }
    }
}
