package com.fasterxml.jackson.core.json.async;

import com.fasterxml.jackson.core.Base64Variant;
import com.fasterxml.jackson.core.JsonLocation;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.base.ParserBase;
import com.fasterxml.jackson.core.e;
import com.fasterxml.jackson.core.h;
import com.fasterxml.jackson.core.i;
import com.fasterxml.jackson.core.json.JsonReadContext;
import com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer;
import com.fasterxml.jackson.core.util.ByteArrayBuilder;
import java.io.IOException;
import java.io.OutputStream;

public abstract class NonBlockingJsonParserBase extends ParserBase {

    /* renamed from: o0  reason: collision with root package name */
    protected static final String[] f9257o0 = {"NaN", "Infinity", "+Infinity", "-Infinity"};

    /* renamed from: p0  reason: collision with root package name */
    protected static final double[] f9258p0 = {Double.NaN, Double.POSITIVE_INFINITY, Double.POSITIVE_INFINITY, Double.NEGATIVE_INFINITY};
    protected final ByteQuadsCanonicalizer R;
    protected int[] S;
    protected int T;
    protected int X;
    protected int Y;
    protected int Z;

    /* renamed from: a0  reason: collision with root package name */
    protected int f9259a0;

    /* renamed from: f0  reason: collision with root package name */
    protected int f9260f0;

    /* renamed from: g0  reason: collision with root package name */
    protected int f9261g0;

    /* renamed from: h0  reason: collision with root package name */
    protected int f9262h0;

    /* renamed from: i0  reason: collision with root package name */
    protected int f9263i0;

    /* renamed from: j0  reason: collision with root package name */
    protected int f9264j0;

    /* renamed from: k0  reason: collision with root package name */
    protected boolean f9265k0;

    /* renamed from: l0  reason: collision with root package name */
    protected int f9266l0;

    /* renamed from: m0  reason: collision with root package name */
    protected int f9267m0;

    /* renamed from: n0  reason: collision with root package name */
    protected int f9268n0;

    protected static final int _padLastQuad(int i10, int i11) {
        return i11 == 4 ? i10 : i10 | (-1 << (i11 << 3));
    }

    public byte[] A(Base64Variant base64Variant) throws IOException {
        h hVar = this.f9076b;
        if (hVar != h.VALUE_STRING) {
            _reportError("Current token (%s) not VALUE_STRING or VALUE_EMBEDDED_OBJECT, can not access as binary", hVar);
        }
        if (this.D == null) {
            ByteArrayBuilder _getByteArrayBuilder = _getByteArrayBuilder();
            _decodeBase64(X0(), _getByteArrayBuilder, base64Variant);
            this.D = _getByteArrayBuilder.L();
        }
        return this.D;
    }

    public i E() {
        return null;
    }

    public JsonLocation L() {
        int i10 = (this.f9055p - this.f9059t) + 1;
        return new JsonLocation(_getSourceReference(), this.f9057r + ((long) (this.f9055p - this.f9267m0)), -1, Math.max(this.f9058s, this.f9268n0), i10);
    }

    public String X0() throws IOException {
        h hVar = this.f9076b;
        if (hVar == h.VALUE_STRING) {
            return this.f9065z.l();
        }
        return _getText2(hVar);
    }

