package com.fasterxml.jackson.core.base;

import com.fasterxml.jackson.core.Base64Variant;
import com.fasterxml.jackson.core.JsonLocation;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.e;
import com.fasterxml.jackson.core.h;
import com.fasterxml.jackson.core.io.IOContext;
import com.fasterxml.jackson.core.io.NumberInput;
import com.fasterxml.jackson.core.json.JsonReadContext;
import com.fasterxml.jackson.core.json.b;
import com.fasterxml.jackson.core.util.ByteArrayBuilder;
import com.fasterxml.jackson.core.util.l;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Arrays;

public abstract class ParserBase extends ParserMinimalBase {
    protected char[] A;
    protected boolean B;
    protected ByteArrayBuilder C;
    protected byte[] D;
    protected int E = 0;
    protected int F;
    protected long G;
    protected double H;
    protected BigInteger I;
    protected BigDecimal K;
    protected boolean L;
    protected int O;
    protected int P;
    protected int Q;

    /* renamed from: n  reason: collision with root package name */
    protected final IOContext f9053n;

    /* renamed from: o  reason: collision with root package name */
    protected boolean f9054o;

    /* renamed from: p  reason: collision with root package name */
    protected int f9055p;

    /* renamed from: q  reason: collision with root package name */
    protected int f9056q;

    /* renamed from: r  reason: collision with root package name */
    protected long f9057r;

    /* renamed from: s  reason: collision with root package name */
    protected int f9058s = 1;

    /* renamed from: t  reason: collision with root package name */
    protected int f9059t;

    /* renamed from: u  reason: collision with root package name */
    protected long f9060u;

    /* renamed from: v  reason: collision with root package name */
    protected int f9061v = 1;

    /* renamed from: w  reason: collision with root package name */
    protected int f9062w;

    /* renamed from: x  reason: collision with root package name */
    protected JsonReadContext f9063x;

    /* renamed from: y  reason: collision with root package name */
    protected h f9064y;

    /* renamed from: z  reason: collision with root package name */
    protected final l f9065z;

    protected ParserBase(IOContext iOContext, int i10) {
        super(i10);
        b bVar;
        this.f9053n = iOContext;
        this.f9065z = iOContext.h();
        if (JsonParser.a.STRICT_DUPLICATE_DETECTION.enabledIn(i10)) {
            bVar = b.f(this);
        } else {
            bVar = null;
        }
        this.f9063x = JsonReadContext.n(bVar);
    }

    protected static int[] Q1(int[] iArr, int i10) {
        if (iArr == null) {
            return new int[i10];
        }
        return Arrays.copyOf(iArr, iArr.length + i10);
    }

    private void _parseSlowFloat(int i10) throws IOException {
        if (i10 == 16) {
            try {
                this.K = this.f9065z.h();
                this.E = 16;
            } catch (NumberFormatException e10) {
                _wrapError("Malformed numeric value (" + _longNumberDesc(this.f9065z.l()) + ")", e10);
            }
        } else {
            this.H = this.f9065z.i();
            this.E = 8;
        }
    }

    private void _parseSlowInt(int i10) throws IOException {
        String l10 = this.f9065z.l();
        try {
            int i11 = this.O;
            char[] t10 = this.f9065z.t();
            int u10 = this.f9065z.u();
            boolean z10 = this.L;
            if (z10) {
                u10++;
            }
            if (NumberInput.b(t10, u10, i11, z10)) {
                this.G = Long.parseLong(l10);
                this.E = 2;
                return;
            }
            if (i10 == 1 || i10 == 2) {
                _reportTooLongInt(i10, l10);
            }
            if (i10 != 8) {
                if (i10 != 32) {
                    this.I = new BigInteger(l10);
                    this.E = 4;
                    return;
                }
            }
            this.H = NumberInput.h(l10);
            this.E = 8;
        } catch (NumberFormatException e10) {
            _wrapError("Malformed numeric value (" + _longNumberDesc(l10) + ")", e10);
        }
    }

    public byte[] A(Base64Variant base64Variant) throws IOException {
        if (this.D == null) {
            if (this.f9076b != h.VALUE_STRING) {
                _reportError("Current token (" + this.f9076b + ") not VALUE_STRING, can not access as binary");
            }
            ByteArrayBuilder _getByteArrayBuilder = _getByteArrayBuilder();
            _decodeBase64(X0(), _getByteArrayBuilder, base64Variant);
            this.D = _getByteArrayBuilder.L();
        }
        return this.D;
    }

