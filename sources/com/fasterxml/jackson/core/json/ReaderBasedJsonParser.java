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
import com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer;
import com.fasterxml.jackson.core.util.ByteArrayBuilder;
import com.fasterxml.jackson.core.util.l;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.pokerstars.mpsrv.mpsrvConstants;
import java.io.IOException;
import java.io.OutputStream;
import java.io.Reader;

public class ReaderBasedJsonParser extends ParserBase {

    /* renamed from: i0  reason: collision with root package name */
    protected static final int f9206i0 = JsonParser.a.ALLOW_TRAILING_COMMA.getMask();

    /* renamed from: j0  reason: collision with root package name */
    protected static final int[] f9207j0 = a.g();
    protected Reader R;
    protected char[] S;
    protected boolean T;
    protected i X;
    protected final CharsToNameCanonicalizer Y;
    protected final int Z;

    /* renamed from: a0  reason: collision with root package name */
    protected boolean f9208a0;

    /* renamed from: f0  reason: collision with root package name */
    protected long f9209f0;

    /* renamed from: g0  reason: collision with root package name */
    protected int f9210g0;

    /* renamed from: h0  reason: collision with root package name */
    protected int f9211h0;

    public ReaderBasedJsonParser(IOContext iOContext, int i10, Reader reader, i iVar, CharsToNameCanonicalizer charsToNameCanonicalizer, char[] cArr, int i11, int i12, boolean z10) {
        super(iOContext, i10);
        this.R = reader;
        this.S = cArr;
        this.f9055p = i11;
        this.f9056q = i12;
        this.X = iVar;
        this.Y = charsToNameCanonicalizer;
        this.Z = charsToNameCanonicalizer.k();
        this.T = z10;
    }

    private final void _checkMatchEnd(String str, int i10, int i11) throws IOException {
        if (Character.isJavaIdentifierPart((char) i11)) {
            _reportInvalidToken(str.substring(0, i10));
        }
    }

    private void _closeScope(int i10) throws e {
        if (i10 == 93) {
            _updateLocation();
            if (!this.f9063x.f()) {
                _reportMismatchedEndMarker(i10, '}');
            }
            this.f9063x = this.f9063x.k();
            this.f9076b = h.END_ARRAY;
        }
        if (i10 == 125) {
            _updateLocation();
            if (!this.f9063x.g()) {
                _reportMismatchedEndMarker(i10, ']');
            }
            this.f9063x = this.f9063x.k();
            this.f9076b = h.END_OBJECT;
        }
    }

    private String _handleOddName2(int i10, int i11, int[] iArr) throws IOException {
        this.f9065z.A(this.S, i10, this.f9055p - i10);
        char[] r10 = this.f9065z.r();
        int s10 = this.f9065z.s();
        int length = iArr.length;
        while (true) {
            if (this.f9055p >= this.f9056q && !_loadMore()) {
                break;
            }
            char c10 = this.S[this.f9055p];
            if (c10 > length) {
                if (!Character.isJavaIdentifierPart(c10)) {
                    break;
                }
            } else if (iArr[c10] != 0) {
                break;
            }
            this.f9055p++;
            i11 = (i11 * 33) + c10;
            int i12 = s10 + 1;
            r10[s10] = c10;
            if (i12 >= r10.length) {
                r10 = this.f9065z.p();
                s10 = 0;
            } else {
                s10 = i12;
            }
        }
        this.f9065z.E(s10);
        l lVar = this.f9065z;
        return this.Y.j(lVar.t(), lVar.u(), lVar.F(), i11);
    }

