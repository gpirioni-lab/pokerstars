package com.fasterxml.jackson.core.json;

import com.fasterxml.jackson.core.Base64Variant;
import com.fasterxml.jackson.core.JsonLocation;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.base.ParserBase;
import com.fasterxml.jackson.core.base.ParserMinimalBase;
import com.fasterxml.jackson.core.e;
import com.fasterxml.jackson.core.h;
import com.fasterxml.jackson.core.i;
import com.fasterxml.jackson.core.io.IOContext;
import com.fasterxml.jackson.core.io.a;
import com.fasterxml.jackson.core.k;
import com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer;
import com.fasterxml.jackson.core.util.ByteArrayBuilder;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.common.primitives.UnsignedBytes;
import com.pokerstars.mpsrv.mpsrvConstants;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import net.sf.scuba.smartcards.ISO7816;

public class UTF8StreamJsonParser extends ParserBase {

    /* renamed from: j0  reason: collision with root package name */
    private static final int[] f9228j0 = a.i();

    /* renamed from: k0  reason: collision with root package name */
    protected static final int[] f9229k0 = a.g();

    /* renamed from: l0  reason: collision with root package name */
    protected static final int f9230l0 = JsonParser.a.ALLOW_TRAILING_COMMA.getMask();
    protected i R;
    protected final ByteQuadsCanonicalizer S;
    protected int[] T = new int[16];
    protected boolean X;
    private int Y;
    protected int Z;

    /* renamed from: a0  reason: collision with root package name */
    protected int f9231a0;

    /* renamed from: f0  reason: collision with root package name */
    protected int f9232f0;

    /* renamed from: g0  reason: collision with root package name */
    protected InputStream f9233g0;

    /* renamed from: h0  reason: collision with root package name */
    protected byte[] f9234h0;

    /* renamed from: i0  reason: collision with root package name */
    protected boolean f9235i0;

    public UTF8StreamJsonParser(IOContext iOContext, int i10, InputStream inputStream, i iVar, ByteQuadsCanonicalizer byteQuadsCanonicalizer, byte[] bArr, int i11, int i12, boolean z10) {
        super(iOContext, i10);
        this.f9233g0 = inputStream;
        this.R = iVar;
        this.S = byteQuadsCanonicalizer;
        this.f9234h0 = bArr;
        this.f9055p = i11;
        this.f9056q = i12;
        this.f9059t = i11;
        this.f9057r = (long) (-i11);
        this.f9235i0 = z10;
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
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.json.UTF8StreamJsonParser.X1(int[], int, int):java.lang.String");
    }

    private final String Y1(int i10, int i11) throws e {
        int _padLastQuad = _padLastQuad(i10, i11);
        String o10 = this.S.o(_padLastQuad);
        if (o10 != null) {
            return o10;
        }
        int[] iArr = this.T;
        iArr[0] = _padLastQuad;
        return X1(iArr, 1, i11);
    }

    private final String Z1(int i10, int i11, int i12) throws e {
        int _padLastQuad = _padLastQuad(i11, i12);
        String p10 = this.S.p(i10, _padLastQuad);
        if (p10 != null) {
            return p10;
        }
        int[] iArr = this.T;
        iArr[0] = i10;
        iArr[1] = _padLastQuad;
        return X1(iArr, 2, i12);
    }

    private final void _checkMatchEnd(String str, int i10, int i11) throws IOException {
        if (Character.isJavaIdentifierPart((char) _decodeCharForError(i11))) {
            _reportInvalidToken(str.substring(0, i10));
        }
    }

    private final void _closeArrayScope() throws e {
        _updateLocation();
        if (!this.f9063x.f()) {
            _reportMismatchedEndMarker(93, '}');
        }
        this.f9063x = this.f9063x.k();
    }

    private final void _closeObjectScope() throws e {
        _updateLocation();
        if (!this.f9063x.g()) {
            _reportMismatchedEndMarker(125, ']');
        }
        this.f9063x = this.f9063x.k();
    }

    private final h _closeScope(int i10) throws e {
        if (i10 == 125) {
            _closeObjectScope();
            h hVar = h.END_OBJECT;
            this.f9076b = hVar;
            return hVar;
        }
        _closeArrayScope();
        h hVar2 = h.END_ARRAY;
        this.f9076b = hVar2;
        return hVar2;
    }

    private final int _decodeUtf8_2(int i10) throws IOException {
        if (this.f9055p >= this.f9056q) {
            _loadMoreGuaranteed();
        }
        byte[] bArr = this.f9234h0;
        int i11 = this.f9055p;
        int i12 = i11 + 1;
        this.f9055p = i12;
        byte b10 = bArr[i11];
        if ((b10 & ISO7816.INS_GET_RESPONSE) != 128) {
            _reportInvalidOther(b10 & UnsignedBytes.MAX_VALUE, i12);
        }
        return ((i10 & 31) << 6) | (b10 & 63);
    }

    private final int _decodeUtf8_3(int i10) throws IOException {
        if (this.f9055p >= this.f9056q) {
            _loadMoreGuaranteed();
        }
        int i11 = i10 & 15;
        byte[] bArr = this.f9234h0;
        int i12 = this.f9055p;
        int i13 = i12 + 1;
        this.f9055p = i13;
        byte b10 = bArr[i12];
        if ((b10 & ISO7816.INS_GET_RESPONSE) != 128) {
            _reportInvalidOther(b10 & UnsignedBytes.MAX_VALUE, i13);
        }
        byte b11 = (i11 << 6) | (b10 & 63);
        if (this.f9055p >= this.f9056q) {
            _loadMoreGuaranteed();
        }
        byte[] bArr2 = this.f9234h0;
        int i14 = this.f9055p;
        int i15 = i14 + 1;
        this.f9055p = i15;
        byte b12 = bArr2[i14];
        if ((b12 & ISO7816.INS_GET_RESPONSE) != 128) {
            _reportInvalidOther(b12 & UnsignedBytes.MAX_VALUE, i15);
        }
        return (b11 << 6) | (b12 & 63);
    }

    private final int _decodeUtf8_3fast(int i10) throws IOException {
        int i11 = i10 & 15;
        byte[] bArr = this.f9234h0;
        int i12 = this.f9055p;
        int i13 = i12 + 1;
        this.f9055p = i13;
        byte b10 = bArr[i12];
        if ((b10 & ISO7816.INS_GET_RESPONSE) != 128) {
            _reportInvalidOther(b10 & UnsignedBytes.MAX_VALUE, i13);
        }
        byte b11 = (i11 << 6) | (b10 & 63);
        byte[] bArr2 = this.f9234h0;
        int i14 = this.f9055p;
        int i15 = i14 + 1;
        this.f9055p = i15;
        byte b12 = bArr2[i14];
        if ((b12 & ISO7816.INS_GET_RESPONSE) != 128) {
            _reportInvalidOther(b12 & UnsignedBytes.MAX_VALUE, i15);
        }
        return (b11 << 6) | (b12 & 63);
    }

    private final int _decodeUtf8_4(int i10) throws IOException {
        if (this.f9055p >= this.f9056q) {
            _loadMoreGuaranteed();
        }
        byte[] bArr = this.f9234h0;
        int i11 = this.f9055p;
        int i12 = i11 + 1;
        this.f9055p = i12;
        byte b10 = bArr[i11];
        if ((b10 & ISO7816.INS_GET_RESPONSE) != 128) {
            _reportInvalidOther(b10 & UnsignedBytes.MAX_VALUE, i12);
        }
        byte b11 = ((i10 & 7) << 6) | (b10 & 63);
        if (this.f9055p >= this.f9056q) {
            _loadMoreGuaranteed();
        }
        byte[] bArr2 = this.f9234h0;
        int i13 = this.f9055p;
        int i14 = i13 + 1;
        this.f9055p = i14;
        byte b12 = bArr2[i13];
        if ((b12 & ISO7816.INS_GET_RESPONSE) != 128) {
            _reportInvalidOther(b12 & UnsignedBytes.MAX_VALUE, i14);
        }
        byte b13 = (b11 << 6) | (b12 & 63);
        if (this.f9055p >= this.f9056q) {
            _loadMoreGuaranteed();
        }
        byte[] bArr3 = this.f9234h0;
        int i15 = this.f9055p;
        int i16 = i15 + 1;
        this.f9055p = i16;
        byte b14 = bArr3[i15];
        if ((b14 & ISO7816.INS_GET_RESPONSE) != 128) {
            _reportInvalidOther(b14 & UnsignedBytes.MAX_VALUE, i16);
        }
        return ((b13 << 6) | (b14 & 63)) - 65536;
    }

    private final void _finishString2(char[] cArr, int i10) throws IOException {
        int[] iArr = f9228j0;
        byte[] bArr = this.f9234h0;
        while (true) {
            int i11 = this.f9055p;
            if (i11 >= this.f9056q) {
                _loadMoreGuaranteed();
                i11 = this.f9055p;
            }
            int i12 = 0;
            if (i10 >= cArr.length) {
                cArr = this.f9065z.p();
                i10 = 0;
            }
            int min = Math.min(this.f9056q, (cArr.length - i10) + i11);
            while (true) {
                if (i11 >= min) {
                    this.f9055p = i11;
                    break;
                }
                int i13 = i11 + 1;
                int i14 = bArr[i11] & UnsignedBytes.MAX_VALUE;
                int i15 = iArr[i14];
                if (i15 != 0) {
                    this.f9055p = i13;
                    if (i14 == 34) {
                        this.f9065z.E(i10);
                        return;
                    }
                    if (i15 == 1) {
                        i14 = _decodeEscaped();
                    } else if (i15 == 2) {
                        i14 = _decodeUtf8_2(i14);
                    } else if (i15 == 3) {
                        i14 = this.f9056q - i13 >= 2 ? _decodeUtf8_3fast(i14) : _decodeUtf8_3(i14);
                    } else if (i15 == 4) {
                        int _decodeUtf8_4 = _decodeUtf8_4(i14);
                        int i16 = i10 + 1;
                        cArr[i10] = (char) (55296 | (_decodeUtf8_4 >> 10));
                        if (i16 >= cArr.length) {
                            cArr = this.f9065z.p();
                            i10 = 0;
                        } else {
                            i10 = i16;
                        }
                        i14 = (_decodeUtf8_4 & 1023) | 56320;
                    } else if (i14 < 32) {
                        _throwUnquotedSpace(i14, "string value");
                    } else {
                        _reportInvalidChar(i14);
                    }
                    if (i10 >= cArr.length) {
                        cArr = this.f9065z.p();
                    } else {
                        i12 = i10;
                    }
                    i10 = i12 + 1;
                    cArr[i12] = (char) i14;
                } else {
                    cArr[i10] = (char) i14;
                    i11 = i13;
                    i10++;
                }
            }
        }
    }