    @Deprecated
    public JsonParser A1(int i10) {
        int i11 = this.f9037a ^ i10;
        if (i11 != 0) {
            this.f9037a = i10;
            _checkStdFeatureChanges(i10, i11);
        }
        return this;
    }

    /* access modifiers changed from: protected */
    public void H1() throws IOException {
        int i10 = this.E;
        if ((i10 & 8) != 0) {
            this.K = NumberInput.e(X0());
        } else if ((i10 & 4) != 0) {
            this.K = new BigDecimal(this.I);
        } else if ((i10 & 2) != 0) {
            this.K = BigDecimal.valueOf(this.G);
        } else if ((i10 & 1) != 0) {
            this.K = BigDecimal.valueOf((long) this.F);
        } else {
            _throwInternal();
        }
        this.E |= 16;
    }

    /* access modifiers changed from: protected */
    public void I1() throws IOException {
        int i10 = this.E;
        if ((i10 & 16) != 0) {
            this.I = this.K.toBigInteger();
        } else if ((i10 & 2) != 0) {
            this.I = BigInteger.valueOf(this.G);
        } else if ((i10 & 1) != 0) {
            this.I = BigInteger.valueOf((long) this.F);
        } else if ((i10 & 8) != 0) {
            this.I = BigDecimal.valueOf(this.H).toBigInteger();
        } else {
            _throwInternal();
        }
        this.E |= 4;
    }

    /* access modifiers changed from: protected */
    public void J1() throws IOException {
        int i10 = this.E;
        if ((i10 & 16) != 0) {
            this.H = this.K.doubleValue();
        } else if ((i10 & 4) != 0) {
            this.H = this.I.doubleValue();
        } else if ((i10 & 2) != 0) {
            this.H = (double) this.G;
        } else if ((i10 & 1) != 0) {
            this.H = (double) this.F;
        } else {
            _throwInternal();
        }
        this.E |= 8;
    }

    /* access modifiers changed from: protected */
    public void K1() throws IOException {
        int i10 = this.E;
        if ((i10 & 2) != 0) {
            long j10 = this.G;
            int i11 = (int) j10;
            if (((long) i11) != j10) {
                _reportError("Numeric value (" + X0() + ") out of range of int");
            }
            this.F = i11;
        } else if ((i10 & 4) != 0) {
            if (ParserMinimalBase.f9068f.compareTo(this.I) > 0 || ParserMinimalBase.f9069g.compareTo(this.I) < 0) {
                E1();
            }
            this.F = this.I.intValue();
        } else if ((i10 & 8) != 0) {
            double d10 = this.H;
            if (d10 < -2.147483648E9d || d10 > 2.147483647E9d) {
                E1();
            }
            this.F = (int) this.H;
        } else if ((i10 & 16) != 0) {
            if (ParserMinimalBase.f9074l.compareTo(this.K) > 0 || ParserMinimalBase.f9075m.compareTo(this.K) < 0) {
                E1();
            }
            this.F = this.K.intValue();
        } else {
            _throwInternal();
        }
        this.E |= 1;
    }

    public JsonLocation L() {
        return new JsonLocation(_getSourceReference(), -1, ((long) this.f9055p) + this.f9057r, this.f9058s, (this.f9055p - this.f9059t) + 1);
    }

    /* access modifiers changed from: protected */
    public void L1() throws IOException {
        int i10 = this.E;
        if ((i10 & 1) != 0) {
            this.G = (long) this.F;
        } else if ((i10 & 4) != 0) {
            if (ParserMinimalBase.f9070h.compareTo(this.I) > 0 || ParserMinimalBase.f9071i.compareTo(this.I) < 0) {
                F1();
            }
            this.G = this.I.longValue();
        } else if ((i10 & 8) != 0) {
            double d10 = this.H;
            if (d10 < -9.223372036854776E18d || d10 > 9.223372036854776E18d) {
                F1();
            }
            this.G = (long) this.H;
        } else if ((i10 & 16) != 0) {
            if (ParserMinimalBase.f9072j.compareTo(this.K) > 0 || ParserMinimalBase.f9073k.compareTo(this.K) < 0) {
                F1();
            }
            this.G = this.K.longValue();
        } else {
            _throwInternal();
        }
        this.E |= 2;
    }

