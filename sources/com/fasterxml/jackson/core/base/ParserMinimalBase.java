package com.fasterxml.jackson.core.base;

import com.fasterxml.jackson.core.Base64Variant;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.e;
import com.fasterxml.jackson.core.f;
import com.fasterxml.jackson.core.h;
import com.fasterxml.jackson.core.io.NumberInput;
import com.fasterxml.jackson.core.io.d;
import com.fasterxml.jackson.core.util.ByteArrayBuilder;
import com.fasterxml.jackson.core.util.VersionUtil;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;

public abstract class ParserMinimalBase extends JsonParser {

    /* renamed from: d  reason: collision with root package name */
    protected static final byte[] f9066d = new byte[0];

    /* renamed from: e  reason: collision with root package name */
    protected static final int[] f9067e = new int[0];

    /* renamed from: f  reason: collision with root package name */
    protected static final BigInteger f9068f;

    /* renamed from: g  reason: collision with root package name */
    protected static final BigInteger f9069g;

    /* renamed from: h  reason: collision with root package name */
    protected static final BigInteger f9070h;

    /* renamed from: i  reason: collision with root package name */
    protected static final BigInteger f9071i;

    /* renamed from: j  reason: collision with root package name */
    protected static final BigDecimal f9072j;

    /* renamed from: k  reason: collision with root package name */
    protected static final BigDecimal f9073k;

    /* renamed from: l  reason: collision with root package name */
    protected static final BigDecimal f9074l;

    /* renamed from: m  reason: collision with root package name */
    protected static final BigDecimal f9075m;

    /* renamed from: b  reason: collision with root package name */
    protected h f9076b;

    /* renamed from: c  reason: collision with root package name */
    protected h f9077c;

    static {
        BigInteger valueOf = BigInteger.valueOf(-2147483648L);
        f9068f = valueOf;
        BigInteger valueOf2 = BigInteger.valueOf(2147483647L);
        f9069g = valueOf2;
        BigInteger valueOf3 = BigInteger.valueOf(Long.MIN_VALUE);
        f9070h = valueOf3;
        BigInteger valueOf4 = BigInteger.valueOf(Long.MAX_VALUE);
        f9071i = valueOf4;
        f9072j = new BigDecimal(valueOf3);
        f9073k = new BigDecimal(valueOf4);
        f9074l = new BigDecimal(valueOf);
        f9075m = new BigDecimal(valueOf2);
    }

    protected ParserMinimalBase() {
    }

    protected static String _ascii(byte[] bArr) {
        try {
            return new String(bArr, "US-ASCII");
        } catch (IOException e10) {
            throw new RuntimeException(e10);
        }
    }