    private final boolean _isNextTokenNameMaybe(int i10, k kVar) throws IOException {
        h hVar;
        String _parseName = _parseName(i10);
        this.f9063x.t(_parseName);
        boolean equals = _parseName.equals(kVar.getValue());
        this.f9076b = h.FIELD_NAME;
        int _skipColon = _skipColon();
        _updateLocation();
        if (_skipColon == 34) {
            this.X = true;
            this.f9064y = h.VALUE_STRING;
            return equals;
        }
        if (_skipColon == 45) {
            hVar = _parseNegNumber();
        } else if (_skipColon == 91) {
            hVar = h.START_ARRAY;
        } else if (_skipColon == 102) {
            _matchFalse();
            hVar = h.VALUE_FALSE;
        } else if (_skipColon == 110) {
            _matchNull();
            hVar = h.VALUE_NULL;
        } else if (_skipColon == 116) {
            _matchTrue();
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
        return equals;
    }

    private final void _isNextTokenNameYes(int i10) throws IOException {
        this.f9076b = h.FIELD_NAME;
        _updateLocation();
        if (i10 == 34) {
            this.X = true;
            this.f9064y = h.VALUE_STRING;
        } else if (i10 == 45) {
            this.f9064y = _parseNegNumber();
        } else if (i10 == 91) {
            this.f9064y = h.START_ARRAY;
        } else if (i10 == 102) {
            _matchFalse();
            this.f9064y = h.VALUE_FALSE;
        } else if (i10 == 110) {
            _matchNull();
            this.f9064y = h.VALUE_NULL;
        } else if (i10 == 116) {
            _matchTrue();
            this.f9064y = h.VALUE_TRUE;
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
                    this.f9064y = _parsePosNumber(i10);
                    return;
                default:
                    this.f9064y = _handleUnexpectedValue(i10);
                    return;
            }
        } else {
            this.f9064y = h.START_OBJECT;
        }
    }