    /* renamed from: M1 */
    public JsonReadContext J0() {
        return this.f9063x;
    }

    public long N1() {
        return this.f9060u;
    }

    public int O1() {
        int i10 = this.f9062w;
        return i10 < 0 ? i10 : i10 + 1;
    }

    public int P1() {
        return this.f9061v;
    }

    /* access modifiers changed from: protected */
    public IllegalArgumentException R1(Base64Variant base64Variant, int i10, int i11) throws IllegalArgumentException {
        return S1(base64Variant, i10, i11, (String) null);
    }

    /* access modifiers changed from: protected */
    public IllegalArgumentException S1(Base64Variant base64Variant, int i10, int i11, String str) throws IllegalArgumentException {
        String str2;
        if (i10 <= 32) {
            str2 = String.format("Illegal white space character (code 0x%s) as character #%d of 4-char base64 unit: can only used between units", new Object[]{Integer.toHexString(i10), Integer.valueOf(i11 + 1)});
        } else if (base64Variant.s(i10)) {
            str2 = "Unexpected padding character ('" + base64Variant.o() + "') as character #" + (i11 + 1) + " of 4-char base64 unit: padding only legal as 3rd or 4th character";
        } else if (!Character.isDefined(i10) || Character.isISOControl(i10)) {
            str2 = "Illegal character (code 0x" + Integer.toHexString(i10) + ") in base64 content";
        } else {
            str2 = "Illegal character '" + ((char) i10) + "' (code 0x" + Integer.toHexString(i10) + ") in base64 content";
        }
        if (str != null) {
            str2 = str2 + ": " + str;
        }
        return new IllegalArgumentException(str2);
    }

    /* access modifiers changed from: protected */
    public final h T1(boolean z10, int i10, int i11, int i12) {
        if (i11 >= 1 || i12 >= 1) {
            return V1(z10, i10, i11, i12);
        }
        return W1(z10, i10);
    }

    /* access modifiers changed from: protected */
    public final h U1(String str, double d10) {
        this.f9065z.B(str);
        this.H = d10;
        this.E = 8;
        return h.VALUE_NUMBER_FLOAT;
    }

    public String V() throws IOException {
        JsonReadContext q10;
        h hVar = this.f9076b;
        if ((hVar == h.START_OBJECT || hVar == h.START_ARRAY) && (q10 = this.f9063x.e()) != null) {
            return q10.b();
        }
        return this.f9063x.b();
    }

    /* access modifiers changed from: protected */
    public final h V1(boolean z10, int i10, int i11, int i12) {
        this.L = z10;
        this.O = i10;
        this.P = i11;
        this.Q = i12;
        this.E = 0;
        return h.VALUE_NUMBER_FLOAT;
    }

    /* access modifiers changed from: protected */
    public final h W1(boolean z10, int i10) {
        this.L = z10;
        this.O = i10;
        this.P = 0;
        this.Q = 0;
        this.E = 0;
        return h.VALUE_NUMBER_INT;
    }

    public BigDecimal Y() throws IOException {
        int i10 = this.E;
        if ((i10 & 16) == 0) {
            if (i10 == 0) {
                _parseNumericValue(16);
            }
            if ((this.E & 16) == 0) {
                H1();
            }
        }
        return this.K;
    }

    /* access modifiers changed from: protected */
    public void _checkStdFeatureChanges(int i10, int i11) {
        int mask = JsonParser.a.STRICT_DUPLICATE_DETECTION.getMask();
        if ((i11 & mask) != 0 && (i10 & mask) != 0) {
            if (this.f9063x.p() == null) {
                this.f9063x = this.f9063x.u(b.f(this));
            } else {
                this.f9063x = this.f9063x.u((b) null);
            }
        }
    }

    /* access modifiers changed from: protected */
    public abstract void _closeInput() throws IOException;

    /* access modifiers changed from: protected */
    public final int _decodeBase64Escape(Base64Variant base64Variant, int i10, int i11) throws IOException {
        if (i10 == 92) {
            char _decodeEscaped = _decodeEscaped();
            if (_decodeEscaped <= ' ' && i11 == 0) {
                return -1;
            }
            int d10 = base64Variant.d(_decodeEscaped);
            if (d10 >= 0 || d10 == -2) {
                return d10;
            }
            throw R1(base64Variant, _decodeEscaped, i11);
        }
        throw R1(base64Variant, i10, i11);
    }