    private final void _isNextTokenNameYes(int i10) throws IOException {
        this.f9076b = h.FIELD_NAME;
        _updateLocation();
        if (i10 == 34) {
            this.f9208a0 = true;
            this.f9064y = h.VALUE_STRING;
        } else if (i10 == 45) {
            this.f9064y = _parseNegNumber();
        } else if (i10 == 91) {
            this.f9064y = h.START_ARRAY;
        } else if (i10 == 102) {
            _matchToken(mpsrvConstants.PYRC2LFalse, 1);
            this.f9064y = h.VALUE_FALSE;
        } else if (i10 == 110) {
            _matchToken("null", 1);
            this.f9064y = h.VALUE_NULL;
        } else if (i10 == 116) {
            _matchToken(mpsrvConstants.PYRC2LTrue, 1);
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
                    this.f9064y = _handleOddValue(i10);
                    return;
            }
        } else {
            this.f9064y = h.START_OBJECT;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0026, code lost:
        r0 = r0 + 1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void _matchFalse() throws java.io.IOException {
        /*
            r5 = this;
            int r0 = r5.f9055p
            int r1 = r0 + 4
            int r2 = r5.f9056q
            r3 = 1
            if (r1 >= r2) goto L_0x0038
            char[] r1 = r5.S
            char r2 = r1[r0]
            r4 = 97
            if (r2 != r4) goto L_0x0038
            int r0 = r0 + r3
            char r2 = r1[r0]
            r4 = 108(0x6c, float:1.51E-43)
            if (r2 != r4) goto L_0x0038
            int r0 = r0 + r3
            char r2 = r1[r0]
            r4 = 115(0x73, float:1.61E-43)
            if (r2 != r4) goto L_0x0038
            int r0 = r0 + r3
            char r2 = r1[r0]
            r4 = 101(0x65, float:1.42E-43)
            if (r2 != r4) goto L_0x0038
            int r0 = r0 + r3
            char r1 = r1[r0]
            r2 = 48
            if (r1 < r2) goto L_0x0035
            r2 = 93
            if (r1 == r2) goto L_0x0035
            r2 = 125(0x7d, float:1.75E-43)
            if (r1 != r2) goto L_0x0038
        L_0x0035:
            r5.f9055p = r0
            return
        L_0x0038:
            java.lang.String r0 = "false"
            r5._matchToken(r0, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.json.ReaderBasedJsonParser._matchFalse():void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:8:0x001d, code lost:
        r0 = r0 + 1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void _matchNull() throws java.io.IOException {
        /*
            r5 = this;
            int r0 = r5.f9055p
            int r1 = r0 + 3
            int r2 = r5.f9056q
            r3 = 1
            if (r1 >= r2) goto L_0x002f
            char[] r1 = r5.S
            char r2 = r1[r0]
            r4 = 117(0x75, float:1.64E-43)
            if (r2 != r4) goto L_0x002f
            int r0 = r0 + r3
            char r2 = r1[r0]
            r4 = 108(0x6c, float:1.51E-43)
            if (r2 != r4) goto L_0x002f
            int r0 = r0 + r3
            char r2 = r1[r0]
            if (r2 != r4) goto L_0x002f
            int r0 = r0 + r3
            char r1 = r1[r0]
            r2 = 48
            if (r1 < r2) goto L_0x002c
            r2 = 93
            if (r1 == r2) goto L_0x002c
            r2 = 125(0x7d, float:1.75E-43)
            if (r1 != r2) goto L_0x002f
        L_0x002c:
            r5.f9055p = r0
            return
        L_0x002f:
            java.lang.String r0 = "null"
            r5._matchToken(r0, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.json.ReaderBasedJsonParser._matchNull():void");
    }

    private final void _matchToken2(String str, int i10) throws IOException {
        int i11;
        char c10;
        int length = str.length();
        do {
            if ((this.f9055p >= this.f9056q && !_loadMore()) || this.S[this.f9055p] != str.charAt(i10)) {
                _reportInvalidToken(str.substring(0, i10));
            }
            i11 = this.f9055p + 1;
            this.f9055p = i11;
            i10++;
        } while (i10 < length);
        if ((i11 < this.f9056q || _loadMore()) && (c10 = this.S[this.f9055p]) >= '0' && c10 != ']' && c10 != '}') {
            _checkMatchEnd(str, i10, c10);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:8:0x001f, code lost:
        r0 = r0 + 1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void _matchTrue() throws java.io.IOException {
        /*
            r5 = this;
            int r0 = r5.f9055p
            int r1 = r0 + 3
            int r2 = r5.f9056q
            r3 = 1
            if (r1 >= r2) goto L_0x0031
            char[] r1 = r5.S
            char r2 = r1[r0]
            r4 = 114(0x72, float:1.6E-43)
            if (r2 != r4) goto L_0x0031
            int r0 = r0 + r3
            char r2 = r1[r0]
            r4 = 117(0x75, float:1.64E-43)
            if (r2 != r4) goto L_0x0031
            int r0 = r0 + r3
            char r2 = r1[r0]
            r4 = 101(0x65, float:1.42E-43)
            if (r2 != r4) goto L_0x0031
            int r0 = r0 + r3
            char r1 = r1[r0]
            r2 = 48
            if (r1 < r2) goto L_0x002e
            r2 = 93
            if (r1 == r2) goto L_0x002e
            r2 = 125(0x7d, float:1.75E-43)
            if (r1 != r2) goto L_0x0031
        L_0x002e:
            r5.f9055p = r0
            return
        L_0x0031:
            java.lang.String r0 = "true"
            r5._matchToken(r0, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.json.ReaderBasedJsonParser._matchTrue():void");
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
            this.f9208a0 = true;
            h hVar = h.VALUE_STRING;
            this.f9076b = hVar;
            return hVar;
        }
        if (i10 != 44) {
            if (i10 == 45) {
                h _parseNegNumber = _parseNegNumber();
                this.f9076b = _parseNegNumber;
                return _parseNegNumber;
            } else if (i10 == 91) {
                this.f9063x = this.f9063x.l(this.f9061v, this.f9062w);
                h hVar2 = h.START_ARRAY;
                this.f9076b = hVar2;
                return hVar2;
            } else if (i10 != 93) {
                if (i10 == 102) {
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
                    }
                    h _handleOddValue = _handleOddValue(i10);
                    this.f9076b = _handleOddValue;
                    return _handleOddValue;
                } else {
                    this.f9063x = this.f9063x.m(this.f9061v, this.f9062w);
                    h hVar6 = h.START_OBJECT;
                    this.f9076b = hVar6;
                    return hVar6;
                }
            }
        }
        if (n1(JsonParser.a.ALLOW_MISSING_VALUES)) {
            this.f9055p--;
            h hVar7 = h.VALUE_NULL;
            this.f9076b = hVar7;
            return hVar7;
        }
        h _handleOddValue2 = _handleOddValue(i10);
        this.f9076b = _handleOddValue2;
        return _handleOddValue2;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0035, code lost:
        if (r9 == 'E') goto L_0x0037;
     */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x0077  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x0088  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final com.fasterxml.jackson.core.h _parseFloat(int r9, int r10, int r11, boolean r12, int r13) throws java.io.IOException {
        /*
            r8 = this;
            int r0 = r8.f9056q
            r1 = 57
            r2 = 48
            r3 = 0
            r4 = 46
            if (r9 != r4) goto L_0x002d
            r9 = 0
        L_0x000c:
            if (r11 < r0) goto L_0x0013
            com.fasterxml.jackson.core.h r9 = r8._parseNumber2(r12, r10)
            return r9
        L_0x0013:
            char[] r4 = r8.S
            int r5 = r11 + 1
            char r11 = r4[r11]
            if (r11 < r2) goto L_0x0022
            if (r11 <= r1) goto L_0x001e
            goto L_0x0022
        L_0x001e:
            int r9 = r9 + 1
            r11 = r5
            goto L_0x000c
        L_0x0022:
            if (r9 != 0) goto L_0x0029
            java.lang.String r4 = "Decimal point not followed by a digit"
            r8.G1(r11, r4)
        L_0x0029:
            r7 = r11
            r11 = r9
            r9 = r7
            goto L_0x002f
        L_0x002d:
            r5 = r11
            r11 = 0
        L_0x002f:
            r4 = 101(0x65, float:1.42E-43)
            if (r9 == r4) goto L_0x0037
            r4 = 69
            if (r9 != r4) goto L_0x007c
        L_0x0037:
            if (r5 < r0) goto L_0x0040
            r8.f9055p = r10
            com.fasterxml.jackson.core.h r9 = r8._parseNumber2(r12, r10)
            return r9
        L_0x0040:
            char[] r9 = r8.S
            int r4 = r5 + 1
            char r5 = r9[r5]
            r6 = 45
            if (r5 == r6) goto L_0x0052
            r6 = 43
            if (r5 != r6) goto L_0x004f
            goto L_0x0052
        L_0x004f:
            r9 = r5
        L_0x0050:
            r5 = r4
            goto L_0x005f
        L_0x0052:
            if (r4 < r0) goto L_0x005b
            r8.f9055p = r10
            com.fasterxml.jackson.core.h r9 = r8._parseNumber2(r12, r10)
            return r9
        L_0x005b:
            int r5 = r4 + 1
            char r9 = r9[r4]
        L_0x005f:
            if (r9 > r1) goto L_0x0075
            if (r9 < r2) goto L_0x0075
            int r3 = r3 + 1
            if (r5 < r0) goto L_0x006e
            r8.f9055p = r10
            com.fasterxml.jackson.core.h r9 = r8._parseNumber2(r12, r10)
            return r9
        L_0x006e:
            char[] r9 = r8.S
            int r4 = r5 + 1
            char r9 = r9[r5]
            goto L_0x0050
        L_0x0075:
            if (r3 != 0) goto L_0x007c
            java.lang.String r0 = "Exponent indicator not followed by a digit"
            r8.G1(r9, r0)
        L_0x007c:
            int r5 = r5 + -1
            r8.f9055p = r5
            com.fasterxml.jackson.core.json.JsonReadContext r0 = r8.f9063x
            boolean r0 = r0.h()
            if (r0 == 0) goto L_0x008b
            r8._verifyRootSpace(r9)
        L_0x008b:
            int r5 = r5 - r10
            com.fasterxml.jackson.core.util.l r9 = r8.f9065z
            char[] r0 = r8.S
            r9.A(r0, r10, r5)
            com.fasterxml.jackson.core.h r9 = r8.V1(r12, r13, r11, r3)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.json.ReaderBasedJsonParser._parseFloat(int, int, int, boolean, int):com.fasterxml.jackson.core.h");
    }

    private String _parseName2(int i10, int i11, int i12) throws IOException {
        this.f9065z.A(this.S, i10, this.f9055p - i10);
        char[] r10 = this.f9065z.r();
        int s10 = this.f9065z.s();
        while (true) {
            if (this.f9055p >= this.f9056q && !_loadMore()) {
                _reportInvalidEOF(" in field name", h.FIELD_NAME);
            }
            char[] cArr = this.S;
            int i13 = this.f9055p;
            this.f9055p = i13 + 1;
            char c10 = cArr[i13];
            if (c10 <= '\\') {
                if (c10 == '\\') {
                    c10 = _decodeEscaped();
                } else if (c10 <= i12) {
                    if (c10 == i12) {
                        this.f9065z.E(s10);
                        l lVar = this.f9065z;
                        return this.Y.j(lVar.t(), lVar.u(), lVar.F(), i11);
                    } else if (c10 < ' ') {
                        _throwUnquotedSpace(c10, AppMeasurementSdk.ConditionalUserProperty.NAME);
                    }
                }
            }
            i11 = (i11 * 33) + c10;
            int i14 = s10 + 1;
            r10[s10] = c10;
            if (i14 >= r10.length) {
                r10 = this.f9065z.p();
                s10 = 0;
            } else {
                s10 = i14;
            }
        }
    }

    private final h _parseNumber2(boolean z10, int i10) throws IOException {
        int i11;
        char c10;
        boolean z11;
        int i12;
        char c11;
        char X1;
        int i13;
        if (z10) {
            i10++;
        }
        this.f9055p = i10;
        char[] m10 = this.f9065z.m();
        int i14 = 0;
        if (z10) {
            m10[0] = '-';
            i11 = 1;
        } else {
            i11 = 0;
        }
        int i15 = this.f9055p;
        if (i15 < this.f9056q) {
            char[] cArr = this.S;
            this.f9055p = i15 + 1;
            c10 = cArr[i15];
        } else {
            c10 = Y1("No digit following minus sign", h.VALUE_NUMBER_INT);
        }
        if (c10 == '0') {
            c10 = _verifyNoLeadingZeroes();
        }
        int i16 = 0;
        while (true) {
            if (c10 >= '0' && c10 <= '9') {
                i16++;
                if (i11 >= m10.length) {
                    m10 = this.f9065z.p();
                    i11 = 0;
                }
                int i17 = i11 + 1;
                m10[i11] = c10;
                if (this.f9055p >= this.f9056q && !_loadMore()) {
                    i11 = i17;
                    c10 = 0;
                    z11 = true;
                    break;
                }
                char[] cArr2 = this.S;
                int i18 = this.f9055p;
                this.f9055p = i18 + 1;
                c10 = cArr2[i18];
                i11 = i17;
            } else {
                z11 = false;
            }
        }
        z11 = false;
        if (i16 == 0) {
            return _handleInvalidNumberStart(c10, z10);
        }
        if (c10 == '.') {
            if (i11 >= m10.length) {
                m10 = this.f9065z.p();
                i11 = 0;
            }
            m10[i11] = c10;
            int i19 = i11 + 1;
            i12 = 0;
            while (true) {
                if (this.f9055p >= this.f9056q && !_loadMore()) {
                    z11 = true;
                    break;
                }
                char[] cArr3 = this.S;
                int i20 = this.f9055p;
                this.f9055p = i20 + 1;
                c10 = cArr3[i20];
                if (c10 < '0' || c10 > '9') {
                    break;
                }
                i12++;
                if (i11 >= m10.length) {
                    m10 = this.f9065z.p();
                    i11 = 0;
                }
                m10[i11] = c10;
                i19 = i11 + 1;
            }
            if (i12 == 0) {
                G1(c10, "Decimal point not followed by a digit");
            }
        } else {
            i12 = 0;
        }
        if (c10 == 'e' || c10 == 'E') {
            if (i11 >= m10.length) {
                m10 = this.f9065z.p();
                i11 = 0;
            }
            int i21 = i11 + 1;
            m10[i11] = c10;
            int i22 = this.f9055p;
            if (i22 < this.f9056q) {
                char[] cArr4 = this.S;
                this.f9055p = i22 + 1;
                c11 = cArr4[i22];
            } else {
                c11 = X1("expected a digit for number exponent");
            }
            if (c11 == '-' || c11 == '+') {
                if (i21 >= m10.length) {
                    m10 = this.f9065z.p();
                    i21 = 0;
                }
                int i23 = i21 + 1;
                m10[i21] = c11;
                int i24 = this.f9055p;
                if (i24 < this.f9056q) {
                    char[] cArr5 = this.S;
                    this.f9055p = i24 + 1;
                    X1 = cArr5[i24];
                } else {
                    X1 = X1("expected a digit for number exponent");
                }
                i21 = i23;
            }
            char c12 = c11;
            int i25 = 0;
            while (true) {
                if (c10 <= '9' && c10 >= '0') {
                    i25++;
                    if (i21 >= m10.length) {
                        m10 = this.f9065z.p();
                        i21 = 0;
                    }
                    i13 = i21 + 1;
                    m10[i21] = c10;
                    if (this.f9055p >= this.f9056q && !_loadMore()) {
                        i14 = i25;
                        z11 = true;
                        break;
                    }
                    char[] cArr6 = this.S;
                    int i26 = this.f9055p;
                    this.f9055p = i26 + 1;
                    c12 = cArr6[i26];
                    i21 = i13;
                } else {
                    i14 = i25;
                    i13 = i21;
                }
            }
            i14 = i25;
            i13 = i21;
            if (i14 == 0) {
                G1(c10, "Exponent indicator not followed by a digit");
            }
        }
        if (!z11) {
            this.f9055p--;
            if (this.f9063x.h()) {
                _verifyRootSpace(c10);
            }
        }
        this.f9065z.E(i11);
        return T1(z10, i16, i12, i14);
    }

    private final int _skipAfterComma2() throws IOException {
        char c10;
        while (true) {
            if (this.f9055p < this.f9056q || _loadMore()) {
                char[] cArr = this.S;
                int i10 = this.f9055p;
                int i11 = i10 + 1;
                this.f9055p = i11;
                c10 = cArr[i10];
                if (c10 > ' ') {
                    if (c10 == '/') {
                        _skipComment();
                    } else if (c10 != '#' || !_skipYAMLComment()) {
                        return c10;
                    }
                } else if (c10 < ' ') {
                    if (c10 == 10) {
                        this.f9058s++;
                        this.f9059t = i11;
                    } else if (c10 == 13) {
                        _skipCR();
                    } else if (c10 != 9) {
                        _throwInvalidSpace(c10);
                    }
                }
            } else {
                throw _constructError("Unexpected end-of-input within/between " + this.f9063x.j() + " entries");
            }
        }
        return c10;
    }

    private void _skipCComment() throws IOException {
        while (true) {
            if (this.f9055p >= this.f9056q && !_loadMore()) {
                break;
            }
            char[] cArr = this.S;
            int i10 = this.f9055p;
            int i11 = i10 + 1;
            this.f9055p = i11;
            char c10 = cArr[i10];
            if (c10 <= '*') {
                if (c10 == '*') {
                    if (i11 >= this.f9056q && !_loadMore()) {
                        break;
                    }
                    char[] cArr2 = this.S;
                    int i12 = this.f9055p;
                    if (cArr2[i12] == '/') {
                        this.f9055p = i12 + 1;
                        return;
                    }
                } else if (c10 < ' ') {
                    if (c10 == 10) {
                        this.f9058s++;
                        this.f9059t = i11;
                    } else if (c10 == 13) {
                        _skipCR();
                    } else if (c10 != 9) {
                        _throwInvalidSpace(c10);
                    }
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
        char[] cArr = this.S;
        char c10 = cArr[i10];
        if (c10 == ':') {
            int i11 = i10 + 1;
            this.f9055p = i11;
            char c11 = cArr[i11];
            if (c11 <= ' ') {
                if (c11 == ' ' || c11 == 9) {
                    int i12 = i11 + 1;
                    this.f9055p = i12;
                    char c12 = cArr[i12];
                    if (c12 > ' ') {
                        if (c12 == '/' || c12 == '#') {
                            return _skipColon2(true);
                        }
                        this.f9055p = i12 + 1;
                        return c12;
                    }
                }
                return _skipColon2(true);
            } else if (c11 == '/' || c11 == '#') {
                return _skipColon2(true);
            } else {
                this.f9055p = i11 + 1;
                return c11;
            }
        } else {
            if (c10 == ' ' || c10 == 9) {
                int i13 = i10 + 1;
                this.f9055p = i13;
                c10 = cArr[i13];
            }
            if (c10 != ':') {
                return _skipColon2(false);
            }
            int i14 = this.f9055p + 1;
            this.f9055p = i14;
            char c13 = cArr[i14];
            if (c13 <= ' ') {
                if (c13 == ' ' || c13 == 9) {
                    int i15 = i14 + 1;
                    this.f9055p = i15;
                    char c14 = cArr[i15];
                    if (c14 > ' ') {
                        if (c14 == '/' || c14 == '#') {
                            return _skipColon2(true);
                        }
                        this.f9055p = i15 + 1;
                        return c14;
                    }
                }
                return _skipColon2(true);
            } else if (c13 == '/' || c13 == '#') {
                return _skipColon2(true);
            } else {
                this.f9055p = i14 + 1;
                return c13;
            }
        }
    }

    private final int _skipColon2(boolean z10) throws IOException {
        while (true) {
            if (this.f9055p < this.f9056q || _loadMore()) {
                char[] cArr = this.S;
                int i10 = this.f9055p;
                int i11 = i10 + 1;
                this.f9055p = i11;
                char c10 = cArr[i10];
                if (c10 > ' ') {
                    if (c10 == '/') {
                        _skipComment();
                    } else if (c10 != '#' || !_skipYAMLComment()) {
                        if (z10) {
                            return c10;
                        }
                        if (c10 != ':') {
                            _reportUnexpectedChar(c10, "was expecting a colon to separate field name and value");
                        }
                        z10 = true;
                    }
                } else if (c10 < ' ') {
                    if (c10 == 10) {
                        this.f9058s++;
                        this.f9059t = i11;
                    } else if (c10 == 13) {
                        _skipCR();
                    } else if (c10 != 9) {
                        _throwInvalidSpace(c10);
                    }
                }
            } else {
                _reportInvalidEOF(" within/between " + this.f9063x.j() + " entries", (h) null);
                return -1;
            }
        }
    }

    private final int _skipColonFast(int i10) throws IOException {
        boolean z10;
        char[] cArr = this.S;
        int i11 = i10 + 1;
        char c10 = cArr[i10];
        if (c10 == ':') {
            int i12 = i11 + 1;
            char c11 = cArr[i11];
            if (c11 > ' ') {
                if (!(c11 == '/' || c11 == '#')) {
                    this.f9055p = i12;
                    return c11;
                }
            } else if (c11 == ' ' || c11 == 9) {
                int i13 = i12 + 1;
                char c12 = cArr[i12];
                if (c12 <= ' ' || c12 == '/' || c12 == '#') {
                    i12 = i13;
                } else {
                    this.f9055p = i13;
                    return c12;
                }
            }
            this.f9055p = i12 - 1;
            return _skipColon2(true);
        }
        if (c10 == ' ' || c10 == 9) {
            char c13 = cArr[i11];
            i11++;
            c10 = c13;
        }
        if (c10 == ':') {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            int i14 = i11 + 1;
            char c14 = cArr[i11];
            if (c14 > ' ') {
                if (!(c14 == '/' || c14 == '#')) {
                    this.f9055p = i14;
                    return c14;
                }
            } else if (c14 == ' ' || c14 == 9) {
                i11 = i14 + 1;
                char c15 = cArr[i14];
                if (!(c15 <= ' ' || c15 == '/' || c15 == '#')) {
                    this.f9055p = i11;
                    return c15;
                }
            }
            i11 = i14;
        }
        this.f9055p = i11 - 1;
        return _skipColon2(z10);
    }

    private final int _skipComma(int i10) throws IOException {
        if (i10 != 44) {
            _reportUnexpectedChar(i10, "was expecting comma to separate " + this.f9063x.j() + " entries");
        }
        while (true) {
            int i11 = this.f9055p;
            if (i11 >= this.f9056q) {
                return _skipAfterComma2();
            }
            char[] cArr = this.S;
            int i12 = i11 + 1;
            this.f9055p = i12;
            char c10 = cArr[i11];
            if (c10 > ' ') {
                if (c10 != '/' && c10 != '#') {
                    return c10;
                }
                this.f9055p = i12 - 1;
                return _skipAfterComma2();
            } else if (c10 < ' ') {
                if (c10 == 10) {
                    this.f9058s++;
                    this.f9059t = i12;
                } else if (c10 == 13) {
                    _skipCR();
                } else if (c10 != 9) {
                    _throwInvalidSpace(c10);
                }
            }
        }
    }

    private void _skipComment() throws IOException {
        if (!n1(JsonParser.a.ALLOW_COMMENTS)) {
            _reportUnexpectedChar(47, "maybe a (non-standard) comment? (not recognized as one since Feature 'ALLOW_COMMENTS' not enabled for parser)");
        }
        if (this.f9055p >= this.f9056q && !_loadMore()) {
            _reportInvalidEOF(" in a comment", (h) null);
        }
        char[] cArr = this.S;
        int i10 = this.f9055p;
        this.f9055p = i10 + 1;
        char c10 = cArr[i10];
        if (c10 == '/') {
            _skipLine();
        } else if (c10 == '*') {
            _skipCComment();
        } else {
            _reportUnexpectedChar(c10, "was expecting either '*' or '/' for a comment");
        }
    }

    private void _skipLine() throws IOException {
        while (true) {
            if (this.f9055p < this.f9056q || _loadMore()) {
                char[] cArr = this.S;
                int i10 = this.f9055p;
                int i11 = i10 + 1;
                this.f9055p = i11;
                char c10 = cArr[i10];
                if (c10 < ' ') {
                    if (c10 == 10) {
                        this.f9058s++;
                        this.f9059t = i11;
                        return;
                    } else if (c10 == 13) {
                        _skipCR();
                        return;
                    } else if (c10 != 9) {
                        _throwInvalidSpace(c10);
                    }
                }
            } else {
                return;
            }
        }
    }

    private final int _skipWSOrEnd() throws IOException {
        if (this.f9055p >= this.f9056q && !_loadMore()) {
            return _eofAsNextChar();
        }
        char[] cArr = this.S;
        int i10 = this.f9055p;
        int i11 = i10 + 1;
        this.f9055p = i11;
        char c10 = cArr[i10];
        if (c10 <= ' ') {
            if (c10 != ' ') {
                if (c10 == 10) {
                    this.f9058s++;
                    this.f9059t = i11;
                } else if (c10 == 13) {
                    _skipCR();
                } else if (c10 != 9) {
                    _throwInvalidSpace(c10);
                }
            }
            while (true) {
                int i12 = this.f9055p;
                if (i12 >= this.f9056q) {
                    return _skipWSOrEnd2();
                }
                char[] cArr2 = this.S;
                int i13 = i12 + 1;
                this.f9055p = i13;
                char c11 = cArr2[i12];
                if (c11 > ' ') {
                    if (c11 != '/' && c11 != '#') {
                        return c11;
                    }
                    this.f9055p = i13 - 1;
                    return _skipWSOrEnd2();
                } else if (c11 != ' ') {
                    if (c11 == 10) {
                        this.f9058s++;
                        this.f9059t = i13;
                    } else if (c11 == 13) {
                        _skipCR();
                    } else if (c11 != 9) {
                        _throwInvalidSpace(c11);
                    }
                }
            }
        } else if (c10 != '/' && c10 != '#') {
            return c10;
        } else {
            this.f9055p = i11 - 1;
            return _skipWSOrEnd2();
        }
    }

    private int _skipWSOrEnd2() throws IOException {
        char c10;
        while (true) {
            if (this.f9055p >= this.f9056q && !_loadMore()) {
                return _eofAsNextChar();
            }
            char[] cArr = this.S;
            int i10 = this.f9055p;
            int i11 = i10 + 1;
            this.f9055p = i11;
            c10 = cArr[i10];
            if (c10 > ' ') {
                if (c10 == '/') {
                    _skipComment();
                } else if (c10 != '#' || !_skipYAMLComment()) {
                    return c10;
                }
            } else if (c10 != ' ') {
                if (c10 == 10) {
                    this.f9058s++;
                    this.f9059t = i11;
                } else if (c10 == 13) {
                    _skipCR();
                } else if (c10 != 9) {
                    _throwInvalidSpace(c10);
                }
            }
        }
        return c10;
    }

    private boolean _skipYAMLComment() throws IOException {
        if (!n1(JsonParser.a.ALLOW_YAML_COMMENTS)) {
            return false;
        }
        _skipLine();
        return true;
    }

    private final void _updateLocation() {
        int i10 = this.f9055p;
        this.f9060u = this.f9057r + ((long) i10);
        this.f9061v = this.f9058s;
        this.f9062w = i10 - this.f9059t;
    }

    private final void _updateNameLocation() {
        int i10 = this.f9055p;
        this.f9209f0 = (long) i10;
        this.f9210g0 = this.f9058s;
        this.f9211h0 = i10 - this.f9059t;
    }

    private char _verifyNLZ2() throws IOException {
        char c10;
        if ((this.f9055p >= this.f9056q && !_loadMore()) || (c10 = this.S[this.f9055p]) < '0' || c10 > '9') {
            return '0';
        }
        if (!n1(JsonParser.a.ALLOW_NUMERIC_LEADING_ZEROS)) {
            D1("Leading zeroes not allowed");
        }
        this.f9055p++;
        if (c10 == '0') {
            do {
                if (this.f9055p >= this.f9056q && !_loadMore()) {
                    break;
                }
                char[] cArr = this.S;
                int i10 = this.f9055p;
                c10 = cArr[i10];
                if (c10 < '0' || c10 > '9') {
                    return '0';
                }
                this.f9055p = i10 + 1;
            } while (c10 == '0');
        }
        return c10;
    }

    private final char _verifyNoLeadingZeroes() throws IOException {
        char c10;
        int i10 = this.f9055p;
        if (i10 >= this.f9056q || ((c10 = this.S[i10]) >= '0' && c10 <= '9')) {
            return _verifyNLZ2();
        }
        return '0';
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

    public byte[] A(Base64Variant base64Variant) throws IOException {
        byte[] bArr;
        h hVar = this.f9076b;
        if (hVar == h.VALUE_EMBEDDED_OBJECT && (bArr = this.D) != null) {
            return bArr;
        }
        if (hVar != h.VALUE_STRING) {
            _reportError("Current token (" + this.f9076b + ") not VALUE_STRING or VALUE_EMBEDDED_OBJECT, can not access as binary");
        }
        if (this.f9208a0) {
            try {
                this.D = _decodeBase64(base64Variant);
                this.f9208a0 = false;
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
        return this.X;
    }

    public JsonLocation L() {
        return new JsonLocation(_getSourceReference(), -1, ((long) this.f9055p) + this.f9057r, this.f9058s, (this.f9055p - this.f9059t) + 1);
    }

    public final String X0() throws IOException {
        h hVar = this.f9076b;
        if (hVar != h.VALUE_STRING) {
            return _getText2(hVar);
        }
        if (this.f9208a0) {
            this.f9208a0 = false;
            _finishString();
        }
        return this.f9065z.l();
    }

    /* access modifiers changed from: protected */
    @Deprecated
    public char X1(String str) throws IOException {
        return Y1(str, (h) null);
    }

    public final char[] Y0() throws IOException {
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
            } else if (this.f9208a0) {
                this.f9208a0 = false;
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

    /* access modifiers changed from: protected */
    public char Y1(String str, h hVar) throws IOException {
        if (this.f9055p >= this.f9056q && !_loadMore()) {
            _reportInvalidEOF(str, hVar);
        }
        char[] cArr = this.S;
        int i10 = this.f9055p;
        this.f9055p = i10 + 1;
        return cArr[i10];
    }

    public final int Z0() throws IOException {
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
        } else if (this.f9208a0) {
            this.f9208a0 = false;
            _finishString();
        }
        return this.f9065z.F();
    }

    /* access modifiers changed from: protected */
    public void _closeInput() throws IOException {
        if (this.R != null) {
            if (this.f9053n.k() || n1(JsonParser.a.AUTO_CLOSE_SOURCE)) {
                this.R.close();
            }
            this.R = null;
        }
    }

    /* access modifiers changed from: protected */
    public byte[] _decodeBase64(Base64Variant base64Variant) throws IOException {
        ByteArrayBuilder _getByteArrayBuilder = _getByteArrayBuilder();
        while (true) {
            if (this.f9055p >= this.f9056q) {
                _loadMoreGuaranteed();
            }
            char[] cArr = this.S;
            int i10 = this.f9055p;
            this.f9055p = i10 + 1;
            char c10 = cArr[i10];
            if (c10 > ' ') {
                int c11 = base64Variant.c(c10);
                if (c11 < 0) {
                    if (c10 == '\"') {
                        return _getByteArrayBuilder.L();
                    }
                    c11 = _decodeBase64Escape(base64Variant, c10, 0);
                    if (c11 < 0) {
                        continue;
                    }
                }
                if (this.f9055p >= this.f9056q) {
                    _loadMoreGuaranteed();
                }
                char[] cArr2 = this.S;
                int i11 = this.f9055p;
                this.f9055p = i11 + 1;
                char c12 = cArr2[i11];
                int c13 = base64Variant.c(c12);
                if (c13 < 0) {
                    c13 = _decodeBase64Escape(base64Variant, c12, 1);
                }
                int i12 = (c11 << 6) | c13;
                if (this.f9055p >= this.f9056q) {
                    _loadMoreGuaranteed();
                }
                char[] cArr3 = this.S;
                int i13 = this.f9055p;
                this.f9055p = i13 + 1;
                char c14 = cArr3[i13];
                int c15 = base64Variant.c(c14);
                if (c15 < 0) {
                    if (c15 != -2) {
                        if (c14 == '\"') {
                            _getByteArrayBuilder.a(i12 >> 4);
                            if (base64Variant.q()) {
                                this.f9055p--;
                                _handleBase64MissingPadding(base64Variant);
                            }
                            return _getByteArrayBuilder.L();
                        }
                        c15 = _decodeBase64Escape(base64Variant, c14, 2);
                    }
                    if (c15 == -2) {
                        if (this.f9055p >= this.f9056q) {
                            _loadMoreGuaranteed();
                        }
                        char[] cArr4 = this.S;
                        int i14 = this.f9055p;
                        this.f9055p = i14 + 1;
                        char c16 = cArr4[i14];
                        if (base64Variant.r(c16) || _decodeBase64Escape(base64Variant, c16, 3) == -2) {
                            _getByteArrayBuilder.a(i12 >> 4);
                        } else {
                            throw S1(base64Variant, c16, 3, "expected padding character '" + base64Variant.o() + "'");
                        }
                    }
                }
                int i15 = (i12 << 6) | c15;
                if (this.f9055p >= this.f9056q) {
                    _loadMoreGuaranteed();
                }
                char[] cArr5 = this.S;
                int i16 = this.f9055p;
                this.f9055p = i16 + 1;
                char c17 = cArr5[i16];
                int c18 = base64Variant.c(c17);
                if (c18 < 0) {
                    if (c18 != -2) {
                        if (c17 == '\"') {
                            _getByteArrayBuilder.d(i15 >> 2);
                            if (base64Variant.q()) {
                                this.f9055p--;
                                _handleBase64MissingPadding(base64Variant);
                            }
                            return _getByteArrayBuilder.L();
                        }
                        c18 = _decodeBase64Escape(base64Variant, c17, 3);
                    }
                    if (c18 == -2) {
                        _getByteArrayBuilder.d(i15 >> 2);
                    }
                }
                _getByteArrayBuilder.b((i15 << 6) | c18);
            }
        }
    }

    /* access modifiers changed from: protected */
    public char _decodeEscaped() throws IOException {
        if (this.f9055p >= this.f9056q && !_loadMore()) {
            _reportInvalidEOF(" in character escape sequence", h.VALUE_STRING);
        }
        char[] cArr = this.S;
        int i10 = this.f9055p;
        this.f9055p = i10 + 1;
        char c10 = cArr[i10];
        if (c10 == '\"' || c10 == '/' || c10 == '\\') {
            return c10;
        }
        if (c10 == 'b') {
            return 8;
        }
        if (c10 == 'f') {
            return 12;
        }
        if (c10 == 'n') {
            return 10;
        }
        if (c10 == 'r') {
            return 13;
        }
        if (c10 == 't') {
            return 9;
        }
        if (c10 != 'u') {
            return _handleUnrecognizedCharacterEscape(c10);
        }
        int i11 = 0;
        for (int i12 = 0; i12 < 4; i12++) {
            if (this.f9055p >= this.f9056q && !_loadMore()) {
                _reportInvalidEOF(" in character escape sequence", h.VALUE_STRING);
            }
            char[] cArr2 = this.S;
            int i13 = this.f9055p;
            this.f9055p = i13 + 1;
            char c11 = cArr2[i13];
            int b10 = a.b(c11);
            if (b10 < 0) {
                _reportUnexpectedChar(c11, "expected a hex-digit for character escape sequence");
            }
            i11 = (i11 << 4) | b10;
        }
        return (char) i11;
    }

    /* access modifiers changed from: protected */
    public final void _finishString() throws IOException {
        int i10 = this.f9055p;
        int i11 = this.f9056q;
        if (i10 < i11) {
            int[] iArr = f9207j0;
            int length = iArr.length;
            while (true) {
                char[] cArr = this.S;
                char c10 = cArr[i10];
                if (c10 >= length || iArr[c10] == 0) {
                    i10++;
                    if (i10 >= i11) {
                        break;
                    }
                } else if (c10 == '\"') {
                    l lVar = this.f9065z;
                    int i12 = this.f9055p;
                    lVar.A(cArr, i12, i10 - i12);
                    this.f9055p = i10 + 1;
                    return;
                }
            }
        }
        l lVar2 = this.f9065z;
        char[] cArr2 = this.S;
        int i13 = this.f9055p;
        lVar2.y(cArr2, i13, i10 - i13);
        this.f9055p = i10;
        _finishString2();
    }

    /* access modifiers changed from: protected */
    public void _finishString2() throws IOException {
        char[] r10 = this.f9065z.r();
        int s10 = this.f9065z.s();
        int[] iArr = f9207j0;
        int length = iArr.length;
        while (true) {
            if (this.f9055p >= this.f9056q && !_loadMore()) {
                _reportInvalidEOF(": was expecting closing quote for a string value", h.VALUE_STRING);
            }
            char[] cArr = this.S;
            int i10 = this.f9055p;
            this.f9055p = i10 + 1;
            char c10 = cArr[i10];
            if (c10 < length && iArr[c10] != 0) {
                if (c10 == '\"') {
                    this.f9065z.E(s10);
                    return;
                } else if (c10 == '\\') {
                    c10 = _decodeEscaped();
                } else if (c10 < ' ') {
                    _throwUnquotedSpace(c10, "string value");
                }
            }
            if (s10 >= r10.length) {
                r10 = this.f9065z.p();
                s10 = 0;
            }
            r10[s10] = c10;
            s10++;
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
        char[] m10 = this.f9065z.m();
        int s10 = this.f9065z.s();
        while (true) {
            if (this.f9055p >= this.f9056q && !_loadMore()) {
                _reportInvalidEOF(": was expecting closing quote for a string value", h.VALUE_STRING);
            }
            char[] cArr = this.S;
            int i10 = this.f9055p;
            this.f9055p = i10 + 1;
            char c10 = cArr[i10];
            if (c10 <= '\\') {
                if (c10 == '\\') {
                    c10 = _decodeEscaped();
                } else if (c10 <= '\'') {
                    if (c10 == '\'') {
                        this.f9065z.E(s10);
                        return h.VALUE_STRING;
                    } else if (c10 < ' ') {
                        _throwUnquotedSpace(c10, "string value");
                    }
                }
            }
            if (s10 >= m10.length) {
                m10 = this.f9065z.p();
                s10 = 0;
            }
            m10[s10] = c10;
            s10++;
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: InitCodeVariables
        jadx.core.utils.exceptions.JadxRuntimeException: Several immutable types in one variable: [int, char], vars: [r9v0 ?, r9v1 ?, r9v5 ?]
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVarType(InitCodeVariables.java:102)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:78)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:69)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:32)
        */
    protected com.fasterxml.jackson.core.h _handleInvalidNumberStart(
/*
Method generation error in method: com.fasterxml.jackson.core.json.ReaderBasedJsonParser._handleInvalidNumberStart(int, boolean):com.fasterxml.jackson.core.h, dex: classes.dex
    jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r9v0 ?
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
        boolean z10;
        if (i10 == 39 && n1(JsonParser.a.ALLOW_SINGLE_QUOTES)) {
            return _parseAposName();
        }
        if (!n1(JsonParser.a.ALLOW_UNQUOTED_FIELD_NAMES)) {
            _reportUnexpectedChar(i10, "was expecting double-quote to start field name");
        }
        int[] h10 = a.h();
        int length = h10.length;
        if (i10 >= length) {
            z10 = Character.isJavaIdentifierPart((char) i10);
        } else if (h10[i10] == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            _reportUnexpectedChar(i10, "was expecting either valid name character (for unquoted name) or double-quote (for quoted) to start field name");
        }
        int i11 = this.f9055p;
        int i12 = this.Z;
        int i13 = this.f9056q;
        if (i11 < i13) {
            do {
                char[] cArr = this.S;
                char c10 = cArr[i11];
                if (c10 < length) {
                    if (h10[c10] != 0) {
                        int i14 = this.f9055p - 1;
                        this.f9055p = i11;
                        return this.Y.j(cArr, i14, i11 - i14, i12);
                    }
                } else if (!Character.isJavaIdentifierPart((char) c10)) {
                    int i15 = this.f9055p - 1;
                    this.f9055p = i11;
                    return this.Y.j(this.S, i15, i11 - i15, i12);
                }
                i12 = (i12 * 33) + c10;
                i11++;
            } while (i11 < i13);
        }
        this.f9055p = i11;
        return _handleOddName2(this.f9055p - 1, i12, h10);
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0017, code lost:
        if (r4 != 44) goto L_0x0096;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0042, code lost:
        if (r3.f9063x.f() == false) goto L_0x0096;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.fasterxml.jackson.core.h _handleOddValue(int r4) throws java.io.IOException {
        /*
            r3 = this;
            r0 = 39
            if (r4 == r0) goto L_0x0089
            r0 = 73
            r1 = 1
            if (r4 == r0) goto L_0x006f
            r0 = 78
            if (r4 == r0) goto L_0x0055
            r0 = 93
            if (r4 == r0) goto L_0x003c
            r0 = 43
            if (r4 == r0) goto L_0x001b
            r0 = 44
            if (r4 == r0) goto L_0x0045
            goto L_0x0096
        L_0x001b:
            int r4 = r3.f9055p
            int r0 = r3.f9056q
            if (r4 < r0) goto L_0x002c
            boolean r4 = r3._loadMore()
            if (r4 != 0) goto L_0x002c
            com.fasterxml.jackson.core.h r4 = com.fasterxml.jackson.core.h.VALUE_NUMBER_INT
            r3._reportInvalidEOFInValue(r4)
        L_0x002c:
            char[] r4 = r3.S
            int r0 = r3.f9055p
            int r1 = r0 + 1
            r3.f9055p = r1
            char r4 = r4[r0]
            r0 = 0
            com.fasterxml.jackson.core.h r4 = r3._handleInvalidNumberStart(r4, r0)
            return r4
        L_0x003c:
            com.fasterxml.jackson.core.json.JsonReadContext r0 = r3.f9063x
            boolean r0 = r0.f()
            if (r0 != 0) goto L_0x0045
            goto L_0x0096
        L_0x0045:
            com.fasterxml.jackson.core.JsonParser$a r0 = com.fasterxml.jackson.core.JsonParser.a.ALLOW_MISSING_VALUES
            boolean r0 = r3.n1(r0)
            if (r0 == 0) goto L_0x0096
            int r4 = r3.f9055p
            int r4 = r4 - r1
            r3.f9055p = r4
            com.fasterxml.jackson.core.h r4 = com.fasterxml.jackson.core.h.VALUE_NULL
            return r4
        L_0x0055:
            java.lang.String r0 = "NaN"
            r3._matchToken(r0, r1)
            com.fasterxml.jackson.core.JsonParser$a r1 = com.fasterxml.jackson.core.JsonParser.a.ALLOW_NON_NUMERIC_NUMBERS
            boolean r1 = r3.n1(r1)
            if (r1 == 0) goto L_0x0069
            r1 = 9221120237041090560(0x7ff8000000000000, double:NaN)
            com.fasterxml.jackson.core.h r4 = r3.U1(r0, r1)
            return r4
        L_0x0069:
            java.lang.String r0 = "Non-standard token 'NaN': enable JsonParser.Feature.ALLOW_NON_NUMERIC_NUMBERS to allow"
            r3._reportError(r0)
            goto L_0x0096
        L_0x006f:
            java.lang.String r0 = "Infinity"
            r3._matchToken(r0, r1)
            com.fasterxml.jackson.core.JsonParser$a r1 = com.fasterxml.jackson.core.JsonParser.a.ALLOW_NON_NUMERIC_NUMBERS
            boolean r1 = r3.n1(r1)
            if (r1 == 0) goto L_0x0083
            r1 = 9218868437227405312(0x7ff0000000000000, double:Infinity)
            com.fasterxml.jackson.core.h r4 = r3.U1(r0, r1)
            return r4
        L_0x0083:
            java.lang.String r0 = "Non-standard token 'Infinity': enable JsonParser.Feature.ALLOW_NON_NUMERIC_NUMBERS to allow"
            r3._reportError(r0)
            goto L_0x0096
        L_0x0089:
            com.fasterxml.jackson.core.JsonParser$a r0 = com.fasterxml.jackson.core.JsonParser.a.ALLOW_SINGLE_QUOTES
            boolean r0 = r3.n1(r0)
            if (r0 == 0) goto L_0x0096
            com.fasterxml.jackson.core.h r4 = r3._handleApos()
            return r4
        L_0x0096:
            boolean r0 = java.lang.Character.isJavaIdentifierStart(r4)
            if (r0 == 0) goto L_0x00b3
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = ""
            r0.append(r1)
            char r1 = (char) r4
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "('true', 'false' or 'null')"
            r3._reportInvalidToken(r0, r1)
        L_0x00b3:
            java.lang.String r0 = "expected a valid value (number, String, array, object, 'true', 'false' or 'null')"
            r3._reportUnexpectedChar(r4, r0)
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.json.ReaderBasedJsonParser._handleOddValue(int):com.fasterxml.jackson.core.h");
    }

    /* access modifiers changed from: protected */
    public boolean _isNextTokenNameMaybe(int i10, String str) throws IOException {
        String str2;
        h hVar;
        if (i10 == 34) {
            str2 = _parseName();
        } else {
            str2 = _handleOddName(i10);
        }
        this.f9063x.t(str2);
        this.f9076b = h.FIELD_NAME;
        int _skipColon = _skipColon();
        _updateLocation();
        if (_skipColon == 34) {
            this.f9208a0 = true;
            this.f9064y = h.VALUE_STRING;
            return str.equals(str2);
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
                    hVar = _handleOddValue(_skipColon);
                    break;
            }
        } else {
            hVar = h.START_OBJECT;
        }
        this.f9064y = hVar;
        return str.equals(str2);
    }

    /* access modifiers changed from: protected */
    public boolean _loadMore() throws IOException {
        int i10 = this.f9056q;
        long j10 = (long) i10;
        this.f9057r += j10;
        this.f9059t -= i10;
        this.f9209f0 -= j10;
        Reader reader = this.R;
        if (reader != null) {
            char[] cArr = this.S;
            int read = reader.read(cArr, 0, cArr.length);
            if (read > 0) {
                this.f9055p = 0;
                this.f9056q = read;
                return true;
            }
            _closeInput();
            if (read == 0) {
                throw new IOException("Reader returned 0 characters when trying to read " + this.f9056q);
            }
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
    public final void _matchToken(String str, int i10) throws IOException {
        int i11;
        int length = str.length();
        if (this.f9055p + length >= this.f9056q) {
            _matchToken2(str, i10);
            return;
        }
        do {
            if (this.S[this.f9055p] != str.charAt(i10)) {
                _reportInvalidToken(str.substring(0, i10));
            }
            i11 = this.f9055p + 1;
            this.f9055p = i11;
            i10++;
        } while (i10 < length);
        char c10 = this.S[i11];
        if (c10 >= '0' && c10 != ']' && c10 != '}') {
            _checkMatchEnd(str, i10, c10);
        }
    }

    /* access modifiers changed from: protected */
    public String _parseAposName() throws IOException {
        int i10 = this.f9055p;
        int i11 = this.Z;
        int i12 = this.f9056q;
        if (i10 < i12) {
            int[] iArr = f9207j0;
            int length = iArr.length;
            do {
                char[] cArr = this.S;
                char c10 = cArr[i10];
                if (c10 != '\'') {
                    if (c10 < length && iArr[c10] != 0) {
                        break;
                    }
                    i11 = (i11 * 33) + c10;
                    i10++;
                } else {
                    int i13 = this.f9055p;
                    this.f9055p = i10 + 1;
                    return this.Y.j(cArr, i13, i10 - i13, i11);
                }
            } while (i10 < i12);
        }
        int i14 = this.f9055p;
        this.f9055p = i10;
        return _parseName2(i14, i11, 39);
    }

    /* access modifiers changed from: protected */
    public final String _parseName() throws IOException {
        int i10 = this.f9055p;
        int i11 = this.Z;
        int[] iArr = f9207j0;
        while (true) {
            if (i10 >= this.f9056q) {
                break;
            }
            char[] cArr = this.S;
            char c10 = cArr[i10];
            if (c10 >= iArr.length || iArr[c10] == 0) {
                i11 = (i11 * 33) + c10;
                i10++;
            } else if (c10 == '\"') {
                int i12 = this.f9055p;
                this.f9055p = i10 + 1;
                return this.Y.j(cArr, i12, i10 - i12, i11);
            }
        }
        int i13 = this.f9055p;
        this.f9055p = i10;
        return _parseName2(i13, i11, 34);
    }

    /* access modifiers changed from: protected */
    public final h _parseNegNumber() throws IOException {
        int i10 = this.f9055p;
        int i11 = i10 - 1;
        int i12 = this.f9056q;
        if (i10 >= i12) {
            return _parseNumber2(true, i11);
        }
        int i13 = i10 + 1;
        char c10 = this.S[i10];
        if (c10 > '9' || c10 < '0') {
            this.f9055p = i13;
            return _handleInvalidNumberStart(c10, true);
        } else if (c10 == '0') {
            return _parseNumber2(true, i11);
        } else {
            int i14 = 1;
            while (i13 < i12) {
                int i15 = i13 + 1;
                char c11 = this.S[i13];
                if (c11 >= '0' && c11 <= '9') {
                    i14++;
                    i13 = i15;
                } else if (c11 == '.' || c11 == 'e' || c11 == 'E') {
                    this.f9055p = i15;
                    return _parseFloat(c11, i11, i15, true, i14);
                } else {
                    int i16 = i15 - 1;
                    this.f9055p = i16;
                    if (this.f9063x.h()) {
                        _verifyRootSpace(c11);
                    }
                    this.f9065z.A(this.S, i11, i16 - i11);
                    return W1(true, i14);
                }
            }
            return _parseNumber2(true, i11);
        }
    }

    /* access modifiers changed from: protected */
    public final h _parsePosNumber(int i10) throws IOException {
        int i11 = this.f9055p;
        int i12 = i11 - 1;
        int i13 = this.f9056q;
        if (i10 == 48) {
            return _parseNumber2(false, i12);
        }
        int i14 = 1;
        while (i11 < i13) {
            int i15 = i11 + 1;
            char c10 = this.S[i11];
            if (c10 >= '0' && c10 <= '9') {
                i14++;
                i11 = i15;
            } else if (c10 == '.' || c10 == 'e' || c10 == 'E') {
                this.f9055p = i15;
                return _parseFloat(c10, i12, i15, false, i14);
            } else {
                int i16 = i15 - 1;
                this.f9055p = i16;
                if (this.f9063x.h()) {
                    _verifyRootSpace(c10);
                }
                this.f9065z.A(this.S, i12, i16 - i12);
                return W1(false, i14);
            }
        }
        this.f9055p = i12;
        return _parseNumber2(false, i12);
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0035, code lost:
        if (r10 < 0) goto L_0x015f;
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
            char[] r9 = r0.S
            int r10 = r0.f9055p
            int r11 = r10 + 1
            r0.f9055p = r11
            char r9 = r9[r10]
            r10 = 32
            if (r9 <= r10) goto L_0x015f
            int r10 = r1.c(r9)
            r11 = 34
            if (r10 >= 0) goto L_0x0039
            if (r9 != r11) goto L_0x0031
            goto L_0x0124
        L_0x0031:
            int r10 = r0._decodeBase64Escape((com.fasterxml.jackson.core.Base64Variant) r1, (char) r9, (int) r6)
            if (r10 >= 0) goto L_0x0039
            goto L_0x015f
        L_0x0039:
            if (r7 <= r4) goto L_0x0040
            int r8 = r8 + r7
            r2.write(r3, r6, r7)
            r7 = 0
        L_0x0040:
            int r9 = r0.f9055p
            int r12 = r0.f9056q
            if (r9 < r12) goto L_0x0049
            r16._loadMoreGuaranteed()
        L_0x0049:
            char[] r9 = r0.S
            int r12 = r0.f9055p
            int r13 = r12 + 1
            r0.f9055p = r13
            char r9 = r9[r12]
            int r12 = r1.c(r9)
            r13 = 1
            if (r12 >= 0) goto L_0x005e
            int r12 = r0._decodeBase64Escape((com.fasterxml.jackson.core.Base64Variant) r1, (char) r9, (int) r13)
        L_0x005e:
            int r9 = r10 << 6
            r9 = r9 | r12
            int r10 = r0.f9055p
            int r12 = r0.f9056q
            if (r10 < r12) goto L_0x006a
            r16._loadMoreGuaranteed()
        L_0x006a:
            char[] r10 = r0.S
            int r12 = r0.f9055p
            int r14 = r12 + 1
            r0.f9055p = r14
            char r10 = r10[r12]
            int r12 = r1.c(r10)
            r14 = 2
            r15 = -2
            if (r12 >= 0) goto L_0x00e8
            if (r12 == r15) goto L_0x009d
            if (r10 != r11) goto L_0x0098
            int r4 = r9 >> 4
            int r5 = r7 + 1
            byte r4 = (byte) r4
            r3[r7] = r4
            boolean r4 = r17.q()
            if (r4 == 0) goto L_0x0095
            int r4 = r0.f9055p
            int r4 = r4 - r13
            r0.f9055p = r4
            r16._handleBase64MissingPadding(r17)
        L_0x0095:
            r7 = r5
            goto L_0x0124
        L_0x0098:
            int r10 = r0._decodeBase64Escape((com.fasterxml.jackson.core.Base64Variant) r1, (char) r10, (int) r14)
            r12 = r10
        L_0x009d:
            if (r12 != r15) goto L_0x00e8
            int r10 = r0.f9055p
            int r11 = r0.f9056q
            if (r10 < r11) goto L_0x00a8
            r16._loadMoreGuaranteed()
        L_0x00a8:
            char[] r10 = r0.S
            int r11 = r0.f9055p
            int r12 = r11 + 1
            r0.f9055p = r12
            char r10 = r10[r11]
            boolean r11 = r1.r(r10)
            if (r11 != 0) goto L_0x00de
            int r11 = r0._decodeBase64Escape((com.fasterxml.jackson.core.Base64Variant) r1, (char) r10, (int) r5)
            if (r11 != r15) goto L_0x00bf
            goto L_0x00de
        L_0x00bf:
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
        L_0x00de:
            int r9 = r9 >> 4
            int r10 = r7 + 1
            byte r9 = (byte) r9
            r3[r7] = r9
            r7 = r10
            goto L_0x000e
        L_0x00e8:
            int r9 = r9 << 6
            r9 = r9 | r12
            int r10 = r0.f9055p
            int r12 = r0.f9056q
            if (r10 < r12) goto L_0x00f4
            r16._loadMoreGuaranteed()
        L_0x00f4:
            char[] r10 = r0.S
            int r12 = r0.f9055p
            int r5 = r12 + 1
            r0.f9055p = r5
            char r5 = r10[r12]
            int r10 = r1.c(r5)
            if (r10 >= 0) goto L_0x0146
            if (r10 == r15) goto L_0x0134
            if (r5 != r11) goto L_0x012d
            int r4 = r9 >> 2
            int r5 = r7 + 1
            int r9 = r4 >> 8
            byte r9 = (byte) r9
            r3[r7] = r9
            int r7 = r5 + 1
            byte r4 = (byte) r4
            r3[r5] = r4
            boolean r4 = r17.q()
            if (r4 == 0) goto L_0x0124
            int r4 = r0.f9055p
            int r4 = r4 - r13
            r0.f9055p = r4
            r16._handleBase64MissingPadding(r17)
        L_0x0124:
            r0.f9208a0 = r6
            if (r7 <= 0) goto L_0x012c
            int r8 = r8 + r7
            r2.write(r3, r6, r7)
        L_0x012c:
            return r8
        L_0x012d:
            r11 = 3
            int r5 = r0._decodeBase64Escape((com.fasterxml.jackson.core.Base64Variant) r1, (char) r5, (int) r11)
            r10 = r5
            goto L_0x0135
        L_0x0134:
            r11 = 3
        L_0x0135:
            if (r10 != r15) goto L_0x0147
            int r5 = r9 >> 2
            int r9 = r7 + 1
            int r10 = r5 >> 8
            byte r10 = (byte) r10
            r3[r7] = r10
            int r7 = r9 + 1
            byte r5 = (byte) r5
            r3[r9] = r5
            goto L_0x0160
        L_0x0146:
            r11 = 3
        L_0x0147:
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
            goto L_0x0160
        L_0x015f:
            r11 = 3
        L_0x0160:
            r5 = 3
            goto L_0x000e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.json.ReaderBasedJsonParser._readBinary(com.fasterxml.jackson.core.Base64Variant, java.io.OutputStream, byte[]):int");
    }

    /* access modifiers changed from: protected */
    public void _releaseBuffers() throws IOException {
        char[] cArr;
        super._releaseBuffers();
        this.Y.p();
        if (this.T && (cArr = this.S) != null) {
            this.S = null;
            this.f9053n.p(cArr);
        }
    }

    /* access modifiers changed from: protected */
    public void _reportInvalidToken(String str) throws IOException {
        _reportInvalidToken(str, "'null', 'true', 'false' or NaN");
    }

    /* access modifiers changed from: protected */
    public final void _skipCR() throws IOException {
        if (this.f9055p < this.f9056q || _loadMore()) {
            char[] cArr = this.S;
            int i10 = this.f9055p;
            if (cArr[i10] == 10) {
                this.f9055p = i10 + 1;
            }
        }
        this.f9058s++;
        this.f9059t = this.f9055p;
    }

    /* access modifiers changed from: protected */
    public final void _skipString() throws IOException {
        this.f9208a0 = false;
        int i10 = this.f9055p;
        int i11 = this.f9056q;
        char[] cArr = this.S;
        while (true) {
            if (i10 >= i11) {
                this.f9055p = i10;
                if (!_loadMore()) {
                    _reportInvalidEOF(": was expecting closing quote for a string value", h.VALUE_STRING);
                }
                i10 = this.f9055p;
                i11 = this.f9056q;
            }
            int i12 = i10 + 1;
            char c10 = cArr[i10];
            if (c10 <= '\\') {
                if (c10 == '\\') {
                    this.f9055p = i12;
                    _decodeEscaped();
                    i10 = this.f9055p;
                    i11 = this.f9056q;
                } else if (c10 <= '\"') {
                    if (c10 == '\"') {
                        this.f9055p = i12;
                        return;
                    } else if (c10 < ' ') {
                        this.f9055p = i12;
                        _throwUnquotedSpace(c10, "string value");
                    }
                }
            }
            i10 = i12;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0011, code lost:
        if (r0 != 8) goto L_0x0024;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int a1() throws java.io.IOException {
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
            boolean r0 = r3.f9208a0
            if (r0 == 0) goto L_0x001d
            r3.f9208a0 = r1
            r3._finishString()
        L_0x001d:
            com.fasterxml.jackson.core.util.l r0 = r3.f9065z
            int r0 = r0.u()
            return r0
        L_0x0024:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.json.ReaderBasedJsonParser.a1():int");
    }

    public JsonLocation b1() {
        if (this.f9076b == h.FIELD_NAME) {
            return new JsonLocation(_getSourceReference(), -1, this.f9057r + (this.f9209f0 - 1), this.f9210g0, this.f9211h0);
        }
        return new JsonLocation(_getSourceReference(), -1, this.f9060u - 1, this.f9061v, this.f9062w);
    }

    public final String h1() throws IOException {
        h hVar = this.f9076b;
        if (hVar == h.VALUE_STRING) {
            if (this.f9208a0) {
                this.f9208a0 = false;
                _finishString();
            }
            return this.f9065z.l();
        } else if (hVar == h.FIELD_NAME) {
            return V();
        } else {
            return super.i1((String) null);
        }
    }

    public final String i1(String str) throws IOException {
        h hVar = this.f9076b;
        if (hVar == h.VALUE_STRING) {
            if (this.f9208a0) {
                this.f9208a0 = false;
                _finishString();
            }
            return this.f9065z.l();
        } else if (hVar == h.FIELD_NAME) {
            return V();
        } else {
            return super.i1(str);
        }
    }

    public String r1() throws IOException {
        String str;
        h hVar;
        this.E = 0;
        h hVar2 = this.f9076b;
        h hVar3 = h.FIELD_NAME;
        if (hVar2 == hVar3) {
            _nextAfterName();
            return null;
        }
        if (this.f9208a0) {
            _skipString();
        }
        int _skipWSOrEnd = _skipWSOrEnd();
        if (_skipWSOrEnd < 0) {
            close();
            this.f9076b = null;
            return null;
        }
        this.D = null;
        if (_skipWSOrEnd == 93 || _skipWSOrEnd == 125) {
            _closeScope(_skipWSOrEnd);
            return null;
        }
        if (this.f9063x.o()) {
            _skipWSOrEnd = _skipComma(_skipWSOrEnd);
            if ((this.f9037a & f9206i0) != 0 && (_skipWSOrEnd == 93 || _skipWSOrEnd == 125)) {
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
        if (_skipWSOrEnd == 34) {
            str = _parseName();
        } else {
            str = _handleOddName(_skipWSOrEnd);
        }
        this.f9063x.t(str);
        this.f9076b = hVar3;
        int _skipColon = _skipColon();
        _updateLocation();
        if (_skipColon == 34) {
            this.f9208a0 = true;
            this.f9064y = h.VALUE_STRING;
            return str;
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
                    hVar = _handleOddValue(_skipColon);
                    break;
            }
        } else {
            hVar = h.START_OBJECT;
        }
        this.f9064y = hVar;
        return str;
    }

    public final String s1() throws IOException {
        if (this.f9076b == h.FIELD_NAME) {
            this.B = false;
            h hVar = this.f9064y;
            this.f9064y = null;
            this.f9076b = hVar;
            if (hVar == h.VALUE_STRING) {
                if (this.f9208a0) {
                    this.f9208a0 = false;
                    _finishString();
                }
                return this.f9065z.l();
            }
            if (hVar == h.START_ARRAY) {
                this.f9063x = this.f9063x.l(this.f9061v, this.f9062w);
            } else if (hVar == h.START_OBJECT) {
                this.f9063x = this.f9063x.m(this.f9061v, this.f9062w);
            }
            return null;
        } else if (t1() == h.VALUE_STRING) {
            return X0();
        } else {
            return null;
        }
    }

    public final h t1() throws IOException {
        h hVar;
        String str;
        h hVar2 = this.f9076b;
        h hVar3 = h.FIELD_NAME;
        if (hVar2 == hVar3) {
            return _nextAfterName();
        }
        this.E = 0;
        if (this.f9208a0) {
            _skipString();
        }
        int _skipWSOrEnd = _skipWSOrEnd();
        if (_skipWSOrEnd < 0) {
            close();
            this.f9076b = null;
            return null;
        }
        this.D = null;
        if (_skipWSOrEnd == 93 || _skipWSOrEnd == 125) {
            _closeScope(_skipWSOrEnd);
            return this.f9076b;
        }
        if (this.f9063x.o()) {
            _skipWSOrEnd = _skipComma(_skipWSOrEnd);
            if ((this.f9037a & f9206i0) != 0 && (_skipWSOrEnd == 93 || _skipWSOrEnd == 125)) {
                _closeScope(_skipWSOrEnd);
                return this.f9076b;
            }
        }
        boolean g10 = this.f9063x.g();
        if (g10) {
            _updateNameLocation();
            if (_skipWSOrEnd == 34) {
                str = _parseName();
            } else {
                str = _handleOddName(_skipWSOrEnd);
            }
            this.f9063x.t(str);
            this.f9076b = hVar3;
            _skipWSOrEnd = _skipColon();
        }
        _updateLocation();
        if (_skipWSOrEnd == 34) {
            this.f9208a0 = true;
            hVar = h.VALUE_STRING;
        } else if (_skipWSOrEnd == 45) {
            hVar = _parseNegNumber();
        } else if (_skipWSOrEnd == 91) {
            if (!g10) {
                this.f9063x = this.f9063x.l(this.f9061v, this.f9062w);
            }
            hVar = h.START_ARRAY;
        } else if (_skipWSOrEnd == 102) {
            _matchFalse();
            hVar = h.VALUE_FALSE;
        } else if (_skipWSOrEnd != 110) {
            if (_skipWSOrEnd != 116) {
                if (_skipWSOrEnd == 123) {
                    if (!g10) {
                        this.f9063x = this.f9063x.m(this.f9061v, this.f9062w);
                    }
                    hVar = h.START_OBJECT;
                } else if (_skipWSOrEnd != 125) {
                    switch (_skipWSOrEnd) {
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
                            hVar = _parsePosNumber(_skipWSOrEnd);
                            break;
                        default:
                            hVar = _handleOddValue(_skipWSOrEnd);
                            break;
                    }
                } else {
                    _reportUnexpectedChar(_skipWSOrEnd, "expected a value");
                }
            }
            _matchTrue();
            hVar = h.VALUE_TRUE;
        } else {
            _matchNull();
            hVar = h.VALUE_NULL;
        }
        if (g10) {
            this.f9064y = hVar;
            return this.f9076b;
        }
        this.f9076b = hVar;
        return hVar;
    }

    public int x1(Base64Variant base64Variant, OutputStream outputStream) throws IOException {
        if (!this.f9208a0 || this.f9076b != h.VALUE_STRING) {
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
    public void _reportInvalidToken(String str, String str2) throws IOException {
        StringBuilder sb2 = new StringBuilder(str);
        while (true) {
            if (this.f9055p >= this.f9056q && !_loadMore()) {
                break;
            }
            char c10 = this.S[this.f9055p];
            if (Character.isJavaIdentifierPart(c10)) {
                this.f9055p++;
                sb2.append(c10);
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

    public ReaderBasedJsonParser(IOContext iOContext, int i10, Reader reader, i iVar, CharsToNameCanonicalizer charsToNameCanonicalizer) {
        super(iOContext, i10);
        this.R = reader;
        this.S = iOContext.e();
        this.f9055p = 0;
        this.f9056q = 0;
        this.X = iVar;
        this.Y = charsToNameCanonicalizer;
        this.Z = charsToNameCanonicalizer.k();
        this.T = true;
    }
}