    private final void _matchToken2(String str, int i10) throws IOException {
        int i11;
        byte b10;
        int length = str.length();
        do {
            if ((this.f9055p >= this.f9056q && !_loadMore()) || this.f9234h0[this.f9055p] != str.charAt(i10)) {
                _reportInvalidToken(str.substring(0, i10));
            }
            i11 = this.f9055p + 1;
            this.f9055p = i11;
            i10++;
        } while (i10 < length);
        if ((i11 < this.f9056q || _loadMore()) && (b10 = this.f9234h0[this.f9055p] & UnsignedBytes.MAX_VALUE) >= 48 && b10 != 93 && b10 != 125) {
            _checkMatchEnd(str, i10, b10);
        }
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
            _matchFalse();
            h hVar3 = h.VALUE_FALSE;
            this.f9076b = hVar3;
            return hVar3;
        } else if (i10 == 110) {
            _matchNull();
            h hVar4 = h.VALUE_NULL;
            this.f9076b = hVar4;
            return hVar4;
        } else if (i10 == 116) {
            _matchTrue();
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

    private static final int _padLastQuad(int i10, int i11) {
        return i11 == 4 ? i10 : i10 | (-1 << (i11 << 3));
    }

    private final h _parseFloat(char[] cArr, int i10, int i11, boolean z10, int i12) throws IOException {
        boolean z11;
        int i13;
        int i14 = 0;
        if (i11 == 46) {
            if (i10 >= cArr.length) {
                cArr = this.f9065z.p();
                i10 = 0;
            }
            cArr[i10] = (char) i11;
            i10++;
            i13 = 0;
            while (true) {
                if (this.f9055p >= this.f9056q && !_loadMore()) {
                    z11 = true;
                    break;
                }
                byte[] bArr = this.f9234h0;
                int i15 = this.f9055p;
                this.f9055p = i15 + 1;
                i11 = bArr[i15] & UnsignedBytes.MAX_VALUE;
                if (i11 < 48 || i11 > 57) {
                    z11 = false;
                } else {
                    i13++;
                    if (i10 >= cArr.length) {
                        cArr = this.f9065z.p();
                        i10 = 0;
                    }
                    cArr[i10] = (char) i11;
                    i10++;
                }
            }
            z11 = false;
            if (i13 == 0) {
                G1(i11, "Decimal point not followed by a digit");
            }
        } else {
            i13 = 0;
            z11 = false;
        }
        if (r12 == 101 || r12 == 69) {
            if (i10 >= cArr.length) {
                cArr = this.f9065z.p();
                i10 = 0;
            }
            int i16 = i10 + 1;
            cArr[i10] = (char) r12;
            if (this.f9055p >= this.f9056q) {
                _loadMoreGuaranteed();
            }
            byte[] bArr2 = this.f9234h0;
            int i17 = this.f9055p;
            this.f9055p = i17 + 1;
            byte b10 = bArr2[i17] & UnsignedBytes.MAX_VALUE;
            if (b10 == 45 || b10 == 43) {
                if (i16 >= cArr.length) {
                    cArr = this.f9065z.p();
                    i16 = 0;
                }
                int i18 = i16 + 1;
                cArr[i16] = (char) b10;
                if (this.f9055p >= this.f9056q) {
                    _loadMoreGuaranteed();
                }
                byte[] bArr3 = this.f9234h0;
                int i19 = this.f9055p;
                this.f9055p = i19 + 1;
                b10 = bArr3[i19] & UnsignedBytes.MAX_VALUE;
                i16 = i18;
            }
            r12 = b10;
            int i20 = 0;
            while (true) {
                if (r12 >= 48 && r12 <= 57) {
                    i20++;
                    if (i16 >= cArr.length) {
                        cArr = this.f9065z.p();
                        i16 = 0;
                    }
                    int i21 = i16 + 1;
                    cArr[i16] = (char) r12;
                    if (this.f9055p >= this.f9056q && !_loadMore()) {
                        i14 = i20;
                        r11 = i21;
                        z11 = true;
                        break;
                    }
                    byte[] bArr4 = this.f9234h0;
                    int i22 = this.f9055p;
                    this.f9055p = i22 + 1;
                    r12 = bArr4[i22] & UnsignedBytes.MAX_VALUE;
                    i16 = i21;
                } else {
                    i14 = i20;
                    r11 = i16;
                }
            }
            i14 = i20;
            r11 = i16;
            if (i14 == 0) {
                G1(r12, "Exponent indicator not followed by a digit");
            }
        }
        if (!z11) {
            this.f9055p--;
            if (this.f9063x.h()) {
                _verifyRootSpace(r12);
            }
        }
        this.f9065z.E(i10);
        return V1(z10, i12, i13, i14);
    }

    private final h _parseNumber2(char[] cArr, int i10, boolean z10, int i11) throws IOException {
        int i12;
        byte b10;
        char[] cArr2 = cArr;
        int i13 = i10;
        int i14 = i11;
        while (true) {
            if (this.f9055p < this.f9056q || _loadMore()) {
                byte[] bArr = this.f9234h0;
                int i15 = this.f9055p;
                i12 = i15 + 1;
                this.f9055p = i12;
                b10 = bArr[i15] & UnsignedBytes.MAX_VALUE;
                if (b10 <= 57 && b10 >= 48) {
                    if (i13 >= cArr2.length) {
                        i13 = 0;
                        cArr2 = this.f9065z.p();
                    }
                    cArr2[i13] = (char) b10;
                    i14++;
                    i13++;
                }
            } else {
                this.f9065z.E(i13);
                return W1(z10, i14);
            }
        }
        if (b10 == 46 || b10 == 101 || b10 == 69) {
            return _parseFloat(cArr2, i13, b10, z10, i14);
        }
        this.f9055p = i12 - 1;
        this.f9065z.E(i13);
        if (this.f9063x.h()) {
            byte[] bArr2 = this.f9234h0;
            int i16 = this.f9055p;
            this.f9055p = i16 + 1;
            _verifyRootSpace(bArr2[i16] & UnsignedBytes.MAX_VALUE);
        }
        return W1(z10, i14);
    }

    private final void _skipCComment() throws IOException {
        int[] f10 = a.f();
        while (true) {
            if (this.f9055p >= this.f9056q && !_loadMore()) {
                break;
            }
            byte[] bArr = this.f9234h0;
            int i10 = this.f9055p;
            int i11 = i10 + 1;
            this.f9055p = i11;
            byte b10 = bArr[i10] & UnsignedBytes.MAX_VALUE;
            int i12 = f10[b10];
            if (i12 != 0) {
                if (i12 == 2) {
                    _skipUtf8_2();
                } else if (i12 == 3) {
                    _skipUtf8_3();
                } else if (i12 == 4) {
                    _skipUtf8_4(b10);
                } else if (i12 == 10) {
                    this.f9058s++;
                    this.f9059t = i11;
                } else if (i12 != 13) {
                    if (i12 == 42) {
                        if (i11 >= this.f9056q && !_loadMore()) {
                            break;
                        }
                        byte[] bArr2 = this.f9234h0;
                        int i13 = this.f9055p;
                        if (bArr2[i13] == 47) {
                            this.f9055p = i13 + 1;
                            return;
                        }
                    } else {
                        _reportInvalidChar(b10);
                    }
                } else {
                    _skipCR();
                }
            }
        }
        _reportInvalidEOF(" in a comment", (h) null);
    }

    private final int _skipColon() throws IOException {
        int i10 = this.f9055p;
        if (i10 + 4 >= this.f9056q) {
            return _skipColon2(false);
        }
        byte[] bArr = this.f9234h0;
        byte b10 = bArr[i10];
        if (b10 == 58) {
            int i11 = i10 + 1;
            this.f9055p = i11;
            byte b11 = bArr[i11];
            if (b11 <= 32) {
                if (b11 == 32 || b11 == 9) {
                    int i12 = i11 + 1;
                    this.f9055p = i12;
                    byte b12 = bArr[i12];
                    if (b12 > 32) {
                        if (b12 == 47 || b12 == 35) {
                            return _skipColon2(true);
                        }
                        this.f9055p = i12 + 1;
                        return b12;
                    }
                }
                return _skipColon2(true);
            } else if (b11 == 47 || b11 == 35) {
                return _skipColon2(true);
            } else {
                this.f9055p = i11 + 1;
                return b11;
            }
        } else {
            if (b10 == 32 || b10 == 9) {
                int i13 = i10 + 1;
                this.f9055p = i13;
                b10 = bArr[i13];
            }
            if (b10 != 58) {
                return _skipColon2(false);
            }
            int i14 = this.f9055p + 1;
            this.f9055p = i14;
            byte b13 = bArr[i14];
            if (b13 <= 32) {
                if (b13 == 32 || b13 == 9) {
                    int i15 = i14 + 1;
                    this.f9055p = i15;
                    byte b14 = bArr[i15];
                    if (b14 > 32) {
                        if (b14 == 47 || b14 == 35) {
                            return _skipColon2(true);
                        }
                        this.f9055p = i15 + 1;
                        return b14;
                    }
                }
                return _skipColon2(true);
            } else if (b13 == 47 || b13 == 35) {
                return _skipColon2(true);
            } else {
                this.f9055p = i14 + 1;
                return b13;
            }
        }
    }

    private final int _skipColon2(boolean z10) throws IOException {
        while (true) {
            if (this.f9055p < this.f9056q || _loadMore()) {
                byte[] bArr = this.f9234h0;
                int i10 = this.f9055p;
                int i11 = i10 + 1;
                this.f9055p = i11;
                byte b10 = bArr[i10] & UnsignedBytes.MAX_VALUE;
                if (b10 > 32) {
                    if (b10 == 47) {
                        _skipComment();
                    } else if (b10 != 35 || !_skipYAMLComment()) {
                        if (z10) {
                            return b10;
                        }
                        if (b10 != 58) {
                            _reportUnexpectedChar(b10, "was expecting a colon to separate field name and value");
                        }
                        z10 = true;
                    }
                } else if (b10 != 32) {
                    if (b10 == 10) {
                        this.f9058s++;
                        this.f9059t = i11;
                    } else if (b10 == 13) {
                        _skipCR();
                    } else if (b10 != 9) {
                        _throwInvalidSpace(b10);
                    }
                }
            } else {
                _reportInvalidEOF(" within/between " + this.f9063x.j() + " entries", (h) null);
                return -1;
            }
        }
    }

    private final int _skipColonFast(int i10) throws IOException {
        byte[] bArr = this.f9234h0;
        int i11 = i10 + 1;
        byte b10 = bArr[i10];
        if (b10 == 58) {
            int i12 = i11 + 1;
            byte b11 = bArr[i11];
            if (b11 > 32) {
                if (!(b11 == 47 || b11 == 35)) {
                    this.f9055p = i12;
                    return b11;
                }
            } else if (b11 == 32 || b11 == 9) {
                int i13 = i12 + 1;
                byte b12 = bArr[i12];
                if (b12 <= 32 || b12 == 47 || b12 == 35) {
                    i12 = i13;
                } else {
                    this.f9055p = i13;
                    return b12;
                }
            }
            this.f9055p = i12 - 1;
            return _skipColon2(true);
        }
        if (b10 == 32 || b10 == 9) {
            byte b13 = bArr[i11];
            i11++;
            b10 = b13;
        }
        if (b10 == 58) {
            int i14 = i11 + 1;
            byte b14 = bArr[i11];
            if (b14 > 32) {
                if (!(b14 == 47 || b14 == 35)) {
                    this.f9055p = i14;
                    return b14;
                }
            } else if (b14 == 32 || b14 == 9) {
                int i15 = i14 + 1;
                byte b15 = bArr[i14];
                if (b15 <= 32 || b15 == 47 || b15 == 35) {
                    i14 = i15;
                } else {
                    this.f9055p = i15;
                    return b15;
                }
            }
            this.f9055p = i14 - 1;
            return _skipColon2(true);
        }
        this.f9055p = i11 - 1;
        return _skipColon2(false);
    }

    private final void _skipComment() throws IOException {
        if (!n1(JsonParser.a.ALLOW_COMMENTS)) {
            _reportUnexpectedChar(47, "maybe a (non-standard) comment? (not recognized as one since Feature 'ALLOW_COMMENTS' not enabled for parser)");
        }
        if (this.f9055p >= this.f9056q && !_loadMore()) {
            _reportInvalidEOF(" in a comment", (h) null);
        }
        byte[] bArr = this.f9234h0;
        int i10 = this.f9055p;
        this.f9055p = i10 + 1;
        byte b10 = bArr[i10] & UnsignedBytes.MAX_VALUE;
        if (b10 == 47) {
            _skipLine();
        } else if (b10 == 42) {
            _skipCComment();
        } else {
            _reportUnexpectedChar(b10, "was expecting either '*' or '/' for a comment");
        }
    }

    private final void _skipLine() throws IOException {
        int[] f10 = a.f();
        while (true) {
            if (this.f9055p < this.f9056q || _loadMore()) {
                byte[] bArr = this.f9234h0;
                int i10 = this.f9055p;
                int i11 = i10 + 1;
                this.f9055p = i11;
                byte b10 = bArr[i10] & UnsignedBytes.MAX_VALUE;
                int i12 = f10[b10];
                if (i12 != 0) {
                    if (i12 == 2) {
                        _skipUtf8_2();
                    } else if (i12 == 3) {
                        _skipUtf8_3();
                    } else if (i12 == 4) {
                        _skipUtf8_4(b10);
                    } else if (i12 == 10) {
                        this.f9058s++;
                        this.f9059t = i11;
                        return;
                    } else if (i12 == 13) {
                        _skipCR();
                        return;
                    } else if (i12 != 42 && i12 < 0) {
                        _reportInvalidChar(b10);
                    }
                }
            } else {
                return;
            }
        }
    }

    private final void _skipUtf8_2() throws IOException {
        if (this.f9055p >= this.f9056q) {
            _loadMoreGuaranteed();
        }
        byte[] bArr = this.f9234h0;
        int i10 = this.f9055p;
        int i11 = i10 + 1;
        this.f9055p = i11;
        byte b10 = bArr[i10];
        if ((b10 & ISO7816.INS_GET_RESPONSE) != 128) {
            _reportInvalidOther(b10 & UnsignedBytes.MAX_VALUE, i11);
        }
    }

    private final void _skipUtf8_3() throws IOException {
        if (this.f9055p >= this.f9056q) {
            _loadMoreGuaranteed();
        }
        byte[] bArr = this.f9234h0;
        int i10 = this.f9055p;
        int i11 = i10 + 1;
        this.f9055p = i11;
        byte b10 = bArr[i10];
        if ((b10 & ISO7816.INS_GET_RESPONSE) != 128) {
            _reportInvalidOther(b10 & UnsignedBytes.MAX_VALUE, i11);
        }
        if (this.f9055p >= this.f9056q) {
            _loadMoreGuaranteed();
        }
        byte[] bArr2 = this.f9234h0;
        int i12 = this.f9055p;
        int i13 = i12 + 1;
        this.f9055p = i13;
        byte b11 = bArr2[i12];
        if ((b11 & ISO7816.INS_GET_RESPONSE) != 128) {
            _reportInvalidOther(b11 & UnsignedBytes.MAX_VALUE, i13);
        }
    }

    private final void _skipUtf8_4(int i10) throws IOException {
        if (this.f9055p >= this.f9056q) {
            _loadMoreGuaranteed();
        }
        byte[] bArr = this.f9234h0;
        int i11 = this.f9055p;
        int i12 = i11 + 1;
        this.f9055p = i12;
        byte b10 = bArr[i11];
        if ((b10 & ISO7816.INS_GET_RESPONSE) != 128) {
            _reportInvalidOther(b10 & UnsignedBytes.MAX_VALUE, i12);
        }
        if (this.f9055p >= this.f9056q) {
            _loadMoreGuaranteed();
        }
        byte[] bArr2 = this.f9234h0;
        int i13 = this.f9055p;
        int i14 = i13 + 1;
        this.f9055p = i14;
        byte b11 = bArr2[i13];
        if ((b11 & ISO7816.INS_GET_RESPONSE) != 128) {
            _reportInvalidOther(b11 & UnsignedBytes.MAX_VALUE, i14);
        }
        if (this.f9055p >= this.f9056q) {
            _loadMoreGuaranteed();
        }
        byte[] bArr3 = this.f9234h0;
        int i15 = this.f9055p;
        int i16 = i15 + 1;
        this.f9055p = i16;
        byte b12 = bArr3[i15];
        if ((b12 & ISO7816.INS_GET_RESPONSE) != 128) {
            _reportInvalidOther(b12 & UnsignedBytes.MAX_VALUE, i16);
        }
    }

    private final int _skipWS() throws IOException {
        while (true) {
            int i10 = this.f9055p;
            if (i10 >= this.f9056q) {
                return _skipWS2();
            }
            byte[] bArr = this.f9234h0;
            int i11 = i10 + 1;
            this.f9055p = i11;
            byte b10 = bArr[i10] & UnsignedBytes.MAX_VALUE;
            if (b10 > 32) {
                if (b10 != 47 && b10 != 35) {
                    return b10;
                }
                this.f9055p = i11 - 1;
                return _skipWS2();
            } else if (b10 != 32) {
                if (b10 == 10) {
                    this.f9058s++;
                    this.f9059t = i11;
                } else if (b10 == 13) {
                    _skipCR();
                } else if (b10 != 9) {
                    _throwInvalidSpace(b10);
                }
            }
        }
    }

    private final int _skipWS2() throws IOException {
        byte b10;
        while (true) {
            if (this.f9055p < this.f9056q || _loadMore()) {
                byte[] bArr = this.f9234h0;
                int i10 = this.f9055p;
                int i11 = i10 + 1;
                this.f9055p = i11;
                b10 = bArr[i10] & UnsignedBytes.MAX_VALUE;
                if (b10 > 32) {
                    if (b10 == 47) {
                        _skipComment();
                    } else if (b10 != 35 || !_skipYAMLComment()) {
                        return b10;
                    }
                } else if (b10 != 32) {
                    if (b10 == 10) {
                        this.f9058s++;
                        this.f9059t = i11;
                    } else if (b10 == 13) {
                        _skipCR();
                    } else if (b10 != 9) {
                        _throwInvalidSpace(b10);
                    }
                }
            } else {
                throw _constructError("Unexpected end-of-input within/between " + this.f9063x.j() + " entries");
            }
        }
        return b10;
    }

    private final int _skipWSOrEnd() throws IOException {
        if (this.f9055p >= this.f9056q && !_loadMore()) {
            return _eofAsNextChar();
        }
        byte[] bArr = this.f9234h0;
        int i10 = this.f9055p;
        int i11 = i10 + 1;
        this.f9055p = i11;
        byte b10 = bArr[i10] & UnsignedBytes.MAX_VALUE;
        if (b10 <= 32) {
            if (b10 != 32) {
                if (b10 == 10) {
                    this.f9058s++;
                    this.f9059t = i11;
                } else if (b10 == 13) {
                    _skipCR();
                } else if (b10 != 9) {
                    _throwInvalidSpace(b10);
                }
            }
            while (true) {
                int i12 = this.f9055p;
                if (i12 >= this.f9056q) {
                    return _skipWSOrEnd2();
                }
                byte[] bArr2 = this.f9234h0;
                int i13 = i12 + 1;
                this.f9055p = i13;
                byte b11 = bArr2[i12] & UnsignedBytes.MAX_VALUE;
                if (b11 > 32) {
                    if (b11 != 47 && b11 != 35) {
                        return b11;
                    }
                    this.f9055p = i13 - 1;
                    return _skipWSOrEnd2();
                } else if (b11 != 32) {
                    if (b11 == 10) {
                        this.f9058s++;
                        this.f9059t = i13;
                    } else if (b11 == 13) {
                        _skipCR();
                    } else if (b11 != 9) {
                        _throwInvalidSpace(b11);
                    }
                }
            }
        } else if (b10 != 47 && b10 != 35) {
            return b10;
        } else {
            this.f9055p = i11 - 1;
            return _skipWSOrEnd2();
        }
    }

    private final int _skipWSOrEnd2() throws IOException {
        byte b10;
        while (true) {
            if (this.f9055p >= this.f9056q && !_loadMore()) {
                return _eofAsNextChar();
            }
            byte[] bArr = this.f9234h0;
            int i10 = this.f9055p;
            int i11 = i10 + 1;
            this.f9055p = i11;
            b10 = bArr[i10] & UnsignedBytes.MAX_VALUE;
            if (b10 > 32) {
                if (b10 == 47) {
                    _skipComment();
                } else if (b10 != 35 || !_skipYAMLComment()) {
                    return b10;
                }
            } else if (b10 != 32) {
                if (b10 == 10) {
                    this.f9058s++;
                    this.f9059t = i11;
                } else if (b10 == 13) {
                    _skipCR();
                } else if (b10 != 9) {
                    _throwInvalidSpace(b10);
                }
            }
        }
        return b10;
    }

    private final boolean _skipYAMLComment() throws IOException {
        if (!n1(JsonParser.a.ALLOW_YAML_COMMENTS)) {
            return false;
        }
        _skipLine();
        return true;
    }

    private final void _updateLocation() {
        this.f9061v = this.f9058s;
        int i10 = this.f9055p;
        this.f9060u = this.f9057r + ((long) i10);
        this.f9062w = i10 - this.f9059t;
    }

    private final void _updateNameLocation() {
        this.f9231a0 = this.f9058s;
        int i10 = this.f9055p;
        this.Z = i10;
        this.f9232f0 = i10 - this.f9059t;
    }

    private final int _verifyNoLeadingZeroes() throws IOException {
        byte b10;
        if ((this.f9055p >= this.f9056q && !_loadMore()) || (b10 = this.f9234h0[this.f9055p] & UnsignedBytes.MAX_VALUE) < 48 || b10 > 57) {
            return 48;
        }
        if (!n1(JsonParser.a.ALLOW_NUMERIC_LEADING_ZEROS)) {
            D1("Leading zeroes not allowed");
        }
        this.f9055p++;
        if (b10 == 48) {
            do {
                if (this.f9055p >= this.f9056q && !_loadMore()) {
                    break;
                }
                byte[] bArr = this.f9234h0;
                int i10 = this.f9055p;
                b10 = bArr[i10] & UnsignedBytes.MAX_VALUE;
                if (b10 < 48 || b10 > 57) {
                    return 48;
                }
                this.f9055p = i10 + 1;
            } while (b10 == 48);
        }
        return b10;
    }

    private final void _verifyRootSpace(int i10) throws IOException {
        int i11 = this.f9055p + 1;
        this.f9055p = i11;
        if (i10 == 9) {
            return;
        }
        if (i10 == 10) {
            this.f9058s++;
            this.f9059t = i11;
        } else if (i10 == 13) {
            _skipCR();
        } else if (i10 != 32) {
            _reportMissingRootWS(i10);
        }
    }

    private final String a2(int i10, int i11, int i12, int i13) throws e {
        int _padLastQuad = _padLastQuad(i12, i13);
        String q10 = this.S.q(i10, i11, _padLastQuad);
        if (q10 != null) {
            return q10;
        }
        int[] iArr = this.T;
        iArr[0] = i10;
        iArr[1] = i11;
        iArr[2] = _padLastQuad(_padLastQuad, i13);
        return X1(iArr, 3, i13);
    }

    private final String b2(int[] iArr, int i10, int i11, int i12) throws e {
        if (i10 >= iArr.length) {
            iArr = ParserBase.Q1(iArr, iArr.length);
            this.T = iArr;
        }
        int i13 = i10 + 1;
        iArr[i10] = _padLastQuad(i11, i12);
        String r10 = this.S.r(iArr, i13);
        if (r10 == null) {
            return X1(iArr, i13, i12);
        }
        return r10;
    }

    private int c2() throws IOException {
        if (this.f9055p >= this.f9056q) {
            _loadMoreGuaranteed();
        }
        byte[] bArr = this.f9234h0;
        int i10 = this.f9055p;
        this.f9055p = i10 + 1;
        return bArr[i10] & UnsignedBytes.MAX_VALUE;
    }

    private final String h2(int i10, int i11, int i12) throws IOException {
        return d2(this.T, 0, i10, i11, i12);
    }

    private final String i2(int i10, int i11, int i12, int i13) throws IOException {
        int[] iArr = this.T;
        iArr[0] = i10;
        return d2(iArr, 1, i11, i12, i13);
    }

    private final String j2(int i10, int i11, int i12, int i13, int i14) throws IOException {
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
        return new JsonLocation(_getSourceReference(), this.f9057r + ((long) this.f9055p), -1, this.f9058s, (this.f9055p - this.f9059t) + 1);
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
        if (hVar == null) {
            return 0;
        }
        int id2 = hVar.id();
        if (id2 == 5) {
            return this.f9063x.b().length();
        }
        if (id2 != 6) {
            if (!(id2 == 7 || id2 == 8)) {
                return this.f9076b.asCharArray().length;
            }
        } else if (this.X) {
            this.X = false;
            _finishString();
        }
        return this.f9065z.F();
    }

    /* access modifiers changed from: protected */
    public void _closeInput() throws IOException {
        if (this.f9233g0 != null) {
            if (this.f9053n.k() || n1(JsonParser.a.AUTO_CLOSE_SOURCE)) {
                this.f9233g0.close();
            }
            this.f9233g0 = null;
        }
    }

    /* access modifiers changed from: protected */
    public final byte[] _decodeBase64(Base64Variant base64Variant) throws IOException {
        ByteArrayBuilder _getByteArrayBuilder = _getByteArrayBuilder();
        while (true) {
            if (this.f9055p >= this.f9056q) {
                _loadMoreGuaranteed();
            }
            byte[] bArr = this.f9234h0;
            int i10 = this.f9055p;
            this.f9055p = i10 + 1;
            byte b10 = bArr[i10] & UnsignedBytes.MAX_VALUE;
            if (b10 > 32) {
                int d10 = base64Variant.d(b10);
                if (d10 < 0) {
                    if (b10 == 34) {
                        return _getByteArrayBuilder.L();
                    }
                    d10 = _decodeBase64Escape(base64Variant, (int) b10, 0);
                    if (d10 < 0) {
                        continue;
                    }
                }
                if (this.f9055p >= this.f9056q) {
                    _loadMoreGuaranteed();
                }
                byte[] bArr2 = this.f9234h0;
                int i11 = this.f9055p;
                this.f9055p = i11 + 1;
                byte b11 = bArr2[i11] & UnsignedBytes.MAX_VALUE;
                int d11 = base64Variant.d(b11);
                if (d11 < 0) {
                    d11 = _decodeBase64Escape(base64Variant, (int) b11, 1);
                }
                int i12 = (d10 << 6) | d11;
                if (this.f9055p >= this.f9056q) {
                    _loadMoreGuaranteed();
                }
                byte[] bArr3 = this.f9234h0;
                int i13 = this.f9055p;
                this.f9055p = i13 + 1;
                byte b12 = bArr3[i13] & UnsignedBytes.MAX_VALUE;
                int d12 = base64Variant.d(b12);
                if (d12 < 0) {
                    if (d12 != -2) {
                        if (b12 == 34) {
                            _getByteArrayBuilder.a(i12 >> 4);
                            if (base64Variant.q()) {
                                this.f9055p--;
                                _handleBase64MissingPadding(base64Variant);
                            }
                            return _getByteArrayBuilder.L();
                        }
                        d12 = _decodeBase64Escape(base64Variant, (int) b12, 2);
                    }
                    if (d12 == -2) {
                        if (this.f9055p >= this.f9056q) {
                            _loadMoreGuaranteed();
                        }
                        byte[] bArr4 = this.f9234h0;
                        int i14 = this.f9055p;
                        this.f9055p = i14 + 1;
                        byte b13 = bArr4[i14] & UnsignedBytes.MAX_VALUE;
                        if (base64Variant.s(b13) || _decodeBase64Escape(base64Variant, (int) b13, 3) == -2) {
                            _getByteArrayBuilder.a(i12 >> 4);
                        } else {
                            throw S1(base64Variant, b13, 3, "expected padding character '" + base64Variant.o() + "'");
                        }
                    }
                }
                int i15 = (i12 << 6) | d12;
                if (this.f9055p >= this.f9056q) {
                    _loadMoreGuaranteed();
                }
                byte[] bArr5 = this.f9234h0;
                int i16 = this.f9055p;
                this.f9055p = i16 + 1;
                byte b14 = bArr5[i16] & UnsignedBytes.MAX_VALUE;
                int d13 = base64Variant.d(b14);
                if (d13 < 0) {
                    if (d13 != -2) {
                        if (b14 == 34) {
                            _getByteArrayBuilder.d(i15 >> 2);
                            if (base64Variant.q()) {
                                this.f9055p--;
                                _handleBase64MissingPadding(base64Variant);
                            }
                            return _getByteArrayBuilder.L();
                        }
                        d13 = _decodeBase64Escape(base64Variant, (int) b14, 3);
                    }
                    if (d13 == -2) {
                        _getByteArrayBuilder.d(i15 >> 2);
                    }
                }
                _getByteArrayBuilder.b((i15 << 6) | d13);
            }
        }
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0036  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0042  */
    /* JADX WARNING: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int _decodeCharForError(int r7) throws java.io.IOException {
        /*
            r6 = this;
            r7 = r7 & 255(0xff, float:3.57E-43)
            r0 = 127(0x7f, float:1.78E-43)
            if (r7 <= r0) goto L_0x0068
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
            int r3 = r6.c2()
            r4 = r3 & 192(0xc0, float:2.69E-43)
            r5 = 128(0x80, float:1.794E-43)
            if (r4 == r5) goto L_0x003b
            r4 = r3 & 255(0xff, float:3.57E-43)
            r6._reportInvalidOther(r4)
        L_0x003b:
            int r7 = r7 << 6
            r3 = r3 & 63
            r7 = r7 | r3
            if (r0 <= r2) goto L_0x0068
            int r2 = r6.c2()
            r3 = r2 & 192(0xc0, float:2.69E-43)
            if (r3 == r5) goto L_0x004f
            r3 = r2 & 255(0xff, float:3.57E-43)
            r6._reportInvalidOther(r3)
        L_0x004f:
            int r7 = r7 << 6
            r2 = r2 & 63
            r7 = r7 | r2
            if (r0 <= r1) goto L_0x0068
            int r0 = r6.c2()
            r1 = r0 & 192(0xc0, float:2.69E-43)
            if (r1 == r5) goto L_0x0063
            r1 = r0 & 255(0xff, float:3.57E-43)
            r6._reportInvalidOther(r1)
        L_0x0063:
            int r7 = r7 << 6
            r0 = r0 & 63
            r7 = r7 | r0
        L_0x0068:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.json.UTF8StreamJsonParser._decodeCharForError(int):int");
    }

    /* access modifiers changed from: protected */
    public char _decodeEscaped() throws IOException {
        if (this.f9055p >= this.f9056q && !_loadMore()) {
            _reportInvalidEOF(" in character escape sequence", h.VALUE_STRING);
        }
        byte[] bArr = this.f9234h0;
        int i10 = this.f9055p;
        this.f9055p = i10 + 1;
        byte b10 = bArr[i10];
        if (b10 == 34 || b10 == 47 || b10 == 92) {
            return (char) b10;
        }
        if (b10 == 98) {
            return 8;
        }
        if (b10 == 102) {
            return 12;
        }
        if (b10 == 110) {
            return 10;
        }
        if (b10 == 114) {
            return 13;
        }
        if (b10 == 116) {
            return 9;
        }
        if (b10 != 117) {
            return _handleUnrecognizedCharacterEscape((char) _decodeCharForError(b10));
        }
        int i11 = 0;
        for (int i12 = 0; i12 < 4; i12++) {
            if (this.f9055p >= this.f9056q && !_loadMore()) {
                _reportInvalidEOF(" in character escape sequence", h.VALUE_STRING);
            }
            byte[] bArr2 = this.f9234h0;
            int i13 = this.f9055p;
            this.f9055p = i13 + 1;
            byte b11 = bArr2[i13];
            int b12 = a.b(b11);
            if (b12 < 0) {
                _reportUnexpectedChar(b11, "expected a hex-digit for character escape sequence");
            }
            i11 = (i11 << 4) | b12;
        }
        return (char) i11;
    }

    /* access modifiers changed from: protected */
    public String _finishAndReturnString() throws IOException {
        int i10 = this.f9055p;
        if (i10 >= this.f9056q) {
            _loadMoreGuaranteed();
            i10 = this.f9055p;
        }
        int i11 = 0;
        char[] m10 = this.f9065z.m();
        int[] iArr = f9228j0;
        int min = Math.min(this.f9056q, m10.length + i10);
        byte[] bArr = this.f9234h0;
        while (true) {
            if (i10 >= min) {
                break;
            }
            byte b10 = bArr[i10] & UnsignedBytes.MAX_VALUE;
            if (iArr[b10] == 0) {
                i10++;
                m10[i11] = (char) b10;
                i11++;
            } else if (b10 == 34) {
                this.f9055p = i10 + 1;
                return this.f9065z.D(i11);
            }
        }
        this.f9055p = i10;
        _finishString2(m10, i11);
        return this.f9065z.l();
    }

    /* access modifiers changed from: protected */
    public void _finishString() throws IOException {
        int i10 = this.f9055p;
        if (i10 >= this.f9056q) {
            _loadMoreGuaranteed();
            i10 = this.f9055p;
        }
        int i11 = 0;
        char[] m10 = this.f9065z.m();
        int[] iArr = f9228j0;
        int min = Math.min(this.f9056q, m10.length + i10);
        byte[] bArr = this.f9234h0;
        while (true) {
            if (i10 >= min) {
                break;
            }
            byte b10 = bArr[i10] & UnsignedBytes.MAX_VALUE;
            if (iArr[b10] == 0) {
                i10++;
                m10[i11] = (char) b10;
                i11++;
            } else if (b10 == 34) {
                this.f9055p = i10 + 1;
                this.f9065z.E(i11);
                return;
            }
        }
        this.f9055p = i10;
        _finishString2(m10, i11);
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
        char[] m10 = this.f9065z.m();
        int[] iArr = f9228j0;
        byte[] bArr = this.f9234h0;
        int i10 = 0;
        while (true) {
            if (this.f9055p >= this.f9056q) {
                _loadMoreGuaranteed();
            }
            if (i10 >= m10.length) {
                m10 = this.f9065z.p();
                i10 = 0;
            }
            int i11 = this.f9056q;
            int length = this.f9055p + (m10.length - i10);
            if (length < i11) {
                i11 = length;
            }
            while (true) {
                int i12 = this.f9055p;
                if (i12 >= i11) {
                    break;
                }
                int i13 = i12 + 1;
                this.f9055p = i13;
                int i14 = bArr[i12] & UnsignedBytes.MAX_VALUE;
                if (i14 != 39 && iArr[i14] == 0) {
                    m10[i10] = (char) i14;
                    i10++;
                } else if (i14 == 39) {
                    this.f9065z.E(i10);
                    return h.VALUE_STRING;
                } else {
                    int i15 = iArr[i14];
                    if (i15 == 1) {
                        i14 = _decodeEscaped();
                    } else if (i15 == 2) {
                        i14 = _decodeUtf8_2(i14);
                    } else if (i15 != 3) {
                        if (i15 != 4) {
                            if (i14 < 32) {
                                _throwUnquotedSpace(i14, "string value");
                            }
                            _reportInvalidChar(i14);
                        } else {
                            int _decodeUtf8_4 = _decodeUtf8_4(i14);
                            int i16 = i10 + 1;
                            m10[i10] = (char) (55296 | (_decodeUtf8_4 >> 10));
                            if (i16 >= m10.length) {
                                m10 = this.f9065z.p();
                                i10 = 0;
                            } else {
                                i10 = i16;
                            }
                            i14 = 56320 | (_decodeUtf8_4 & 1023);
                        }
                    } else if (this.f9056q - i13 >= 2) {
                        i14 = _decodeUtf8_3fast(i14);
                    } else {
                        i14 = _decodeUtf8_3(i14);
                    }
                    if (i10 >= m10.length) {
                        m10 = this.f9065z.p();
                        i10 = 0;
                    }
                    m10[i10] = (char) i14;
                    i10++;
                }
            }
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: InitCodeVariables
        jadx.core.utils.exceptions.JadxRuntimeException: Several immutable types in one variable: [int, byte], vars: [r3v0 ?, r3v1 ?, r3v2 ?, r3v6 ?]
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVarType(InitCodeVariables.java:102)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:78)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:69)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:32)
        */
    protected com.fasterxml.jackson.core.h _handleInvalidNumberStart(
/*
Method generation error in method: com.fasterxml.jackson.core.json.UTF8StreamJsonParser._handleInvalidNumberStart(int, boolean):com.fasterxml.jackson.core.h, dex: classes.dex
    jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r3v0 ?
    	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:189)
    	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:157)
    	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:129)
    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:313)
    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:271)
    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:240)
    	at java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
    	at java.util.ArrayList.forEach(ArrayList.java:1259)
    	at java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
    	at java.util.stream.Sink$ChainedReference.end(Sink.java:258)
    	at java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:483)
    	at java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:472)
    	at java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:150)
    	at java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:173)
    	at java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:234)
    	at java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:485)
    	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:236)
    	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:227)
    	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:112)
    	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:78)
    	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:44)
    	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:33)
    	at jadx.core.codegen.CodeGen.generate(CodeGen.java:21)
    	at jadx.core.ProcessClass.generateCode(ProcessClass.java:61)
    	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:273)
    
*/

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
        while (true) {
            if (i11 < 4) {
                i11++;
                i13 = i10 | (i13 << 8);
            } else {
                if (i12 >= iArr.length) {
                    iArr = ParserBase.Q1(iArr, iArr.length);
                    this.T = iArr;
                }
                iArr[i12] = i13;
                i13 = i10;
                i12++;
                i11 = 1;
            }
            if (this.f9055p >= this.f9056q && !_loadMore()) {
                _reportInvalidEOF(" in field name", h.FIELD_NAME);
            }
            byte[] bArr = this.f9234h0;
            int i14 = this.f9055p;
            i10 = bArr[i14] & UnsignedBytes.MAX_VALUE;
            if (j10[i10] != 0) {
                break;
            }
            this.f9055p = i14 + 1;
        }
        if (i11 > 0) {
            if (i12 >= iArr.length) {
                int[] Q1 = ParserBase.Q1(iArr, iArr.length);
                this.T = Q1;
                iArr = Q1;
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
        if (r4 != 44) goto L_0x00a2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0048, code lost:
        if (r3.f9063x.f() == false) goto L_0x00a2;
     */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x00a8  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.fasterxml.jackson.core.h _handleUnexpectedValue(int r4) throws java.io.IOException {
        /*
            r3 = this;
            r0 = 39
            if (r4 == r0) goto L_0x0095
            r0 = 73
            r1 = 1
            if (r4 == r0) goto L_0x007b
            r0 = 78
            if (r4 == r0) goto L_0x0061
            r0 = 93
            if (r4 == r0) goto L_0x0042
            r0 = 125(0x7d, float:1.75E-43)
            if (r4 == r0) goto L_0x005b
            r0 = 43
            if (r4 == r0) goto L_0x001f
            r0 = 44
            if (r4 == r0) goto L_0x004b
            goto L_0x00a2
        L_0x001f:
            int r4 = r3.f9055p
            int r0 = r3.f9056q
            if (r4 < r0) goto L_0x0030
            boolean r4 = r3._loadMore()
            if (r4 != 0) goto L_0x0030
            com.fasterxml.jackson.core.h r4 = com.fasterxml.jackson.core.h.VALUE_NUMBER_INT
            r3._reportInvalidEOFInValue(r4)
        L_0x0030:
            byte[] r4 = r3.f9234h0
            int r0 = r3.f9055p
            int r1 = r0 + 1
            r3.f9055p = r1
            byte r4 = r4[r0]
            r4 = r4 & 255(0xff, float:3.57E-43)
            r0 = 0
            com.fasterxml.jackson.core.h r4 = r3._handleInvalidNumberStart(r4, r0)
            return r4
        L_0x0042:
            com.fasterxml.jackson.core.json.JsonReadContext r0 = r3.f9063x
            boolean r0 = r0.f()
            if (r0 != 0) goto L_0x004b
            goto L_0x00a2
        L_0x004b:
            com.fasterxml.jackson.core.JsonParser$a r0 = com.fasterxml.jackson.core.JsonParser.a.ALLOW_MISSING_VALUES
            boolean r0 = r3.n1(r0)
            if (r0 == 0) goto L_0x005b
            int r4 = r3.f9055p
            int r4 = r4 - r1
            r3.f9055p = r4
            com.fasterxml.jackson.core.h r4 = com.fasterxml.jackson.core.h.VALUE_NULL
            return r4
        L_0x005b:
            java.lang.String r0 = "expected a value"
            r3._reportUnexpectedChar(r4, r0)
            goto L_0x0095
        L_0x0061:
            java.lang.String r0 = "NaN"
            r3._matchToken(r0, r1)
            com.fasterxml.jackson.core.JsonParser$a r1 = com.fasterxml.jackson.core.JsonParser.a.ALLOW_NON_NUMERIC_NUMBERS
            boolean r1 = r3.n1(r1)
            if (r1 == 0) goto L_0x0075
            r1 = 9221120237041090560(0x7ff8000000000000, double:NaN)
            com.fasterxml.jackson.core.h r4 = r3.U1(r0, r1)
            return r4
        L_0x0075:
            java.lang.String r0 = "Non-standard token 'NaN': enable JsonParser.Feature.ALLOW_NON_NUMERIC_NUMBERS to allow"
            r3._reportError(r0)
            goto L_0x00a2
        L_0x007b:
            java.lang.String r0 = "Infinity"
            r3._matchToken(r0, r1)
            com.fasterxml.jackson.core.JsonParser$a r1 = com.fasterxml.jackson.core.JsonParser.a.ALLOW_NON_NUMERIC_NUMBERS
            boolean r1 = r3.n1(r1)
            if (r1 == 0) goto L_0x008f
            r1 = 9218868437227405312(0x7ff0000000000000, double:Infinity)
            com.fasterxml.jackson.core.h r4 = r3.U1(r0, r1)
            return r4
        L_0x008f:
            java.lang.String r0 = "Non-standard token 'Infinity': enable JsonParser.Feature.ALLOW_NON_NUMERIC_NUMBERS to allow"
            r3._reportError(r0)
            goto L_0x00a2
        L_0x0095:
            com.fasterxml.jackson.core.JsonParser$a r0 = com.fasterxml.jackson.core.JsonParser.a.ALLOW_SINGLE_QUOTES
            boolean r0 = r3.n1(r0)
            if (r0 == 0) goto L_0x00a2
            com.fasterxml.jackson.core.h r4 = r3._handleApos()
            return r4
        L_0x00a2:
            boolean r0 = java.lang.Character.isJavaIdentifierStart(r4)
            if (r0 == 0) goto L_0x00bf
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = ""
            r0.append(r1)
            char r1 = (char) r4
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "('true', 'false' or 'null')"
            r3._reportInvalidToken((java.lang.String) r0, (java.lang.String) r1)
        L_0x00bf:
            java.lang.String r0 = "expected a valid value (number, String, array, object, 'true', 'false' or 'null')"
            r3._reportUnexpectedChar(r4, r0)
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.json.UTF8StreamJsonParser._handleUnexpectedValue(int):com.fasterxml.jackson.core.h");
    }

    /* access modifiers changed from: protected */
    public final boolean _loadMore() throws IOException {
        byte[] bArr;
        int length;
        int i10 = this.f9056q;
        this.f9057r += (long) i10;
        this.f9059t -= i10;
        this.Z -= i10;
        InputStream inputStream = this.f9233g0;
        if (inputStream == null || (length = bArr.length) == 0) {
            return false;
        }
        int read = inputStream.read((bArr = this.f9234h0), 0, length);
        if (read > 0) {
            this.f9055p = 0;
            this.f9056q = read;
            return true;
        }
        _closeInput();
        if (read == 0) {
            throw new IOException("InputStream.read() returned 0 characters when trying to read " + this.f9234h0.length + " bytes");
        }
        return false;
    }

    /* access modifiers changed from: protected */
    public void _loadMoreGuaranteed() throws IOException {
        if (!_loadMore()) {
            _reportInvalidEOF();
        }
    }

    /* access modifiers changed from: protected */
    public final void _matchFalse() throws IOException {
        byte b10;
        int i10 = this.f9055p;
        if (i10 + 4 < this.f9056q) {
            byte[] bArr = this.f9234h0;
            int i11 = i10 + 1;
            if (bArr[i10] == 97) {
                int i12 = i11 + 1;
                if (bArr[i11] == 108) {
                    int i13 = i12 + 1;
                    if (bArr[i12] == 115) {
                        int i14 = i13 + 1;
                        if (bArr[i13] == 101 && ((b10 = bArr[i14] & UnsignedBytes.MAX_VALUE) < 48 || b10 == 93 || b10 == 125)) {
                            this.f9055p = i14;
                            return;
                        }
                    }
                }
            }
        }
        _matchToken2(mpsrvConstants.PYRC2LFalse, 1);
    }

    /* access modifiers changed from: protected */
    public final void _matchNull() throws IOException {
        byte b10;
        int i10 = this.f9055p;
        if (i10 + 3 < this.f9056q) {
            byte[] bArr = this.f9234h0;
            int i11 = i10 + 1;
            if (bArr[i10] == 117) {
                int i12 = i11 + 1;
                if (bArr[i11] == 108) {
                    int i13 = i12 + 1;
                    if (bArr[i12] == 108 && ((b10 = bArr[i13] & UnsignedBytes.MAX_VALUE) < 48 || b10 == 93 || b10 == 125)) {
                        this.f9055p = i13;
                        return;
                    }
                }
            }
        }
        _matchToken2("null", 1);
    }

    /* access modifiers changed from: protected */
    public final void _matchToken(String str, int i10) throws IOException {
        int i11;
        int length = str.length();
        if (this.f9055p + length >= this.f9056q) {
            _matchToken2(str, i10);
            return;
        }
        do {
            if (this.f9234h0[this.f9055p] != str.charAt(i10)) {
                _reportInvalidToken(str.substring(0, i10));
            }
            i11 = this.f9055p + 1;
            this.f9055p = i11;
            i10++;
        } while (i10 < length);
        byte b10 = this.f9234h0[i11] & UnsignedBytes.MAX_VALUE;
        if (b10 >= 48 && b10 != 93 && b10 != 125) {
            _checkMatchEnd(str, i10, b10);
        }
    }

    /* access modifiers changed from: protected */
    public final void _matchTrue() throws IOException {
        byte b10;
        int i10 = this.f9055p;
        if (i10 + 3 < this.f9056q) {
            byte[] bArr = this.f9234h0;
            int i11 = i10 + 1;
            if (bArr[i10] == 114) {
                int i12 = i11 + 1;
                if (bArr[i11] == 117) {
                    int i13 = i12 + 1;
                    if (bArr[i12] == 101 && ((b10 = bArr[i13] & UnsignedBytes.MAX_VALUE) < 48 || b10 == 93 || b10 == 125)) {
                        this.f9055p = i13;
                        return;
                    }
                }
            }
        }
        _matchToken2(mpsrvConstants.PYRC2LTrue, 1);
    }

    /* access modifiers changed from: protected */
    public String _parseAposName() throws IOException {
        int i10;
        int i11;
        if (this.f9055p >= this.f9056q && !_loadMore()) {
            _reportInvalidEOF(": was expecting closing ''' for field name", h.FIELD_NAME);
        }
        byte[] bArr = this.f9234h0;
        int i12 = this.f9055p;
        this.f9055p = i12 + 1;
        char c10 = bArr[i12] & 255;
        if (c10 == '\'') {
            return "";
        }
        int[] iArr = this.T;
        int[] iArr2 = f9229k0;
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        while (c10 != '\'') {
            if (!(iArr2[c10] == 0 || c10 == '\"')) {
                if (c10 != '\\') {
                    _throwUnquotedSpace(c10, AppMeasurementSdk.ConditionalUserProperty.NAME);
                } else {
                    c10 = _decodeEscaped();
                }
                if (c10 > 127) {
                    if (i11 >= 4) {
                        if (i14 >= iArr.length) {
                            iArr = ParserBase.Q1(iArr, iArr.length);
                            this.T = iArr;
                        }
                        iArr[i14] = i10;
                        i14++;
                        i11 = 0;
                        i10 = 0;
                    }
                    if (c10 < 2048) {
                        i10 = (i10 << 8) | (c10 >> 6) | 192;
                        i11++;
                    } else {
                        int i16 = (i10 << 8) | (c10 >> 12) | 224;
                        int i17 = i11 + 1;
                        if (i17 >= 4) {
                            if (i14 >= iArr.length) {
                                iArr = ParserBase.Q1(iArr, iArr.length);
                                this.T = iArr;
                            }
                            iArr[i14] = i16;
                            i14++;
                            i17 = 0;
                            i16 = 0;
                        }
                        i10 = (i16 << 8) | ((c10 >> 6) & 63) | 128;
                        i11 = i17 + 1;
                    }
                    c10 = (c10 & '?') | 128;
                }
            }
            if (i11 < 4) {
                i13 = i11 + 1;
                i15 = c10 | (i10 << 8);
            } else {
                if (i14 >= iArr.length) {
                    iArr = ParserBase.Q1(iArr, iArr.length);
                    this.T = iArr;
                }
                iArr[i14] = i10;
                i15 = c10;
                i14++;
                i13 = 1;
            }
            if (this.f9055p >= this.f9056q && !_loadMore()) {
                _reportInvalidEOF(" in field name", h.FIELD_NAME);
            }
            byte[] bArr2 = this.f9234h0;
            int i18 = this.f9055p;
            this.f9055p = i18 + 1;
            c10 = bArr2[i18] & 255;
        }
        if (i11 > 0) {
            if (i14 >= iArr.length) {
                int[] Q1 = ParserBase.Q1(iArr, iArr.length);
                this.T = Q1;
                iArr = Q1;
            }
            iArr[i14] = _padLastQuad(i10, i11);
            i14++;
        }
        String r10 = this.S.r(iArr, i14);
        if (r10 == null) {
            return X1(iArr, i14, i11);
        }
        return r10;
    }

    /* access modifiers changed from: protected */
    public final String _parseName(int i10) throws IOException {
        if (i10 != 34) {
            return _handleOddName(i10);
        }
        int i11 = this.f9055p;
        if (i11 + 13 > this.f9056q) {
            return k2();
        }
        byte[] bArr = this.f9234h0;
        int[] iArr = f9229k0;
        int i12 = i11 + 1;
        this.f9055p = i12;
        byte b10 = bArr[i11] & UnsignedBytes.MAX_VALUE;
        if (iArr[b10] == 0) {
            int i13 = i12 + 1;
            this.f9055p = i13;
            byte b11 = bArr[i12] & UnsignedBytes.MAX_VALUE;
            if (iArr[b11] == 0) {
                byte b12 = (b10 << 8) | b11;
                int i14 = i13 + 1;
                this.f9055p = i14;
                byte b13 = bArr[i13] & UnsignedBytes.MAX_VALUE;
                if (iArr[b13] == 0) {
                    byte b14 = (b12 << 8) | b13;
                    int i15 = i14 + 1;
                    this.f9055p = i15;
                    byte b15 = bArr[i14] & UnsignedBytes.MAX_VALUE;
                    if (iArr[b15] == 0) {
                        byte b16 = (b14 << 8) | b15;
                        this.f9055p = i15 + 1;
                        byte b17 = bArr[i15] & UnsignedBytes.MAX_VALUE;
                        if (iArr[b17] == 0) {
                            this.Y = b16;
                            return f2(b17);
                        } else if (b17 == 34) {
                            return Y1(b16, 4);
                        } else {
                            return h2(b16, b17, 4);
                        }
                    } else if (b15 == 34) {
                        return Y1(b14, 3);
                    } else {
                        return h2(b14, b15, 3);
                    }
                } else if (b13 == 34) {
                    return Y1(b12, 2);
                } else {
                    return h2(b12, b13, 2);
                }
            } else if (b11 == 34) {
                return Y1(b10, 1);
            } else {
                return h2(b10, b11, 1);
            }
        } else if (b10 == 34) {
            return "";
        } else {
            return h2(0, b10, 0);
        }
    }

    /* access modifiers changed from: protected */
    public h _parseNegNumber() throws IOException {
        int i10;
        byte b10;
        char[] m10 = this.f9065z.m();
        m10[0] = '-';
        if (this.f9055p >= this.f9056q) {
            _loadMoreGuaranteed();
        }
        byte[] bArr = this.f9234h0;
        int i11 = this.f9055p;
        this.f9055p = i11 + 1;
        int i12 = bArr[i11] & UnsignedBytes.MAX_VALUE;
        if (i12 <= 48) {
            if (i12 != 48) {
                return _handleInvalidNumberStart(i12, true);
            }
            i12 = _verifyNoLeadingZeroes();
        } else if (i12 > 57) {
            return _handleInvalidNumberStart(i12, true);
        }
        int i13 = 2;
        m10[1] = (char) i12;
        int min = Math.min(this.f9056q, (this.f9055p + m10.length) - 2);
        int i14 = 1;
        while (true) {
            int i15 = this.f9055p;
            if (i15 >= min) {
                return _parseNumber2(m10, i13, true, i14);
            }
            byte[] bArr2 = this.f9234h0;
            i10 = i15 + 1;
            this.f9055p = i10;
            b10 = bArr2[i15] & UnsignedBytes.MAX_VALUE;
            if (b10 >= 48 && b10 <= 57) {
                i14++;
                m10[i13] = (char) b10;
                i13++;
            }
        }
        if (b10 == 46 || b10 == 101 || b10 == 69) {
            return _parseFloat(m10, i13, b10, true, i14);
        }
        this.f9055p = i10 - 1;
        this.f9065z.E(i13);
        if (this.f9063x.h()) {
            _verifyRootSpace(b10);
        }
        return W1(true, i14);
    }

    /* access modifiers changed from: protected */
    public h _parsePosNumber(int i10) throws IOException {
        int i11;
        byte b10;
        char[] m10 = this.f9065z.m();
        if (i10 == 48) {
            i10 = _verifyNoLeadingZeroes();
        }
        m10[0] = (char) i10;
        int min = Math.min(this.f9056q, (this.f9055p + m10.length) - 1);
        int i12 = 1;
        int i13 = 1;
        while (true) {
            int i14 = this.f9055p;
            if (i14 >= min) {
                return _parseNumber2(m10, i12, false, i13);
            }
            byte[] bArr = this.f9234h0;
            i11 = i14 + 1;
            this.f9055p = i11;
            b10 = bArr[i14] & UnsignedBytes.MAX_VALUE;
            if (b10 >= 48 && b10 <= 57) {
                i13++;
                m10[i12] = (char) b10;
                i12++;
            }
        }
        if (b10 == 46 || b10 == 101 || b10 == 69) {
            return _parseFloat(m10, i12, b10, false, i13);
        }
        this.f9055p = i11 - 1;
        this.f9065z.E(i12);
        if (this.f9063x.h()) {
            _verifyRootSpace(b10);
        }
        return W1(false, i13);
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0037, code lost:
        if (r10 < 0) goto L_0x0169;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int _readBinary(com.fasterxml.jackson.core.Base64Variant r17, java.io.OutputStream r18, byte[] r19) throws java.io.IOException {
        /*
            r16 = this;
            r0 = r16
            r1 = r17
            r2 = r18
            r3 = r19
            int r4 = r3.length
            r5 = 3
            int r4 = r4 - r5
            r6 = 0
            r7 = 0
            r8 = 0
        L_0x000e:
            int r9 = r0.f9055p
            int r10 = r0.f9056q
            if (r9 < r10) goto L_0x0017
            r16._loadMoreGuaranteed()
        L_0x0017:
            byte[] r9 = r0.f9234h0
            int r10 = r0.f9055p
            int r11 = r10 + 1
            r0.f9055p = r11
            byte r9 = r9[r10]
            r9 = r9 & 255(0xff, float:3.57E-43)
            r10 = 32
            if (r9 <= r10) goto L_0x0169
            int r10 = r1.d(r9)
            r11 = 34
            if (r10 >= 0) goto L_0x003b
            if (r9 != r11) goto L_0x0033
            goto L_0x012e
        L_0x0033:
            int r10 = r0._decodeBase64Escape((com.fasterxml.jackson.core.Base64Variant) r1, (int) r9, (int) r6)
            if (r10 >= 0) goto L_0x003b
            goto L_0x0169
        L_0x003b:
            if (r7 <= r4) goto L_0x0042
            int r8 = r8 + r7
            r2.write(r3, r6, r7)
            r7 = 0
        L_0x0042:
            int r9 = r0.f9055p
            int r12 = r0.f9056q
            if (r9 < r12) goto L_0x004b
            r16._loadMoreGuaranteed()
        L_0x004b:
            byte[] r9 = r0.f9234h0
            int r12 = r0.f9055p
            int r13 = r12 + 1
            r0.f9055p = r13
            byte r9 = r9[r12]
            r9 = r9 & 255(0xff, float:3.57E-43)
            int r12 = r1.d(r9)
            r13 = 1
            if (r12 >= 0) goto L_0x0062
            int r12 = r0._decodeBase64Escape((com.fasterxml.jackson.core.Base64Variant) r1, (int) r9, (int) r13)
        L_0x0062:
            int r9 = r10 << 6
            r9 = r9 | r12
            int r10 = r0.f9055p
            int r12 = r0.f9056q
            if (r10 < r12) goto L_0x006e
            r16._loadMoreGuaranteed()
        L_0x006e:
            byte[] r10 = r0.f9234h0
            int r12 = r0.f9055p
            int r14 = r12 + 1
            r0.f9055p = r14
            byte r10 = r10[r12]
            r10 = r10 & 255(0xff, float:3.57E-43)
            int r12 = r1.d(r10)
            r14 = 2
            r15 = -2
            if (r12 >= 0) goto L_0x00f0
            if (r12 == r15) goto L_0x00a3
            if (r10 != r11) goto L_0x009e
            int r4 = r9 >> 4
            int r5 = r7 + 1
            byte r4 = (byte) r4
            r3[r7] = r4
            boolean r4 = r17.q()
            if (r4 == 0) goto L_0x009b
            int r4 = r0.f9055p
            int r4 = r4 - r13
            r0.f9055p = r4
            r16._handleBase64MissingPadding(r17)
        L_0x009b:
            r7 = r5
            goto L_0x012e
        L_0x009e:
            int r10 = r0._decodeBase64Escape((com.fasterxml.jackson.core.Base64Variant) r1, (int) r10, (int) r14)
            r12 = r10
        L_0x00a3:
            if (r12 != r15) goto L_0x00f0
            int r10 = r0.f9055p
            int r11 = r0.f9056q
            if (r10 < r11) goto L_0x00ae
            r16._loadMoreGuaranteed()
        L_0x00ae:
            byte[] r10 = r0.f9234h0
            int r11 = r0.f9055p
            int r12 = r11 + 1
            r0.f9055p = r12
            byte r10 = r10[r11]
            r10 = r10 & 255(0xff, float:3.57E-43)
            boolean r11 = r1.s(r10)
            if (r11 != 0) goto L_0x00e6
            int r11 = r0._decodeBase64Escape((com.fasterxml.jackson.core.Base64Variant) r1, (int) r10, (int) r5)
            if (r11 != r15) goto L_0x00c7
            goto L_0x00e6
        L_0x00c7:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "expected padding character '"
            r2.append(r3)
            char r3 = r17.o()
            r2.append(r3)
            java.lang.String r3 = "'"
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            java.lang.IllegalArgumentException r1 = r0.S1(r1, r10, r5, r2)
            throw r1
        L_0x00e6:
            int r9 = r9 >> 4
            int r10 = r7 + 1
            byte r9 = (byte) r9
            r3[r7] = r9
            r7 = r10
            goto L_0x000e
        L_0x00f0:
            int r9 = r9 << 6
            r9 = r9 | r12
            int r10 = r0.f9055p
            int r12 = r0.f9056q
            if (r10 < r12) goto L_0x00fc
            r16._loadMoreGuaranteed()
        L_0x00fc:
            byte[] r10 = r0.f9234h0
            int r12 = r0.f9055p
            int r5 = r12 + 1
            r0.f9055p = r5
            byte r5 = r10[r12]
            r5 = r5 & 255(0xff, float:3.57E-43)
            int r10 = r1.d(r5)
            if (r10 >= 0) goto L_0x0150
            if (r10 == r15) goto L_0x013e
            if (r5 != r11) goto L_0x0137
            int r4 = r9 >> 2
            int r5 = r7 + 1
            int r9 = r4 >> 8
            byte r9 = (byte) r9
            r3[r7] = r9
            int r7 = r5 + 1
            byte r4 = (byte) r4
            r3[r5] = r4
            boolean r4 = r17.q()
            if (r4 == 0) goto L_0x012e
            int r4 = r0.f9055p
            int r4 = r4 - r13
            r0.f9055p = r4
            r16._handleBase64MissingPadding(r17)
        L_0x012e:
            r0.X = r6
            if (r7 <= 0) goto L_0x0136
            int r8 = r8 + r7
            r2.write(r3, r6, r7)
        L_0x0136:
            return r8
        L_0x0137:
            r11 = 3
            int r5 = r0._decodeBase64Escape((com.fasterxml.jackson.core.Base64Variant) r1, (int) r5, (int) r11)
            r10 = r5
            goto L_0x013f
        L_0x013e:
            r11 = 3
        L_0x013f:
            if (r10 != r15) goto L_0x0151
            int r5 = r9 >> 2
            int r9 = r7 + 1
            int r10 = r5 >> 8
            byte r10 = (byte) r10
            r3[r7] = r10
            int r7 = r9 + 1
            byte r5 = (byte) r5
            r3[r9] = r5
            goto L_0x016a
        L_0x0150:
            r11 = 3
        L_0x0151:
            int r5 = r9 << 6
            r5 = r5 | r10
            int r9 = r7 + 1
            int r10 = r5 >> 16
            byte r10 = (byte) r10
            r3[r7] = r10
            int r7 = r9 + 1
            int r10 = r5 >> 8
            byte r10 = (byte) r10
            r3[r9] = r10
            int r9 = r7 + 1
            byte r5 = (byte) r5
            r3[r7] = r5
            r7 = r9
            goto L_0x016a
        L_0x0169:
            r11 = 3
        L_0x016a:
            r5 = 3
            goto L_0x000e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.json.UTF8StreamJsonParser._readBinary(com.fasterxml.jackson.core.Base64Variant, java.io.OutputStream, byte[]):int");
    }

    /* access modifiers changed from: protected */
    public void _releaseBuffers() throws IOException {
        byte[] bArr;
        super._releaseBuffers();
        this.S.y();
        if (this.f9235i0 && (bArr = this.f9234h0) != null) {
            this.f9234h0 = ParserMinimalBase.f9066d;
            this.f9053n.o(bArr);
        }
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
    public void _reportInvalidOther(int i10) throws e {
        _reportError("Invalid UTF-8 middle byte 0x" + Integer.toHexString(i10));
    }

    /* access modifiers changed from: protected */
    public void _reportInvalidToken(String str, int i10) throws IOException {
        this.f9055p = i10;
        _reportInvalidToken(str, "'null', 'true', 'false' or NaN");
    }

    /* access modifiers changed from: protected */
    public final void _skipCR() throws IOException {
        if (this.f9055p < this.f9056q || _loadMore()) {
            byte[] bArr = this.f9234h0;
            int i10 = this.f9055p;
            if (bArr[i10] == 10) {
                this.f9055p = i10 + 1;
            }
        }
        this.f9058s++;
        this.f9059t = this.f9055p;
    }

    /* access modifiers changed from: protected */
    public void _skipString() throws IOException {
        this.X = false;
        int[] iArr = f9228j0;
        byte[] bArr = this.f9234h0;
        while (true) {
            int i10 = this.f9055p;
            int i11 = this.f9056q;
            if (i10 >= i11) {
                _loadMoreGuaranteed();
                i10 = this.f9055p;
                i11 = this.f9056q;
            }
            while (true) {
                if (i10 >= i11) {
                    this.f9055p = i10;
                    break;
                }
                int i12 = i10 + 1;
                byte b10 = bArr[i10] & UnsignedBytes.MAX_VALUE;
                int i13 = iArr[b10];
                if (i13 != 0) {
                    this.f9055p = i12;
                    if (b10 != 34) {
                        if (i13 == 1) {
                            _decodeEscaped();
                        } else if (i13 == 2) {
                            _skipUtf8_2();
                        } else if (i13 == 3) {
                            _skipUtf8_3();
                        } else if (i13 == 4) {
                            _skipUtf8_4(b10);
                        } else if (b10 < 32) {
                            _throwUnquotedSpace(b10, "string value");
                        } else {
                            _reportInvalidChar(b10);
                        }
                    } else {
                        return;
                    }
                } else {
                    i10 = i12;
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
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.json.UTF8StreamJsonParser.a1():int");
    }

    public JsonLocation b1() {
        if (this.f9076b == h.FIELD_NAME) {
            return new JsonLocation(_getSourceReference(), this.f9057r + ((long) (this.Z - 1)), -1, this.f9231a0, this.f9232f0);
        }
        return new JsonLocation(_getSourceReference(), this.f9060u - 1, -1, this.f9061v, this.f9062w);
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
        int[] iArr2 = f9229k0;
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
                            iArr = ParserBase.Q1(iArr, iArr.length);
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
                                iArr = ParserBase.Q1(iArr, iArr.length);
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
                    iArr = ParserBase.Q1(iArr, iArr.length);
                    this.T = iArr;
                }
                iArr[i10] = r8;
                i11 = i12;
                i10++;
                i13 = 1;
            }
            if (this.f9055p >= this.f9056q && !_loadMore()) {
                _reportInvalidEOF(" in field name", h.FIELD_NAME);
            }
            byte[] bArr = this.f9234h0;
            int i17 = this.f9055p;
            this.f9055p = i17 + 1;
            i12 = bArr[i17] & UnsignedBytes.MAX_VALUE;
        }
        if (r10 > 0) {
            if (i10 >= iArr.length) {
                iArr = ParserBase.Q1(iArr, iArr.length);
                this.T = iArr;
            }
            iArr[i10] = _padLastQuad(r8, r10);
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

    /* access modifiers changed from: protected */
    public final String e2(int i10, int i11, int i12) throws IOException {
        int[] iArr = this.T;
        iArr[0] = this.Y;
        iArr[1] = i11;
        iArr[2] = i12;
        byte[] bArr = this.f9234h0;
        int[] iArr2 = f9229k0;
        byte b10 = i10;
        int i13 = 3;
        while (true) {
            int i14 = this.f9055p;
            if (i14 + 4 <= this.f9056q) {
                int i15 = i14 + 1;
                this.f9055p = i15;
                byte b11 = bArr[i14] & UnsignedBytes.MAX_VALUE;
                if (iArr2[b11] == 0) {
                    byte b12 = (b10 << 8) | b11;
                    int i16 = i15 + 1;
                    this.f9055p = i16;
                    byte b13 = bArr[i15] & UnsignedBytes.MAX_VALUE;
                    if (iArr2[b13] == 0) {
                        byte b14 = (b12 << 8) | b13;
                        int i17 = i16 + 1;
                        this.f9055p = i17;
                        byte b15 = bArr[i16] & UnsignedBytes.MAX_VALUE;
                        if (iArr2[b15] == 0) {
                            int i18 = (b14 << 8) | b15;
                            this.f9055p = i17 + 1;
                            byte b16 = bArr[i17] & UnsignedBytes.MAX_VALUE;
                            if (iArr2[b16] == 0) {
                                int[] iArr3 = this.T;
                                if (i13 >= iArr3.length) {
                                    this.T = ParserBase.Q1(iArr3, i13);
                                }
                                this.T[i13] = i18;
                                b10 = b16;
                                i13++;
                            } else if (b16 == 34) {
                                return b2(this.T, i13, i18, 4);
                            } else {
                                return d2(this.T, i13, i18, b16, 4);
                            }
                        } else if (b15 == 34) {
                            return b2(this.T, i13, b14, 3);
                        } else {
                            return d2(this.T, i13, b14, b15, 3);
                        }
                    } else if (b13 == 34) {
                        return b2(this.T, i13, b12, 2);
                    } else {
                        return d2(this.T, i13, b12, b13, 2);
                    }
                } else if (b11 == 34) {
                    return b2(this.T, i13, b10, 1);
                } else {
                    return d2(this.T, i13, b10, b11, 1);
                }
            } else {
                return d2(this.T, i13, 0, b10, 0);
            }
        }
    }

    /* access modifiers changed from: protected */
    public final String f2(int i10) throws IOException {
        byte[] bArr = this.f9234h0;
        int[] iArr = f9229k0;
        int i11 = this.f9055p;
        int i12 = i11 + 1;
        this.f9055p = i12;
        byte b10 = bArr[i11] & UnsignedBytes.MAX_VALUE;
        if (iArr[b10] == 0) {
            byte b11 = (i10 << 8) | b10;
            int i13 = i12 + 1;
            this.f9055p = i13;
            byte b12 = bArr[i12] & UnsignedBytes.MAX_VALUE;
            if (iArr[b12] == 0) {
                byte b13 = (b11 << 8) | b12;
                int i14 = i13 + 1;
                this.f9055p = i14;
                byte b14 = bArr[i13] & UnsignedBytes.MAX_VALUE;
                if (iArr[b14] == 0) {
                    byte b15 = (b13 << 8) | b14;
                    this.f9055p = i14 + 1;
                    byte b16 = bArr[i14] & UnsignedBytes.MAX_VALUE;
                    if (iArr[b16] == 0) {
                        return g2(b16, b15);
                    }
                    if (b16 == 34) {
                        return Z1(this.Y, b15, 4);
                    }
                    return i2(this.Y, b15, b16, 4);
                } else if (b14 == 34) {
                    return Z1(this.Y, b13, 3);
                } else {
                    return i2(this.Y, b13, b14, 3);
                }
            } else if (b12 == 34) {
                return Z1(this.Y, b11, 2);
            } else {
                return i2(this.Y, b11, b12, 2);
            }
        } else if (b10 == 34) {
            return Z1(this.Y, i10, 1);
        } else {
            return i2(this.Y, i10, b10, 1);
        }
    }

    /* access modifiers changed from: protected */
    public final String g2(int i10, int i11) throws IOException {
        byte[] bArr = this.f9234h0;
        int[] iArr = f9229k0;
        int i12 = this.f9055p;
        int i13 = i12 + 1;
        this.f9055p = i13;
        byte b10 = bArr[i12] & UnsignedBytes.MAX_VALUE;
        if (iArr[b10] == 0) {
            byte b11 = (i10 << 8) | b10;
            int i14 = i13 + 1;
            this.f9055p = i14;
            byte b12 = bArr[i13] & UnsignedBytes.MAX_VALUE;
            if (iArr[b12] == 0) {
                byte b13 = (b11 << 8) | b12;
                int i15 = i14 + 1;
                this.f9055p = i15;
                byte b14 = bArr[i14] & UnsignedBytes.MAX_VALUE;
                if (iArr[b14] == 0) {
                    byte b15 = (b13 << 8) | b14;
                    this.f9055p = i15 + 1;
                    byte b16 = bArr[i15] & UnsignedBytes.MAX_VALUE;
                    if (iArr[b16] == 0) {
                        return e2(b16, i11, b15);
                    }
                    if (b16 == 34) {
                        return a2(this.Y, i11, b15, 4);
                    }
                    return j2(this.Y, i11, b15, b16, 4);
                } else if (b14 == 34) {
                    return a2(this.Y, i11, b13, 3);
                } else {
                    return j2(this.Y, i11, b13, b14, 3);
                }
            } else if (b12 == 34) {
                return a2(this.Y, i11, b11, 2);
            } else {
                return j2(this.Y, i11, b11, b12, 2);
            }
        } else if (b10 == 34) {
            return a2(this.Y, i11, i10, 1);
        } else {
            return j2(this.Y, i11, i10, b10, 1);
        }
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

    /* access modifiers changed from: protected */
    public String k2() throws IOException {
        if (this.f9055p >= this.f9056q && !_loadMore()) {
            _reportInvalidEOF(": was expecting closing '\"' for name", h.FIELD_NAME);
        }
        byte[] bArr = this.f9234h0;
        int i10 = this.f9055p;
        this.f9055p = i10 + 1;
        byte b10 = bArr[i10] & UnsignedBytes.MAX_VALUE;
        if (b10 == 34) {
            return "";
        }
        return d2(this.T, 0, 0, b10, 0);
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
        int _skipWSOrEnd = _skipWSOrEnd();
        if (_skipWSOrEnd < 0) {
            close();
            this.f9076b = null;
            return null;
        }
        this.D = null;
        if (_skipWSOrEnd == 93) {
            _closeArrayScope();
            this.f9076b = h.END_ARRAY;
            return null;
        } else if (_skipWSOrEnd == 125) {
            _closeObjectScope();
            this.f9076b = h.END_OBJECT;
            return null;
        } else {
            if (this.f9063x.o()) {
                if (_skipWSOrEnd != 44) {
                    _reportUnexpectedChar(_skipWSOrEnd, "was expecting comma to separate " + this.f9063x.j() + " entries");
                }
                _skipWSOrEnd = _skipWS();
                if ((this.f9037a & f9230l0) != 0 && (_skipWSOrEnd == 93 || _skipWSOrEnd == 125)) {
                    _closeScope(_skipWSOrEnd);
                    return null;
                }
            }
            if (!this.f9063x.g()) {
                _updateLocation();
                _nextTokenNotInObject(_skipWSOrEnd);
                return null;
            }
            _updateNameLocation();
            String _parseName = _parseName(_skipWSOrEnd);
            this.f9063x.t(_parseName);
            this.f9076b = hVar3;
            int _skipColon = _skipColon();
            _updateLocation();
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
                _matchFalse();
                hVar = h.VALUE_FALSE;
            } else if (_skipColon == 110) {
                _matchNull();
                hVar = h.VALUE_NULL;
            } else if (_skipColon == 116) {
                _matchTrue();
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
        if (_skipWSOrEnd == 93) {
            _closeArrayScope();
            h hVar4 = h.END_ARRAY;
            this.f9076b = hVar4;
            return hVar4;
        } else if (_skipWSOrEnd == 125) {
            _closeObjectScope();
            h hVar5 = h.END_OBJECT;
            this.f9076b = hVar5;
            return hVar5;
        } else {
            if (this.f9063x.o()) {
                if (_skipWSOrEnd != 44) {
                    _reportUnexpectedChar(_skipWSOrEnd, "was expecting comma to separate " + this.f9063x.j() + " entries");
                }
                _skipWSOrEnd = _skipWS();
                if ((this.f9037a & f9230l0) != 0 && (_skipWSOrEnd == 93 || _skipWSOrEnd == 125)) {
                    return _closeScope(_skipWSOrEnd);
                }
            }
            if (!this.f9063x.g()) {
                _updateLocation();
                return _nextTokenNotInObject(_skipWSOrEnd);
            }
            _updateNameLocation();
            this.f9063x.t(_parseName(_skipWSOrEnd));
            this.f9076b = hVar3;
            int _skipColon = _skipColon();
            _updateLocation();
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
                _matchFalse();
                hVar = h.VALUE_FALSE;
            } else if (_skipColon == 110) {
                _matchNull();
                hVar = h.VALUE_NULL;
            } else if (_skipColon == 116) {
                _matchTrue();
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
    public void _reportInvalidOther(int i10, int i11) throws e {
        this.f9055p = i11;
        _reportInvalidOther(i10);
    }

    /* access modifiers changed from: protected */
    public void _reportInvalidToken(String str) throws IOException {
        _reportInvalidToken(str, "'null', 'true', 'false' or NaN");
    }

    /* access modifiers changed from: protected */
    public void _reportInvalidToken(String str, String str2) throws IOException {
        StringBuilder sb2 = new StringBuilder(str);
        while (true) {
            if (this.f9055p >= this.f9056q && !_loadMore()) {
                break;
            }
            byte[] bArr = this.f9234h0;
            int i10 = this.f9055p;
            this.f9055p = i10 + 1;
            char _decodeCharForError = (char) _decodeCharForError(bArr[i10]);
            if (Character.isJavaIdentifierPart(_decodeCharForError)) {
                sb2.append(_decodeCharForError);
                if (sb2.length() >= 256) {
                    sb2.append("...");
                    break;
                }
            } else {
                break;
            }
        }
        _reportError("Unrecognized token '%s': was expecting %s", sb2, str2);
    }
}