    /* access modifiers changed from: protected */
    public char _decodeEscaped() throws IOException {
        throw new UnsupportedOperationException();
    }

    /* access modifiers changed from: protected */
    public final int _eofAsNextChar() throws e {
        _handleEOF();
        return -1;
    }

    /* access modifiers changed from: protected */
    public void _finishString() throws IOException {
    }

    public ByteArrayBuilder _getByteArrayBuilder() {
        ByteArrayBuilder byteArrayBuilder = this.C;
        if (byteArrayBuilder == null) {
            this.C = new ByteArrayBuilder();
        } else {
            byteArrayBuilder.A();
        }
        return this.C;
    }

    /* access modifiers changed from: protected */
    public Object _getSourceReference() {
        if (JsonParser.a.INCLUDE_SOURCE_IN_LOCATION.enabledIn(this.f9037a)) {
            return this.f9053n.j();
        }
        return null;
    }

    /* access modifiers changed from: protected */
    public void _handleBase64MissingPadding(Base64Variant base64Variant) throws IOException {
        _reportError(base64Variant.p());
    }

    /* access modifiers changed from: protected */
    public void _handleEOF() throws e {
        String str;
        if (!this.f9063x.h()) {
            if (this.f9063x.f()) {
                str = "Array";
            } else {
                str = "Object";
            }
            _reportInvalidEOF(String.format(": expected close marker for %s (start marker at %s)", new Object[]{str, this.f9063x.r(_getSourceReference())}), (h) null);
        }
    }

    /* access modifiers changed from: protected */
    public int _parseIntValue() throws IOException {
        if (this.f9076b != h.VALUE_NUMBER_INT || this.O > 9) {
            _parseNumericValue(1);
            if ((this.E & 1) == 0) {
                K1();
            }
            return this.F;
        }
        int j10 = this.f9065z.j(this.L);
        this.F = j10;
        this.E = 1;
        return j10;
    }

    /* access modifiers changed from: protected */
    public void _parseNumericValue(int i10) throws IOException {
        h hVar = this.f9076b;
        if (hVar == h.VALUE_NUMBER_INT) {
            int i11 = this.O;
            if (i11 <= 9) {
                this.F = this.f9065z.j(this.L);
                this.E = 1;
            } else if (i11 <= 18) {
                long k10 = this.f9065z.k(this.L);
                if (i11 == 10) {
                    if (this.L) {
                        if (k10 >= -2147483648L) {
                            this.F = (int) k10;
                            this.E = 1;
                            return;
                        }
                    } else if (k10 <= 2147483647L) {
                        this.F = (int) k10;
                        this.E = 1;
                        return;
                    }
                }
                this.G = k10;
                this.E = 2;
            } else {
                _parseSlowInt(i10);
            }
        } else if (hVar == h.VALUE_NUMBER_FLOAT) {
            _parseSlowFloat(i10);
        } else {
            _reportError("Current token (%s) not numeric, can not use numeric value accessors", hVar);
        }
    }

    /* access modifiers changed from: protected */
    public void _releaseBuffers() throws IOException {
        this.f9065z.w();
        char[] cArr = this.A;
        if (cArr != null) {
            this.A = null;
            this.f9053n.n(cArr);
        }
    }

    /* access modifiers changed from: protected */
    public void _reportMismatchedEndMarker(int i10, char c10) throws e {
        JsonReadContext M1 = J0();
        _reportError(String.format("Unexpected close marker '%s': expected '%c' (for %s starting at %s)", new Object[]{Character.valueOf((char) i10), Character.valueOf(c10), M1.j(), M1.r(_getSourceReference())}));
    }

    /* access modifiers changed from: protected */
    public void _reportTooLongInt(int i10, String str) throws IOException {
        String str2;
        String _longIntegerDesc = _longIntegerDesc(str);
        if (i10 == 2) {
            str2 = "long";
        } else {
            str2 = "int";
        }
        _reportError("Numeric value (%s) out of range of %s", _longIntegerDesc, str2);
    }

    public double a0() throws IOException {
        int i10 = this.E;
        if ((i10 & 8) == 0) {
            if (i10 == 0) {
                _parseNumericValue(8);
            }
            if ((this.E & 8) == 0) {
                J1();
            }
        }
        return this.H;
    }