    public char[] Y0() throws IOException {
        h hVar = this.f9076b;
        if (hVar == null) {
            return null;
        }
        int id2 = hVar.id();
        if (id2 == 5) {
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
        } else if (id2 == 6 || id2 == 7 || id2 == 8) {
            return this.f9065z.t();
        } else {
            return this.f9076b.asCharArray();
        }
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
        if (id2 == 6 || id2 == 7 || id2 == 8) {
            return this.f9065z.F();
        }
        return this.f9076b.asCharArray().length;
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0061  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x007a  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0084  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x00bb  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x00bf  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String _addName(int[] r17, int r18, int r19) throws com.fasterxml.jackson.core.e {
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
            com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer r3 = r0.R
            java.lang.String r1 = r3.h(r4, r1, r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.json.async.NonBlockingJsonParserBase._addName(int[], int, int):java.lang.String");
    }

    /* access modifiers changed from: protected */
    public final h _closeArrayScope() throws IOException {
        int i10;
        if (!this.f9063x.f()) {
            _reportMismatchedEndMarker(93, '}');
        }
        JsonReadContext q10 = this.f9063x.e();
        this.f9063x = q10;
        if (q10.g()) {
            i10 = 3;
        } else if (q10.f()) {
            i10 = 6;
        } else {
            i10 = 1;
        }
        this.f9261g0 = i10;
        this.f9262h0 = i10;
        h hVar = h.END_ARRAY;
        this.f9076b = hVar;
        return hVar;
    }

    /* access modifiers changed from: protected */
    public void _closeInput() throws IOException {
        this.f9267m0 = 0;
        this.f9056q = 0;
    }

    /* access modifiers changed from: protected */
    public final h _closeObjectScope() throws IOException {
        int i10;
        if (!this.f9063x.g()) {
            _reportMismatchedEndMarker(125, ']');
        }
        JsonReadContext q10 = this.f9063x.e();
        this.f9063x = q10;
        if (q10.g()) {
            i10 = 3;
        } else if (q10.f()) {
            i10 = 6;
        } else {
            i10 = 1;
        }
        this.f9261g0 = i10;
        this.f9262h0 = i10;
        h hVar = h.END_OBJECT;
        this.f9076b = hVar;
        return hVar;
    }

    /* access modifiers changed from: protected */
    public final h _eofAsNextToken() throws IOException {
        this.f9261g0 = 7;
        if (!this.f9063x.h()) {
            _handleEOF();
        }
        close();
        this.f9076b = null;
        return null;
    }

    /* access modifiers changed from: protected */
    public final h _fieldComplete(String str) throws IOException {
        this.f9261g0 = 4;
        this.f9063x.t(str);
        h hVar = h.FIELD_NAME;
        this.f9076b = hVar;
        return hVar;
    }

    /* access modifiers changed from: protected */
    public final String _findName(int i10, int i11) throws e {
        int _padLastQuad = _padLastQuad(i10, i11);
        String o10 = this.R.o(_padLastQuad);
        if (o10 != null) {
            return o10;
        }
        int[] iArr = this.S;
        iArr[0] = _padLastQuad;
        return _addName(iArr, 1, i11);
    }

    /* access modifiers changed from: protected */
    public final String _getText2(h hVar) {
        int id2;
        if (hVar == null || (id2 = hVar.id()) == -1) {
            return null;
        }
        if (id2 == 5) {
            return this.f9063x.b();
        }
        if (id2 == 6 || id2 == 7 || id2 == 8) {
            return this.f9065z.l();
        }
        return hVar.asString();
    }

    /* access modifiers changed from: protected */
    public final String _nonStdToken(int i10) {
        return f9257o0[i10];
    }

    /* access modifiers changed from: protected */
    public void _releaseBuffers() throws IOException {
        super._releaseBuffers();
        this.R.y();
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
    public void _reportInvalidOther(int i10, int i11) throws e {
        this.f9055p = i11;
        _reportInvalidOther(i10);
    }

    /* access modifiers changed from: protected */
    public final h _startArrayScope() throws IOException {
        this.f9063x = this.f9063x.l(-1, -1);
        this.f9261g0 = 5;
        this.f9262h0 = 6;
        h hVar = h.START_ARRAY;
        this.f9076b = hVar;
        return hVar;
    }

    /* access modifiers changed from: protected */
    public final h _startObjectScope() throws IOException {
        this.f9063x = this.f9063x.m(-1, -1);
        this.f9261g0 = 2;
        this.f9262h0 = 3;
        h hVar = h.START_OBJECT;
        this.f9076b = hVar;
        return hVar;
    }

    /* access modifiers changed from: protected */
    public final void _updateTokenLocation() {
        this.f9061v = Math.max(this.f9058s, this.f9268n0);
        int i10 = this.f9055p;
        this.f9062w = i10 - this.f9059t;
        this.f9060u = this.f9057r + ((long) (i10 - this.f9267m0));
    }

    /* access modifiers changed from: protected */
    public final h _valueComplete(h hVar) throws IOException {
        this.f9261g0 = this.f9262h0;
        this.f9076b = hVar;
        return hVar;
    }

    /* access modifiers changed from: protected */
    public final h _valueCompleteInt(int i10, String str) throws IOException {
        this.f9065z.B(str);
        this.O = str.length();
        this.E = 1;
        this.F = i10;
        this.f9261g0 = this.f9262h0;
        h hVar = h.VALUE_NUMBER_INT;
        this.f9076b = hVar;
        return hVar;
    }

    /* access modifiers changed from: protected */
    public final h _valueNonStdNumberComplete(int i10) throws IOException {
        String str = f9257o0[i10];
        this.f9065z.B(str);
        if (!n1(JsonParser.a.ALLOW_NON_NUMERIC_NUMBERS)) {
            _reportError("Non-standard token '%s': enable JsonParser.Feature.ALLOW_NON_NUMERIC_NUMBERS to allow", str);
        }
        this.O = 0;
        this.E = 8;
        this.H = f9258p0[i10];
        this.f9261g0 = this.f9262h0;
        h hVar = h.VALUE_NUMBER_FLOAT;
        this.f9076b = hVar;
        return hVar;
    }

    public int a1() throws IOException {
        h hVar = this.f9076b;
        if (hVar == null) {
            return 0;
        }
        int id2 = hVar.id();
        if (id2 == 6 || id2 == 7 || id2 == 8) {
            return this.f9065z.u();
        }
        return 0;
    }

    public Object b0() throws IOException {
        if (this.f9076b == h.VALUE_EMBEDDED_OBJECT) {
            return this.D;
        }
        return null;
    }

    public JsonLocation b1() {
        return new JsonLocation(_getSourceReference(), this.f9060u, -1, this.f9061v, this.f9062w);
    }

    public String h1() throws IOException {
        h hVar = this.f9076b;
        if (hVar == h.VALUE_STRING) {
            return this.f9065z.l();
        }
        if (hVar == h.FIELD_NAME) {
            return V();
        }
        return super.i1((String) null);
    }

    public String i1(String str) throws IOException {
        h hVar = this.f9076b;
        if (hVar == h.VALUE_STRING) {
            return this.f9065z.l();
        }
        if (hVar == h.FIELD_NAME) {
            return V();
        }
        return super.i1(str);
    }

    public boolean k1() {
        h hVar = this.f9076b;
        if (hVar == h.VALUE_STRING) {
            return this.f9065z.v();
        }
        if (hVar == h.FIELD_NAME) {
            return this.B;
        }
        return false;
    }

    public int x1(Base64Variant base64Variant, OutputStream outputStream) throws IOException {
        byte[] A = A(base64Variant);
        outputStream.write(A);
        return A.length;
    }

    /* access modifiers changed from: protected */
    public void _reportInvalidOther(int i10) throws e {
        _reportError("Invalid UTF-8 middle byte 0x" + Integer.toHexString(i10));
    }

    /* access modifiers changed from: protected */
    public final String _findName(int i10, int i11, int i12) throws e {
        int _padLastQuad = _padLastQuad(i11, i12);
        String p10 = this.R.p(i10, _padLastQuad);
        if (p10 != null) {
            return p10;
        }
        int[] iArr = this.S;
        iArr[0] = i10;
        iArr[1] = _padLastQuad;
        return _addName(iArr, 2, i12);
    }

    /* access modifiers changed from: protected */
    public final String _findName(int i10, int i11, int i12, int i13) throws e {
        int _padLastQuad = _padLastQuad(i12, i13);
        String q10 = this.R.q(i10, i11, _padLastQuad);
        if (q10 != null) {
            return q10;
        }
        int[] iArr = this.S;
        iArr[0] = i10;
        iArr[1] = i11;
        iArr[2] = _padLastQuad(_padLastQuad, i13);
        return _addName(iArr, 3, i13);
    }
}