    protected static byte[] _asciiBytes(String str) {
        byte[] bArr = new byte[str.length()];
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            bArr[i10] = (byte) str.charAt(i10);
        }
        return bArr;
    }

    protected static final String _getCharDesc(int i10) {
        char c10 = (char) i10;
        if (Character.isISOControl(c10)) {
            return "(CTRL-CHAR, code " + i10 + ")";
        } else if (i10 > 255) {
            return "'" + c10 + "' (code " + i10 + " / 0x" + Integer.toHexString(i10) + ")";
        } else {
            return "'" + c10 + "' (code " + i10 + ")";
        }
    }

    public JsonParser C1() throws IOException {
        h hVar = this.f9076b;
        if (hVar != h.START_OBJECT && hVar != h.START_ARRAY) {
            return this;
        }
        int i10 = 1;
        while (true) {
            h t12 = t1();
            if (t12 == null) {
                _handleEOF();
                return this;
            } else if (t12.isStructStart()) {
                i10++;
            } else if (t12.isStructEnd()) {
                i10--;
                if (i10 == 0) {
                    return this;
                }
            } else if (t12 == h.NOT_AVAILABLE) {
                _reportError("Not enough content available for `skipChildren()`: non-blocking parser? (%s)", getClass().getName());
            }
        }
    }

    /* access modifiers changed from: protected */
    public void D1(String str) throws e {
        _reportError("Invalid numeric value: " + str);
    }

    /* access modifiers changed from: protected */
    public void E1() throws IOException {
        _reportError(String.format("Numeric value (%s) out of range of int (%d - %s)", new Object[]{_longIntegerDesc(X0()), Integer.MIN_VALUE, Integer.MAX_VALUE}));
    }

    /* access modifiers changed from: protected */
    public void F1() throws IOException {
        _reportError(String.format("Numeric value (%s) out of range of long (%d - %s)", new Object[]{_longIntegerDesc(X0()), Long.MIN_VALUE, Long.MAX_VALUE}));
    }

    /* access modifiers changed from: protected */
    public void G1(int i10, String str) throws e {
        String format = String.format("Unexpected character (%s) in numeric value", new Object[]{_getCharDesc(i10)});
        if (str != null) {
            format = format + ": " + str;
        }
        _reportError(format);
    }

    public abstract String V() throws IOException;

    public h W() {
        return this.f9076b;
    }

    public int X() {
        h hVar = this.f9076b;
        if (hVar == null) {
            return 0;
        }
        return hVar.id();
    }

    public abstract String X0() throws IOException;

    /* access modifiers changed from: protected */
    public final e _constructError(String str, Throwable th2) {
        return new e(this, str, th2);
    }

    /* access modifiers changed from: protected */
    public void _decodeBase64(String str, ByteArrayBuilder byteArrayBuilder, Base64Variant base64Variant) throws IOException {
        try {
            base64Variant.a(str, byteArrayBuilder);
        } catch (IllegalArgumentException e10) {
            _reportError(e10.getMessage());
        }
    }

    /* access modifiers changed from: protected */
    public abstract void _handleEOF() throws e;

    /* access modifiers changed from: protected */
    public char _handleUnrecognizedCharacterEscape(char c10) throws f {
        if (n1(JsonParser.a.ALLOW_BACKSLASH_ESCAPING_ANY_CHARACTER)) {
            return c10;
        }
        if (c10 == '\'' && n1(JsonParser.a.ALLOW_SINGLE_QUOTES)) {
            return c10;
        }
        _reportError("Unrecognized character escape " + _getCharDesc(c10));
        return c10;
    }

    /* access modifiers changed from: protected */
    public boolean _hasTextualNull(String str) {
        return "null".equals(str);
    }

    /* access modifiers changed from: protected */
    public String _longIntegerDesc(String str) {
        int length = str.length();
        if (length < 1000) {
            return str;
        }
        if (str.startsWith("-")) {
            length--;
        }
        return String.format("[Integer with %d digits]", new Object[]{Integer.valueOf(length)});
    }

    /* access modifiers changed from: protected */
    public String _longNumberDesc(String str) {
        int length = str.length();
        if (length < 1000) {
            return str;
        }
        if (str.startsWith("-")) {
            length--;
        }
        return String.format("[number with %d characters]", new Object[]{Integer.valueOf(length)});
    }

    /* access modifiers changed from: protected */
    public final void _reportError(String str) throws e {
        throw _constructError(str);
    }

    /* access modifiers changed from: protected */
    public void _reportInvalidEOF() throws e {
        _reportInvalidEOF(" in " + this.f9076b, this.f9076b);
    }

    /* access modifiers changed from: protected */
    public void _reportInvalidEOFInValue(h hVar) throws e {
        String str;
        if (hVar == h.VALUE_STRING) {
            str = " in a String value";
        } else {
            str = (hVar == h.VALUE_NUMBER_INT || hVar == h.VALUE_NUMBER_FLOAT) ? " in a Number value" : " in a value";
        }
        _reportInvalidEOF(str, hVar);
    }

    /* access modifiers changed from: protected */
    public void _reportMissingRootWS(int i10) throws e {
        _reportUnexpectedChar(i10, "Expected space separating root-level values");
    }

    /* access modifiers changed from: protected */
    public void _reportUnexpectedChar(int i10, String str) throws e {
        if (i10 < 0) {
            _reportInvalidEOF();
        }
        String format = String.format("Unexpected character (%s)", new Object[]{_getCharDesc(i10)});
        if (str != null) {
            format = format + ": " + str;
        }
        _reportError(format);
    }

    /* access modifiers changed from: protected */
    public final void _throwInternal() {
        VersionUtil.c();
    }

    /* access modifiers changed from: protected */
    public void _throwInvalidSpace(int i10) throws e {
        _reportError("Illegal character (" + _getCharDesc((char) i10) + "): only regular white space (\\r, \\n, \\t) is allowed between tokens");
    }

    /* access modifiers changed from: protected */
    public void _throwUnquotedSpace(int i10, String str) throws e {
        if (!n1(JsonParser.a.ALLOW_UNQUOTED_CONTROL_CHARS) || i10 > 32) {
            _reportError("Illegal unquoted character (" + _getCharDesc((char) i10) + "): has to be escaped using backslash to be included in " + str);
        }
    }

    /* access modifiers changed from: protected */
    public final void _wrapError(String str, Throwable th2) throws e {
        throw _constructError(str, th2);
    }

    public void d() {
        h hVar = this.f9076b;
        if (hVar != null) {
            this.f9077c = hVar;
            this.f9076b = null;
        }
    }

    public int d1() throws IOException {
        h hVar = this.f9076b;
        if (hVar == h.VALUE_NUMBER_INT || hVar == h.VALUE_NUMBER_FLOAT) {
            return f0();
        }
        return e1(0);
    }

    public int e1(int i10) throws IOException {
        h hVar = this.f9076b;
        if (hVar == h.VALUE_NUMBER_INT || hVar == h.VALUE_NUMBER_FLOAT) {
            return f0();
        }
        if (hVar == null) {
            return i10;
        }
        int id2 = hVar.id();
        if (id2 != 6) {
            switch (id2) {
                case 9:
                    return 1;
                case 10:
                case 11:
                    return 0;
                case 12:
                    Object b02 = b0();
                    if (b02 instanceof Number) {
                        return ((Number) b02).intValue();
                    }
                    return i10;
                default:
                    return i10;
            }
        } else {
            String X0 = X0();
            if (_hasTextualNull(X0)) {
                return 0;
            }
            return NumberInput.c(X0, i10);
        }
    }

    public long f1() throws IOException {
        h hVar = this.f9076b;
        if (hVar == h.VALUE_NUMBER_INT || hVar == h.VALUE_NUMBER_FLOAT) {
            return g0();
        }
        return g1(0);
    }

    public h g() {
        return this.f9076b;
    }

    public long g1(long j10) throws IOException {
        h hVar = this.f9076b;
        if (hVar == h.VALUE_NUMBER_INT || hVar == h.VALUE_NUMBER_FLOAT) {
            return g0();
        }
        if (hVar == null) {
            return j10;
        }
        int id2 = hVar.id();
        if (id2 != 6) {
            switch (id2) {
                case 9:
                    return 1;
                case 10:
                case 11:
                    return 0;
                case 12:
                    Object b02 = b0();
                    if (b02 instanceof Number) {
                        return ((Number) b02).longValue();
                    }
                    return j10;
                default:
                    return j10;
            }
        } else {
            String X0 = X0();
            if (_hasTextualNull(X0)) {
                return 0;
            }
            return NumberInput.d(X0, j10);
        }
    }

    public String h1() throws IOException {
        h hVar = this.f9076b;
        if (hVar == h.VALUE_STRING) {
            return X0();
        }
        if (hVar == h.FIELD_NAME) {
            return V();
        }
        return i1((String) null);
    }

    public String i1(String str) throws IOException {
        h hVar = this.f9076b;
        if (hVar == h.VALUE_STRING) {
            return X0();
        }
        if (hVar == h.FIELD_NAME) {
            return V();
        }
        if (hVar == null || hVar == h.VALUE_NULL || !hVar.isScalarValue()) {
            return str;
        }
        return X0();
    }

    public boolean j1() {
        return this.f9076b != null;
    }

    public boolean l1(h hVar) {
        return this.f9076b == hVar;
    }

    public boolean m1(int i10) {
        h hVar = this.f9076b;
        if (hVar == null) {
            if (i10 == 0) {
                return true;
            }
            return false;
        } else if (hVar.id() == i10) {
            return true;
        } else {
            return false;
        }
    }

    public boolean o1() {
        return this.f9076b == h.START_ARRAY;
    }

    public boolean p1() {
        return this.f9076b == h.START_OBJECT;
    }

    public abstract h t1() throws IOException;

    public h u1() throws IOException {
        h t12 = t1();
        if (t12 == h.FIELD_NAME) {
            return t1();
        }
        return t12;
    }

    protected ParserMinimalBase(int i10) {
        super(i10);
    }

    /* access modifiers changed from: protected */
    public final void _reportError(String str, Object obj) throws e {
        throw _constructError(String.format(str, new Object[]{obj}));
    }

    /* access modifiers changed from: protected */
    public void _reportInvalidEOF(String str, h hVar) throws e {
        throw new d(this, hVar, "Unexpected end-of-input" + str);
    }

    /* access modifiers changed from: protected */
    public final void _reportError(String str, Object obj, Object obj2) throws e {
        throw _constructError(String.format(str, new Object[]{obj, obj2}));
    }

    /* access modifiers changed from: protected */
    @Deprecated
    public void _reportInvalidEOF(String str) throws e {
        throw new d(this, (h) null, "Unexpected end-of-input" + str);
    }

    /* access modifiers changed from: protected */
    @Deprecated
    public void _reportInvalidEOFInValue() throws e {
        _reportInvalidEOF(" in a value");
    }
}