    public JsonLocation b1() {
        return new JsonLocation(_getSourceReference(), -1, N1(), P1(), O1());
    }

    public float c0() throws IOException {
        return (float) a0();
    }

    public void close() throws IOException {
        if (!this.f9054o) {
            this.f9055p = Math.max(this.f9055p, this.f9056q);
            this.f9054o = true;
            try {
                _closeInput();
            } finally {
                _releaseBuffers();
            }
        }
    }

    public int f0() throws IOException {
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

    public long g0() throws IOException {
        int i10 = this.E;
        if ((i10 & 2) == 0) {
            if (i10 == 0) {
                _parseNumericValue(2);
            }
            if ((this.E & 2) == 0) {
                L1();
            }
        }
        return this.G;
    }

    public JsonParser.b h0() throws IOException {
        if (this.E == 0) {
            _parseNumericValue(0);
        }
        if (this.f9076b == h.VALUE_NUMBER_INT) {
            int i10 = this.E;
            if ((i10 & 1) != 0) {
                return JsonParser.b.INT;
            }
            if ((i10 & 2) != 0) {
                return JsonParser.b.LONG;
            }
            return JsonParser.b.BIG_INTEGER;
        } else if ((this.E & 16) != 0) {
            return JsonParser.b.BIG_DECIMAL;
        } else {
            return JsonParser.b.DOUBLE;
        }
    }

    public boolean k1() {
        h hVar = this.f9076b;
        if (hVar == h.VALUE_STRING) {
            return true;
        }
        if (hVar == h.FIELD_NAME) {
            return this.B;
        }
        return false;
    }

    public JsonParser m(JsonParser.a aVar) {
        this.f9037a |= aVar.getMask();
        if (aVar == JsonParser.a.STRICT_DUPLICATE_DETECTION && this.f9063x.p() == null) {
            this.f9063x = this.f9063x.u(b.f(this));
        }
        return this;
    }

    public BigInteger p() throws IOException {
        int i10 = this.E;
        if ((i10 & 4) == 0) {
            if (i10 == 0) {
                _parseNumericValue(4);
            }
            if ((this.E & 4) == 0) {
                I1();
            }
        }
        return this.I;
    }

    public Number q0() throws IOException {
        if (this.E == 0) {
            _parseNumericValue(0);
        }
        if (this.f9076b == h.VALUE_NUMBER_INT) {
            int i10 = this.E;
            if ((i10 & 1) != 0) {
                return Integer.valueOf(this.F);
            }
            if ((i10 & 2) != 0) {
                return Long.valueOf(this.G);
            }
            if ((i10 & 4) != 0) {
                return this.I;
            }
            return this.K;
        }
        int i11 = this.E;
        if ((i11 & 16) != 0) {
            return this.K;
        }
        if ((i11 & 8) == 0) {
            _throwInternal();
        }
        return Double.valueOf(this.H);
    }

    public boolean q1() {
        if (this.f9076b != h.VALUE_NUMBER_FLOAT || (this.E & 8) == 0) {
            return false;
        }
        double d10 = this.H;
        if (Double.isNaN(d10) || Double.isInfinite(d10)) {
            return true;
        }
        return false;
    }

    public JsonParser w1(int i10, int i11) {
        int i12 = this.f9037a;
        int i13 = (i10 & i11) | ((~i11) & i12);
        int i14 = i12 ^ i13;
        if (i14 != 0) {
            this.f9037a = i13;
            _checkStdFeatureChanges(i13, i14);
        }
        return this;
    }

    public void z1(Object obj) {
        this.f9063x.i(obj);
    }

    /* access modifiers changed from: protected */
    public final int _decodeBase64Escape(Base64Variant base64Variant, char c10, int i10) throws IOException {
        if (c10 == '\\') {
            char _decodeEscaped = _decodeEscaped();
            if (_decodeEscaped <= ' ' && i10 == 0) {
                return -1;
            }
            int c11 = base64Variant.c(_decodeEscaped);
            if (c11 >= 0 || (c11 == -2 && i10 >= 2)) {
                return c11;
            }
            throw R1(base64Variant, _decodeEscaped, i10);
        }
        throw R1(base64Variant, c10, i10);
    }
}
